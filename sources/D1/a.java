package D1;

import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.transformation.ExpandableBehavior;
import m1.C0526b;

public final class a implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f791a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f792b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0526b f793c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ExpandableBehavior f794d;

    public a(ExpandableBehavior expandableBehavior, View view, int i2, C0526b bVar) {
        this.f794d = expandableBehavior;
        this.f791a = view;
        this.f792b = i2;
        this.f793c = bVar;
    }

    public final boolean onPreDraw() {
        View view = this.f791a;
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        ExpandableBehavior expandableBehavior = this.f794d;
        if (expandableBehavior.f4930a == this.f792b) {
            C0526b bVar = this.f793c;
            expandableBehavior.l((View) bVar, view, ((FloatingActionButton) bVar).f4681o.f5922b, false);
        }
        return false;
    }
}
