package androidx.activity;

import A1.C0019d;
import P1.a;
import Q1.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;

public final class o {

    /* renamed from: a  reason: collision with root package name */
    public final Executor f2206a;

    /* renamed from: b  reason: collision with root package name */
    public final a f2207b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f2208c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public int f2209d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f2210e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f2211f;

    /* renamed from: g  reason: collision with root package name */
    public final ArrayList f2212g = new ArrayList();
    public final C0019d h = new C0019d(6, this);

    public o(Executor executor, a aVar) {
        l.checkNotNullParameter(executor, "executor");
        l.checkNotNullParameter(aVar, "reportFullyDrawn");
        this.f2206a = executor;
        this.f2207b = aVar;
    }

    public final void addOnReportDrawnListener(a aVar) {
        boolean z2;
        l.checkNotNullParameter(aVar, "callback");
        synchronized (this.f2208c) {
            if (this.f2211f) {
                z2 = true;
            } else {
                this.f2212g.add(aVar);
                z2 = false;
            }
        }
        if (z2) {
            aVar.b();
        }
    }

    public final void addReporter() {
        synchronized (this.f2208c) {
            if (!this.f2211f) {
                this.f2209d++;
            }
        }
    }

    public final void fullyDrawnReported() {
        synchronized (this.f2208c) {
            try {
                this.f2211f = true;
                Iterator it = this.f2212g.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).b();
                }
                this.f2212g.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void removeOnReportDrawnListener(a aVar) {
        l.checkNotNullParameter(aVar, "callback");
        synchronized (this.f2208c) {
            this.f2212g.remove(aVar);
        }
    }

    public final void removeReporter() {
        int i2;
        synchronized (this.f2208c) {
            if (!this.f2211f && (i2 = this.f2209d) > 0) {
                int i3 = i2 - 1;
                this.f2209d = i3;
                if (!this.f2210e && i3 == 0) {
                    this.f2210e = true;
                    this.f2206a.execute(this.h);
                }
            }
        }
    }
}
