package A1;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.syrstore.buds3prosamsung.R;

public final class D extends w {

    /* renamed from: e  reason: collision with root package name */
    public final int f110e = R.drawable.design_password_eye;

    /* renamed from: f  reason: collision with root package name */
    public EditText f111f;

    /* renamed from: g  reason: collision with root package name */
    public final C0016a f112g = new C0016a(2, this);

    public D(v vVar, int i2) {
        super(vVar);
        if (i2 != 0) {
            this.f110e = i2;
        }
    }

    public final void a() {
        m();
    }

    public final int b() {
        return R.string.password_toggle_content_description;
    }

    public final int c() {
        return this.f110e;
    }

    public final View.OnClickListener e() {
        return this.f112g;
    }

    public final boolean j() {
        return true;
    }

    public final boolean k() {
        boolean z2;
        EditText editText = this.f111f;
        if (editText == null || !(editText.getTransformationMethod() instanceof PasswordTransformationMethod)) {
            z2 = false;
        } else {
            z2 = true;
        }
        return !z2;
    }

    public final void n() {
        EditText editText = this.f111f;
        if (editText == null) {
            return;
        }
        if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
            this.f111f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    public final void o() {
        EditText editText = this.f111f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    public final void onEditTextAttached(EditText editText) {
        this.f111f = editText;
        m();
    }
}
