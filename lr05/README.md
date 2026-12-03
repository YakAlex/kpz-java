# ЛР № 5. Утиліта імпорту даних з текстового файлу (варіант 2 — залишки товарів)

Формат рядка: `артикул;кількість;ціна` (кількість — ціле > 0, ціна ≥ 0).
Підсумок: кількість позицій і загальна вартість залишків. Пошкоджені рядки відхиляються з номером і причиною.

```
mvn clean package
java -Dstdout.encoding=UTF-8 -jar target/importer.jar files/v2_correct.txt reports/v2_correct_report.txt
java -Dstdout.encoding=UTF-8 -jar target/importer.jar files/v2_damaged.txt reports/v2_damaged_report.txt
java -Dstdout.encoding=UTF-8 -jar target/importer.jar files/v2_large.txt   reports/v2_large_report.txt
java -Dstdout.encoding=UTF-8 -jar target/importer.jar files/nofile.txt     reports/nofile_report.txt
```

Теку `reports` треба створити заздалегідь (або запустити `ImportDemo`, який робить усі чотири запуски підряд).
Коди завершення: 0 — успіх, 1 — помилка файлу, 2 — неправильні аргументи.
