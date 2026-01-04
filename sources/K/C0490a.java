package k;

import android.content.Context;
import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import java.util.Locale;

/* renamed from: k.a  reason: case insensitive filesystem */
public class C0490a implements TransformationMethod {

    /* renamed from: a  reason: collision with root package name */
    public final Locale f5580a;

    public C0490a(Context context) {
        this.f5580a = context.getResources().getConfiguration().locale;
    }

    public final CharSequence getTransformation(CharSequence charSequence, View view) {
        if (charSequence != null) {
            return charSequence.toString().toUpperCase(this.f5580a);
        }
        return null;
    }

    public void onFocusChanged(View view, CharSequence charSequence, boolean z2, int i2, Rect rect) {
    }
}
