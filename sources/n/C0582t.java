package n;

import S.C0144l0;
import S.C0167x0;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import f.C0412a;
import java.lang.reflect.Method;

/* renamed from: n.t  reason: case insensitive filesystem */
public final class C0582t {

    /* renamed from: a  reason: collision with root package name */
    public final View f6197a;

    /* renamed from: b  reason: collision with root package name */
    public final C0592y f6198b;

    /* renamed from: c  reason: collision with root package name */
    public int f6199c = -1;

    /* renamed from: d  reason: collision with root package name */
    public y1 f6200d;

    /* renamed from: e  reason: collision with root package name */
    public y1 f6201e;

    /* renamed from: f  reason: collision with root package name */
    public y1 f6202f;

    public C0582t(View view) {
        this.f6197a = view;
        this.f6198b = C0592y.a();
    }

    public final void a() {
        View view = this.f6197a;
        Drawable background = view.getBackground();
        if (background != null) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 <= 21 ? i2 == 21 : this.f6200d != null) {
                if (this.f6202f == null) {
                    this.f6202f = new y1();
                }
                y1 y1Var = this.f6202f;
                y1Var.f6264a = null;
                y1Var.f6267d = false;
                y1Var.f6265b = null;
                y1Var.f6266c = false;
                Method method = C0167x0.f1675a;
                ColorStateList g2 = C0144l0.g(view);
                if (g2 != null) {
                    y1Var.f6267d = true;
                    y1Var.f6264a = g2;
                }
                PorterDuff.Mode h = C0144l0.h(view);
                if (h != null) {
                    y1Var.f6266c = true;
                    y1Var.f6265b = h;
                }
                if (y1Var.f6267d || y1Var.f6266c) {
                    C0592y.d(background, y1Var, view.getDrawableState());
                    return;
                }
            }
            y1 y1Var2 = this.f6201e;
            if (y1Var2 != null) {
                C0592y.d(background, y1Var2, view.getDrawableState());
                return;
            }
            y1 y1Var3 = this.f6200d;
            if (y1Var3 != null) {
                C0592y.d(background, y1Var3, view.getDrawableState());
            }
        }
    }

    public final ColorStateList b() {
        y1 y1Var = this.f6201e;
        if (y1Var != null) {
            return y1Var.f6264a;
        }
        return null;
    }

    public final PorterDuff.Mode c() {
        y1 y1Var = this.f6201e;
        if (y1Var != null) {
            return y1Var.f6265b;
        }
        return null;
    }

    public final void d(AttributeSet attributeSet, int i2) {
        ColorStateList i3;
        View view = this.f6197a;
        Context context = view.getContext();
        int[] iArr = C0412a.f5153B;
        A1 e2 = A1.e(context, attributeSet, iArr, i2, 0);
        TypedArray typedArray = e2.f5931b;
        View view2 = this.f6197a;
        C0167x0.saveAttributeDataForStyleable(view2, view2.getContext(), iArr, attributeSet, e2.f5931b, i2, 0);
        try {
            if (typedArray.hasValue(0)) {
                this.f6199c = typedArray.getResourceId(0, -1);
                C0592y yVar = this.f6198b;
                Context context2 = view.getContext();
                int i4 = this.f6199c;
                synchronized (yVar) {
                    i3 = yVar.f6263a.i(context2, i4);
                }
                if (i3 != null) {
                    g(i3);
                }
            }
            if (typedArray.hasValue(1)) {
                C0167x0.setBackgroundTintList(view, e2.a(1));
            }
            if (typedArray.hasValue(2)) {
                C0167x0.setBackgroundTintMode(view, C0595z0.c(typedArray.getInt(2, -1), (PorterDuff.Mode) null));
            }
            e2.recycle();
        } catch (Throwable th) {
            Throwable th2 = th;
            e2.recycle();
            throw th2;
        }
    }

    public final void e() {
        this.f6199c = -1;
        g((ColorStateList) null);
        a();
    }

    public final void f(int i2) {
        ColorStateList colorStateList;
        this.f6199c = i2;
        C0592y yVar = this.f6198b;
        if (yVar != null) {
            Context context = this.f6197a.getContext();
            synchronized (yVar) {
                colorStateList = yVar.f6263a.i(context, i2);
            }
        } else {
            colorStateList = null;
        }
        g(colorStateList);
        a();
    }

    public final void g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f6200d == null) {
                this.f6200d = new y1();
            }
            y1 y1Var = this.f6200d;
            y1Var.f6264a = colorStateList;
            y1Var.f6267d = true;
        } else {
            this.f6200d = null;
        }
        a();
    }

    public final void h(ColorStateList colorStateList) {
        if (this.f6201e == null) {
            this.f6201e = new y1();
        }
        y1 y1Var = this.f6201e;
        y1Var.f6264a = colorStateList;
        y1Var.f6267d = true;
        a();
    }

    public final void i(PorterDuff.Mode mode) {
        if (this.f6201e == null) {
            this.f6201e = new y1();
        }
        y1 y1Var = this.f6201e;
        y1Var.f6265b = mode;
        y1Var.f6266c = true;
        a();
    }
}
