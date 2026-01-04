package androidx.lifecycle;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;

public abstract class V {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f3459a;

    /* renamed from: b  reason: collision with root package name */
    public final LinkedHashSet f3460b;

    /* renamed from: c  reason: collision with root package name */
    public volatile boolean f3461c;

    public V() {
        this.f3459a = new HashMap();
        this.f3460b = new LinkedHashSet();
        this.f3461c = false;
    }

    public static void a(Object obj) {
        if (obj instanceof Closeable) {
            try {
                ((Closeable) obj).close();
            } catch (IOException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    public void addCloseable(Closeable closeable) {
        LinkedHashSet linkedHashSet = this.f3460b;
        if (linkedHashSet != null) {
            synchronized (linkedHashSet) {
                this.f3460b.add(closeable);
            }
        }
    }

    public void b() {
    }

    public V(Closeable... closeableArr) {
        this.f3459a = new HashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f3460b = linkedHashSet;
        this.f3461c = false;
        linkedHashSet.addAll(Arrays.asList(closeableArr));
    }
}
