package com.google.android.material.theme;

import A1.C;
import B1.a;
import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatButton;
import com.google.android.material.button.MaterialButton;
import e1.e;
import g.P;
import n.C0564m0;
import n.C0580s;
import n.C0584u;
import n.J;
import r1.C0697a;

public class MaterialComponentsViewInflater extends P {
    public final C0580s a(Context context, AttributeSet attributeSet) {
        return new C(context, attributeSet);
    }

    public final AppCompatButton b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    public final C0584u c(Context context, AttributeSet attributeSet) {
        return new e(context, attributeSet);
    }

    public final J d(Context context, AttributeSet attributeSet) {
        return new C0697a(context, attributeSet);
    }

    public final C0564m0 e(Context context, AttributeSet attributeSet) {
        return new a(context, attributeSet);
    }
}
