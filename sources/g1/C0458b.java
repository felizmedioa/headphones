package g1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.bumptech.glide.d;

/* renamed from: g1.b  reason: case insensitive filesystem */
public class C0458b extends FrameLayout implements C0465i {

    /* renamed from: a  reason: collision with root package name */
    public final C0460d f5464a;

    public C0458b(Context context) {
        this(context, (AttributeSet) null);
    }

    public final boolean a() {
        return super.isOpaque();
    }

    public void actualDraw(Canvas canvas) {
        super.draw(canvas);
    }

    public void buildCircularRevealCache() {
        this.f5464a.buildCircularRevealCache();
    }

    public void destroyCircularRevealCache() {
        this.f5464a.destroyCircularRevealCache();
    }

    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
        C0460d dVar = this.f5464a;
        if (dVar != null) {
            dVar.draw(canvas);
        } else {
            super.draw(canvas);
        }
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return this.f5464a.f5469e;
    }

    public int getCircularRevealScrimColor() {
        return this.f5464a.f5467c.getColor();
    }

    public C0464h getRevealInfo() {
        C0460d dVar = this.f5464a;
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
        C0460d dVar = this.f5464a;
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
        this.f5464a.setCircularRevealOverlayDrawable(drawable);
    }

    public void setCircularRevealScrimColor(int i2) {
        this.f5464a.setCircularRevealScrimColor(i2);
    }

    public void setRevealInfo(C0464h hVar) {
        this.f5464a.setRevealInfo(hVar);
    }

    public C0458b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5464a = new C0460d(this);
    }
}
