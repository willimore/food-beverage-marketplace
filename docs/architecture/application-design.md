# Food & Beverage Marketplace - Application Design

## 1. Architecture

The application will initially use a modular monolith architecture.

Frontend:
- React
- TypeScript
- Vite

Backend:
- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- Flyway

Database:
- PostgreSQL

External integrations:
- TheMealDB
- TheCocktailDB

## 2. Backend Modules

- Authentication and authorization
- User management
- Product catalog
- Category management
- Shopping cart
- Order management
- Administration
- External API integration

## 3. Database Entities

- users
- roles
- user_roles
- categories
- products
- carts
- cart_items
- orders
- order_items

Additional entities, including addresses, will be introduced
when required by the checkout implementation.

## 4. API Base Path

/api/v1

## 5. API Groups

- /auth
- /products
- /categories
- /cart
- /orders
- /admin

## 6. Security

- Spring Security
- JWT authentication
- Role-based authorization
- Password hashing
- Environment-based configuration
- No credentials committed to Git

## 7. Deployment Targets

1. Docker Compose
2. AWS EC2
3. Amazon ECS
4. Amazon EKS
5. AWS Lambda and API Gateway
6. Event-driven serverless architecture

## 8. Business Constraints

- Product prices are fictional.
- Customer data is test data.
- Checkout is simulated.
- No real payment processing.
- No real-world product fulfillment.
- External API credentials must remain private.
