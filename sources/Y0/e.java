package Y0;

import S.C0167x0;
import android.view.View;
import b0.C0347i;
import com.google.android.material.behavior.SwipeDismissBehavior;

public final class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final View f1919a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SwipeDismissBehavior f1920b;

    public e(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z2) {
        this.f1920b = swipeDismissBehavior;
        this.f1919a = view;
    }

    public void run() {
        C0347i iVar = this.f1920b.f4368a;
        if (iVar != null && iVar.e()) {
            C0167x0.postOnAnimation(this.f1919a, this);
        }
    }
}
