# ЛР № 4. Розширюваний застосунок «Генерація звітів» (варіант 2)

Формати: текст, CSV, HTML (+ Markdown, доданий без зміни сервісу); додаткова можливість — розбиття на сторінки (`Paginated`); друга залежність — джерело даних (`DataSource`). Усі об’єкти створюються й з’єднуються в `Main`.

```
mvn clean compile
java -Dstdout.encoding=UTF-8 -cp target/classes ua.duikt.kpz.lr04.app.Main
```

У теці `compile-errors` — навмисно хибний код (не входить у збірку).
