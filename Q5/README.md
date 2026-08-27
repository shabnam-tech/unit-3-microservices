# Order Service Event Publisher

Item 5 exposes `POST /orders`. It validates the request, saves the order, then publishes an `OrderCreatedEvent` as JSON to the `order.events` direct exchange with routing key `order.created`.

Start RabbitMQ locally, then run `mvn spring-boot:run`.

Example request:

```json
{"customerId":"00000000-0000-0000-0000-000000000001","amount":25.50}
```
