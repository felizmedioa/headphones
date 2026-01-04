package Y;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;

public final class k {

    /* renamed from: a  reason: collision with root package name */
    public final EdgeEffect f1906a;

    @Deprecated
    public k(Context context) {
        this.f1906a = new EdgeEffect(context);
    }

    public static float a(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return j.b(edgeEffect);
        }
        return 0.0f;
    }

    public static float b(EdgeEffect edgeEffect, float f2, float f3) {
        if (Build.VERSION.SDK_INT >= 31) {
            return j.c(edgeEffect, f2, f3);
        }
        onPull(edgeEffect, f2, f3);
        return f2;
    }

    public static void onPull(EdgeEffect edgeEffect, float f2, float f3) {
        i.a(edgeEffect, f2, f3);
    }

    @Deprecated
    public void finish() {
        this.f1906a.finish();
    }

    @Deprecated
    public void setSize(int i2, int i3) {
        this.f1906a.setSize(i2, i3);
    }
}
