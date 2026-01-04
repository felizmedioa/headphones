package A1;

import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.datepicker.u;
import com.syrstore.buds3prosamsung.FindBudsActivity;
import com.syrstore.buds3prosamsung.InvalidBudsActivity;
import com.syrstore.buds3prosamsung.SettingsActivity;

/* renamed from: A1.a  reason: case insensitive filesystem */
public final /* synthetic */ class C0016a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f131a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f132b;

    public /* synthetic */ C0016a(int i2, Object obj) {
        this.f131a = i2;
        this.f132b = obj;
    }

    public final void onClick(View view) {
        switch (this.f131a) {
            case 0:
                C0022g gVar = (C0022g) this.f132b;
                EditText editText = gVar.f144i;
                if (editText != null) {
                    Editable text = editText.getText();
                    if (text != null) {
                        text.clear();
                    }
                    gVar.m();
                    return;
                }
                return;
            case 1:
                ((q) this.f132b).q();
                return;
            case 2:
                D d3 = (D) this.f132b;
                EditText editText2 = d3.f111f;
                if (editText2 != null) {
                    int selectionEnd = editText2.getSelectionEnd();
                    EditText editText3 = d3.f111f;
                    if (editText3 == null || !(editText3.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                        d3.f111f.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    } else {
                        d3.f111f.setTransformationMethod((TransformationMethod) null);
                    }
                    if (selectionEnd >= 0) {
                        d3.f111f.setSelection(selectionEnd);
                    }
                    d3.m();
                    return;
                }
                return;
            case 3:
                ((u) this.f132b).v();
                throw null;
            case 4:
                ((FindBudsActivity) this.f132b).lambda$onCreate$0(view);
                return;
            case 5:
                ((InvalidBudsActivity) this.f132b).lambda$onCreate$1(view);
                return;
            default:
                ((SettingsActivity) this.f132b).lambda$onCreate$0(view);
                return;
        }
    }
}
