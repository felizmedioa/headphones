package u1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.search.SearchView;

public final class p extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s f7075a;

    public p(s sVar) {
        this.f7075a = sVar;
    }

    public void onAnimationEnd(Animator animator) {
        s sVar = this.f7075a;
        boolean b3 = sVar.f7079a.b();
        SearchView searchView = sVar.f7079a;
        if (!b3 && searchView.f4758x) {
            searchView.requestFocusAndShowKeyboard();
        }
        searchView.setTransitionState(k.f7065d);
    }

    public void onAnimationStart(Animator animator) {
        s sVar = this.f7075a;
        sVar.f7081c.setVisibility(0);
        sVar.f7079a.setTransitionState(k.f7064c);
    }
}
