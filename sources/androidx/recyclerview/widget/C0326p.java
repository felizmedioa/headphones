package androidx.recyclerview.widget;

import S.C0167x0;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Method;
import m0.C0520d;
import m0.C0521e;
import m0.C0522f;
import m0.n;

/* renamed from: androidx.recyclerview.widget.p  reason: case insensitive filesystem */
public final class C0326p extends RecyclerView.e implements n {

    /* renamed from: D  reason: collision with root package name */
    public static final int[] f3840D = {16842919};

    /* renamed from: E  reason: collision with root package name */
    public static final int[] f3841E = new int[0];

    /* renamed from: A  reason: collision with root package name */
    public int f3842A;

    /* renamed from: B  reason: collision with root package name */
    public final C0520d f3843B;

    /* renamed from: C  reason: collision with root package name */
    public final C0325o f3844C;

    /* renamed from: a  reason: collision with root package name */
    public final int f3845a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3846b;

    /* renamed from: c  reason: collision with root package name */
    public final StateListDrawable f3847c;

    /* renamed from: d  reason: collision with root package name */
    public final Drawable f3848d;

    /* renamed from: e  reason: collision with root package name */
    public final int f3849e;

    /* renamed from: f  reason: collision with root package name */
    public final int f3850f;

    /* renamed from: g  reason: collision with root package name */
    public final StateListDrawable f3851g;
    public final Drawable h;

    /* renamed from: i  reason: collision with root package name */
    public final int f3852i;

    /* renamed from: j  reason: collision with root package name */
    public final int f3853j;

    /* renamed from: k  reason: collision with root package name */
    public int f3854k;

    /* renamed from: l  reason: collision with root package name */
    public int f3855l;

    /* renamed from: m  reason: collision with root package name */
    public float f3856m;

    /* renamed from: n  reason: collision with root package name */
    public int f3857n;

    /* renamed from: o  reason: collision with root package name */
    public int f3858o;

    /* renamed from: p  reason: collision with root package name */
    public float f3859p;

    /* renamed from: q  reason: collision with root package name */
    public int f3860q = 0;

    /* renamed from: r  reason: collision with root package name */
    public int f3861r = 0;

    /* renamed from: s  reason: collision with root package name */
    public RecyclerView f3862s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f3863t = false;

    /* renamed from: u  reason: collision with root package name */
    public boolean f3864u = false;

    /* renamed from: v  reason: collision with root package name */
    public int f3865v = 0;

    /* renamed from: w  reason: collision with root package name */
    public int f3866w = 0;

    /* renamed from: x  reason: collision with root package name */
    public final int[] f3867x = new int[2];

    /* renamed from: y  reason: collision with root package name */
    public final int[] f3868y = new int[2];

    /* renamed from: z  reason: collision with root package name */
    public final ValueAnimator f3869z;

