package A1;

import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

public final class I implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TextInputLayout f126a;

    public I(TextInputLayout textInputLayout) {
        this.f126a = textInputLayout;
    }

    public void run() {
        CheckableImageButton checkableImageButton = this.f126a.f4828c.f187g;
        checkableImageButton.performClick();
        checkableImageButton.jumpDrawablesToCurrentState();
    }
}
