package f1;

import android.annotation.TargetApi;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.chip.Chip;

/* renamed from: f1.c  reason: case insensitive filesystem */
public final class C0416c extends ViewOutlineProvider {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Chip f5184a;

    public C0416c(Chip chip) {
        this.f5184a = chip;
    }

    @TargetApi(21)
    public void getOutline(View view, Outline outline) {
        C0419f fVar = this.f5184a.f4531e;
        if (fVar != null) {
            fVar.getOutline(outline);
        } else {
            outline.setAlpha(0.0f);
        }
    }
}
