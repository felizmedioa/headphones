package com.bumptech.glide.manager;

import T0.j;
import android.content.Context;
import android.os.Build;
import java.util.HashSet;

public final class E {

    /* renamed from: d  reason: collision with root package name */
    public static volatile E f4243d;

    /* renamed from: a  reason: collision with root package name */
    public final u f4244a;

    /* renamed from: b  reason: collision with root package name */
    public final HashSet f4245b = new HashSet();

    /* renamed from: c  reason: collision with root package name */
    public boolean f4246c;

    /* JADX WARNING: type inference failed for: r0v1, types: [com.bumptech.glide.manager.s, java.lang.Object] */
    public E(Context context) {
        u uVar;
        ? obj = new Object();
        obj.f4268a = context;
        j jVar = new j(obj);
        t tVar = new t(this);
        if (Build.VERSION.SDK_INT >= 24) {
            uVar = new x(jVar, tVar);
        } else {
            uVar = new D(context, jVar, tVar);
        }
        this.f4244a = uVar;
    }

    public static E a(Context context) {
        if (f4243d == null) {
            synchronized (E.class) {
                try {
                    if (f4243d == null) {
                        f4243d = new E(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f4243d;
    }
}
