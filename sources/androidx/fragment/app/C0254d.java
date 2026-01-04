package androidx.fragment.app;

import I.c;
import java.util.ArrayList;

/* renamed from: androidx.fragment.app.d  reason: case insensitive filesystem */
public final class C0254d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ArrayList f3255a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ L0 f3256b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0277q f3257c;

    public C0254d(C0277q qVar, ArrayList arrayList, L0 l02) {
        this.f3257c = qVar;
        this.f3255a = arrayList;
        this.f3256b = l02;
    }

    public void run() {
        ArrayList arrayList = this.f3255a;
        L0 l02 = this.f3256b;
        if (arrayList.contains(l02)) {
            arrayList.remove(l02);
            this.f3257c.getClass();
            c.a(l02.f3206c.f3082I, l02.f3204a);
        }
    }
}
