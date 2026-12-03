# ЛР № 2. Модель з контролем стану (варіант 2 — Навчальна група / Студент)

Середній бал групи обчислюється з поточного складу; список студентів захищений незмінним поданням;
службові операції `attachTo` / `detach` доступні лише в пакеті `domain`.

```
mvn clean compile
java -Dstdout.encoding=UTF-8 -cp target/classes ua.duikt.kpz.lr02.app.Main
```

Навмисно хибний код з пакета `app`: `compile-errors/AppMisuse.java`
(`javac -cp target/classes -d %TEMP%\x compile-errors/AppMisuse.java`).
