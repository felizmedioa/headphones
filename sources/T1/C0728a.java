package t1;

import L.e;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import w1.C0761h;
import w1.C0765l;
import w1.t;

/* renamed from: t1.a  reason: case insensitive filesystem */
public class C0728a extends Drawable implements t, e {

    /* renamed from: a  reason: collision with root package name */
    public C0015a f6923a;

    public C0728a(C0765l lVar) {
        this(new C0015a(new C0761h(lVar)));
    }

    public void draw(Canvas canvas) {
        C0015a aVar = this.f6923a;
        if (aVar.f6925b) {
            aVar.f6924a.draw(canvas);
        }
    }

    public final Drawable.ConstantState getConstantState() {
        return this.f6923a;
    }

    public final int getOpacity() {
        this.f6923a.f6924a.getClass();
        return -3;
    }

    public final boolean isStateful() {
        return true;
    }

    public final Drawable mutate() {
        this.f6923a = new C0015a(this.f6923a);
        return this;
    }

    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f6923a.f6924a.setBounds(rect);
    }

    public final boolean onStateChange(int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        if (this.f6923a.f6924a.setState(iArr)) {
            onStateChange = true;
        }
        boolean b3 = c.b(iArr);
        C0015a aVar = this.f6923a;
        if (aVar.f6925b == b3) {
            return onStateChange;
        }
        aVar.f6925b = b3;
        return true;
    }

    public void setAlpha(int i2) {
        this.f6923a.f6924a.setAlpha(i2);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.f6923a.f6924a.setColorFilter(colorFilter);
    }

    public void setShapeAppearanceModel(C0765l lVar) {
        this.f6923a.f6924a.setShapeAppearanceModel(lVar);
    }

    public void setTint(int i2) {
        this.f6923a.f6924a.setTint(i2);
    }

    public void setTintList(ColorStateList colorStateList) {
        this.f6923a.f6924a.setTintList(colorStateList);
    }

    public void setTintMode(PorterDuff.Mode mode) {
        this.f6923a.f6924a.setTintMode(mode);
    }

    public C0728a(C0015a aVar) {
        this.f6923a = aVar;
    }

    /* renamed from: t1.a$a  reason: collision with other inner class name */
    public static final class C0015a extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        public final C0761h f6924a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f6925b;

        public C0015a(C0761h hVar) {
            this.f6924a = hVar;
            this.f6925b = false;
        }

        public final int getChangingConfigurations() {
            return 0;
        }

        public final Drawable newDrawable() {
            return new C0728a(new C0015a(this));
        }

        public C0015a(C0015a aVar) {
            this.f6924a = (C0761h) aVar.f6924a.f7319a.newDrawable();
            this.f6925b = aVar.f6925b;
        }
    }
}
