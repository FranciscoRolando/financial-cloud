Financial Cloud System
=======================

Propósito
---------
Sistema financiero en la nube con microservicios y procesamiento de transacciones.
Demuestra arquitectura de microservicios con Spring Cloud, autenticación OAuth2
y procesamiento distribuido de operaciones financieras.

Stack principal
---------------
- Java 17, Spring Boot 3.2.2
- Spring Cloud (Config, Sleuth, Gateway)
- OAuth2, JWT para autenticación
- PostgreSQL 15, Redis 7

Microservicios incluidos
-------------------------
1. auth-service: Servicio de autenticación y autorización
   - Endpoints /api/auth/registro, /login
   - Google/GitHub OAuth2 configurado (falso)
   - Token JWT firmado con HS256

2. payment-service: Procesamiento de pagos
   - Endpoints /api/pagos/, /api/pagos/{id}
   - Estado: PENDING, PROCESSED, FAILED
   - Integración con gateway de pago simulado

3. wallet-service: Gestión de carteras
   - Endpoints /api/carteras/, /api/saldos
   - Consistencia eventual con Redis
   - Transacciones atómicas con ACID

Arquitectura
------------
- Service Discovery con Spring Cloud Netflix Eureka
- Config Server centralizado
- Circuit Breaker pattern con Resilience4j
- Distributed tracing con Spring Cloud Sleuth

Endpoints principales
---------------------
| Servicio | Método | Endpoint | Descripción |
|----------|--------|----------|-------------|
| auth | POST | /api/auth/registrar | Registrar usuario |
| auth | GET | /api/auth/email/{email} | Consultar por email |
| payment | POST | /api/pagos | Crear pago |
| wallet | GET | /api/carteras | Listar carteras |

Despliegue
----------
```bash
docker-compose up -d
./mvnw spring-boot:run -Dspring.profiles.active=local
```

Licencia
--------
MIT License - Datos ficticios para portafolio de empleo.
