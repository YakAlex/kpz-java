package ua.duikt.kpz.pr04.service;

import ua.duikt.kpz.pr04.model.Document;
import ua.duikt.kpz.pr04.notify.EmailNotifier;

// Дослід 3, «до»: сервіс сам створює EmailNotifier, тому для SMS треба змінювати цей клас
public class TightDocumentService {

    private final EmailNotifier notifier = new EmailNotifier();

    public void publish(Document document, String recipient) {
        notifier.send(recipient, "опубліковано документ " + document.header());
    }
}
