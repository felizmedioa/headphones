package d0;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.p;

public final class m implements TextWatcher {

    /* renamed from: a  reason: collision with root package name */
    public final EditText f4993a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f4994b;

    /* renamed from: c  reason: collision with root package name */
    public l f4995c;

    /* renamed from: d  reason: collision with root package name */
    public int f4996d = Integer.MAX_VALUE;

    /* renamed from: e  reason: collision with root package name */
    public int f4997e = 0;

    /* renamed from: f  reason: collision with root package name */
    public boolean f4998f;

    public m(EditText editText, boolean z2) {
        this.f4993a = editText;
        this.f4994b = z2;
        this.f4998f = true;
    }

    public static void a(EditText editText, int i2) {
        int i3;
        if (i2 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            p a3 = p.a();
            if (editableText == null) {
                i3 = 0;
            } else {
                a3.getClass();
                i3 = editableText.length();
            }
            a3.d(0, i3, editableText, Integer.MAX_VALUE, 0);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        EditText editText = this.f4993a;
        if (!editText.isInEditMode() && this.f4998f) {
            if ((this.f4994b || p.f3019l != null) && i3 <= i4 && (charSequence instanceof Spannable)) {
                int b3 = p.a().b();
                if (b3 != 0) {
                    if (b3 == 1) {
                        int i5 = i2;
                        p.a().d(i5, i2 + i4, (Spannable) charSequence, this.f4996d, this.f4997e);
                        return;
                    } else if (b3 != 3) {
                        return;
                    }
                }
                p a3 = p.a();
                if (this.f4995c == null) {
                    this.f4995c = new l(editText);
                }
                a3.registerInitCallback(this.f4995c);
            }
        }
    }

    public void setEnabled(boolean z2) {
        if (this.f4998f != z2) {
            if (this.f4995c != null) {
                p.a().unregisterInitCallback(this.f4995c);
            }
            this.f4998f = z2;
            if (z2) {
                a(this.f4993a, p.a().b());
            }
        }
    }

    public void afterTextChanged(Editable editable) {
    }

    public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }
}
