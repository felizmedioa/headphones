package r0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;

public final class f extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f6741a;

    public f(i iVar) {
        this.f6741a = iVar;
    }

    public void onAnimationEnd(Animator animator) {
        i iVar = this.f6741a;
        ArrayList arrayList = new ArrayList(iVar.f6751e);
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((C0696c) arrayList.get(i2)).onAnimationEnd(iVar);
        }
    }

    public void onAnimationStart(Animator animator) {
        i iVar = this.f6741a;
        ArrayList arrayList = new ArrayList(iVar.f6751e);
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((C0696c) arrayList.get(i2)).onAnimationStart(iVar);
        }
    }
}
