package S;

import V.a;
import android.view.View;
import android.view.autofill.AutofillId;
import com.syrstore.buds3prosamsung.R;
import java.util.Objects;
import s.C0709l;

/* renamed from: S.q0  reason: case insensitive filesystem */
public abstract class C0154q0 {
    /* JADX WARNING: type inference failed for: r0v1, types: [android.view.View$OnUnhandledKeyEventListener, java.lang.Object] */
    public static void a(View view, C0163v0 v0Var) {
        C0709l lVar = (C0709l) view.getTag(R.id.tag_unhandled_key_listeners);
        if (lVar == null) {
            lVar = new C0709l();
            view.setTag(R.id.tag_unhandled_key_listeners, lVar);
        }
        Objects.requireNonNull(v0Var);
        ? obj = new Object();
        lVar.put(v0Var, obj);
        view.addOnUnhandledKeyEventListener(obj);
    }

    public static CharSequence b(View view) {
        return view.getAccessibilityPaneTitle();
    }

    public static boolean c(View view) {
        return view.isAccessibilityHeading();
    }

    public static boolean d(View view) {
        return view.isScreenReaderFocusable();
    }

    public static void e(View view, C0163v0 v0Var) {
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
        C0709l lVar = (C0709l) view.getTag(R.id.tag_unhandled_key_listeners);
        if (lVar != null && (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) lVar.getOrDefault(v0Var, (Object) null)) != null) {
            view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }
    }

    public static <T> T f(View view, int i2) {
        return view.requireViewById(i2);
    }

    public static void g(View view, boolean z2) {
        view.setAccessibilityHeading(z2);
    }

    public static void h(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    public static void i(View view, boolean z2) {
        view.setScreenReaderFocusable(z2);
    }

    public static void setAutofillId(View view, a aVar) {
        view.setAutofillId((AutofillId) null);
    }
}
