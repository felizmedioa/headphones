package A1;

import K.a;
import L.c;
import S.C0167x0;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

public final class B extends ArrayAdapter {

    /* renamed from: a  reason: collision with root package name */
    public ColorStateList f100a;

    /* renamed from: b  reason: collision with root package name */
    public ColorStateList f101b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C f102c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public B(C c3, Context context, int i2, String[] strArr) {
        super(context, i2, strArr);
        this.f102c = c3;
        a();
    }

    public final void a() {
        boolean z2;
        ColorStateList colorStateList;
        C c3 = this.f102c;
        ColorStateList colorStateList2 = c3.f109l;
        if (colorStateList2 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        ColorStateList colorStateList3 = null;
        if (!z2) {
            colorStateList = null;
        } else {
            int[] iArr = {16842919};
            colorStateList = new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{colorStateList2.getColorForState(iArr, 0), 0});
        }
        this.f101b = colorStateList;
        if (!(c3.f108k == 0 || c3.f109l == null)) {
            int[] iArr2 = {16843623, -16842919};
            int[] iArr3 = {16842913, -16842919};
            colorStateList3 = new ColorStateList(new int[][]{iArr3, iArr2, new int[0]}, new int[]{a.b(c3.f109l.getColorForState(iArr3, 0), c3.f108k), a.b(c3.f109l.getColorForState(iArr2, 0), c3.f108k), c3.f108k});
        }
        this.f100a = colorStateList3;
    }

    public final View getView(int i2, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i2, view, viewGroup);
        if (view2 instanceof TextView) {
            TextView textView = (TextView) view2;
            C c3 = this.f102c;
            RippleDrawable rippleDrawable = null;
            if (c3.getText().toString().contentEquals(textView.getText()) && c3.f108k != 0) {
                ColorDrawable colorDrawable = new ColorDrawable(c3.f108k);
                if (this.f101b != null) {
                    c.setTintList(colorDrawable, this.f100a);
                    rippleDrawable = new RippleDrawable(this.f101b, colorDrawable, (Drawable) null);
                } else {
                    rippleDrawable = colorDrawable;
                }
            }
            C0167x0.setBackground(textView, rippleDrawable);
        }
        return view2;
    }
}
