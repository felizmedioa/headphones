package androidx.fragment.app;

import android.transition.Transition;
import android.view.View;
import java.util.ArrayList;

public final class A0 implements Transition.TransitionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f3044a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f3045b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f3046c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ArrayList f3047d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f3048e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ ArrayList f3049f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C0 f3050g;

    public A0(C0 c02, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
        this.f3050g = c02;
        this.f3044a = obj;
        this.f3045b = arrayList;
        this.f3046c = obj2;
        this.f3047d = arrayList2;
        this.f3048e = obj3;
        this.f3049f = arrayList3;
    }

    public void onTransitionCancel(Transition transition) {
    }

    public void onTransitionEnd(Transition transition) {
        transition.removeListener(this);
    }

    public void onTransitionPause(Transition transition) {
    }

    public void onTransitionResume(Transition transition) {
    }

    public void onTransitionStart(Transition transition) {
        C0 c02 = this.f3050g;
        Object obj = this.f3044a;
        if (obj != null) {
            c02.replaceTargets(obj, this.f3045b, (ArrayList<View>) null);
        }
        Object obj2 = this.f3046c;
        if (obj2 != null) {
            c02.replaceTargets(obj2, this.f3047d, (ArrayList<View>) null);
        }
        Object obj3 = this.f3048e;
        if (obj3 != null) {
            c02.replaceTargets(obj3, this.f3049f, (ArrayList<View>) null);
        }
    }
}
