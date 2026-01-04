package A1;

import android.view.View;
import com.bumptech.glide.d;
import com.google.android.material.internal.CheckableImageButton;

/* renamed from: A1.h  reason: case insensitive filesystem */
public final class C0023h extends w {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f149e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0023h(v vVar, int i2) {
        super(vVar);
        this.f149e = i2;
    }

    public void n() {
        switch (this.f149e) {
            case 0:
                v vVar = this.f203b;
                vVar.f194o = null;
                CheckableImageButton checkableImageButton = vVar.f187g;
                checkableImageButton.setOnLongClickListener((View.OnLongClickListener) null);
                d.V(checkableImageButton, (View.OnLongClickListener) null);
                return;
            default:
                return;
        }
    }
}
