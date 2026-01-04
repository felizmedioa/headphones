package A1;

import S.C0167x0;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import java.lang.reflect.Method;

public final class H implements TextWatcher {

    /* renamed from: a  reason: collision with root package name */
    public int f123a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f124b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TextInputLayout f125c;

    public H(TextInputLayout textInputLayout, EditText editText) {
        this.f125c = textInputLayout;
        this.f124b = editText;
        this.f123a = editText.getLineCount();
    }

    public void afterTextChanged(Editable editable) {
        TextInputLayout textInputLayout = this.f125c;
        textInputLayout.u(!textInputLayout.f4801A0, false);
        if (textInputLayout.f4843k) {
            textInputLayout.n(editable);
        }
        if (textInputLayout.f4859s) {
            textInputLayout.v(editable);
        }
        EditText editText = this.f124b;
        int lineCount = editText.getLineCount();
        int i2 = this.f123a;
        if (lineCount != i2) {
            if (lineCount < i2) {
                Method method = C0167x0.f1675a;
                int minimumHeight = editText.getMinimumHeight();
                int i3 = textInputLayout.f4862t0;
                if (minimumHeight != i3) {
                    editText.setMinimumHeight(i3);
                }
            }
            this.f123a = lineCount;
        }
    }

    public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }
}
