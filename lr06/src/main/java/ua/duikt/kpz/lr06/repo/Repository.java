package ua.duikt.kpz.lr06.repo;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// Узагальнене сховище записів з ключем
public class Repository<K extends Comparable<K>, T extends Keyed<K>> implements Iterable<T> {

    // LinkedHashMap: пошук за ключем без перебору і збережений порядок завантаження
    private final Map<K, T> byKey = new LinkedHashMap<>();
    private int replaced;

    // повтор ключа: новий запис замінює старий
    public void put(T record) {
        if (record == null || record.key() == null) {
            throw new IllegalArgumentException("запис і його ключ не можуть бути null");
        }
        T previous = byKey.put(record.key(), record);
        if (previous != null) {
            replaced++;
        }
    }

    // null - якщо запису немає
    public T find(K key) {
        return byKey.get(key);
    }

    public int size() {
        return byKey.size();
    }

    public int replacedCount() {
        return replaced;
    }

    // нова відсортована копія; записи з однаковим значенням критерію впорядковуються за ключем
    public List<T> sortedBy(Comparator<T> criterion) {
        List<T> result = new ArrayList<>(byKey.values());
        result.sort(new Comparator<T>() {
            @Override
            public int compare(T a, T b) {
                int c = criterion.compare(a, b);
                if (c != 0) {
                    return c;
                }
                return a.key().compareTo(b.key());
            }
        });
        return result;
    }

    // лише для читання
    public Collection<T> all() {
        return Collections.unmodifiableCollection(byKey.values());
    }

    @Override
    public Iterator<T> iterator() {
        return all().iterator();
    }
}
