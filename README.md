# 🔐 RabbitMQ Starter Template

Basic messaging project with RabbitMQ and Spring Boot. This project was designed for educational 
purposes to demonstrate the clean and professional implementation of enterprise messaging patterns.

## 🚀 Technology Stack

| Layer           | Technology                     |
|-----------------|--------------------------------|
| Language        | Java 17                        |
| Framework       | Spring Boot 3.3                |
| Build           | Maven                          |
| Messaging       | RabbitMQ                       |
| Containers      | Docker + Docker Compose        |
| Auto-generating | Lombok                         |

## 🏗️ Project Structure
```

src/main/java/com/hero/rabbitmq/
├── config/
│   └── RabbitConfig.java          # Exchanges, Queues, Bindings and JSON Converter
├── controller/
│   └── MessageController.java     # REST Endpoint to interact
├── producer/
│   └── MessageProducer.java       # Encapsulating the sending logic with RabbitTemplate
├── consumer/
│   └── Consumer.java              # Asynchronous Listener with exception control delay simulation
└── domain/
└── MessagePayLoad.java            # Domain object / serializable DTO for data transport

```

## ⚙️ Installation and Configuration

### 1. Prerequisites

- Java 17+
- Apache Maven 3.x
- Docker and Docker Compose


### 2. Setting up the infrastructure

Run the following command in the project root to download and start the RabbitMQ container with its web administration console:

`docker compose up -d`

Web administration interface: http://localhost:15672

Default Credentials: User: guest | Password: guest

Message Broker Port: 5672

### 3. Run the Spring Boot application

Compile and start the Java backend using Maven:

`mvn spring-boot:run`

## 📡 API usage (Endpoints)

The project exposes a REST endpoint to simulate the publication of events by an external system.

Publish a successful message:

Method: POST

URL: http://localhost:8080/api/v1/messages

Headers: Content-Type: application/json

Body (JSON):
```{
"id": 101,
"message": "Processing transaction in the background"
} 
```

## 🛡️ Resilience Test: DLQ Activation

To demonstrate fault-tolerant behavior in the face of a business or infrastructure failure, the Consumer is
programmed to explicitly reject `ID 999`.

- Please submit the following request via Postman or cURL:

```
  {
  "id": 999,
  "message": "Simulation of a corrupt payload or critical error"
  }
```
- Check your Java application console. You will see the warning log indicating that processing failed critically and an exception was thrown.

- Log in to the RabbitMQ web console (http://localhost:15672), navigate to Queues, and observe how the main queue hero.main.queue remains clean, while the error queue hero.main.dlq securely retains the message for forensic analysis or later reprocessing.


## 📄 License

MIT — free for personal and commercial use.