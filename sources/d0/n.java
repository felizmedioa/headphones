package d0;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import androidx.emoji2.text.p;

public final class n implements TransformationMethod {

    /* renamed from: a  reason: collision with root package name */
    public final TransformationMethod f4999a;

    public n(TransformationMethod transformationMethod) {
        this.f4999a = transformationMethod;
    }

    public final CharSequence getTransformation(CharSequence charSequence, View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.f4999a;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        CharSequence charSequence2 = charSequence;
        if (charSequence2 == null || p.a().b() != 1) {
            return charSequence2;
        }
        p a3 = p.a();
        a3.getClass();
        return a3.d(0, charSequence2.length(), charSequence2, Integer.MAX_VALUE, 0);
    }

    public void onFocusChanged(View view, CharSequence charSequence, boolean z2, int i2, Rect rect) {
        TransformationMethod transformationMethod = this.f4999a;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z2, i2, rect);
        }
    }
}
