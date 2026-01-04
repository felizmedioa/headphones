package d0;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;
import androidx.emoji2.text.p;

/* renamed from: d0.f  reason: case insensitive filesystem */
public final class C0391f implements InputFilter {

    /* renamed from: a  reason: collision with root package name */
    public final TextView f4983a;

    /* renamed from: b  reason: collision with root package name */
    public C0390e f4984b;

    public C0391f(TextView textView) {
        this.f4983a = textView;
    }

    public final CharSequence filter(CharSequence charSequence, int i2, int i3, Spanned spanned, int i4, int i5) {
        TextView textView = this.f4983a;
        if (textView.isInEditMode()) {
            return charSequence;
        }
        int b3 = p.a().b();
        if (b3 != 0) {
            if (b3 != 1) {
                if (b3 != 3) {
                    return charSequence;
                }
            } else if ((i5 == 0 && i4 == 0 && spanned.length() == 0 && charSequence == textView.getText()) || charSequence == null) {
                return charSequence;
            } else {
                if (!(i2 == 0 && i3 == charSequence.length())) {
                    charSequence = charSequence.subSequence(i2, i3);
                }
                CharSequence charSequence2 = charSequence;
                return p.a().d(0, charSequence2.length(), charSequence2, Integer.MAX_VALUE, 0);
            }
        }
        p a3 = p.a();
        if (this.f4984b == null) {
            this.f4984b = new C0390e(textView, this);
        }
        a3.registerInitCallback(this.f4984b);
        return charSequence;
    }
}
