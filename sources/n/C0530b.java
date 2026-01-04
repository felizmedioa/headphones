package n;

import S.I0;
import android.view.View;

/* renamed from: n.b  reason: case insensitive filesystem */
public final class C0530b implements I0 {

    /* renamed from: a  reason: collision with root package name */
    public boolean f6103a = false;

    /* renamed from: b  reason: collision with root package name */
    public int f6104b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0533c f6105c;

    public C0530b(C0533c cVar) {
        this.f6105c = cVar;
    }

    public void onAnimationCancel(View view) {
        this.f6103a = true;
    }

    public void onAnimationEnd(View view) {
        if (!this.f6103a) {
            C0533c cVar = this.f6105c;
            cVar.f6124f = null;
            C0530b.super.setVisibility(this.f6104b);
        }
    }

    public void onAnimationStart(View view) {
        C0530b.super.setVisibility(0);
        this.f6103a = false;
    }
}
