package d0;

import U0.d;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.View;

public final class h implements KeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final KeyListener f4985a;

    /* renamed from: b  reason: collision with root package name */
    public final g f4986b;

    public h(KeyListener keyListener) {
        g gVar = new g();
        this.f4985a = keyListener;
        this.f4986b = gVar;
    }

    public void clearMetaKeyState(View view, Editable editable, int i2) {
        this.f4985a.clearMetaKeyState(view, editable, i2);
    }

    public final int getInputType() {
        return this.f4985a.getInputType();
    }

    public final boolean onKeyDown(View view, Editable editable, int i2, KeyEvent keyEvent) {
        boolean z2;
        boolean z3;
        this.f4986b.getClass();
        if (i2 == 67) {
            z2 = d.h(editable, keyEvent, false);
        } else if (i2 != 112) {
            z2 = false;
        } else {
            z2 = d.h(editable, keyEvent, true);
        }
        if (z2) {
            MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 || this.f4985a.onKeyDown(view, editable, i2, keyEvent)) {
            return true;
        }
        return false;
    }

    public final boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f4985a.onKeyOther(view, editable, keyEvent);
    }

    public final boolean onKeyUp(View view, Editable editable, int i2, KeyEvent keyEvent) {
        return this.f4985a.onKeyUp(view, editable, i2, keyEvent);
    }
}
