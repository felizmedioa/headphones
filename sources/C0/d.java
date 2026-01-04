package C0;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public final class d implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final b f685a;

    /* renamed from: b  reason: collision with root package name */
    public final String f686b;

    /* renamed from: c  reason: collision with root package name */
    public final e f687c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f688d;

    /* renamed from: e  reason: collision with root package name */
    public final AtomicInteger f689e = new AtomicInteger();

    public d(b bVar, String str, boolean z2) {
        e eVar = f.f690a;
        this.f685a = bVar;
        this.f686b = str;
        this.f687c = eVar;
        this.f688d = z2;
    }

    public final Thread newThread(Runnable runnable) {
        c cVar = new c(this, runnable);
        this.f685a.getClass();
        Thread thread = new Thread(cVar);
        thread.setName("glide-" + this.f686b + "-thread-" + this.f689e.getAndIncrement());
        return thread;
    }
}
