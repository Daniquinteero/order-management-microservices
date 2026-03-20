# Order Management Microservices

Arquitectura de microservicios desarrollada con Java 17 y Spring Boot para la gestión de clientes, productos y pedidos.


## Arquitectura

El sistema está dividido en los siguientes servicios:

- customer-service: gestión de clientes
- product-service: gestión de productos
- order-service: gestión de pedidos
- api-gateway: punto de entrada único


## Tecnologías

- Java 17
- Spring Boot
- Spring Data JPA
- Spring Cloud OpenFeign
- Spring Cloud Gateway
- PostgreSQL
- Docker / Docker Compose
- Swagger / OpenAPI
- JUnit / Mockito


## Funcionalidades

- CRUD de clientes y productos
- Creación y gestión de pedidos
- Validación de stock
- Comunicación entre microservicios
- Documentación con Swagger


## Puertos

- API Gateway: 8080
- Customer Service: 8081
- Product Service: 8082
- Order Service: 8083


## Endpoints principales a través del gateway

### Customers
- `POST /customers`
- `GET /customers`
- `GET /customers/{id}`

### Products
- `POST /products`
- `GET /products`
- `GET /products/{id}`
- `PUT /products/{id}`
- `PATCH /products/{id}/stock`
- `DELETE /products/{id}`

### Orders
- `POST /orders`
- `GET /orders`
- `GET /orders/{id}`
- `POST /orders/{id}/items`
- `PATCH /orders/{id}/status`


## Ejecución

# Compilar cada servicio:
mvn clean package 

# Levantar el sistema:
docker compose up --build


## Se utilizan tres bases de datos PostgreSQL:
* customer_db
* product_db
* order_db


## Ejemplo de flujo

1. Crear cliente
3. Crear producto
5. Crear pedido
7. Añadir producto al pedido
9. Consultar pedido


## Swagger

- http://localhost:8081/swagger-ui.html
- http://localhost:8082/swagger-ui.html
- http://localhost:8083/swagger-ui.html


## Objetivo

Este proyecto fue desarrollado como portfolio backend para demostrar conocimientos en:

* microservicios
* APIs REST
* comunicación entre servicios
* arquitectura distribuida
* persistencia con JPA
* Dockerización de aplicaciones
* documentación y testing