package ua.duikt.kpz.lr06.repo;

// Запис з ключем - сховище працює з будь-яким таким типом
public interface Keyed<K> {

    K key();
}
