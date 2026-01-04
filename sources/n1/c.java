package n1;

import W0.b;
import W0.h;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.view.View;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.d;
import java.util.ArrayList;

public abstract class c implements d {

    /* renamed from: a  reason: collision with root package name */
    public final Context f6279a;

    /* renamed from: b  reason: collision with root package name */
    public final ExtendedFloatingActionButton f6280b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f6281c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public final C0601a f6282d;

    /* renamed from: e  reason: collision with root package name */
    public h f6283e;

    /* renamed from: f  reason: collision with root package name */
    public h f6284f;

    public c(ExtendedFloatingActionButton extendedFloatingActionButton, C0601a aVar) {
        this.f6280b = extendedFloatingActionButton;
        this.f6279a = extendedFloatingActionButton.getContext();
        this.f6282d = aVar;
    }

    public AnimatorSet a() {
        h hVar = this.f6284f;
        if (hVar == null) {
            if (this.f6283e == null) {
                this.f6283e = h.b(this.f6279a, c());
            }
            hVar = this.f6283e;
            hVar.getClass();
        }
        return d(hVar);
    }

    public final void addAnimationListener(Animator.AnimatorListener animatorListener) {
        this.f6281c.add(animatorListener);
    }

    public final AnimatorSet d(h hVar) {
        ArrayList arrayList = new ArrayList();
        boolean g2 = hVar.g("opacity");
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f6280b;
        if (g2) {
            arrayList.add(hVar.d("opacity", extendedFloatingActionButton, View.ALPHA));
        }
        if (hVar.g("scale")) {
            arrayList.add(hVar.d("scale", extendedFloatingActionButton, View.SCALE_Y));
            arrayList.add(hVar.d("scale", extendedFloatingActionButton, View.SCALE_X));
        }
        if (hVar.g("width")) {
            arrayList.add(hVar.d("width", extendedFloatingActionButton, ExtendedFloatingActionButton.f4645I));
        }
        if (hVar.g("height")) {
            arrayList.add(hVar.d("height", extendedFloatingActionButton, ExtendedFloatingActionButton.f4646J));
        }
        if (hVar.g("paddingStart")) {
            arrayList.add(hVar.d("paddingStart", extendedFloatingActionButton, ExtendedFloatingActionButton.f4647K));
        }
        if (hVar.g("paddingEnd")) {
            arrayList.add(hVar.d("paddingEnd", extendedFloatingActionButton, ExtendedFloatingActionButton.f4648L));
        }
        if (hVar.g("labelOpacity")) {
            arrayList.add(hVar.d("labelOpacity", extendedFloatingActionButton, new C0602b(this)));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        b.playTogether(animatorSet, arrayList);
        return animatorSet;
    }

    public void onAnimationCancel() {
        this.f6282d.clear();
    }

    public void onAnimationEnd() {
        this.f6282d.clear();
    }

    public void onAnimationStart(Animator animator) {
        this.f6282d.onNextAnimationStart(animator);
    }

    public abstract /* synthetic */ void onChange(ExtendedFloatingActionButton.b bVar);

    public abstract /* synthetic */ void performNow();

    public final void removeAnimationListener(Animator.AnimatorListener animatorListener) {
        this.f6281c.remove(animatorListener);
    }

    public final void setMotionSpec(h hVar) {
        this.f6284f = hVar;
    }
}
