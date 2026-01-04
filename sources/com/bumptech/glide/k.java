package com.bumptech.glide;

import N0.a;
import java.util.ArrayList;
import p0.C0633a;

public final class k implements T0.k {

    /* renamed from: a  reason: collision with root package name */
    public boolean f4198a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c f4199b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ArrayList f4200c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ a f4201d;

    public k(c cVar, ArrayList arrayList, a aVar) {
        this.f4199b = cVar;
        this.f4200c = arrayList;
        this.f4201d = aVar;
    }

    public final Object get() {
        if (!this.f4198a) {
            C0633a.beginSection("Glide registry");
            this.f4198a = true;
            try {
                return l.a(this.f4199b, this.f4200c, this.f4201d);
            } finally {
                this.f4198a = false;
                C0633a.endSection();
            }
        } else {
            throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
        }
    }
}
