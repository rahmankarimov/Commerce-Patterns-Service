# Refactoring Case Study

## Legacy Problem

The original design for order placement was a single procedural service method:

```java
public Order placeOrder(Request request) {
    // validate products
    // calculate price with if/else channel checks
    // decrement inventory
    // if/else payment method authorization
    // call external shipment API directly
    // send notification directly
    // save order
}
```

This "God service" design worked for a demo but was tightly coupled. It mixed HTTP input handling, pricing rules, inventory mutation, payment selection, fulfillment integration, and notification side effects in one class. Every new payment method, pricing channel, or external fulfillment contract would require editing the same method. That violates SRP because one service had too many reasons to change, and it violates OCP because new behavior required modifying existing workflow code.

## Refactoring Steps

1. Extracted a `PlaceOrderCommand` so application logic no longer depends on controller DTOs.
2. Introduced `OrderProcessingFacade` as the use case boundary. Controllers call one facade method, while orchestration stays outside the API layer.
3. Replaced pricing conditionals with the `PricingStrategy` hierarchy and `PricingStrategyResolver`.
4. Replaced payment conditionals with `PaymentProcessorFactory`, which selects a `PaymentProcessor` implementation by `PaymentMethod`.
5. Wrapped product reads with `ProductCacheProxy`, keeping Redis cache-aside separate from inventory business rules.
6. Wrapped the mock fulfillment provider with `FulfillmentGatewayAdapter`, then protected that adapter with a Resilience4j circuit breaker and fallback.
7. Moved order side effects to observers through `DomainEventPublisher`, allowing notification and audit behavior to grow independently.
8. Used `Order.Builder` so the final aggregate is assembled only after all workflow data is available.

## Result

The workflow is now open for extension and closed for modification in the main path. New pricing rules, payment methods, observers, and fulfillment providers can be added as new classes. The order facade remains readable, the Redis and external-call concerns are isolated, and each class has a narrow reason to change.
