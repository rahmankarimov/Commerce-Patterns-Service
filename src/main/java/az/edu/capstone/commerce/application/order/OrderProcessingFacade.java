package az.edu.capstone.commerce.application.order;

import az.edu.capstone.commerce.application.events.DomainEventPublisher;
import az.edu.capstone.commerce.application.events.OrderPlacedEvent;
import az.edu.capstone.commerce.application.fulfillment.FulfillmentGateway;
import az.edu.capstone.commerce.application.inventory.InventoryService;
import az.edu.capstone.commerce.application.inventory.ReservationRequest;
import az.edu.capstone.commerce.application.payment.PaymentProcessor;
import az.edu.capstone.commerce.application.payment.PaymentProcessorFactory;
import az.edu.capstone.commerce.application.pricing.PricingStrategy;
import az.edu.capstone.commerce.application.pricing.PricingStrategyResolver;
import az.edu.capstone.commerce.domain.model.FulfillmentPlan;
import az.edu.capstone.commerce.domain.model.Money;
import az.edu.capstone.commerce.domain.model.Order;
import az.edu.capstone.commerce.domain.model.OrderItem;
import az.edu.capstone.commerce.domain.model.PaymentReceipt;
import az.edu.capstone.commerce.domain.model.Product;
import az.edu.capstone.commerce.domain.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Currency;
import java.util.List;

@Service
public class OrderProcessingFacade {
    private final InventoryService inventoryService;
    private final PricingStrategyResolver pricingStrategyResolver;
    private final PaymentProcessorFactory paymentProcessorFactory;
    private final FulfillmentGateway fulfillmentGateway;
    private final OrderRepository orderRepository;
    private final DomainEventPublisher eventPublisher;

    public OrderProcessingFacade(
            InventoryService inventoryService,
            PricingStrategyResolver pricingStrategyResolver,
            PaymentProcessorFactory paymentProcessorFactory,
            FulfillmentGateway fulfillmentGateway,
            OrderRepository orderRepository,
            DomainEventPublisher eventPublisher
    ) {
        this.inventoryService = inventoryService;
        this.pricingStrategyResolver = pricingStrategyResolver;
        this.paymentProcessorFactory = paymentProcessorFactory;
        this.fulfillmentGateway = fulfillmentGateway;
        this.orderRepository = orderRepository;
        this.eventPublisher = eventPublisher;
    }

    public Order placeOrder(PlaceOrderCommand command) {
        List<Product> productsBeforeReservation = inventoryService.reserve(command.items());
        PricingStrategy pricingStrategy = pricingStrategyResolver.resolve(command.channel());
        List<OrderItem> orderItems = toOrderItems(command.items(), productsBeforeReservation, pricingStrategy);
        Money total = total(orderItems);

        PaymentProcessor paymentProcessor = paymentProcessorFactory.processorFor(command.paymentMethod());
        PaymentReceipt receipt = paymentProcessor.authorize(command.customerId(), total);

        Order draftOrder = Order.builder()
                .customerId(command.customerId())
                .channel(command.channel())
                .items(orderItems)
                .total(total)
                .paymentReceipt(receipt)
                .fulfillmentPlan(FulfillmentPlan.manualReview("Fulfillment not scheduled yet"))
                .build();

        FulfillmentPlan fulfillmentPlan = fulfillmentGateway.schedule(draftOrder);
        Order finalOrder = Order.builder()
                .id(draftOrder.id())
                .customerId(draftOrder.customerId())
                .channel(draftOrder.channel())
                .items(draftOrder.items())
                .total(draftOrder.total())
                .paymentReceipt(draftOrder.paymentReceipt())
                .fulfillmentPlan(fulfillmentPlan)
                .createdAt(draftOrder.createdAt())
                .build();

        Order saved = orderRepository.save(finalOrder);
        eventPublisher.publish(OrderPlacedEvent.now(saved));
        return saved;
    }

    private List<OrderItem> toOrderItems(
            List<ReservationRequest> requests,
            List<Product> products,
            PricingStrategy pricingStrategy
    ) {
        List<OrderItem> items = new ArrayList<>();
        for (int index = 0; index < requests.size(); index++) {
            ReservationRequest request = requests.get(index);
            Product product = products.get(index);
            Money lineTotal = pricingStrategy.price(product, request.quantity());
            Money unitPrice = new Money(lineTotal.amount().divide(java.math.BigDecimal.valueOf(request.quantity())), lineTotal.currency());
            items.add(new OrderItem(product.sku(), product.name(), request.quantity(), unitPrice, lineTotal));
        }
        return items;
    }

    private Money total(List<OrderItem> items) {
        Money zero = new Money(java.math.BigDecimal.ZERO, Currency.getInstance("AZN"));
        return items.stream()
                .map(OrderItem::lineTotal)
                .reduce(zero, Money::add);
    }
}
