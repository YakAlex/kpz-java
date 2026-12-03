package ua.duikt.kpz.pr06;

import java.util.ArrayList;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.Set;

/** Дослід 2: вставка в середину й contains для ArrayList, LinkedList, HashSet; видалення під час обходу. */
public class CollectionsBenchmark {

    static final int SIZE = 100_000;
    static final int OPS = 1_000;
    static final int ROUNDS = 5;

    static Issue issue(int i) {
        return new Issue("KPZ-" + i, "Задача " + i, 1 + i % 13);
    }

    static void fill(Collection<Issue> collection) {
        for (int i = 0; i < SIZE; i++) {
            collection.add(issue(i));
        }
    }

    static long insertInMiddle(List<Issue> list) {
        long t0 = System.nanoTime();
        for (int i = 0; i < OPS; i++) {
            list.add(list.size() / 2, issue(SIZE + i));
        }
        return System.nanoTime() - t0;
    }

    static long containsLookups(Collection<Issue> collection, Issue[] probes) {
        long t0 = System.nanoTime();
        for (Issue probe : probes) {
            collection.contains(probe);
        }
        return System.nanoTime() - t0;
    }

    static String ms(long nanos) {
        return String.format(Locale.ROOT, "%8.2f", nanos / 1_000_000.0);
    }

    public static void run() {
        Random random = new Random(42);
        Issue[] probes = new Issue[OPS];
        for (int i = 0; i < OPS; i++) {
            probes[i] = issue(random.nextInt(SIZE));    // нові об'єкти з ключами, що є в колекціях
        }
        long[] sum = new long[5];
        System.out.println("  раунд | ArrayList insert | LinkedList insert | ArrayList contains | LinkedList contains | HashSet contains   (мс)");
        for (int round = 1; round <= ROUNDS; round++) {
            List<Issue> array = new ArrayList<>();
            List<Issue> linked = new LinkedList<>();
            Set<Issue> hash = new HashSet<>();
            fill(array);
            fill(linked);
            fill(hash);
            long[] t = {
                    insertInMiddle(array), insertInMiddle(linked),
                    containsLookups(array, probes), containsLookups(linked, probes), containsLookups(hash, probes)
            };
            for (int i = 0; i < t.length; i++) {
                sum[i] += t[i];
            }
            System.out.println("  " + round + "     | " + ms(t[0]) + "         | " + ms(t[1]) + "          | "
                    + ms(t[2]) + "           | " + ms(t[3]) + "            | " + ms(t[4]));
        }
        System.out.println("  сер.  | " + ms(sum[0] / ROUNDS) + "         | " + ms(sum[1] / ROUNDS) + "          | "
                + ms(sum[2] / ROUNDS) + "           | " + ms(sum[3] / ROUNDS) + "            | " + ms(sum[4] / ROUNDS));
    }

    // видалення задач на 13 SP: спершу прямо в for-each, потім через Iterator
    public static void removeDuringIteration() {
        List<Issue> issues = new ArrayList<>();
        fill(issues);
        try {
            for (Issue i : issues) {
                if (i.getStoryPoints() == 13) {
                    issues.remove(i);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("  for-each + remove(): " + e + ", розмір " + issues.size());
        }

        issues = new ArrayList<>();
        fill(issues);
        int removed = 0;
        Iterator<Issue> it = issues.iterator();
        while (it.hasNext()) {
            if (it.next().getStoryPoints() == 13) {
                it.remove();
                removed++;
            }
        }
        System.out.println("  Iterator.remove(): видалено " + removed + ", розмір " + issues.size());
    }
}
