# СР № 1. Мікросервіс камери на Spring Boot (OpenFeign, DTO, логування, Swagger UI)

Java 21, Spring Boot 3.3.5, Spring Cloud 2023.0.3 (OpenFeign), springdoc-openapi 2.6.0, Lombok.
Зовнішній сервіс — DummyJSON (потрібен доступ до інтернету).

Пакети: `client` (CameraClient — Feign), `dto` (CameraInfoDto, SnapshotDto), `service` (CameraService), `controller` (CameraController).

Запуск (з теки `sr01`):

```
mvn spring-boot:run
```

Swagger UI: http://localhost:8080/swagger-ui/index.html

| Endpoint | Відповідь |
|---|---|
| `GET /api/v1/camera/info` | JSON CameraInfoDto (id, device_type, status, features, location) |
| `POST /api/v1/camera/snapshot` | фінальний варіант: зображення, `Content-Type: image/jpeg` (перший етап — JSON з Base64 у полі `image`, залишений у контролері коментарем) |

Перевірка зображення:

```
curl.exe -X POST "http://localhost:8080/api/v1/camera/snapshot" -H "Accept: image/jpeg" -D snapshot-headers.txt -o snapshot.jpg
```
