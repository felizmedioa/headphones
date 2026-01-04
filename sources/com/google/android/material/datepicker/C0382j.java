package com.google.android.material.datepicker;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.google.android.material.datepicker.j  reason: case insensitive filesystem */
public final class C0382j extends F {

    /* renamed from: G  reason: collision with root package name */
    public final /* synthetic */ int f4578G;

    /* renamed from: H  reason: collision with root package name */
    public final /* synthetic */ s f4579H;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0382j(s sVar, Context context, int i2, int i3) {
        super(context, i2, false);
        this.f4579H = sVar;
        this.f4578G = i3;
    }

    public final void Y(RecyclerView.m mVar, int[] iArr) {
        int i2 = this.f4578G;
        s sVar = this.f4579H;
        if (i2 == 0) {
            iArr[0] = sVar.f4596i0.getWidth();
            iArr[1] = sVar.f4596i0.getWidth();
            return;
        }
        iArr[0] = sVar.f4596i0.getHeight();
        iArr[1] = sVar.f4596i0.getHeight();
    }
}
