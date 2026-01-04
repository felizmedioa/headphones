package S;

import S.N0;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import com.syrstore.buds3prosamsung.R;
import h0.C0466a;
import java.util.List;

public final class S0 extends V0 {

    /* renamed from: e  reason: collision with root package name */
    public static final PathInterpolator f1567e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

    /* renamed from: f  reason: collision with root package name */
    public static final C0466a f1568f = new C0466a();

    /* renamed from: g  reason: collision with root package name */
    public static final DecelerateInterpolator f1569g = new DecelerateInterpolator();

    public static void d(N0 n02, View view) {
        N0.b i2 = i(view);
        if (i2 != null) {
            i2.onEnd(n02);
            if (i2.f1551b == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                d(n02, viewGroup.getChildAt(i3));
            }
        }
    }

    public static void e(View view, N0 n02, WindowInsets windowInsets, boolean z2) {
        N0.b i2 = i(view);
        if (i2 != null) {
            i2.f1550a = windowInsets;
            if (!z2) {
                i2.onPrepare(n02);
                if (i2.f1551b == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                e(viewGroup.getChildAt(i3), n02, windowInsets, z2);
            }
        }
    }

    public static void f(View view, Y0 y02, List list) {
        N0.b i2 = i(view);
        if (i2 != null) {
            y02 = i2.a(y02, list);
            if (i2.f1551b == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                f(viewGroup.getChildAt(i3), y02, list);
            }
        }
    }

    public static void g(View view, N0 n02, N0.a aVar) {
        N0.b i2 = i(view);
        if (i2 != null) {
            i2.b(aVar);
            if (i2.f1551b == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                g(viewGroup.getChildAt(i3), n02, aVar);
            }
        }
    }

    public static WindowInsets h(View view, WindowInsets windowInsets) {
        if (view.getTag(R.id.tag_on_apply_window_listener) != null) {
            return windowInsets;
        }
        return view.onApplyWindowInsets(windowInsets);
    }

    public static N0.b i(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof R0) {
            return ((R0) tag).f1565a;
        }
        return null;
    }
}
