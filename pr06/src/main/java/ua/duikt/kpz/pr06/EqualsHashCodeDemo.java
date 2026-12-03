package ua.duikt.kpz.pr06;

import java.util.HashSet;
import java.util.Set;

/** Дослід 3: HashSet і три стани класу; зміна ключа об'єкта, що вже лежить у множині. */
public class EqualsHashCodeDemo {

    public static void run() {
        Set<IssueNoEquals> s1 = new HashSet<>();
        s1.add(new IssueNoEquals("KPZ-7", "Звіт"));
        s1.add(new IssueNoEquals("KPZ-7", "Звіт (копія)"));
        System.out.println("  без equals і hashCode: size = " + s1.size()
                + ", contains = " + s1.contains(new IssueNoEquals("KPZ-7", "Звіт")));

        Set<IssueEqualsOnly> s2 = new HashSet<>();
        s2.add(new IssueEqualsOnly("KPZ-7", "Звіт"));
        s2.add(new IssueEqualsOnly("KPZ-7", "Звіт (копія)"));
        System.out.println("  лише equals:           size = " + s2.size()
                + ", contains = " + s2.contains(new IssueEqualsOnly("KPZ-7", "Звіт")));

        Set<Issue> s3 = new HashSet<>();
        Issue first = new Issue("KPZ-7", "Звіт", 5);
        s3.add(first);
        s3.add(new Issue("KPZ-7", "Звіт (копія)", 8));
        System.out.println("  equals і hashCode:     size = " + s3.size()
                + ", contains = " + s3.contains(new Issue("KPZ-7", "Звіт", 5)));

        first.setKey("KPZ-70");                    // змінюємо ключ об'єкта всередині множини
        System.out.println("  після setKey(\"KPZ-70\"): contains(KPZ-70) = " + s3.contains(new Issue("KPZ-70", "", 0))
                + ", contains(KPZ-7) = " + s3.contains(new Issue("KPZ-7", "", 0))
                + ", contains(first) = " + s3.contains(first)
                + ", size = " + s3.size() + ", вміст = " + s3);
    }
}
