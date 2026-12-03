# ЛР № 7. Звіт за набором даних засобами Stream API (варіант 2 — трекер задач)

Формат рядка: `ключ;статус;виконавець;story_points`. Звіт: підсумки за статусами (кількість задач і сума story points,
статуси за алфавітом), топ-5 задач за story points (за однакової оцінки — за ключем), пошук за ключем.
Повтори рядків прибирає `distinct()`.

```
mvn clean package
java -Dstdout.encoding=UTF-8 -jar target/report.jar files/v2_issues.txt SHOP-286
java -Dstdout.encoding=UTF-8 -jar target/report.jar files/v2_issues.txt SHOP-000
```

`ReportDemo` виконує обидва запуски підряд (для IDE).
