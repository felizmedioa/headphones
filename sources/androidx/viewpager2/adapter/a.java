package androidx.viewpager2.adapter;

import android.view.View;
import android.widget.FrameLayout;

public final class a implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FrameLayout f3930a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ i f3931b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ h f3932c;

    public a(h hVar, FrameLayout frameLayout, i iVar) {
        this.f3932c = hVar;
        this.f3930a = frameLayout;
        this.f3931b = iVar;
    }

    public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        FrameLayout frameLayout = this.f3930a;
        if (frameLayout.getParent() != null) {
            frameLayout.removeOnLayoutChangeListener(this);
            this.f3932c.j(this.f3931b);
        }
    }
}
