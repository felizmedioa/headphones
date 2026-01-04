package C1;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.syrstore.buds3prosamsung.R;
import l.C0499d;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f694a = {16842752, R.attr.theme};

    /* renamed from: b  reason: collision with root package name */
    public static final int[] f695b = {R.attr.materialThemeOverlay};

    public static Context a(Context context, AttributeSet attributeSet, int i2, int i3) {
        boolean z2;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f695b, i2, i3);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        if (!(context instanceof C0499d) || ((C0499d) context).f5625a != resourceId) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (resourceId == 0 || z2) {
            return context;
        }
        C0499d dVar = new C0499d(context, resourceId);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, f694a);
        int resourceId2 = obtainStyledAttributes2.getResourceId(0, 0);
        int resourceId3 = obtainStyledAttributes2.getResourceId(1, 0);
        obtainStyledAttributes2.recycle();
        if (resourceId2 == 0) {
            resourceId2 = resourceId3;
        }
        if (resourceId2 != 0) {
            dVar.getTheme().applyStyle(resourceId2, true);
        }
        return dVar;
    }
}
