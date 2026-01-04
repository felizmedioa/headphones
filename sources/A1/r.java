package A1;

import android.text.Editable;
import o1.E;

public final class r extends E {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v f174a;

    public r(v vVar) {
        this.f174a = vVar;
    }

    public void afterTextChanged(Editable editable) {
        this.f174a.b().afterEditTextChanged(editable);
    }

    public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        this.f174a.b().a();
    }
}
