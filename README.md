# Unit 3 – Event-Driven Microservices

This repository contains practical programs based on **Microservices Architecture** and **Event-Driven Architecture** using Spring Boot and RabbitMQ.

The programs cover service architecture, clean architecture, message types, event payloads, and event publishing using RabbitMQ.

## Programs

| Question  | Program                                | Description                                                                                                             |
| --------- | -------------------------------------- | ----------------------------------------------------------------------------------------------------------------------- |
| **Q1**    | Three-Tier Microservice Application    | Implements presentation, application/domain, and data layers for a microservice using Spring Boot, REST API, and JPA.   |
| **Q2_Q3** | Clean Architecture and Message Classes | Implements Clean Architecture and defines Command, Event, Document, and Query message classes using Java Records/POJOs. |
| **Q4**    | OrderCreatedEvent Payload              | Creates an `OrderCreatedEvent` containing event ID, correlation ID, order ID, customer ID, amount, and timestamp.       |
| **Q5**    | Publish Event from Order Service       | Validates and saves an order, then publishes an `OrderCreatedEvent` to a RabbitMQ exchange using a routing key.         |

## Technologies Used

* Java
* Spring Boot
* Spring Web
* Spring Data JPA
* REST API
* RabbitMQ
* Maven
* Java Records / POJOs

## Concepts Covered

* Microservice Architecture
* Three-Tier Architecture
* Clean Architecture
* Service Boundaries
* Domain Logic
* REST APIs
* Command and Event Messages
* Document and Query Messages
* Event Payloads
* Asynchronous Communication
* Event-Driven Architecture
* RabbitMQ Exchanges
* Routing Keys
* Event Publishing

## Project Structure

```text
UNIT-3_microservices/
│
├── Q1/
│   └── Three-Tier Microservice Application
│
├── Q2_Q3/
│   └── Clean Architecture and Message Classes
│
├── Q4/
│   └── OrderCreatedEvent Payload
│
└── Q5/
    └── Publish Event from Order Service
```

## How to Run

### Prerequisites

Make sure the following are installed:

* Java JDK
* Maven
* RabbitMQ Server (required for Q5)

### Run a Program

Navigate to the required question folder:

```bash
cd Q1
```

Build the project:

```bash
mvn clean install
```

Run the Spring Boot application:

```bash
mvn spring-boot:run
```

For Q5, ensure that RabbitMQ Server is running before starting the application.

## RabbitMQ Event Flow

The event publishing process in Q5 follows this flow:

```text
Order Service
     |
     | Create Order
     v
Validate and Save Order
     |
     | Publish OrderCreatedEvent
     v
RabbitMQ Exchange
     |
     | Routing Key
     v
Queue
     |
     v
Consumer
```

## Learning Objective

The objective of these programs is to understand how microservices are structured, how service boundaries are defined, how different message types are represented, and how services communicate asynchronously through events using RabbitMQ.
