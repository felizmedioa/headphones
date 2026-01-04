package com.bumptech.glide;

import A0.b;
import B0.s;
import P0.c;
import Q0.i;
import T0.j;
import T0.k;
import android.content.Context;
import android.content.ContextWrapper;
import java.util.List;
import java.util.Map;
import z0.t;

public class f extends ContextWrapper {

    /* renamed from: k  reason: collision with root package name */
    public static final a f4172k = new a();

    /* renamed from: a  reason: collision with root package name */
    public final b f4173a;

    /* renamed from: b  reason: collision with root package name */
    public final j f4174b;

    /* renamed from: c  reason: collision with root package name */
    public final i f4175c;

    /* renamed from: d  reason: collision with root package name */
    public final b f4176d;

    /* renamed from: e  reason: collision with root package name */
    public final List f4177e;

    /* renamed from: f  reason: collision with root package name */
    public final Map f4178f;

    /* renamed from: g  reason: collision with root package name */
    public final t f4179g;
    public final h h;

    /* renamed from: i  reason: collision with root package name */
    public final int f4180i;

    /* renamed from: j  reason: collision with root package name */
    public P0.f f4181j;

    public f(Context context, b bVar, k kVar, i iVar, b bVar2, Map<Class<?>, s> map, List<c> list, t tVar, h hVar, int i2) {
        super(context.getApplicationContext());
        this.f4173a = bVar;
        this.f4175c = iVar;
        this.f4176d = bVar2;
        this.f4177e = list;
        this.f4178f = map;
        this.f4179g = tVar;
        this.h = hVar;
        this.f4180i = i2;
        this.f4174b = new j(kVar);
    }

    public final synchronized P0.f a() {
        try {
            if (this.f4181j == null) {
                ((s) this.f4176d).getClass();
                P0.f fVar = new P0.f();
                fVar.f1395m = true;
                this.f4181j = fVar;
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
        return this.f4181j;
    }

    public final j b() {
        return (j) this.f4174b.get();
    }
}
