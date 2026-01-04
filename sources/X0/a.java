package X0;

import L.c;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import com.bumptech.glide.d;
import com.google.android.material.appbar.AppBarLayout;
import java.util.ArrayList;
import java.util.Iterator;
import w1.C0761h;

public final /* synthetic */ class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f1845a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ColorStateList f1846b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ColorStateList f1847c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0761h f1848d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Integer f1849e;

    public /* synthetic */ a(AppBarLayout appBarLayout, ColorStateList colorStateList, ColorStateList colorStateList2, C0761h hVar, Integer num) {
        this.f1845a = appBarLayout;
        this.f1846b = colorStateList;
        this.f1847c = colorStateList2;
        this.f1848d = hVar;
        this.f1849e = num;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Integer num;
        int i2 = AppBarLayout.f4307z;
        AppBarLayout appBarLayout = this.f1845a;
        int L2 = d.L(this.f1846b.getDefaultColor(), this.f1847c.getDefaultColor(), ((Float) valueAnimator.getAnimatedValue()).floatValue());
        ColorStateList valueOf = ColorStateList.valueOf(L2);
        C0761h hVar = this.f1848d;
        hVar.setFillColor(valueOf);
        if (!(appBarLayout.f4328v == null || (num = appBarLayout.f4329w) == null || !num.equals(this.f1849e))) {
            c.setTint(appBarLayout.f4328v, L2);
        }
        ArrayList arrayList = appBarLayout.f4324r;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                } else if (hVar.f7319a.f7343c != null) {
                    throw null;
                }
            }
        }
    }
}
