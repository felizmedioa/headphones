package com.bumptech.glide.manager;

import android.content.Context;
import com.bumptech.glide.q;

/* renamed from: com.bumptech.glide.manager.d  reason: case insensitive filesystem */
public final class C0370d implements C0369c {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4250a;

    /* renamed from: b  reason: collision with root package name */
    public final q f4251b;

    public C0370d(Context context, q qVar) {
        this.f4250a = context.getApplicationContext();
        this.f4251b = qVar;
    }

    public void onDestroy() {
    }

    public void onStart() {
        E a3 = E.a(this.f4250a);
        q qVar = this.f4251b;
        synchronized (a3) {
            a3.f4245b.add(qVar);
            if (!a3.f4246c) {
                if (!a3.f4245b.isEmpty()) {
                    a3.f4246c = a3.f4244a.a();
                }
            }
        }
    }

    public void onStop() {
        E a3 = E.a(this.f4250a);
        q qVar = this.f4251b;
        synchronized (a3) {
            a3.f4245b.remove(qVar);
            if (a3.f4246c) {
                if (a3.f4245b.isEmpty()) {
                    a3.f4244a.unregister();
                    a3.f4246c = false;
                }
            }
        }
    }
}
