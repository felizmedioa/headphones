package h1;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import c1.b;
import com.bumptech.glide.d;
import g1.C0460d;
import g1.C0464h;
import g1.C0465i;

/* renamed from: h1.a  reason: case insensitive filesystem */
public class C0470a extends b implements C0465i {

    /* renamed from: q  reason: collision with root package name */
    public final C0460d f5482q;

    public C0470a(Context context) {
        this(context, (AttributeSet) null);
    }

    public final boolean a() {
        return super.isOpaque();
    }

    public void actualDraw(Canvas canvas) {
        super.draw(canvas);
    }

    public void buildCircularRevealCache() {
        this.f5482q.buildCircularRevealCache();
    }

    public void destroyCircularRevealCache() {
        this.f5482q.destroyCircularRevealCache();
    }

    public void draw(Canvas canvas) {
        C0460d dVar = this.f5482q;
        if (dVar != null) {
            dVar.draw(canvas);
        } else {
            super.draw(canvas);
        }
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return this.f5482q.f5469e;
    }

    public int getCircularRevealScrimColor() {
        return this.f5482q.f5467c.getColor();
    }

    public C0464h getRevealInfo() {
        C0460d dVar = this.f5482q;
        C0464h hVar = dVar.f5468d;
        if (hVar == null) {
            return null;
        }
        C0464h hVar2 = new C0464h(hVar);
        if (hVar2.f5476c == Float.MAX_VALUE) {
            float f2 = hVar2.f5474a;
            float f3 = hVar2.f5475b;
            View view = dVar.f5466b;
            hVar2.f5476c = d.p(f2, f3, (float) view.getWidth(), (float) view.getHeight());
        }
        return hVar2;
    }

    public final boolean isOpaque() {
        C0460d dVar = this.f5482q;
        if (dVar == null) {
            return super.isOpaque();
        }
        if (!dVar.f5465a.a()) {
            return false;
        }
        C0464h hVar = dVar.f5468d;
        if (hVar == null || hVar.f5476c == Float.MAX_VALUE) {
            return true;
        }
        return false;
    }

    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        this.f5482q.setCircularRevealOverlayDrawable(drawable);
    }

    public void setCircularRevealScrimColor(int i2) {
        this.f5482q.setCircularRevealScrimColor(i2);
    }

    public void setRevealInfo(C0464h hVar) {
        this.f5482q.setRevealInfo(hVar);
    }

    public C0470a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5482q = new C0460d(this);
    }
}
