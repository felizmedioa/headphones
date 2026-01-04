package d0;

import android.text.Editable;
import androidx.emoji2.text.H;

/* renamed from: d0.b  reason: case insensitive filesystem */
public final class C0387b extends Editable.Factory {

    /* renamed from: a  reason: collision with root package name */
    public static final Object f4976a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static volatile C0387b f4977b;

    /* renamed from: c  reason: collision with root package name */
    public static Class f4978c;

    public final Editable newEditable(CharSequence charSequence) {
        Class cls = f4978c;
        if (cls != null) {
            return new H(cls, charSequence);
        }
        return super.newEditable(charSequence);
    }
}
