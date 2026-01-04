package L0;

import Q0.k;
import T0.q;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import com.bumptech.glide.c;
import com.bumptech.glide.r;
import java.util.ArrayList;
import r0.C0696c;
import w0.C0749b;
import w0.C0753f;
import x0.o;

public class d extends Drawable implements i, Animatable, r0.d {

    /* renamed from: a  reason: collision with root package name */
    public final c f1259a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f1260b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f1261c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1262d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f1263e;

    /* renamed from: f  reason: collision with root package name */
    public int f1264f;

    /* renamed from: g  reason: collision with root package name */
    public int f1265g;
    public boolean h;

    /* renamed from: i  reason: collision with root package name */
    public Paint f1266i;

    /* renamed from: j  reason: collision with root package name */
    public Rect f1267j;

    /* renamed from: k  reason: collision with root package name */
    public ArrayList f1268k;

    /* JADX WARNING: Illegal instructions before constructor call */
    @java.lang.Deprecated
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public d(android.content.Context r1, w0.C0749b r2, A0.d r3, x0.o r4, int r5, int r6, android.graphics.Bitmap r7) {
        /*
            r0 = this;
            r3 = r2
            r2 = r1
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: L0.d.<init>(android.content.Context, w0.b, A0.d, x0.o, int, int, android.graphics.Bitmap):void");
    }

    public final void a() {
        q.checkArgument(!this.f1262d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        k kVar = (k) this.f1259a.f1258b;
        if (((C0753f) kVar.f1276a).f7304l.f7281c == 1) {
            invalidateSelf();
        } else if (!this.f1260b) {
            this.f1260b = true;
            if (!kVar.f1285k) {
                ArrayList arrayList = kVar.f1278c;
                if (!arrayList.contains(this)) {
                    boolean isEmpty = arrayList.isEmpty();
                    arrayList.add(this);
                    if (isEmpty && !kVar.f1281f) {
                        kVar.f1281f = true;
                        kVar.f1285k = false;
                        kVar.a();
                    }
                    invalidateSelf();
                    return;
                }
                throw new IllegalStateException("Cannot subscribe twice in a row");
            }
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
    }

    public void clearAnimationCallbacks() {
        ArrayList arrayList = this.f1268k;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    public void draw(Canvas canvas) {
        Bitmap bitmap;
        if (!this.f1262d) {
            if (this.h) {
                int intrinsicWidth = getIntrinsicWidth();
                int intrinsicHeight = getIntrinsicHeight();
                Rect bounds = getBounds();
                if (this.f1267j == null) {
                    this.f1267j = new Rect();
                }
                Gravity.apply(119, intrinsicWidth, intrinsicHeight, bounds, this.f1267j);
                this.h = false;
            }
            k kVar = (k) this.f1259a.f1258b;
            h hVar = kVar.f1284j;
            if (hVar != null) {
                bitmap = hVar.f1273g;
            } else {
                bitmap = kVar.f1287m;
            }
            if (this.f1267j == null) {
                this.f1267j = new Rect();
            }
            Rect rect = this.f1267j;
            if (this.f1266i == null) {
                this.f1266i = new Paint(2);
            }
            canvas.drawBitmap(bitmap, (Rect) null, rect, this.f1266i);
        }
    }

    public final Drawable.ConstantState getConstantState() {
        return this.f1259a;
    }

    public final int getIntrinsicHeight() {
        return ((k) this.f1259a.f1258b).f1291q;
    }

    public final int getIntrinsicWidth() {
        return ((k) this.f1259a.f1258b).f1290p;
    }

    public final int getOpacity() {
        return -2;
    }

    public final boolean isRunning() {
        return this.f1260b;
    }

    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.h = true;
    }

    public void onFrameReady() {
        int i2;
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        if (callback == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        k kVar = (k) this.f1259a.f1258b;
        h hVar = kVar.f1284j;
        if (hVar != null) {
            i2 = hVar.f1271e;
        } else {
            i2 = -1;
        }
        if (i2 == ((C0753f) kVar.f1276a).f7304l.f7281c - 1) {
            this.f1264f++;
        }
        int i3 = this.f1265g;
        if (i3 != -1 && this.f1264f >= i3) {
            ArrayList arrayList = this.f1268k;
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ((C0696c) this.f1268k.get(i4)).onAnimationEnd(this);
                }
            }
            stop();
        }
    }

    public void recycle() {
        this.f1262d = true;
        k kVar = (k) this.f1259a.f1258b;
        kVar.f1278c.clear();
        Bitmap bitmap = kVar.f1287m;
        if (bitmap != null) {
            kVar.f1280e.put(bitmap);
            kVar.f1287m = null;
        }
        kVar.f1281f = false;
        h hVar = kVar.f1284j;
        r rVar = kVar.f1279d;
        if (hVar != null) {
            rVar.clear((k) hVar);
            kVar.f1284j = null;
        }
        h hVar2 = kVar.f1286l;
        if (hVar2 != null) {
            rVar.clear((k) hVar2);
            kVar.f1286l = null;
        }
        h hVar3 = kVar.f1288n;
        if (hVar3 != null) {
            rVar.clear((k) hVar3);
            kVar.f1288n = null;
        }
        kVar.f1276a.clear();
        kVar.f1285k = true;
    }

    public void registerAnimationCallback(C0696c cVar) {
        if (cVar != null) {
            if (this.f1268k == null) {
                this.f1268k = new ArrayList();
            }
            this.f1268k.add(cVar);
        }
    }

    public void setAlpha(int i2) {
        if (this.f1266i == null) {
            this.f1266i = new Paint(2);
        }
        this.f1266i.setAlpha(i2);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f1266i == null) {
            this.f1266i = new Paint(2);
        }
        this.f1266i.setColorFilter(colorFilter);
    }

    public void setFrameTransformation(o oVar, Bitmap bitmap) {
        ((k) this.f1259a.f1258b).c(oVar, bitmap);
    }

    public void setLoopCount(int i2) {
        int i3 = -1;
        if (i2 <= 0 && i2 != -1 && i2 != 0) {
            throw new IllegalArgumentException("Loop count must be greater than 0, or equal to GlideDrawable.LOOP_FOREVER, or equal to GlideDrawable.LOOP_INTRINSIC");
        } else if (i2 == 0) {
            int i4 = ((C0753f) ((k) this.f1259a.f1258b).f1276a).f7304l.f7289l;
            int i5 = 1;
            if (i4 != -1) {
                if (i4 == 0) {
                    i5 = 0;
                } else {
                    i5 = 1 + i4;
                }
            }
            if (i5 != 0) {
                i3 = i5;
            }
            this.f1265g = i3;
        } else {
            this.f1265g = i2;
        }
    }

    public final boolean setVisible(boolean z2, boolean z3) {
        q.checkArgument(!this.f1262d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f1263e = z2;
        if (!z2) {
            this.f1260b = false;
            k kVar = (k) this.f1259a.f1258b;
            ArrayList arrayList = kVar.f1278c;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                kVar.f1281f = false;
            }
        } else if (this.f1261c) {
            a();
        }
        return super.setVisible(z2, z3);
    }

    public void start() {
        this.f1261c = true;
        this.f1264f = 0;
        if (this.f1263e) {
            a();
        }
    }

    public void startFromFirstFrame() {
        q.checkArgument(!this.f1260b, "You cannot restart a currently running animation.");
        k kVar = (k) this.f1259a.f1258b;
        q.checkArgument(!kVar.f1281f, "Can't restart a running animation");
        kVar.h = true;
        h hVar = kVar.f1288n;
        if (hVar != null) {
            kVar.f1279d.clear((k) hVar);
            kVar.f1288n = null;
        }
        start();
    }

    public void stop() {
        this.f1261c = false;
        this.f1260b = false;
        k kVar = (k) this.f1259a.f1258b;
        ArrayList arrayList = kVar.f1278c;
        arrayList.remove(this);
        if (arrayList.isEmpty()) {
            kVar.f1281f = false;
        }
    }

    public d(Context context, C0749b bVar, o oVar, int i2, int i3, Bitmap bitmap) {
        this(new c(new k(c.a(context), bVar, i2, i3, oVar, bitmap)));
    }

    public d(c cVar) {
        this.f1263e = true;
        this.f1265g = -1;
        this.f1259a = cVar;
    }
}
