package A1;

import H.C0092k;
import H.C0093l;
import H.C0095n;
import H.C0096o;
import Q1.l;
import W0.a;
import a1.C0220g;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Handler;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.activity.n;
import androidx.activity.o;
import androidx.appcompat.widget.ActionMenuView;
import androidx.lifecycle.J;
import b0.C0347i;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.android.material.search.SearchBar;
import com.google.android.material.search.b;
import com.google.android.material.search.c;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;
import com.syrstore.buds3prosamsung.InvalidBudsActivity;
import java.lang.reflect.Method;
import o1.G;
import o1.q;
import u1.C0742c;

/* renamed from: A1.d  reason: case insensitive filesystem */
public final /* synthetic */ class C0019d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f137a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f138b;

    public /* synthetic */ C0019d(int i2, Object obj) {
        this.f137a = i2;
        this.f138b = obj;
    }

    public final void run() {
        boolean z2;
        Application application;
        C0095n nVar;
        Handler handler;
        boolean z3;
        long j2;
        View view = null;
        switch (this.f137a) {
            case 0:
                ((C0022g) this.f138b).p(true);
                return;
            case 1:
                q qVar = (q) this.f138b;
                boolean isPopupShowing = qVar.h.isPopupShowing();
                qVar.p(isPopupShowing);
                qVar.f168m = isPopupShowing;
                return;
            case 2:
                ((TextInputLayout) this.f138b).f4830d.requestLayout();
                return;
            case 3:
                Activity activity = (Activity) this.f138b;
                if (!activity.isFinishing()) {
                    int i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 28) {
                        Class cls = C0096o.f1015a;
                        activity.recreate();
                        return;
                    }
                    Class cls2 = C0096o.f1015a;
                    if (i2 == 26 || i2 == 27) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    Method method = C0096o.f1020f;
                    if ((!z2 || method != null) && !(C0096o.f1019e == null && C0096o.f1018d == null)) {
                        try {
                            Object obj = C0096o.f1017c.get(activity);
                            if (obj != null) {
                                Object obj2 = C0096o.f1016b.get(activity);
                                if (obj2 != null) {
                                    application = activity.getApplication();
                                    nVar = new C0095n(activity);
                                    application.registerActivityLifecycleCallbacks(nVar);
                                    handler = C0096o.f1021g;
                                    handler.post(new C0092k(nVar, obj));
                                    if (i2 == 26 || i2 == 27) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        Boolean bool = Boolean.FALSE;
                                        method.invoke(obj2, new Object[]{obj, null, null, 0, bool, null, null, bool, bool});
                                    } else {
                                        activity.recreate();
                                    }
                                    handler.post(new C0093l(application, nVar));
                                    return;
                                }
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    activity.recreate();
                    return;
                }
                return;
            case 4:
                ComponentActivity.c cVar = (ComponentActivity.c) this.f138b;
                Runnable runnable = cVar.f2162b;
                if (runnable != null) {
                    l.checkNotNull(runnable);
                    runnable.run();
                    cVar.f2162b = null;
                    return;
                }
                return;
            case 5:
                n.a((n) this.f138b);
                return;
            case 6:
                o oVar = (o) this.f138b;
                synchronized (oVar.f2208c) {
                    oVar.f2210e = false;
                    if (oVar.f2209d == 0 && !oVar.f2211f) {
                        oVar.f2207b.b();
                        oVar.fullyDrawnReported();
                    }
                }
                return;
            case 7:
                J j3 = (J) this.f138b;
                l.checkNotNullParameter(j3, "this$0");
                j3.dispatchPauseIfNeeded$lifecycle_process_release();
                j3.dispatchStopIfNeeded$lifecycle_process_release();
                return;
            case 8:
                ((InvalidBudsActivity) this.f138b).lambda$onCreate$0();
                return;
            case 9:
                ((CarouselLayoutManager) this.f138b).r0();
                return;
            case 10:
                SearchBar searchBar = (SearchBar) this.f138b;
                c cVar2 = searchBar.f4718a0;
                for (SearchBar.a onAnimationStart : cVar2.f4764a) {
                    onAnimationStart.onAnimationStart();
                }
                TextView textView = searchBar.getTextView();
                View centerView = searchBar.getCenterView();
                ActionMenuView b3 = G.b(searchBar);
                if (b3 != null && b3.getChildCount() > 1) {
                    view = b3.getChildAt(0);
                }
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setStartDelay(250);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
                ofFloat.addUpdateListener(q.a(textView));
                LinearInterpolator linearInterpolator = a.f1803a;
                ofFloat.setInterpolator(linearInterpolator);
                ofFloat.setDuration(250);
                animatorSet.play(ofFloat);
                if (view != null) {
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
                    ofFloat2.addUpdateListener(q.a(view));
                    ofFloat2.setInterpolator(linearInterpolator);
                    ofFloat2.setDuration(250);
                    animatorSet.play(ofFloat2);
                }
                animatorSet.addListener(new b(cVar2));
                cVar2.f4767d = animatorSet;
                textView.setAlpha(0.0f);
                if (view != null) {
                    view.setAlpha(0.0f);
                }
                if (centerView != null) {
                    centerView.setAlpha(0.0f);
                    centerView.setVisibility(0);
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
                    ofFloat3.addUpdateListener(q.a(centerView));
                    ofFloat3.setInterpolator(linearInterpolator);
                    long j4 = 0;
                    if (cVar2.f4769f) {
                        j2 = 250;
                    } else {
                        j2 = 0;
                    }
                    ofFloat3.setDuration(j2);
                    if (cVar2.f4769f) {
                        j4 = 500;
                    }
                    ofFloat3.setStartDelay(j4);
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(new float[]{1.0f, 0.0f});
                    ofFloat4.addUpdateListener(q.a(centerView));
                    ofFloat4.setInterpolator(linearInterpolator);
                    ofFloat4.setDuration(250);
                    ofFloat4.setStartDelay(750);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playSequentially(new Animator[]{ofFloat3, ofFloat4});
                    cVar2.f4768e = animatorSet2;
                    animatorSet2.addListener(new C0742c(centerView, animatorSet));
                    animatorSet2.start();
                    return;
                }
                animatorSet.start();
                return;
            default:
                C0220g gVar = (C0220g) this.f138b;
                gVar.f2087c = false;
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) gVar.f2089e;
                C0347i iVar = sideSheetBehavior.f4777i;
                if (iVar != null && iVar.e()) {
                    gVar.a(gVar.f2086b);
                    return;
                } else if (sideSheetBehavior.h == 2) {
                    sideSheetBehavior.l(gVar.f2086b);
                    return;
                } else {
                    return;
                }
        }
    }
}
