# ПР № 9. Гонитва і взаємне блокування потоків (варіант 2)

Варіант 2: лічильник закритих задач спринту, 16 потоків × 25 000; дві дошки задач, переноситься задача.

Збірка (з кореня репозиторію або з теки `pr09`):

```
mvn -pl pr09 package
```

Дослід 1 — втрата оновлень (3 запуски без синхронізації, 3 — з `synchronized`):

```
java -cp pr09/target/classes ua.duikt.kpz.pr09.race.RaceDemo
```

Дослід 2 — взаємне блокування (програма зависає; дамп потоків: `jstack <pid>` або Dump Threads в IntelliJ IDEA):

```
java -cp pr09/target/classes ua.duikt.kpz.pr09.deadlock.DeadlockDemo
```

Після виправлення (монітори захоплюються в порядку зростання id) — програма завершується:

```
java -cp pr09/target/classes ua.duikt.kpz.pr09.deadlock.DeadlockFixedDemo
```
