# ЛР № 6. Узагальнене сховище записів (варіант 2 — трекер задач: issues, members)

`Repository<K, T extends Keyed<K>>` — одне сховище для задач і учасників: пошук за ключем через `LinkedHashMap`,
повтор ключа замінює попередній запис, сортування за зовнішнім `Comparator` (story points; кількість закритих задач),
обхід for-each без можливості змінити вміст. Лямбда-вирази та Stream API не використовуються.

```
mvn clean compile
java -Dstdout.encoding=UTF-8 -cp target/classes ua.duikt.kpz.lr06.app.Main
```

Запускати з теки `lr06` (відносні шляхи до `files/`). У теці `compile-errors` — навмисно хибний код (не входить у збірку).
