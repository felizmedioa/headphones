package q0;

import android.view.View;
import android.view.ViewGroup;
import com.syrstore.buds3prosamsung.R;

/* renamed from: q0.x  reason: case insensitive filesystem */
public class C0672x {

    /* renamed from: a  reason: collision with root package name */
    public final ViewGroup f6680a;

    /* renamed from: b  reason: collision with root package name */
    public final View f6681b;

    /* renamed from: c  reason: collision with root package name */
    public Runnable f6682c;

    /* renamed from: d  reason: collision with root package name */
    public Runnable f6683d;

    public C0672x(ViewGroup viewGroup) {
        this.f6680a = viewGroup;
    }

    public void enter() {
        View view = this.f6681b;
        ViewGroup viewGroup = this.f6680a;
        if (view != null) {
            viewGroup.removeAllViews();
            viewGroup.addView(view);
        }
        Runnable runnable = this.f6682c;
        if (runnable != null) {
            runnable.run();
        }
        viewGroup.setTag(R.id.transition_current_scene, this);
    }

    public void exit() {
        Runnable runnable;
        if (((C0672x) this.f6680a.getTag(R.id.transition_current_scene)) == this && (runnable = this.f6683d) != null) {
            runnable.run();
        }
    }

    public void setEnterAction(Runnable runnable) {
        this.f6682c = runnable;
    }

    public void setExitAction(Runnable runnable) {
        this.f6683d = runnable;
    }

    public C0672x(ViewGroup viewGroup, View view) {
        this.f6680a = viewGroup;
        this.f6681b = view;
    }
}
