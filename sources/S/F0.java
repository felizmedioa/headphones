package S;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.appbar.AppBarLayout;
import g.d0;
import java.util.Iterator;
import w1.C0761h;

public final /* synthetic */ class F0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1536a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f1537b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f1538c;

    public /* synthetic */ F0(int i2, Object obj, Object obj2) {
        this.f1536a = i2;
        this.f1537b = obj;
        this.f1538c = obj2;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Object obj = this.f1538c;
        Object obj2 = this.f1537b;
        switch (this.f1536a) {
            case 0:
                ((d0) obj2).onAnimationUpdate((View) obj);
                return;
            default:
                int i2 = AppBarLayout.f4307z;
                AppBarLayout appBarLayout = (AppBarLayout) obj2;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((C0761h) obj).setElevation(floatValue);
                Drawable drawable = appBarLayout.f4328v;
                if (drawable instanceof C0761h) {
                    ((C0761h) drawable).setElevation(floatValue);
                }
                Iterator it = appBarLayout.f4324r.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    throw new ClassCastException();
                }
                return;
        }
    }
}
