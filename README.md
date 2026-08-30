# Optical Laboratory Management System

Full-stack web application for managing optical laboratory operations. The platform centralizes customers, service orders, optical prescriptions, technical specifications, production, products, inventory, and operational indicators.

## Overview

The system was designed around real optical-laboratory workflows, with a strong focus on service order management and technical prescription data. It combines a Java/Spring Boot backend with a modern Next.js frontend and PostgreSQL persistence.

## Core Features

### Service Orders

- Create and manage optical laboratory service orders
- Service order numbering such as `OS-000001`
- Customer and expected delivery date
- `NORMAL` and `URGENT` priority levels
- Separate right-eye and left-eye prescription data
- Sphere, cylinder, axis, addition, DNP, and height fields
- Lens type, material/index, treatment, frame, and technical notes
- Status tracking: Received, In Production, Ready, Delivered, and Cancelled
- Detailed optical prescription view inside each service order
- Technical service orders can exist without linked products
- Inventory validation and stock movement when products are linked

### Backend

- Java 21
- Spring Boot 3.5
- REST API
- Spring Data JPA and Hibernate
- PostgreSQL
- Bean Validation
- Swagger / OpenAPI
- Layered architecture with controllers, services, repositories, entities, and DTOs
- Global exception handling
- Unit and integration tests
- Customer CRUD, search, and pagination
- Product and inventory integration
- Automatic stock deduction and restoration on cancellation
- Consolidated dashboard indicators

### Frontend

- Next.js 16
- React 19
- TypeScript
- Tailwind CSS 4
- Responsive administrative interface
- Dashboard
- Customer management
- Service order management
- Dedicated new-service-order workflow
- Product and inventory modules
- Search and filtering
- Priority indicators
- Detailed prescription modal
- Loading, error, empty, and success states
- Demo mode for use without a published backend

## Project Structure

```text
optical-laboratory-management-system/
├── app/
├── components/
├── services/
├── types/
├── backend/
│   ├── src/main/java/br/com/sistemaoptica/
│   ├── src/main/resources/
│   ├── src/test/
│   └── pom.xml
├── .github/workflows/ci.yml
└── README.md
```

The legacy `/pedidos` endpoint is kept for internal compatibility, but represents **service orders** in the interface and API documentation.

## Database

Create the PostgreSQL database before starting the API:

```sql
CREATE DATABASE sistema_optica;
```

Main environment variables:

| Variable | Example | Required |
| --- | --- | --- |
| `DB_URL` | `jdbc:postgresql://localhost:5432/sistema_optica` | Yes |
| `DB_USERNAME` | `postgres` | Yes |
| `DB_PASSWORD` | local password | Yes |
| `JPA_DDL_AUTO` | `update` | No |
| `APP_CORS_ALLOWED_ORIGINS` | `http://localhost:3000` | No |

## Running the Backend

Requirements: JDK 21, Maven 3.9+, and PostgreSQL.

```bash
cd backend
mvn spring-boot:run
```

API: `http://localhost:8080`

Run tests with:

```bash
cd backend
mvn clean verify
```

## Running the Frontend

Requirements: Node.js 22.13+ and npm.

```bash
npm install
npm run dev
```

To use the real backend:

```env
NEXT_PUBLIC_API_URL=http://localhost:8080
NEXT_PUBLIC_DEMO_MODE=false
```

Quality checks:

```bash
npm run lint
npm run build
```

## API Documentation

With the backend running:

- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI: `http://localhost:8080/v3/api-docs`

## Main Service Order Endpoints

| Method | Endpoint | Description |
| --- | --- | --- |
| `POST` | `/pedidos` | Create a service order |
| `GET` | `/pedidos` | List and filter service orders |
| `GET` | `/pedidos/{id}` | Get a service order |
| `PATCH` | `/pedidos/{id}/status` | Update service order status |
| `DELETE` | `/pedidos/{id}` | Delete a cancelled service order |

## Continuous Integration

GitHub Actions automatically runs:

- Frontend lint and build
- Backend `mvn clean verify`

## Planned Improvements

- Full service-order change history
- More detailed laboratory stages such as checking, surfacing, treatment, assembly, and quality control
- Printable service-order forms
- Reports and data export
- Authentication and role-based authorization
- Further separation between technical service orders and product/inventory flows in demo mode

## Author

Developed by **Gustavo Henrique Pires**.
