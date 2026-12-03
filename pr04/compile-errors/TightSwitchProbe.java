package ua.duikt.kpz.pr04.service;

import ua.duikt.kpz.pr04.model.Document;
import ua.duikt.kpz.pr04.notify.EmailNotifier;
import ua.duikt.kpz.pr04.notify.SmsNotifier;

/** Дослід 3: у TightDocumentService замінили лише new EmailNotifier() на new SmsNotifier(). */
public class TightSwitchProbe {
    private final EmailNotifier notifier = new SmsNotifier();

    public void publish(Document document, String recipient) {
        notifier.send(recipient, "опубліковано документ " + document.header());
    }
}
