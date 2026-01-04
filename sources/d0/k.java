package d0;

import R.g;
import Y1.H;
import android.widget.TextView;

public final class k {

    /* renamed from: a  reason: collision with root package name */
    public final H f4991a;

    public k(TextView textView) {
        this(textView, true);
    }

    public void setAllCaps(boolean z2) {
        this.f4991a.J(z2);
    }

    public void setEnabled(boolean z2) {
        this.f4991a.K(z2);
    }

    public void updateTransformationMethod() {
        this.f4991a.O();
    }

    public k(TextView textView, boolean z2) {
        g.b(textView, "textView cannot be null");
        if (!z2) {
            this.f4991a = new j(textView);
        } else {
            this.f4991a = new i(textView);
        }
    }
}
