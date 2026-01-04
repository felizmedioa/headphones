package d0;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;

/* renamed from: d0.d  reason: case insensitive filesystem */
public final class C0389d extends InputConnectionWrapper {

    /* renamed from: a  reason: collision with root package name */
    public final EditText f4979a;

    /* renamed from: b  reason: collision with root package name */
    public final C0388c f4980b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0389d(EditText editText, InputConnection inputConnection, EditorInfo editorInfo) {
        super(inputConnection, false);
        C0388c cVar = new C0388c();
        this.f4979a = editText;
        this.f4980b = cVar;
        cVar.updateEditorInfoAttrs(editorInfo);
    }

    public final boolean deleteSurroundingText(int i2, int i3) {
        Editable editableText = this.f4979a.getEditableText();
        this.f4980b.getClass();
        if (C0388c.a(this, editableText, i2, i3, false) || super.deleteSurroundingText(i2, i3)) {
            return true;
        }
        return false;
    }

    public final boolean deleteSurroundingTextInCodePoints(int i2, int i3) {
        Editable editableText = this.f4979a.getEditableText();
        this.f4980b.getClass();
        if (C0388c.a(this, editableText, i2, i3, true) || super.deleteSurroundingTextInCodePoints(i2, i3)) {
            return true;
        }
        return false;
    }
}
