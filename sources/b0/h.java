package B0;

import android.text.TextUtils;
import androidx.emoji2.text.I;
import androidx.emoji2.text.w;
import java.io.File;

public final class h implements i, w {

    /* renamed from: a  reason: collision with root package name */
    public final String f264a;

    public /* synthetic */ h(String str) {
        this.f264a = str;
    }

    public boolean e(CharSequence charSequence, int i2, int i3, I i4) {
        if (!TextUtils.equals(charSequence.subSequence(i2, i3), this.f264a)) {
            return true;
        }
        i4.setExclusion(true);
        return false;
    }

    public File h() {
        return new File(this.f264a);
    }

    public Object a() {
        return this;
    }
}
