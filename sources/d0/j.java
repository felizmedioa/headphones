package d0;

import Y1.H;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;
import androidx.emoji2.text.p;

public final class j extends H {

    /* renamed from: m  reason: collision with root package name */
    public final i f4990m;

    public j(TextView textView) {
        this.f4990m = new i(textView);
    }

    public final void J(boolean z2) {
        boolean z3;
        if (p.f3019l != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            this.f4990m.J(z2);
        }
    }

    public final void K(boolean z2) {
        boolean z3;
        if (p.f3019l != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        i iVar = this.f4990m;
        if (!z3) {
            iVar.f4989o = z2;
        } else {
            iVar.K(z2);
        }
    }

    public final void O() {
        boolean z2;
        if (p.f3019l != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            this.f4990m.O();
        }
    }

    public final TransformationMethod P(TransformationMethod transformationMethod) {
        boolean z2;
        if (p.f3019l != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            return transformationMethod;
        }
        return this.f4990m.P(transformationMethod);
    }

    public final InputFilter[] s(InputFilter[] inputFilterArr) {
        boolean z2;
        if (p.f3019l != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            return inputFilterArr;
        }
        return this.f4990m.s(inputFilterArr);
    }

    public final boolean z() {
        return this.f4990m.f4989o;
    }
}
