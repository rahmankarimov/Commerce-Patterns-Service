package az.edu.capstone.commerce.domain.model;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public final class Order {
    private final UUID id;
    private final String customerId;
    private final OrderChannel channel;
    private final List<OrderItem> items;
    private final Money total;
    private final PaymentReceipt paymentReceipt;
    private final FulfillmentPlan fulfillmentPlan;
    private final OrderStatus status;
    private final Instant createdAt;

    private Order(Builder builder) {
        this.id = Objects.requireNonNull(builder.id, "id is required");
        this.customerId = Objects.requireNonNull(builder.customerId, "customerId is required");
        this.channel = Objects.requireNonNull(builder.channel, "channel is required");
        this.items = List.copyOf(builder.items);
        if (this.items.isEmpty()) {
            throw new IllegalArgumentException("order must contain at least one item");
        }
        this.total = Objects.requireNonNull(builder.total, "total is required");
        this.paymentReceipt = Objects.requireNonNull(builder.paymentReceipt, "paymentReceipt is required");
        this.fulfillmentPlan = Objects.requireNonNull(builder.fulfillmentPlan, "fulfillmentPlan is required");
        this.status = fulfillmentPlan.manualReviewRequired() ? OrderStatus.PENDING_MANUAL_FULFILLMENT : OrderStatus.ACCEPTED;
        this.createdAt = Objects.requireNonNull(builder.createdAt, "createdAt is required");
    }

    public static Builder builder() {
        return new Builder();
    }

    public UUID id() {
        return id;
    }

    public String customerId() {
        return customerId;
    }

    public OrderChannel channel() {
        return channel;
    }

    public List<OrderItem> items() {
        return items;
    }

    public Money total() {
        return total;
    }

    public PaymentReceipt paymentReceipt() {
        return paymentReceipt;
    }

    public FulfillmentPlan fulfillmentPlan() {
        return fulfillmentPlan;
    }

    public OrderStatus status() {
        return status;
    }

    public Instant createdAt() {
        return createdAt;
    }

    public static final class Builder {
        private UUID id = UUID.randomUUID();
        private String customerId;
        private OrderChannel channel;
        private final List<OrderItem> items = new ArrayList<>();
        private Money total;
        private PaymentReceipt paymentReceipt;
        private FulfillmentPlan fulfillmentPlan;
        private Instant createdAt = Instant.now();

        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        public Builder customerId(String customerId) {
            this.customerId = customerId;
            return this;
        }

        public Builder channel(OrderChannel channel) {
            this.channel = channel;
            return this;
        }

        public Builder addItem(OrderItem item) {
            this.items.add(item);
            return this;
        }

        public Builder items(List<OrderItem> items) {
            this.items.clear();
            this.items.addAll(items);
            return this;
        }

        public Builder total(Money total) {
            this.total = total;
            return this;
        }

        public Builder paymentReceipt(PaymentReceipt paymentReceipt) {
            this.paymentReceipt = paymentReceipt;
            return this;
        }

        public Builder fulfillmentPlan(FulfillmentPlan fulfillmentPlan) {
            this.fulfillmentPlan = fulfillmentPlan;
            return this;
        }

        public Builder createdAt(Instant createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public Order build() {
            return new Order(this);
        }
    }
}
