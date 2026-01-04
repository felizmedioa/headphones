package g1;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* renamed from: g1.i  reason: case insensitive filesystem */
public interface C0465i extends C0459c {
    /* synthetic */ void actualDraw(Canvas canvas);

    void buildCircularRevealCache();

    void destroyCircularRevealCache();

    void draw(Canvas canvas);

    int getCircularRevealScrimColor();

    C0464h getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i2);

    void setRevealInfo(C0464h hVar);
}
