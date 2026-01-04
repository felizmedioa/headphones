package o1;

import B0.g;
import I.b;
import I.f;
import S.C0167x0;
import S.t1;
import V0.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import java.lang.reflect.Method;

public abstract class M {
    public static Rect a(View view, View view2) {
        int[] iArr = new int[2];
        view2.getLocationOnScreen(iArr);
        int i2 = iArr[0];
        int i3 = iArr[1];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        int i4 = i2 - iArr2[0];
        int i5 = i3 - iArr2[1];
        return new Rect(i4, i5, view2.getWidth() + i4, view2.getHeight() + i5);
    }

    public static void addOnGlobalLayoutListener(View view, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (view != null) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    public static InputMethodManager b(View view) {
        Object obj;
        String str;
        Context context = view.getContext();
        int i2 = Build.VERSION.SDK_INT;
        Class cls = InputMethodManager.class;
        if (i2 >= 23) {
            obj = b.b(context, cls);
        } else {
            if (i2 >= 23) {
                str = b.c(context, cls);
            } else {
                str = (String) f.f1112a.get(cls);
            }
            if (str != null) {
                obj = context.getSystemService(str);
            } else {
                obj = null;
            }
        }
        return (InputMethodManager) obj;
    }

    public static boolean c(View view) {
        Method method = C0167x0.f1675a;
        if (view.getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    public static PorterDuff.Mode d(int i2, PorterDuff.Mode mode) {
        if (i2 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i2 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i2 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i2) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static void doOnApplyWindowInsets(View view, AttributeSet attributeSet, int i2, int i3) {
        doOnApplyWindowInsets(view, attributeSet, i2, i3, (K) null);
    }

    public static void hideKeyboard(View view) {
        hideKeyboard(view, true);
    }

    public static void removeOnGlobalLayoutListener(View view, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (view != null) {
            removeOnGlobalLayoutListener(view.getViewTreeObserver(), onGlobalLayoutListener);
        }
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, android.view.View$OnAttachStateChangeListener] */
    public static void requestApplyInsetsWhenAttached(View view) {
        Method method = C0167x0.f1675a;
        if (view.isAttachedToWindow()) {
            C0167x0.requestApplyInsets(view);
        } else {
            view.addOnAttachStateChangeListener(new Object());
        }
    }

    public static void requestFocusAndShowKeyboard(View view) {
        requestFocusAndShowKeyboard(view, true);
    }

    public static void setBoundsFromRect(View view, Rect rect) {
        view.setLeft(rect.left);
        view.setTop(rect.top);
        view.setRight(rect.right);
        view.setBottom(rect.bottom);
    }

    public static void showKeyboard(View view) {
        showKeyboard(view, true);
    }

    public static void doOnApplyWindowInsets(View view, AttributeSet attributeSet, int i2, int i3, K k2) {
        TypedArray obtainStyledAttributes = view.getContext().obtainStyledAttributes(attributeSet, a.f1792q, i2, i3);
        boolean z2 = obtainStyledAttributes.getBoolean(3, false);
        boolean z3 = obtainStyledAttributes.getBoolean(4, false);
        boolean z4 = obtainStyledAttributes.getBoolean(5, false);
        obtainStyledAttributes.recycle();
        doOnApplyWindowInsets(view, new I(z2, z3, z4, k2));
    }

    public static void hideKeyboard(View view, boolean z2) {
        t1 j2;
        if (!z2 || (j2 = C0167x0.j(view)) == null) {
            InputMethodManager b3 = b(view);
            if (b3 != null) {
                b3.hideSoftInputFromWindow(view.getWindowToken(), 0);
                return;
            }
            return;
        }
        j2.hide(8);
    }

    public static void removeOnGlobalLayoutListener(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
    }

    public static void requestFocusAndShowKeyboard(View view, boolean z2) {
        view.requestFocus();
        view.post(new H(view, z2));
    }

    public static void showKeyboard(View view, boolean z2) {
        t1 j2;
        if (!z2 || (j2 = C0167x0.j(view)) == null) {
            b(view).showSoftInput(view, 1);
        } else {
            j2.show(8);
        }
    }

    public static void doOnApplyWindowInsets(View view, K k2) {
        Method method = C0167x0.f1675a;
        C0167x0.setOnApplyWindowInsetsListener(view, new g(16, (Object) k2, (Object) new L(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom())));
        requestApplyInsetsWhenAttached(view);
    }
}
