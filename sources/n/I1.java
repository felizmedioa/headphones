package n;

import S.J0;
import android.view.View;
import androidx.appcompat.widget.o;

public final class I1 extends J0 {

    /* renamed from: a  reason: collision with root package name */
    public boolean f5978a = false;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f5979b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ o f5980c;

    public I1(o oVar, int i2) {
        this.f5980c = oVar;
        this.f5979b = i2;
    }

    public void onAnimationCancel(View view) {
        this.f5978a = true;
    }

    public void onAnimationEnd(View view) {
        if (!this.f5978a) {
            this.f5980c.f2602a.setVisibility(this.f5979b);
        }
    }

    public void onAnimationStart(View view) {
        this.f5980c.f2602a.setVisibility(0);
    }
}
