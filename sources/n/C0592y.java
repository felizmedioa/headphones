package n;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Log;

/* renamed from: n.y  reason: case insensitive filesystem */
public final class C0592y {

    /* renamed from: b  reason: collision with root package name */
    public static final PorterDuff.Mode f6261b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c  reason: collision with root package name */
    public static C0592y f6262c;

    /* renamed from: a  reason: collision with root package name */
    public C0532b1 f6263a;

    public static synchronized C0592y a() {
        C0592y yVar;
        synchronized (C0592y.class) {
            try {
                if (f6262c == null) {
                    preload();
                }
                yVar = f6262c;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return yVar;
    }

    public static synchronized PorterDuffColorFilter c(int i2, PorterDuff.Mode mode) {
        PorterDuffColorFilter h;
        synchronized (C0592y.class) {
            h = C0532b1.h(i2, mode);
        }
        return h;
    }

    public static void d(Drawable drawable, y1 y1Var, int[] iArr) {
        ColorStateList colorStateList;
        PorterDuff.Mode mode;
        PorterDuff.Mode mode2 = C0532b1.h;
        int[] state = drawable.getState();
        if (drawable.mutate() == drawable) {
            if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
                drawable.setState(new int[0]);
                drawable.setState(state);
            }
            boolean z2 = y1Var.f6267d;
            if (z2 || y1Var.f6266c) {
                PorterDuffColorFilter porterDuffColorFilter = null;
                if (z2) {
                    colorStateList = y1Var.f6264a;
                } else {
                    colorStateList = null;
                }
                if (y1Var.f6266c) {
                    mode = y1Var.f6265b;
                } else {
                    mode = C0532b1.h;
                }
                if (!(colorStateList == null || mode == null)) {
                    porterDuffColorFilter = C0532b1.h(colorStateList.getColorForState(iArr, 0), mode);
                }
                drawable.setColorFilter(porterDuffColorFilter);
            } else {
                drawable.clearColorFilter();
            }
            if (Build.VERSION.SDK_INT <= 23) {
                drawable.invalidateSelf();
                return;
            }
            return;
        }
        Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
    }

    public static synchronized void preload() {
        synchronized (C0592y.class) {
            if (f6262c == null) {
                C0592y yVar = new C0592y();
                f6262c = yVar;
                yVar.f6263a = C0532b1.d();
                f6262c.f6263a.setHooks(new C0590x());
            }
        }
    }

    public final synchronized Drawable b(Context context, int i2) {
        return this.f6263a.f(context, i2);
    }

    public synchronized void onConfigurationChanged(Context context) {
        this.f6263a.onConfigurationChanged(context);
    }
}
