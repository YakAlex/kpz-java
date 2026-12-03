package ua.duikt.kpz.pr08;

/** Друга залежність: повідомлення в чат команди. Реалізації немає — у тестах це мок. */
public interface ChatNotifier {

    void send(String assignee, String message);
}
