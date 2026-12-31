<h1 align="center">Java REST API Practice</h1>
<p align="center">A console application for HTTP requests and JSON processing with Java</p>
<p align="center">
  <img alt="Java 21" src="https://img.shields.io/badge/Java-21-E76F00?style=flat-square&amp;logo=openjdk&amp;logoColor=white">
  <img alt="Gradle 9.8.1" src="https://img.shields.io/badge/Gradle-9.8.1-02303A?style=flat-square&amp;logo=gradle&amp;logoColor=white">
  <img alt="Jackson JSON" src="https://img.shields.io/badge/Jackson-JSON-E69F00?style=flat-square">
  <img alt="HTTP REST API" src="https://img.shields.io/badge/HTTP-REST%20API-4A90E2?style=flat-square">
</p>

## Overview

A Java console project exploring REST API integration with the public [DummyJSON](https://dummyjson.com/) product API. It uses the JDK's built-in `HttpClient` to send requests and Jackson to serialize and deserialize data objects.

## Implemented functionality

- GET requests to retrieve products with `limit` and `skip` query parameters.
- POST requests to create a sample product using a serialized request object.
- HTTP request headers, response status codes and response bodies.
- JSON deserialization into typed product and pagination models.
- Display of product IDs, titles, prices, ratings and pagination metadata.
- `BigDecimal` for product prices.

## Request flow

```mermaid
flowchart LR
    A["Console application"] --> B["Java HttpClient"]
    B --> C["DummyJSON REST API"]
    C --> D["HTTP response"]
    D --> E["Jackson ObjectMapper"]
    E --> F["ProductResponse"]
    F --> G["Console output"]
```

| Endpoint | Method | Purpose |
| --- | --- | --- |
| `/products?limit=…&skip=…` | GET | Retrieve a page of products |
| `/products/add` | POST | Simulate creating a product |

DummyJSON simulates product creation. The POST response is printed, and the sample product is not permanently added to the remote catalogue.

## Getting started

**Requirements:** JDK 21 and an internet connection to resolve dependencies and call DummyJSON.

```bash
git clone https://github.com/ernieirv/java-rest-api.git
cd java-rest-api
./gradlew :app:installDist
./app/build/install/app/bin/app
```

On Windows, run `gradlew.bat :app:installDist` and then `app\build\install\app\bin\app.bat`.

The generated launch script allows the interactive console to receive input directly. The application sends a sample POST request first. Then enter two integers (for example, `5 0`) for the number of items and the number of items to skip.

## Project structure

| File | Role |
| --- | --- |
| `App.java` | Entry point, HTTP requests and console interaction |
| `Product.java` | Product response model |
| `ProductCreateRequest.java` | Request payload |
| `ProductResponse.java` | Product list and pagination metadata |
| `app/build.gradle.kts` | Gradle configuration and dependencies |

## Development status

- [x] HTTP requests and status codes
- [x] Headers and JSON serialization
- [x] Query parameters and pagination
- [x] Jackson JSON deserialization
- [x] POST request
- [ ] PUT, PATCH and DELETE requests
- [ ] Input validation and network exception handling
- [ ] Unit tests for mapping and HTTP behavior