    public C0326p(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i2, int i3, int i4) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        this.f3869z = ofFloat;
        this.f3842A = 0;
        this.f3843B = new C0520d(this);
        this.f3844C = new C0325o(this);
        this.f3847c = stateListDrawable;
        this.f3848d = drawable;
        this.f3851g = stateListDrawable2;
        this.h = drawable2;
        this.f3849e = Math.max(i2, stateListDrawable.getIntrinsicWidth());
        this.f3850f = Math.max(i2, drawable.getIntrinsicWidth());
        this.f3852i = Math.max(i2, stateListDrawable2.getIntrinsicWidth());
        this.f3853j = Math.max(i2, drawable2.getIntrinsicWidth());
        this.f3845a = i3;
        this.f3846b = i4;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        ofFloat.addListener(new C0521e(this));
        ofFloat.addUpdateListener(new C0522f(this));
        attachToRecyclerView(recyclerView);
    }

    public static int c(float f2, float f3, int[] iArr, int i2, int i3, int i4) {
        int i5 = iArr[1] - iArr[0];
        if (i5 != 0) {
            int i6 = i2 - i4;
            int i7 = (int) (((f3 - f2) / ((float) i5)) * ((float) i6));
            int i8 = i3 + i7;
            if (i8 >= i6 || i8 < 0) {
                return 0;
            }
            return i7;
        }
        return 0;
    }

    public final boolean a(float f2, float f3) {
        if (f3 < ((float) (this.f3861r - this.f3852i))) {
            return false;
        }
        int i2 = this.f3858o;
        int i3 = this.f3857n;
        if (f2 < ((float) (i2 - (i3 / 2))) || f2 > ((float) ((i3 / 2) + i2))) {
            return false;
        }
        return true;
    }

    public void attachToRecyclerView(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f3862s;
        if (recyclerView2 != recyclerView) {
            C0325o oVar = this.f3844C;
            if (recyclerView2 != null) {
                recyclerView2.removeItemDecoration(this);
                this.f3862s.removeOnItemTouchListener(this);
                this.f3862s.removeOnScrollListener(oVar);
                this.f3862s.removeCallbacks(this.f3843B);
            }
            this.f3862s = recyclerView;
            if (recyclerView != null) {
                recyclerView.addItemDecoration(this);
                this.f3862s.addOnItemTouchListener(this);
                this.f3862s.addOnScrollListener(oVar);
            }
        }
    }

    public final boolean b(float f2, float f3) {
        boolean z2;
        RecyclerView recyclerView = this.f3862s;
        Method method = C0167x0.f1675a;
        if (recyclerView.getLayoutDirection() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i2 = this.f3849e;
        if (!z2 ? f2 >= ((float) (this.f3860q - i2)) : f2 <= ((float) (i2 / 2))) {
            int i3 = this.f3855l;
            int i4 = this.f3854k / 2;
            if (f3 < ((float) (i3 - i4)) || f3 > ((float) (i4 + i3))) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final void d(int i2) {
        C0520d dVar = this.f3843B;
        StateListDrawable stateListDrawable = this.f3847c;
        if (i2 == 2 && this.f3865v != 2) {
            stateListDrawable.setState(f3840D);
            this.f3862s.removeCallbacks(dVar);
        }
        if (i2 == 0) {
            this.f3862s.invalidate();
        } else {
            show();
        }
        if (this.f3865v == 2 && i2 != 2) {
            stateListDrawable.setState(f3841E);
            this.f3862s.removeCallbacks(dVar);
            this.f3862s.postDelayed(dVar, (long) 1200);
        } else if (i2 == 1) {
            this.f3862s.removeCallbacks(dVar);
            this.f3862s.postDelayed(dVar, (long) 1500);
        }
        this.f3865v = i2;
    }

    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.m mVar) {
        if (this.f3860q != this.f3862s.getWidth() || this.f3861r != this.f3862s.getHeight()) {
            this.f3860q = this.f3862s.getWidth();
            this.f3861r = this.f3862s.getHeight();
            d(0);
        } else if (this.f3842A != 0) {
            if (this.f3863t) {
                int i2 = this.f3860q;
                int i3 = this.f3849e;
                int i4 = i2 - i3;
                int i5 = this.f3855l;
                int i6 = this.f3854k;
                int i7 = i5 - (i6 / 2);
                StateListDrawable stateListDrawable = this.f3847c;
                stateListDrawable.setBounds(0, 0, i3, i6);
                int i8 = this.f3861r;
                int i9 = this.f3850f;
                Drawable drawable = this.f3848d;
                drawable.setBounds(0, 0, i9, i8);
                RecyclerView recyclerView2 = this.f3862s;
                Method method = C0167x0.f1675a;
                if (recyclerView2.getLayoutDirection() == 1) {
                    drawable.draw(canvas);
                    canvas.translate((float) i3, (float) i7);
                    canvas.scale(-1.0f, 1.0f);
                    stateListDrawable.draw(canvas);
                    canvas.scale(1.0f, 1.0f);
                    canvas.translate((float) (-i3), (float) (-i7));
                } else {
                    canvas.translate((float) i4, 0.0f);
                    drawable.draw(canvas);
                    canvas.translate(0.0f, (float) i7);
                    stateListDrawable.draw(canvas);
                    canvas.translate((float) (-i4), (float) (-i7));
                }
            }
            if (this.f3864u) {
                int i10 = this.f3861r;
                int i11 = this.f3852i;
                int i12 = i10 - i11;
                int i13 = this.f3858o;
                int i14 = this.f3857n;
                int i15 = i13 - (i14 / 2);
                StateListDrawable stateListDrawable2 = this.f3851g;
                stateListDrawable2.setBounds(0, 0, i14, i11);
                int i16 = this.f3860q;
                int i17 = this.f3853j;
                Drawable drawable2 = this.h;
                drawable2.setBounds(0, 0, i16, i17);
                canvas.translate(0.0f, (float) i12);
                drawable2.draw(canvas);
                canvas.translate((float) i15, 0.0f);
                stateListDrawable2.draw(canvas);
                canvas.translate((float) (-i15), (float) (-i12));
            }
        }
    }

    public void onRequestDisallowInterceptTouchEvent(boolean z2) {
    }

    public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f3865v != 0) {
            if (motionEvent.getAction() == 0) {
                boolean b3 = b(motionEvent.getX(), motionEvent.getY());
                boolean a3 = a(motionEvent.getX(), motionEvent.getY());
                if (b3 || a3) {
                    if (a3) {
                        this.f3866w = 1;
                        this.f3859p = (float) ((int) motionEvent.getX());
                    } else if (b3) {
                        this.f3866w = 2;
                        this.f3856m = (float) ((int) motionEvent.getY());
                    }
                    d(2);
                }
            } else if (motionEvent.getAction() == 1 && this.f3865v == 2) {
                this.f3856m = 0.0f;
                this.f3859p = 0.0f;
                d(1);
                this.f3866w = 0;
            } else if (motionEvent.getAction() == 2 && this.f3865v == 2) {
                show();
                int i2 = this.f3866w;
                int i3 = this.f3846b;
                if (i2 == 1) {
                    float x2 = motionEvent.getX();
                    int[] iArr = this.f3868y;
                    iArr[0] = i3;
                    int i4 = this.f3860q - i3;
                    iArr[1] = i4;
                    float max = Math.max((float) i3, Math.min((float) i4, x2));
                    if (Math.abs(((float) this.f3858o) - max) >= 2.0f) {
                        int c3 = c(this.f3859p, max, iArr, this.f3862s.computeHorizontalScrollRange(), this.f3862s.computeHorizontalScrollOffset(), this.f3860q);
                        if (c3 != 0) {
                            this.f3862s.scrollBy(c3, 0);
                        }
                        this.f3859p = max;
                    }
                }
                if (this.f3866w == 2) {
                    float y2 = motionEvent.getY();
                    int[] iArr2 = this.f3867x;
                    iArr2[0] = i3;
                    int i5 = this.f3861r - i3;
                    iArr2[1] = i5;
                    float max2 = Math.max((float) i3, Math.min((float) i5, y2));
                    if (Math.abs(((float) this.f3855l) - max2) >= 2.0f) {
                        int c4 = c(this.f3856m, max2, iArr2, this.f3862s.computeVerticalScrollRange(), this.f3862s.computeVerticalScrollOffset(), this.f3861r);
                        if (c4 != 0) {
                            this.f3862s.scrollBy(0, c4);
                        }
                        this.f3856m = max2;
                    }
                }
            }
        }
    }

    public void show() {
        int i2 = this.f3842A;
        ValueAnimator valueAnimator = this.f3869z;
        if (i2 != 0) {
            if (i2 == 3) {
                valueAnimator.cancel();
            } else {
                return;
            }
        }
        this.f3842A = 1;
        valueAnimator.setFloatValues(new float[]{((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f});
        valueAnimator.setDuration(500);
        valueAnimator.setStartDelay(0);
        valueAnimator.start();
    }
}
