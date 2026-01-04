package n;

import S.C0167x0;
import Y.l;
import Y.m;
import Y1.H;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;
import f.C0412a;

public class D {

    /* renamed from: a  reason: collision with root package name */
    public final ImageView f5945a;

    /* renamed from: b  reason: collision with root package name */
    public y1 f5946b;

    /* renamed from: c  reason: collision with root package name */
    public y1 f5947c;

    /* renamed from: d  reason: collision with root package name */
    public int f5948d = 0;

    public D(ImageView imageView) {
        this.f5945a = imageView;
    }

    public final void a() {
        ImageView imageView = this.f5945a;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            C0595z0.a(drawable);
        }
        if (drawable != null) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 <= 21 && i2 == 21) {
                if (this.f5947c == null) {
                    this.f5947c = new y1();
                }
                y1 y1Var = this.f5947c;
                y1Var.f6264a = null;
                y1Var.f6267d = false;
                y1Var.f6265b = null;
                y1Var.f6266c = false;
                ColorStateList a3 = l.a(imageView);
                if (a3 != null) {
                    y1Var.f6267d = true;
                    y1Var.f6264a = a3;
                }
                PorterDuff.Mode b3 = l.b(imageView);
                if (b3 != null) {
                    y1Var.f6266c = true;
                    y1Var.f6265b = b3;
                }
                if (y1Var.f6267d || y1Var.f6266c) {
                    C0592y.d(drawable, y1Var, imageView.getDrawableState());
                    return;
                }
            }
            y1 y1Var2 = this.f5946b;
            if (y1Var2 != null) {
                C0592y.d(drawable, y1Var2, imageView.getDrawableState());
            }
        }
    }

    public void loadFromAttributes(AttributeSet attributeSet, int i2) {
        ImageView imageView = this.f5945a;
        Context context = imageView.getContext();
        int[] iArr = C0412a.f5160f;
        A1 e2 = A1.e(context, attributeSet, iArr, i2, 0);
        ImageView imageView2 = this.f5945a;
        C0167x0.saveAttributeDataForStyleable(imageView2, imageView2.getContext(), iArr, attributeSet, e2.f5931b, i2, 0);
        try {
            Drawable drawable = imageView.getDrawable();
            TypedArray typedArray = e2.f5931b;
            if (drawable == null) {
                int resourceId = typedArray.getResourceId(1, -1);
                if (!(resourceId == -1 || (drawable = H.q(imageView.getContext(), resourceId)) == null)) {
                    imageView.setImageDrawable(drawable);
                }
            }
            if (drawable != null) {
                C0595z0.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                m.setImageTintList(imageView, e2.a(2));
            }
            if (typedArray.hasValue(3)) {
                m.setImageTintMode(imageView, C0595z0.c(typedArray.getInt(3, -1), (PorterDuff.Mode) null));
            }
            e2.recycle();
        } catch (Throwable th) {
            Throwable th2 = th;
            e2.recycle();
            throw th2;
        }
    }

    public void setImageResource(int i2) {
        ImageView imageView = this.f5945a;
        if (i2 != 0) {
            Drawable q2 = H.q(imageView.getContext(), i2);
            if (q2 != null) {
                C0595z0.a(q2);
            }
            imageView.setImageDrawable(q2);
        } else {
            imageView.setImageDrawable((Drawable) null);
        }
        a();
    }
}
