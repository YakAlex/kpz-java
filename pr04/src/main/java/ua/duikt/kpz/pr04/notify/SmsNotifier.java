package ua.duikt.kpz.pr04.notify;

public class SmsNotifier implements Notifier {

    @Override
    public void send(String recipient, String message) {
        String text = message.length() > 40 ? message.substring(0, 40) + "…" : message;
        System.out.println("  [SMS -> " + recipient + "] " + text);
    }
}
