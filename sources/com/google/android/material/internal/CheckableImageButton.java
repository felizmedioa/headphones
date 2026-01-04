package com.google.android.material.internal;

import S.C0167x0;
import a0.C0213b;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import com.syrstore.buds3prosamsung.R;
import n.C;
import o1.C0616d;

public class CheckableImageButton extends C implements Checkable {

    /* renamed from: g  reason: collision with root package name */
    public static final int[] f4694g = {16842912};

    /* renamed from: d  reason: collision with root package name */
    public boolean f4695d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f4696e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f4697f;

    public static class a extends C0213b {
        public static final Parcelable.Creator<a> CREATOR = new Object();

        /* renamed from: c  reason: collision with root package name */
        public boolean f4698c;

        public a(Parcelable parcelable) {
            super(parcelable);
        }

        public void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f4698c ? 1 : 0);
        }

        public a(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f4698c = parcel.readInt() != 1 ? false : true;
        }
    }

    public CheckableImageButton(Context context) {
        this(context, (AttributeSet) null);
    }

    public final boolean isChecked() {
        return this.f4695d;
    }

    public final int[] onCreateDrawableState(int i2) {
        if (this.f4695d) {
            return View.mergeDrawableStates(super.onCreateDrawableState(i2 + 1), f4694g);
        }
        return super.onCreateDrawableState(i2);
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.f2075a);
        setChecked(aVar.f4698c);
    }

    public final Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        aVar.f4698c = this.f4695d;
        return aVar;
    }

    public void setCheckable(boolean z2) {
        if (this.f4696e != z2) {
            this.f4696e = z2;
            sendAccessibilityEvent(0);
        }
    }

    public void setChecked(boolean z2) {
        if (this.f4696e && this.f4695d != z2) {
            this.f4695d = z2;
            refreshDrawableState();
            sendAccessibilityEvent(2048);
        }
    }

    public void setPressable(boolean z2) {
        this.f4697f = z2;
    }

    public void setPressed(boolean z2) {
        if (this.f4697f) {
            super.setPressed(z2);
        }
    }

    public void toggle() {
        setChecked(!this.f4695d);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.imageButtonStyle);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f4696e = true;
        this.f4697f = true;
        C0167x0.setAccessibilityDelegate(this, new C0616d(this));
    }
}
