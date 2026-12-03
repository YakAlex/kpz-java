package ua.duikt.kpz.pr04.notify;

/** Абстракція сповіщувача: сервіс залежить від неї, а не від конкретного способу доставки. */
public interface Notifier {

    void send(String recipient, String message);
}
