package A1;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import l1.C0506a;
import w1.C0761h;
import w1.C0765l;

/* renamed from: A1.i  reason: case insensitive filesystem */
public final class C0024i extends C0761h.a {

    /* renamed from: v  reason: collision with root package name */
    public final RectF f150v;

    public C0024i(C0765l lVar, RectF rectF) {
        super(lVar, (C0506a) null);
        this.f150v = rectF;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [w1.h, A1.k, android.graphics.drawable.Drawable] */
    public final Drawable newDrawable() {
        ? hVar = new C0761h((C0761h.a) this);
        hVar.f152y = this;
        hVar.invalidateSelf();
        return hVar;
    }

    public C0024i(C0024i iVar) {
        super(iVar);
        this.f150v = iVar.f150v;
    }
}
