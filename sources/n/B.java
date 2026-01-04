package n;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;
import d0.k;
import f.C0412a;

public final class B {

    /* renamed from: a  reason: collision with root package name */
    public final TextView f5933a;

    /* renamed from: b  reason: collision with root package name */
    public final k f5934b;

    public B(TextView textView) {
        this.f5933a = textView;
        this.f5934b = new k(textView, false);
    }

    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.f5934b.f4991a.s(inputFilterArr);
    }

    /* JADX INFO: finally extract failed */
    public final void b(AttributeSet attributeSet, int i2) {
        TypedArray obtainStyledAttributes = this.f5933a.getContext().obtainStyledAttributes(attributeSet, C0412a.f5162i, i2, 0);
        try {
            boolean z2 = true;
            if (obtainStyledAttributes.hasValue(14)) {
                z2 = obtainStyledAttributes.getBoolean(14, true);
            }
            obtainStyledAttributes.recycle();
            d(z2);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void c(boolean z2) {
        this.f5934b.setAllCaps(z2);
    }

    public final void d(boolean z2) {
        this.f5934b.setEnabled(z2);
    }
}
