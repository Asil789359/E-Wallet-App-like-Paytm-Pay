# Spring Cloud Gateway - Technical Architecture (Major Project Part 2)

## Overview
A Paytm-like E-Wallet system using a Spring Cloud Gateway as the single entry point.

## Components
- **API Edge:** `api-gateway`
- **Service Discovery:** `eureka-server`
- **Microservices:**
  - `auth-service`
  - `user-service`
  - `wallet-service`
  - `payment-service`
  - `transaction-service`

## Routing
Gateway routes by path prefix (example):
- `/api/auth/**` -> `auth-service` via `lb://AUTH-SERVICE`
- `/api/wallet/**` -> `wallet-service`
- `/api/payments/**` -> `payment-service`
- `/api/transactions/**` -> `transaction-service`

## Cross-cutting concerns
- JWT / auth enforcement (optional; demo-ready)
- centralized logging/metrics (optional)

## Communication
- Client -> Gateway -> Microservices
- Gateway uses **Eureka discovery** for service lookup.

