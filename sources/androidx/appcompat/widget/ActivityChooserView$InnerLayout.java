package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import n.A1;

public class ActivityChooserView$InnerLayout extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f2380a = {16842964};

    public ActivityChooserView$InnerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A1 a12 = new A1(context, context.obtainStyledAttributes(attributeSet, f2380a));
        setBackgroundDrawable(a12.b(0));
        a12.recycle();
    }
}
