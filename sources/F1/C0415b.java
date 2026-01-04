package f1;

import android.graphics.Typeface;
import com.google.android.material.chip.Chip;
import s1.h;

/* renamed from: f1.b  reason: case insensitive filesystem */
public final class C0415b extends h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Chip f5183a;

    public C0415b(Chip chip) {
        this.f5183a = chip;
    }

    public void onFontRetrieved(Typeface typeface, boolean z2) {
        CharSequence charSequence;
        Chip chip = this.f5183a;
        C0419f fVar = chip.f4531e;
        if (fVar.f5197E0) {
            charSequence = fVar.f5198F;
        } else {
            charSequence = chip.getText();
        }
        chip.setText(charSequence);
        chip.requestLayout();
        chip.invalidate();
    }

    public void onFontRetrievalFailed(int i2) {
    }
}
