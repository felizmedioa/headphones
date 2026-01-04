package A1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
import n.C0564m0;

public final class x extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f206a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TextView f207b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f208c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TextView f209d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ z f210e;

    public x(z zVar, int i2, TextView textView, int i3, TextView textView2) {
        this.f210e = zVar;
        this.f206a = i2;
        this.f207b = textView;
        this.f208c = i3;
        this.f209d = textView2;
    }

    public void onAnimationEnd(Animator animator) {
        C0564m0 m0Var;
        int i2 = this.f206a;
        z zVar = this.f210e;
        zVar.f226n = i2;
        zVar.f224l = null;
        TextView textView = this.f207b;
        if (textView != null) {
            textView.setVisibility(4);
            if (this.f208c == 1 && (m0Var = zVar.f230r) != null) {
                m0Var.setText((CharSequence) null);
            }
        }
        TextView textView2 = this.f209d;
        if (textView2 != null) {
            textView2.setTranslationY(0.0f);
            textView2.setAlpha(1.0f);
        }
    }

    public void onAnimationStart(Animator animator) {
        TextView textView = this.f209d;
        if (textView != null) {
            textView.setVisibility(0);
            textView.setAlpha(0.0f);
        }
    }
}
