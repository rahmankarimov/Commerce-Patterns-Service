# Pattern Inventory

| Category | Pattern | Classes | Architectural Purpose |
| --- | --- | --- | --- |
| Creational | Factory Method | `PaymentProcessorFactory`, `CardPaymentProcessor`, `WalletPaymentProcessor` | Selects a payment processor by `PaymentMethod` while keeping `OrderProcessingFacade` independent from concrete processors. Adding a new payment method requires a new `PaymentProcessor` bean, not a facade edit. |
| Creational | Builder | `Order.Builder` | Creates an immutable `Order` aggregate after pricing, payment, inventory reservation, and fulfillment data are known. The builder keeps object creation readable and prevents partially constructed orders from leaking. |
| Structural | Proxy | `ProductCacheProxy` | Implements Redis cache-aside in front of `ProductCatalogService`. The API receives the same abstraction whether the data comes from Redis or the source repository. |
| Structural | Adapter | `FulfillmentGatewayAdapter`, `MockFulfillmentProvider`, `ExternalShipmentRequest`, `ExternalShipmentResponse` | Adapts the domain `Order` model to the mock external fulfillment provider contract. The provider can be replaced without changing the order workflow. |
| Structural | Facade | `OrderProcessingFacade` | Exposes a single application-level method for the place-order workflow and hides pricing, inventory, payment, fulfillment, persistence, and event dispatch details from controllers. |
| Behavioral | Strategy | `PricingStrategy`, `RetailPricingStrategy`, `WholesalePricingStrategy`, `PricingStrategyResolver` | Encapsulates channel-specific pricing rules. New pricing channels can be introduced without modifying existing strategies. |
| Behavioral | Observer | `DomainEventPublisher`, `DomainEventObserver`, `InventoryAuditObserver`, `CustomerNotificationObserver` | Publishes `OrderPlacedEvent` to independent observers. Audit and notification side effects do not modify the order workflow. |
| Behavioral | Command | `PlaceOrderCommand`, `PlaceOrderCommandHandler` | Wraps an incoming use case request as a command object and keeps HTTP DTOs out of core application logic. |

## Mapping to Requirements

- Creational minimum met by Factory Method and Builder.
- Structural minimum met by Proxy, Adapter, and Facade.
- Behavioral minimum met by Strategy, Observer, and Command.
- SOLID is visible through small interfaces, constructor injection, domain/application/infrastructure separation, and extension through new beans.
- Redis cache-aside is implemented manually in `ProductCacheProxy`.
- Resilience4j circuit breaker is implemented in `FulfillmentGatewayAdapter`.
- Java 21 virtual threads are enabled in `application.yml` and `VirtualThreadConfig`.
