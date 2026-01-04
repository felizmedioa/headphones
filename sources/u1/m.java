package u1;

import android.animation.AnimatorSet;
import com.google.android.material.internal.ClippableRoundedCornerLayout;

public final /* synthetic */ class m implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7071a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ s f7072b;

    public /* synthetic */ m(s sVar, int i2) {
        this.f7071a = i2;
        this.f7072b = sVar;
    }

    public final void run() {
        switch (this.f7071a) {
            case 0:
                s sVar = this.f7072b;
                AnimatorSet d3 = sVar.d(true);
                d3.addListener(new n(sVar));
                d3.start();
                return;
            default:
                s sVar2 = this.f7072b;
                ClippableRoundedCornerLayout clippableRoundedCornerLayout = sVar2.f7081c;
                clippableRoundedCornerLayout.setTranslationY((float) clippableRoundedCornerLayout.getHeight());
                AnimatorSet h = sVar2.h(true);
                h.addListener(new p(sVar2));
                h.start();
                return;
        }
    }
}
