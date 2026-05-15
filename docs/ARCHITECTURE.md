# Architecture Diagram

```mermaid
flowchart TD
    Client[HTTP Client] --> OrderController[OrderController]
    Client --> ProductController[ProductController]
    Client --> SystemController[SystemController]

    ProductController --> ProductCatalog[ProductCatalogService]
    ProductCatalog --> ProductCacheProxy[ProductCacheProxy<br/>Proxy + Cache-Aside]
    ProductCacheProxy --> Redis[(Redis)]
    ProductCacheProxy --> InventoryRepo[InMemoryProductRepository]

    OrderController --> Command[PlaceOrderCommand]
    Command --> Handler[PlaceOrderCommandHandler<br/>Command]
    Handler --> Facade[OrderProcessingFacade<br/>Facade]

    Facade --> Inventory[InventoryService]
    Inventory --> InventoryRepo
    Facade --> PricingResolver[PricingStrategyResolver]
    PricingResolver --> Retail[RetailPricingStrategy<br/>Strategy]
    PricingResolver --> Wholesale[WholesalePricingStrategy<br/>Strategy]

    Facade --> PaymentFactory[PaymentProcessorFactory<br/>Factory Method]
    PaymentFactory --> Card[CardPaymentProcessor]
    PaymentFactory --> Wallet[WalletPaymentProcessor]

    Facade --> FulfillmentAdapter[FulfillmentGatewayAdapter<br/>Adapter + Circuit Breaker]
    FulfillmentAdapter --> MockProvider[MockFulfillmentProvider]
    FulfillmentAdapter --> Fallback[Manual Review Fallback]

    Facade --> Builder[Order.Builder<br/>Builder]
    Builder --> OrderRepo[InMemoryOrderRepository]

    Facade --> Events[DomainEventPublisher<br/>Observer]
    Events --> Audit[InventoryAuditObserver]
    Events --> Notify[CustomerNotificationObserver]
```

## Runtime Flow

1. `OrderController` accepts a JSON order request and converts it to `PlaceOrderCommand`.
2. `PlaceOrderCommandHandler` invokes `OrderProcessingFacade`.
3. The facade validates and reserves inventory through `InventoryService`.
4. `PricingStrategyResolver` selects the pricing strategy for the requested channel.
5. `PaymentProcessorFactory` selects the payment processor for the requested payment method.
6. `FulfillmentGatewayAdapter` converts the order into the mock provider contract and protects the call with a circuit breaker.
7. `Order.Builder` assembles the final order aggregate and the repository stores it.
8. `DomainEventPublisher` notifies observers after successful placement.
9. Product reads go through `ProductCacheProxy`, which checks Redis first, loads from the repository on miss, then writes back to Redis.
