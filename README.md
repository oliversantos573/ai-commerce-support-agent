# AI-Commerce | Support Agent

<p align="center">

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5-green)
![Architecture](https://img.shields.io/badge/Architecture-Hexagonal-blue)
![DDD](https://img.shields.io/badge/DDD-Domain--Driven--Design-red)
![AI](https://img.shields.io/badge/AI-Spring_AI-success)
![LLM](https://img.shields.io/badge/LLM-Ollama-black)
![Redis](https://img.shields.io/badge/Cache-Redis-red)
![Build](https://img.shields.io/badge/Build-Maven-blue)
![CI](https://img.shields.io/badge/GitHub_Actions-Passing-success)

</p>

---

# AI-Commerce Platform

The **Support Agent** is an enterprise AI-powered microservice responsible for answering user questions about the AI-Commerce Platform.

Instead of directly exposing internal microservices, the Support Agent orchestrates requests, retrieves business data from platform services, builds contextual prompts and communicates with a Large Language Model (LLM) to generate accurate and reliable responses.

The project follows **Hexagonal Architecture**, **Domain-Driven Design (DDD)** and **SOLID Principles**, keeping Artificial Intelligence completely decoupled from the business domain.

<br>

<img src="docs/diagram-enterprise.png" alt="AI-Commerce Support Agent Diagram" width="900"/>

<br>


---

# Objectives

- Build an enterprise AI microservice
- Integrate Spring AI with Ollama
- Apply Hexagonal Architecture
- Apply Domain-Driven Design (DDD)
- Follow SOLID Principles
- Implement AI Orchestration
- Consume external microservices
- Build Context-Aware Prompts
- Implement Redis Cache
- Prepare for Kubernetes and AWS
- Support multiple business domains

---

# Current Features

## AI Support Agent

Current capabilities

- ✅ AI Chat Endpoint
- ✅ Intent Detection
- ✅ AI Orchestration Layer
- ✅ Product Context Builder
- ✅ Prompt Builder
- ✅ Product Service Integration
- ✅ Redis Product Cache
- ✅ Redis Chat Cache
- ✅ Spring AI Integration
- ✅ Ollama Integration
- ✅ Contextual Prompt Generation
- ✅ Enterprise Logging
- ✅ Hexagonal Architecture

---

# How It Works

```
               Client

                  │

                  ▼

          ChatController

                  │

                  ▼

            ChatService

                  │

                  ▼

        Chat Cache (Redis)

         │             │

       HIT           MISS

         │             ▼

         │     ChatOrchestrator

         │             │

         │             ▼

         │      Intent Detection

         │             │

         │             ▼

         │      Product Use Case

         │             │

         │             ▼

         │    Product Cache (Redis)

         │       │            │

         │      HIT         MISS

         │       │            ▼

         │       │    Product Service

         │       │

         │       ▼

         │ Product Context Builder

         │

         ▼

        Prompt Builder

              │

              ▼

       Ollama Chat Adapter

              │

              ▼

            Ollama

              │

              ▼

      Save Chat Cache

              │

              ▼

           Response
```

---

# Architecture

```
REST Controller

        │

Application Layer

        │

Chat Orchestrator

        │

Use Cases

        │

Outbound Ports

        │

Adapters

        │

External Services

        │

Ollama
Redis
Product Service
```

The Domain Layer has **no dependency** on Spring Framework.

---

# Hexagonal Architecture

```
Adapters

↓

Application

↓

Domain

↓

Ports

↓

Infrastructure
```

---

# Technologies

- Java 21
- Spring Boot 3.5
- Spring AI
- Ollama
- Redis
- Spring Data Redis
- REST Client
- Maven
- Docker
- Docker Compose
- Swagger / OpenAPI
- JUnit 5
- Mockito
- GitHub Actions

---

# AI Architecture

The Support Agent is divided into specialized components.

```
ChatController

↓

ChatService

↓

ChatOrchestrator

↓

IntentDetector

↓

Use Cases

↓

Context Builders

↓

Prompt Builder

↓

ChatPort

↓

Ollama Adapter

↓

Large Language Model
```

Each component has a single responsibility, making the architecture extensible for new business domains.

---

# Supported Domains

Current

- ✅ Product

Planned

- Order
- Customer
- Inventory
- Payment
- Shipping
- Recommendation

Each domain will have its own:

- Intent Detection
- Use Cases
- Context Builder
- Prompt Generation

---

# Redis Cache

The application implements a two-level caching strategy.

## Product Cache

Caches product information retrieved from Product Service.

```
Chat

↓

GetProductUseCase

↓

Redis

│

├── Hit

│      ↓

│   Return Product

│

└── Miss

       ↓

 Product Service

       ↓

 Save Cache

       ↓

 Return Product
```

---

## Chat Cache

Caches complete AI responses.

```
Chat Request

↓

Redis

│

├── Hit

│      ↓

│ Return Response

│

└── Miss

       ↓

AI Processing

       ↓

Save Response

       ↓

Return Response
```

This significantly reduces response time and avoids unnecessary LLM requests.

---

# REST API

| Endpoint | Description |
|-----------|-------------|
| POST /api/v1/chat | Ask the AI assistant |

---

# Example Request

```json
{
  "message": "Tell me about product 2ec9bcc0-4002-4a8d-b9bd-3570a8a851fa"
}
```

---

# Example Response

```json
{
  "response": "Basic T-shirt (SKU: ABC123). Comfortable cotton product available in multiple colors."
}
```

---

# Running the Project

Clone repository

```bash
git clone https://github.com/oliversantos573/ai-commerce-support-agent.git
```

Enter project

```bash
cd ai-commerce-support-agent
```

Compile

```bash
mvn clean compile
```

Run

```bash
mvn spring-boot:run
```

---

# Docker

Start Redis

```bash
docker run -d \
--name ai-commerce-redis \
-p 6379:6379 \
redis:7-alpine
```

Start Ollama

```bash
ollama serve
```

Download model

```bash
ollama pull qwen3:4b
```

---

# Configuration

Example

```yaml
spring:

  ai:

    ollama:

      base-url: http://localhost:11434

      chat:

        model: qwen3:4b

  data:

    redis:

      host: localhost

      port: 6379
```

---

# Project Structure

```
src

├── adapters
│   ├── inbound
│   └── outbound
│
├── application
│   ├── chat
│   ├── context
│   ├── product
│   ├── prompt
│   └── intent
│
├── domain
│   ├── product
│   ├── prompt
│   └── shared
│
└── infrastructure
    ├── config
    └── properties
```

---

# Roadmap

- [x] Product AI Support
- [x] Redis Product Cache
- [x] Redis Chat Cache
- [x] Spring AI Integration
- [x] Ollama Integration
- [ ] Order Support
- [ ] Customer Support
- [ ] Inventory Support
- [ ] Payment Support
- [ ] Shipping Support
- [ ] Recommendation Support
- [ ] RAG Integration
- [ ] Vector Database
- [ ] Conversation Memory
- [ ] Tool Calling
- [ ] AI Agents
- [ ] Kafka Integration
- [ ] Kubernetes
- [ ] AWS ECS
- [ ] AWS EKS
- [ ] Terraform
- [ ] OpenTelemetry
- [ ] Prometheus
- [ ] Grafana

---

# Future Vision

The Support Agent is being designed to evolve into a complete AI Agent capable of orchestrating multiple enterprise microservices.

Future capabilities include:

- Multi-Agent Architecture
- Tool Calling
- Retrieval-Augmented Generation (RAG)
- Conversation Memory
- Semantic Search
- Autonomous Workflows
- Enterprise Observability

---

# Author

**Oliver Santos**

Java Backend Engineer

Specializing in

- Java
- Spring Boot
- Artificial Intelligence
- Spring AI
- Domain-Driven Design
- Hexagonal Architecture
- AWS
- Enterprise Software Architecture

GitHub

```
https://github.com/oliversantos573
```

---

# License

This project is intended for educational purposes and to demonstrate enterprise software engineering practices.

---

<p align="center">

⭐ If you found this project useful, consider giving it a Star.

</p>
