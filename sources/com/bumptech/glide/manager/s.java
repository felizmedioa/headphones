package com.bumptech.glide.manager;

import T0.k;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.ConnectivityManager;
import android.util.AttributeSet;
import com.syrstore.buds3prosamsung.R;
import f.C0412a;

public final class s implements k {

    /* renamed from: a  reason: collision with root package name */
    public Context f4268a;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.bumptech.glide.manager.s, java.lang.Object] */
    public static s a(Context context) {
        ? obj = new Object();
        obj.f4268a = context;
        return obj;
    }

    public int b() {
        Configuration configuration = this.f4268a.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600) {
            return 5;
        }
        if (i2 > 960 && i3 > 720) {
            return 5;
        }
        if (i2 > 720 && i3 > 960) {
            return 5;
        }
        if (i2 >= 500) {
            return 4;
        }
        if (i2 > 640 && i3 > 480) {
            return 4;
        }
        if (i2 > 480 && i3 > 640) {
            return 4;
        }
        if (i2 >= 360) {
            return 3;
        }
        return 2;
    }

    public int c() {
        int[] iArr = C0412a.f5155a;
        Context context = this.f4268a;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr, R.attr.actionBarStyle, 0);
        int layoutDimension = obtainStyledAttributes.getLayoutDimension(13, 0);
        Resources resources = context.getResources();
        if (!this.f4268a.getResources().getBoolean(R.bool.abc_action_bar_embed_tabs)) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(R.dimen.abc_action_bar_stacked_max_height));
        }
        obtainStyledAttributes.recycle();
        return layoutDimension;
    }

    public Object get() {
        return (ConnectivityManager) this.f4268a.getSystemService("connectivity");
    }
}
