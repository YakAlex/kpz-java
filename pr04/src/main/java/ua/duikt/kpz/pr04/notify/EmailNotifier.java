package ua.duikt.kpz.pr04.notify;

public class EmailNotifier implements Notifier {

    @Override
    public void send(String recipient, String message) {
        System.out.println("  [EMAIL -> " + recipient + "@duikt.edu.ua] " + message);
    }
}
