package ua.duikt.kpz.pr04.service;

import ua.duikt.kpz.pr04.model.Document;
import ua.duikt.kpz.pr04.notify.Notifier;

// Дослід 3, «після»: залежність приходить через конструктор як інтерфейс
public class DocumentService {

    private final Notifier notifier;

    public DocumentService(Notifier notifier) {
        this.notifier = notifier;
    }

    public void publish(Document document, String recipient) {
        notifier.send(recipient, "опубліковано документ " + document.header());
    }
}
