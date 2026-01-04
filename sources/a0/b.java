package A0;

public interface b {
    void clearMemory();

    <T> void put(T t2);

    @Deprecated
    <T> void put(T t2, Class<T> cls);

    void trimMemory(int i2);
}
