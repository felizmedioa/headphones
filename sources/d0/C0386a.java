package d0;

import B0.g;
import android.widget.EditText;

/* renamed from: d0.a  reason: case insensitive filesystem */
public final class C0386a {

    /* renamed from: a  reason: collision with root package name */
    public final g f4975a;

    public C0386a(EditText editText) {
        this(editText, true);
    }

    public void setEmojiReplaceStrategy(int i2) {
        ((m) this.f4975a.f263c).f4997e = i2;
    }

    public void setEnabled(boolean z2) {
        ((m) this.f4975a.f263c).setEnabled(z2);
    }

    public void setMaxEmojiCount(int i2) {
        if (i2 >= 0) {
            ((m) this.f4975a.f263c).f4996d = i2;
            return;
        }
        throw new IllegalArgumentException("maxEmojiCount should be greater than 0");
    }

    public C0386a(EditText editText, boolean z2) {
        R.g.b(editText, "editText cannot be null");
        this.f4975a = new g(editText, z2);
    }
}
