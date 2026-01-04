package o1;

import A1.G;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import java.util.Collection;

public class q implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final p f6494a;

    /* renamed from: b  reason: collision with root package name */
    public final View[] f6495b;

    @SuppressLint({"LambdaLast"})
    public q(p pVar, View... viewArr) {
        this.f6494a = pVar;
        this.f6495b = viewArr;
    }

    public static q a(View... viewArr) {
        return new q((p) new G(7), viewArr);
    }

    public static q b(View... viewArr) {
        return new q((p) new G(5), viewArr);
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        for (View onAnimationUpdate : this.f6495b) {
            this.f6494a.onAnimationUpdate(valueAnimator, onAnimationUpdate);
        }
    }

    @SuppressLint({"LambdaLast"})
    public q(p pVar, Collection<View> collection) {
        this.f6494a = pVar;
        this.f6495b = (View[]) collection.toArray(new View[0]);
    }
}
