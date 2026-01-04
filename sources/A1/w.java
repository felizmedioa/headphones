package A1;

import T.d;
import T.h;
import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

public abstract class w {

    /* renamed from: a  reason: collision with root package name */
    public final TextInputLayout f202a;

    /* renamed from: b  reason: collision with root package name */
    public final v f203b;

    /* renamed from: c  reason: collision with root package name */
    public final Context f204c;

    /* renamed from: d  reason: collision with root package name */
    public final CheckableImageButton f205d;

    public w(v vVar) {
        this.f202a = vVar.f181a;
        this.f203b = vVar;
        this.f204c = vVar.getContext();
        this.f205d = vVar.f187g;
    }

    public int b() {
        return 0;
    }

    public int c() {
        return 0;
    }

    public View.OnFocusChangeListener d() {
        return null;
    }

    public View.OnClickListener e() {
        return null;
    }

    public View.OnFocusChangeListener f() {
        return null;
    }

    public d g() {
        return null;
    }

    public boolean h(int i2) {
        return true;
    }

    public boolean i() {
        return false;
    }

    public boolean j() {
        return this instanceof q;
    }

    public boolean k() {
        return false;
    }

    public final void m() {
        this.f203b.f(false);
    }

    public void afterEditTextChanged(Editable editable) {
    }

    public void l(boolean z2) {
    }

    public void onEditTextAttached(EditText editText) {
    }

    public void a() {
    }

    public void n() {
    }

    public void o() {
    }

    public void onInitializeAccessibilityNodeInfo(View view, h hVar) {
    }

    public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
    }
}
