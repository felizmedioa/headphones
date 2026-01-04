package com.google.android.material.datepicker;

/* renamed from: com.google.android.material.datepicker.h  reason: case insensitive filesystem */
public final class C0380h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4576a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ s f4577b;

    public C0380h(s sVar, int i2) {
        this.f4577b = sVar;
        this.f4576a = i2;
    }

    public void run() {
        this.f4577b.f4596i0.smoothScrollToPosition(this.f4576a);
    }
}
