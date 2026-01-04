package q0;

import J.b;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import com.syrstore.buds3prosamsung.R;

/* renamed from: q0.m  reason: case insensitive filesystem */
public class C0662m extends j0 {
    public C0662m(int i2) {
        setMode(i2);
    }

    public static float I(S s2, float f2) {
        Float f3;
        if (s2 == null || (f3 = (Float) s2.f6601a.get("android:fade:transitionAlpha")) == null) {
            return f2;
        }
        return f3.floatValue();
    }

    public final Animator F(View view, S s2) {
        W.f6604a.saveNonTransitionAlpha(view);
        return H(view, I(s2, 0.0f), 1.0f);
    }

    public final Animator G(View view, S s2, S s3) {
        a0 a0Var = W.f6604a;
        a0Var.saveNonTransitionAlpha(view);
        ObjectAnimator H2 = H(view, I(s2, 1.0f), 0.0f);
        if (H2 == null) {
            a0Var.setTransitionAlpha(view, I(s3, 1.0f));
        }
        return H2;
    }

    public final ObjectAnimator H(View view, float f2, float f3) {
        if (f2 == f3) {
            return null;
        }
        W.f6604a.setTransitionAlpha(view, f2);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, W.f6605b, new float[]{f3});
        C0661l lVar = new C0661l(view);
        ofFloat.addListener(lVar);
        o().a(lVar);
        return ofFloat;
    }

    public void captureStartValues(S s2) {
        super.captureStartValues(s2);
        Float f2 = (Float) s2.f6602b.getTag(R.id.transition_pause_alpha);
        if (f2 == null) {
            View view = s2.f6602b;
            if (view.getVisibility() == 0) {
                f2 = Float.valueOf(W.f6604a.a(view));
            } else {
                f2 = Float.valueOf(0.0f);
            }
        }
        s2.f6601a.put("android:fade:transitionAlpha", f2);
    }

    public C0662m() {
    }

    public C0662m(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0673y.f6687d);
        setMode(b.b(obtainStyledAttributes, (XmlResourceParser) attributeSet, "fadingMode", 0, this.f6656D));
        obtainStyledAttributes.recycle();
    }
}
