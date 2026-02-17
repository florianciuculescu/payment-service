# payment-service

This service is part of the **event-driven portfolio demo**.

It **consumes** `OrderCreated` events from Kafka and **persists** a payment record in Postgres.

---

## What this service does

- Listens to Kafka topic: `orders.created.v1`
- For every received `OrderCreatedEvent`:
    - creates a payment record in Postgres (schema `payments`)
    - sets payment status to `RECEIVED`

No retries / DLQ / idempotency yet (those come later - in progress).

---

## Local run
### Prerequisites

- PostgreSQL running on **localhost:5432** with database portfolio
- Kafka running on **localhost:9092**

### Config

Default local config is in **src/main/resources/application.yml**

### Build
``` bash
mvn clean install
```
### Run
``` bash
mvn spring-boot:run
```
