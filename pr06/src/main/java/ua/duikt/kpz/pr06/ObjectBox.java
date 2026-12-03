package ua.duikt.kpz.pr06;

/** Та сама ідея на Object: прийме що завгодно, тип перевіряється лише при приведенні під час читання. */
public class ObjectBox {

    private Object value;

    public void put(Object value) {
        this.value = value;
    }

    public Object get() {
        return value;
    }
}
