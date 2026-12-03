package ua.duikt.kpz.lr06.app;

import ua.duikt.kpz.lr06.repo.RecordLoader;
import ua.duikt.kpz.lr06.repo.Repository;
import ua.duikt.kpz.lr06.tracker.Criteria;
import ua.duikt.kpz.lr06.tracker.Issue;
import ua.duikt.kpz.lr06.tracker.Member;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Main {

    public static void main(String[] args) throws IOException {
        // Одне й те саме узагальнене сховище для двох типів записів
        Repository<String, Issue> issues = new Repository<>();
        Repository<String, Member> members = new Repository<>();

        int issueLines = RecordLoader.load(Path.of("files", "v2_issues.txt"), 3,
                new RecordLoader.LineParser<Issue>() {
                    @Override
                    public Issue parse(String[] f) {
                        return new Issue(f[0].strip(), f[1].strip(), Integer.parseInt(f[2].strip()));
                    }
                }, issues);
        int memberLines = RecordLoader.load(Path.of("files", "v2_members.txt"), 3,
                new RecordLoader.LineParser<Member>() {
                    @Override
                    public Member parse(String[] f) {
                        return new Member(f[0].strip(), f[1].strip(), Integer.parseInt(f[2].strip()));
                    }
                }, members);

        System.out.println("Задачі: рядків у файлі " + issueLines + ", записів у сховищі " + issues.size()
                + ", повторів ключа " + issues.replacedCount());
        System.out.println("Учасники: рядків у файлі " + memberLines + ", записів у сховищі " + members.size()
                + ", повторів ключа " + members.replacedCount());

        System.out.println();
        System.out.println("=== Пошук за ключем ===");
        for (String key : new String[]{"SHOP-238", "SHOP-106", "SHOP-000"}) {
            Issue found = issues.find(key);          // приведення типу не потрібне
            System.out.println("  " + key + ": " + (found == null ? "не знайдено" : found));
        }
        for (String login : new String[]{"pixel66", "falcon14", "ghost00"}) {
            Member found = members.find(login);
            System.out.println("  " + login + ": " + (found == null ? "не знайдено" : found));
        }

        System.out.println();
        List<Issue> bySp = issues.sortedBy(Criteria.ISSUE_BY_STORY_POINTS);
        System.out.println("=== Задачі за story points (" + bySp.size() + " записів) ===");
        for (Issue i : bySp) {
            System.out.println("  " + i);
        }

        System.out.println();
        List<Member> byClosed = members.sortedBy(Collections.reverseOrder(Criteria.MEMBER_BY_CLOSED_ISSUES));
        System.out.println("=== Учасники за кількістю закритих задач, від більшої (" + byClosed.size() + " записів) ===");
        for (Member m : byClosed) {
            System.out.println("  " + m);
        }

        System.out.println();
        System.out.println("=== Перевірки ===");
        System.out.println("  відсортовано задач " + bySp.size() + " = у сховищі " + issues.size()
                + "; учасників " + byClosed.size() + " = у сховищі " + members.size());
        Set<Issue> treeBySp = new TreeSet<>(Criteria.ISSUE_BY_STORY_POINTS);
        for (Issue i : issues) {
            treeBySp.add(i);
        }
        System.out.println("  для порівняння TreeSet з тим самим компаратором зберіг лише "
                + treeBySp.size() + " задач (по одній на кожне значення SP)");
        try {
            Iterator<Issue> it = issues.iterator();
            it.next();
            it.remove();
        } catch (UnsupportedOperationException e) {
            System.out.println("  iterator().remove() -> UnsupportedOperationException, записів " + issues.size());
        }
        try {
            issues.all().clear();
        } catch (UnsupportedOperationException e) {
            System.out.println("  all().clear() -> UnsupportedOperationException, записів " + issues.size());
        }
        Comparator<Issue> byTitle = new Comparator<Issue>() {
            @Override
            public int compare(Issue a, Issue b) {
                return a.title().compareTo(b.title());
            }
        };
        System.out.println("  новий критерій без змін у класах — перша задача за назвою: "
                + issues.sortedBy(byTitle).get(0));
    }
}
