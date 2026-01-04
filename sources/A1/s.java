package A1;

import android.view.View;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

public final class s implements L {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v f175a;

    public s(v vVar) {
        this.f175a = vVar;
    }

    public void onEditTextAttached(TextInputLayout textInputLayout) {
        v vVar = this.f175a;
        if (vVar.f198s != textInputLayout.getEditText()) {
            EditText editText = vVar.f198s;
            r rVar = vVar.f201v;
            if (editText != null) {
                editText.removeTextChangedListener(rVar);
                if (vVar.f198s.getOnFocusChangeListener() == vVar.b().d()) {
                    vVar.f198s.setOnFocusChangeListener((View.OnFocusChangeListener) null);
                }
            }
            EditText editText2 = textInputLayout.getEditText();
            vVar.f198s = editText2;
            if (editText2 != null) {
                editText2.addTextChangedListener(rVar);
            }
            vVar.b().onEditTextAttached(vVar.f198s);
            vVar.j(vVar.b());
        }
    }
}
