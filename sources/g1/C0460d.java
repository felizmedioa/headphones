package g1;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bumptech.glide.d;

/* renamed from: g1.d  reason: case insensitive filesystem */
public class C0460d {

    /* renamed from: a  reason: collision with root package name */
    public final C0459c f5465a;

    /* renamed from: b  reason: collision with root package name */
    public final View f5466b;

    /* renamed from: c  reason: collision with root package name */
    public final Paint f5467c;

    /* renamed from: d  reason: collision with root package name */
    public C0464h f5468d;

    /* renamed from: e  reason: collision with root package name */
    public Drawable f5469e;

    public C0460d(C0459c cVar) {
        this.f5465a = cVar;
        View view = (View) cVar;
        this.f5466b = view;
        view.setWillNotDraw(false);
        new Path();
        new Paint(7);
        Paint paint = new Paint(1);
        this.f5467c = paint;
        paint.setColor(0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void draw(android.graphics.Canvas r8) {
        /*
            r7 = this;
            g1.h r0 = r7.f5468d
            if (r0 == 0) goto L_0x0010
            float r0 = r0.f5476c
            r1 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L_0x000e
            goto L_0x0010
        L_0x000e:
            r0 = 0
            goto L_0x0011
        L_0x0010:
            r0 = 1
        L_0x0011:
            android.graphics.Paint r6 = r7.f5467c
            g1.c r1 = r7.f5465a
            android.view.View r2 = r7.f5466b
            if (r0 != 0) goto L_0x0039
            r1.actualDraw(r8)
            int r0 = r6.getColor()
            int r0 = android.graphics.Color.alpha(r0)
            if (r0 == 0) goto L_0x0037
            int r0 = r2.getWidth()
            float r4 = (float) r0
            int r0 = r2.getHeight()
            float r5 = (float) r0
            r2 = 0
            r3 = 0
            r1 = r8
            r1.drawRect(r2, r3, r4, r5, r6)
            goto L_0x0056
        L_0x0037:
            r1 = r8
            goto L_0x0056
        L_0x0039:
            r1.actualDraw(r8)
            int r0 = r6.getColor()
            int r0 = android.graphics.Color.alpha(r0)
            if (r0 == 0) goto L_0x0037
            int r0 = r2.getWidth()
            float r4 = (float) r0
            int r0 = r2.getHeight()
            float r5 = (float) r0
            r2 = 0
            r3 = 0
            r1 = r8
            r1.drawRect(r2, r3, r4, r5, r6)
        L_0x0056:
            android.graphics.drawable.Drawable r8 = r7.f5469e
            if (r8 == 0) goto L_0x0087
            g1.h r0 = r7.f5468d
            if (r0 == 0) goto L_0x0087
            android.graphics.Rect r8 = r8.getBounds()
            g1.h r0 = r7.f5468d
            float r0 = r0.f5474a
            int r2 = r8.width()
            float r2 = (float) r2
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r3
            float r0 = r0 - r2
            g1.h r2 = r7.f5468d
            float r2 = r2.f5475b
            int r8 = r8.height()
            float r8 = (float) r8
            float r8 = r8 / r3
            float r2 = r2 - r8
            r1.translate(r0, r2)
            android.graphics.drawable.Drawable r8 = r7.f5469e
            r8.draw(r1)
            float r8 = -r0
            float r0 = -r2
            r1.translate(r8, r0)
        L_0x0087:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g1.C0460d.draw(android.graphics.Canvas):void");
    }

    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        this.f5469e = drawable;
        this.f5466b.invalidate();
    }

    public void setCircularRevealScrimColor(int i2) {
        this.f5467c.setColor(i2);
        this.f5466b.invalidate();
    }

    public void setRevealInfo(C0464h hVar) {
        View view = this.f5466b;
        if (hVar == null) {
            this.f5468d = null;
        } else {
            C0464h hVar2 = this.f5468d;
            if (hVar2 == null) {
                this.f5468d = new C0464h(hVar);
            } else {
                hVar2.set(hVar);
            }
            if (hVar.f5476c + 1.0E-4f >= d.p(hVar.f5474a, hVar.f5475b, (float) view.getWidth(), (float) view.getHeight())) {
                this.f5468d.f5476c = Float.MAX_VALUE;
            }
        }
        view.invalidate();
    }

    public void buildCircularRevealCache() {
    }

    public void destroyCircularRevealCache() {
    }
}
