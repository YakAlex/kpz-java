# СР № 2. Camera API + H2 (Spring Data JPA, Hibernate)

Продовження СР № 1 (`sr01`): ті самі `GET /api/v1/camera/info` і `POST /api/v1/camera/snapshot` (image/jpeg),
плюс імпорт списку камер з DummyJSON через OpenFeign і збереження у файловій H2.

Нові пакети: `entity` (CameraEntity — таблиця `cameras`), `repository` (CameraRepository extends JpaRepository);
нові DTO: `CameraItemDto`, `CameraListDto`.

Запуск (з теки `sr02`):

```
mvn spring-boot:run
```

- Swagger UI: http://localhost:8080/swagger-ui/index.html
- H2 Console: http://localhost:8080/h2-console — JDBC URL `jdbc:h2:file:./data/cameradb`, користувач `sa`, пароль порожній
  (база — у каталозі `data` робочої директорії; каталог не входить у репозиторій)

| Endpoint | Відповідь |
|---|---|
| `POST /api/v1/camera/import` | 200 — імпортовані камери; 502 — некоректна відповідь зовнішнього API |
| `GET /api/v1/camera/saved` | 200 — усі камери з H2 |
| `GET /api/v1/camera/saved/{id}` | 200 — камера; 404 — немає такого ID |
| `DELETE /api/v1/camera/saved/{id}` | 204 — видалено; 404 — немає такого ID |
