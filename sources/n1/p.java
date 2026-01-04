package n1;

import W0.a;
import android.animation.ValueAnimator;
import android.graphics.Matrix;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public final class p implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ float f6313a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ float f6314b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ float f6315c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ float f6316d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ float f6317e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ float f6318f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ float f6319g;
    public final /* synthetic */ Matrix h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ w f6320i;

    public p(w wVar, float f2, float f3, float f4, float f5, float f6, float f7, float f8, Matrix matrix) {
        this.f6320i = wVar;
        this.f6313a = f2;
        this.f6314b = f3;
        this.f6315c = f4;
        this.f6316d = f5;
        this.f6317e = f6;
        this.f6318f = f7;
        this.f6319g = f8;
        this.h = matrix;
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        w wVar = this.f6320i;
        wVar.f6362v.setAlpha(a.b(this.f6313a, this.f6314b, 0.0f, 0.2f, floatValue));
        FloatingActionButton floatingActionButton = wVar.f6362v;
        float f2 = this.f6315c;
        float f3 = this.f6316d;
        floatingActionButton.setScaleX(a.a(f2, f3, floatValue));
        wVar.f6362v.setScaleY(a.a(this.f6317e, f3, floatValue));
        float f4 = this.f6318f;
        float f5 = this.f6319g;
        wVar.f6356p = a.a(f4, f5, floatValue);
        float a3 = a.a(f4, f5, floatValue);
        Matrix matrix = this.h;
        wVar.a(a3, matrix);
        wVar.f6362v.setImageMatrix(matrix);
    }
}
