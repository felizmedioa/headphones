package androidx.lifecycle;

import Q1.l;
import java.io.Closeable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

public class a0 {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f3474a = new LinkedHashMap();

    public final void clear() {
        for (V v2 : this.f3474a.values()) {
            v2.f3461c = true;
            HashMap hashMap = v2.f3459a;
            if (hashMap != null) {
                synchronized (hashMap) {
                    try {
                        for (Object a3 : v2.f3459a.values()) {
                            V.a(a3);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            LinkedHashSet linkedHashSet = v2.f3460b;
            if (linkedHashSet != null) {
                synchronized (linkedHashSet) {
                    try {
                        for (Closeable a4 : v2.f3460b) {
                            V.a(a4);
                        }
                    } finally {
                    }
                }
            }
            v2.b();
        }
        this.f3474a.clear();
    }

    public final void put(String str, V v2) {
        l.checkNotNullParameter(str, "key");
        l.checkNotNullParameter(v2, "viewModel");
        V v3 = (V) this.f3474a.put(str, v2);
        if (v3 != null) {
            v3.b();
        }
    }
}
