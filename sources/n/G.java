package n;

import Y.v;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import f.C0412a;

public class G extends PopupWindow {
    public G(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a(context, attributeSet, i2, 0);
    }

    public final void a(Context context, AttributeSet attributeSet, int i2, int i3) {
        A1 e2 = A1.e(context, attributeSet, C0412a.f5173t, i2, i3);
        TypedArray typedArray = e2.f5931b;
        if (typedArray.hasValue(2)) {
            v.setOverlapAnchor(this, typedArray.getBoolean(2, false));
        }
        setBackgroundDrawable(e2.b(0));
        e2.recycle();
    }

    public void showAsDropDown(View view, int i2, int i3) {
        super.showAsDropDown(view, i2, i3);
    }

    public void update(View view, int i2, int i3, int i4, int i5) {
        super.update(view, i2, i3, i4, i5);
    }

    public void showAsDropDown(View view, int i2, int i3, int i4) {
        super.showAsDropDown(view, i2, i3, i4);
    }

    public G(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        a(context, attributeSet, i2, i3);
    }
}
