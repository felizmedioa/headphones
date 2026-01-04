package n;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import java.lang.ref.WeakReference;

public class O1 extends C0541e1 {

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ int f6026c = 0;

    /* renamed from: b  reason: collision with root package name */
    public final WeakReference f6027b;

    public O1(Context context, Resources resources) {
        super(resources);
        this.f6027b = new WeakReference(context);
    }

    public final Drawable getDrawable(int i2) {
        Context context = (Context) this.f6027b.get();
        if (context == null) {
            return a(i2);
        }
        C0532b1 d3 = C0532b1.d();
        synchronized (d3) {
            try {
                Drawable k2 = d3.k(context, i2);
                if (k2 == null) {
                    k2 = a(i2);
                }
                if (k2 == null) {
                    return null;
                }
                Drawable l2 = d3.l(context, i2, false, k2);
                return l2;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public /* bridge */ /* synthetic */ void getValue(int i2, TypedValue typedValue, boolean z2) {
        super.getValue(i2, typedValue, z2);
    }

    public /* bridge */ /* synthetic */ void getValueForDensity(int i2, int i3, TypedValue typedValue, boolean z2) {
        super.getValueForDensity(i2, i3, typedValue, z2);
    }

    public /* bridge */ /* synthetic */ void parseBundleExtra(String str, AttributeSet attributeSet, Bundle bundle) {
        super.parseBundleExtra(str, attributeSet, bundle);
    }

    public /* bridge */ /* synthetic */ void parseBundleExtras(XmlResourceParser xmlResourceParser, Bundle bundle) {
        super.parseBundleExtras(xmlResourceParser, bundle);
    }

    public /* bridge */ /* synthetic */ void updateConfiguration(Configuration configuration, DisplayMetrics displayMetrics) {
        super.updateConfiguration(configuration, displayMetrics);
    }

    public /* bridge */ /* synthetic */ void getValue(String str, TypedValue typedValue, boolean z2) {
        super.getValue(str, typedValue, z2);
    }

    public static void setCompatVectorFromResourcesEnabled(boolean z2) {
    }
}
