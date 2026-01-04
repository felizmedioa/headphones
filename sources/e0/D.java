package E0;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class D implements A {

    /* renamed from: b  reason: collision with root package name */
    public final Map f811b;

    /* renamed from: c  reason: collision with root package name */
    public volatile Map f812c;

    public D(Map map) {
        this.f811b = Collections.unmodifiableMap(map);
    }

    public final Map a() {
        if (this.f812c == null) {
            synchronized (this) {
                try {
                    if (this.f812c == null) {
                        this.f812c = Collections.unmodifiableMap(b());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f812c;
    }

    public final HashMap b() {
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : this.f811b.entrySet()) {
            List list = (List) entry.getValue();
            StringBuilder sb = new StringBuilder();
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                String str = ((C) list.get(i2)).f810a;
                if (!TextUtils.isEmpty(str)) {
                    sb.append(str);
                    if (i2 != list.size() - 1) {
                        sb.append(',');
                    }
                }
            }
            String sb2 = sb.toString();
            if (!TextUtils.isEmpty(sb2)) {
                hashMap.put(entry.getKey(), sb2);
            }
        }
        return hashMap;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof D) {
            return this.f811b.equals(((D) obj).f811b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f811b.hashCode();
    }

    public final String toString() {
        return "LazyHeaders{headers=" + this.f811b + '}';
    }
}
