package ua.duikt.kpz.pr01;

import org.apache.commons.lang3.StringUtils;

public class Main {

    public static void main(String[] args) {
        System.out.println("JVM: " + jvmInfo());
        System.out.println("OS: " + osInfo());
        System.out.println("Reversed (Commons Lang): " + StringUtils.reverse("Java"));
        System.out.println("Abbreviated (Commons Lang): "
                + StringUtils.abbreviate("Конструювання програмного забезпечення", 20));
        greet();
    }

    static String jvmInfo() {
        return System.getProperty("java.version") + " (" + System.getProperty("java.vendor") + ")";
    }

    static String osInfo() {
        return System.getProperty("os.name") + " (" + System.getProperty("os.arch") + ")";
    }

    static void greet() {
        System.out.println("Привіт зі збірки!");
    }
}
