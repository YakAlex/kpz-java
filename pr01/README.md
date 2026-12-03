# ПР № 1. Створення та збірка Java-проєкту засобами Maven

Maven-проєкт на JDK 21 з зовнішньою залежністю Apache Commons Lang 3.

## Збірка і запуск

```
mvn clean package
java -Dstdout.encoding=UTF-8 -jar target/pr01.jar
```

`maven-dependency-plugin` копіює залежності в `target/lib`, а `maven-jar-plugin` прописує в маніфест `Main-Class` і `Class-Path: lib/...`, тому артефакт запускається командою `java -jar`.

## Байт-код

```
javap -J-Dstdout.encoding=UTF-8 -c -classpath target/classes ua.duikt.kpz.pr01.Main
```
