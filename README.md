# Commerce Patterns Service

Standalone Java 21 + Spring Boot backend for an e-commerce order and inventory workflow. The service demonstrates GoF design patterns, SOLID design, Java 21 virtual threads, Redis cache-aside, and a circuit breaker around a mock fulfillment provider.

## Business Domain

E-commerce: dynamic product lookup, inventory reservation, order pricing, payment authorization, and fulfillment scheduling.

## Github link
https://github.com/rahmankarimov/Commerce-Patterns-Service

## Tech Stack

- Java 21
- Spring Boot 3.5.4
- Spring Web, Validation, Actuator
- Spring Data Redis with manual Cache-Aside
- Resilience4j Circuit Breaker
- Maven

## Running Locally

```bash
docker compose up -d redis
mvn spring-boot:run
```

The application starts on `http://localhost:8080`.

Redis is optional for basic execution: if Redis is unavailable, product reads fall back to the source repository and log the cache failure. To demonstrate the cache-aside path, run Redis before starting the app.

## API Examples

List seeded products:

```bash
curl http://localhost:8080/api/products
```

Read one product through the Redis cache-aside proxy:

```bash
curl http://localhost:8080/api/products/SKU-LAPTOP
```

Place an order:

```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": "customer-101",
    "channel": "RETAIL",
    "paymentMethod": "CARD",
    "items": [
      {"sku": "SKU-LAPTOP", "quantity": 1},
      {"sku": "SKU-MOUSE", "quantity": 2}
    ]
  }'
```

Check request thread type:

```bash
curl http://localhost:8080/api/system/thread
```

## Pattern Inventory

| Category | Pattern | Main Classes | Reason |
| --- | --- | --- | --- |
| Creational | Factory Method | `PaymentProcessorFactory`, `PaymentProcessor` implementations | Adds payment types without changing order orchestration. |
| Creational | Builder | `Order.Builder` | Builds a valid immutable order aggregate from multiple calculated steps. |
| Structural | Proxy | `ProductCacheProxy` | Encapsulates Redis cache-aside behavior without polluting catalog reads. |
| Structural | Adapter | `FulfillmentGatewayAdapter`, `MockFulfillmentProvider` | Converts the domain order into the external provider contract. |
| Structural | Facade | `OrderProcessingFacade` | Gives the API one cohesive use case entry point over pricing, inventory, payment, events, and fulfillment. |
| Behavioral | Strategy | `PricingStrategy` implementations, `PricingStrategyResolver` | Selects retail/wholesale pricing without conditional-heavy service code. |
| Behavioral | Observer | `DomainEventPublisher`, `DomainEventObserver` implementations | Dispatches side effects after order placement while keeping the core use case closed for modification. |
| Behavioral | Command | `PlaceOrderCommand`, `PlaceOrderCommandHandler` | Represents the order placement request as an executable application action. |

Full deliverable files:

- [Pattern inventory](docs/PATTERN_INVENTORY.md)
- [Refactoring case study](docs/REFACTORING_CASE_STUDY.md)
- [Architecture diagram](docs/ARCHITECTURE.md)

## SOLID Notes

- SRP: controllers validate HTTP input, command handlers run use cases, repositories manage storage, payment processors authorize payment, and observers handle post-order side effects.
- OCP: new pricing channels, payment processors, fulfillment providers, and event observers can be added by implementing interfaces and registering Spring beans.
- DIP: the facade depends on abstractions such as `InventoryService`, `PricingStrategyResolver`, `PaymentProcessorFactory`, `FulfillmentGateway`, and `DomainEventPublisher`.

## Performance and Resilience

- Virtual threads are enabled through `spring.threads.virtual.enabled=true` and an explicit virtual-thread task executor configuration.
- Product lookups use Redis cache-aside in `ProductCacheProxy`.
- Fulfillment scheduling is protected by Resilience4j in `FulfillmentGatewayAdapter`; failures fall back to manual review tracking instead of failing the entire order.
