package c2;

public final class c extends f {
    public static final c h = new f(l.f4135c, l.f4136d, l.f4137e, l.f4133a);

    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    public final void shutdown$kotlinx_coroutines_core() {
        super.close();
    }

    public final String toString() {
        return "Dispatchers.Default";
    }
}
