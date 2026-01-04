package t1;

import I.g;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.TypedValue;
import com.syrstore.buds3prosamsung.R;
import s1.C0716c;

public abstract class b {
    /* access modifiers changed from: private */
    public static Drawable b(Context context, int i2) {
        ColorStateList colorStateList;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setShape(1);
        InsetDrawable insetDrawable = new InsetDrawable(gradientDrawable, i2, i2, i2, i2);
        ColorStateList valueOf = ColorStateList.valueOf(0);
        TypedValue a3 = C0716c.a(context, R.attr.colorControlHighlight);
        if (a3 != null) {
            int i3 = a3.resourceId;
            if (i3 != 0) {
                colorStateList = g.c(context, i3);
            } else {
                colorStateList = ColorStateList.valueOf(a3.data);
            }
        } else {
            colorStateList = null;
        }
        if (colorStateList != null) {
            valueOf = colorStateList;
        }
        return new RippleDrawable(valueOf, (Drawable) null, insetDrawable);
    }
}
