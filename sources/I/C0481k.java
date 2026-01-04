package i;

import L.a;
import L.c;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.SparseArray;

/* renamed from: i.k  reason: case insensitive filesystem */
public abstract class C0481k extends Drawable.ConstantState {

    /* renamed from: A  reason: collision with root package name */
    public int f5499A = 0;

    /* renamed from: B  reason: collision with root package name */
    public boolean f5500B;

    /* renamed from: C  reason: collision with root package name */
    public ColorFilter f5501C;

    /* renamed from: D  reason: collision with root package name */
    public boolean f5502D;

    /* renamed from: E  reason: collision with root package name */
    public ColorStateList f5503E;

    /* renamed from: F  reason: collision with root package name */
    public PorterDuff.Mode f5504F;

    /* renamed from: G  reason: collision with root package name */
    public boolean f5505G;

    /* renamed from: H  reason: collision with root package name */
    public boolean f5506H;

    /* renamed from: a  reason: collision with root package name */
    public final p f5507a;

    /* renamed from: b  reason: collision with root package name */
    public Resources f5508b;

    /* renamed from: c  reason: collision with root package name */
    public int f5509c;

    /* renamed from: d  reason: collision with root package name */
    public int f5510d;

    /* renamed from: e  reason: collision with root package name */
    public int f5511e;

    /* renamed from: f  reason: collision with root package name */
    public SparseArray f5512f;

    /* renamed from: g  reason: collision with root package name */
    public Drawable[] f5513g;
    public int h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f5514i = false;

    /* renamed from: j  reason: collision with root package name */
    public boolean f5515j;

    /* renamed from: k  reason: collision with root package name */
    public Rect f5516k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f5517l = false;

    /* renamed from: m  reason: collision with root package name */
    public boolean f5518m;

    /* renamed from: n  reason: collision with root package name */
    public int f5519n;

    /* renamed from: o  reason: collision with root package name */
    public int f5520o;

    /* renamed from: p  reason: collision with root package name */
    public int f5521p;

    /* renamed from: q  reason: collision with root package name */
    public int f5522q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f5523r;

    /* renamed from: s  reason: collision with root package name */
    public int f5524s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f5525t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f5526u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f5527v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f5528w;

    /* renamed from: x  reason: collision with root package name */
    public boolean f5529x = true;

    /* renamed from: y  reason: collision with root package name */
    public int f5530y;

    /* renamed from: z  reason: collision with root package name */
    public int f5531z = 0;

    public C0481k(o oVar, p pVar, Resources resources) {
        Resources resources2;
        int i2;
        this.f5507a = pVar;
        Rect rect = null;
        if (resources != null) {
            resources2 = resources;
        } else if (oVar != null) {
            resources2 = oVar.f5508b;
        } else {
            resources2 = null;
        }
        this.f5508b = resources2;
        if (oVar != null) {
            i2 = oVar.f5509c;
        } else {
            i2 = 0;
        }
        int i3 = l.f5532m;
        i2 = resources != null ? resources.getDisplayMetrics().densityDpi : i2;
        i2 = i2 == 0 ? 160 : i2;
        this.f5509c = i2;
        if (oVar != null) {
            this.f5510d = oVar.f5510d;
            this.f5511e = oVar.f5511e;
            this.f5527v = true;
            this.f5528w = true;
            this.f5514i = oVar.f5514i;
            this.f5517l = oVar.f5517l;
            this.f5529x = oVar.f5529x;
            this.f5530y = oVar.f5530y;
            this.f5531z = oVar.f5531z;
            this.f5499A = oVar.f5499A;
            this.f5500B = oVar.f5500B;
            this.f5501C = oVar.f5501C;
            this.f5502D = oVar.f5502D;
            this.f5503E = oVar.f5503E;
            this.f5504F = oVar.f5504F;
            this.f5505G = oVar.f5505G;
            this.f5506H = oVar.f5506H;
            if (oVar.f5509c == i2) {
                if (oVar.f5515j) {
                    this.f5516k = oVar.f5516k != null ? new Rect(oVar.f5516k) : rect;
                    this.f5515j = true;
                }
                if (oVar.f5518m) {
                    this.f5519n = oVar.f5519n;
                    this.f5520o = oVar.f5520o;
                    this.f5521p = oVar.f5521p;
                    this.f5522q = oVar.f5522q;
                    this.f5518m = true;
                }
            }
            if (oVar.f5523r) {
                this.f5524s = oVar.f5524s;
                this.f5523r = true;
            }
            if (oVar.f5525t) {
                this.f5526u = oVar.f5526u;
                this.f5525t = true;
            }
            Drawable[] drawableArr = oVar.f5513g;
            this.f5513g = new Drawable[drawableArr.length];
            this.h = oVar.h;
            SparseArray sparseArray = oVar.f5512f;
            if (sparseArray != null) {
                this.f5512f = sparseArray.clone();
            } else {
                this.f5512f = new SparseArray(this.h);
            }
            int i4 = this.h;
            for (int i5 = 0; i5 < i4; i5++) {
                Drawable drawable = drawableArr[i5];
                if (drawable != null) {
                    Drawable.ConstantState constantState = drawable.getConstantState();
                    if (constantState != null) {
                        this.f5512f.put(i5, constantState);
                    } else {
                        this.f5513g[i5] = drawableArr[i5];
                    }
                }
            }
            return;
        }
        this.f5513g = new Drawable[10];
        this.h = 0;
    }

    public final int a(Drawable drawable) {
        int i2 = this.h;
        if (i2 >= this.f5513g.length) {
            growArray(i2, i2 + 10);
        }
        drawable.mutate();
        drawable.setVisible(false, true);
        drawable.setCallback(this.f5507a);
        this.f5513g[i2] = drawable;
        this.h++;
        this.f5511e = drawable.getChangingConfigurations() | this.f5511e;
        this.f5523r = false;
        this.f5525t = false;
        this.f5516k = null;
        this.f5515j = false;
        this.f5518m = false;
        this.f5527v = false;
        return i2;
    }

    public final void b() {
        this.f5518m = true;
        c();
        int i2 = this.h;
        Drawable[] drawableArr = this.f5513g;
        this.f5520o = -1;
        this.f5519n = -1;
        this.f5522q = 0;
        this.f5521p = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            Drawable drawable = drawableArr[i3];
            int intrinsicWidth = drawable.getIntrinsicWidth();
            if (intrinsicWidth > this.f5519n) {
                this.f5519n = intrinsicWidth;
            }
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicHeight > this.f5520o) {
                this.f5520o = intrinsicHeight;
            }
            int minimumWidth = drawable.getMinimumWidth();
            if (minimumWidth > this.f5521p) {
                this.f5521p = minimumWidth;
            }
            int minimumHeight = drawable.getMinimumHeight();
            if (minimumHeight > this.f5522q) {
                this.f5522q = minimumHeight;
            }
        }
    }

    public final void c() {
        SparseArray sparseArray = this.f5512f;
        if (sparseArray != null) {
            int size = sparseArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                int keyAt = this.f5512f.keyAt(i2);
                Drawable[] drawableArr = this.f5513g;
                Drawable newDrawable = ((Drawable.ConstantState) this.f5512f.valueAt(i2)).newDrawable(this.f5508b);
                if (Build.VERSION.SDK_INT >= 23) {
                    c.b(newDrawable, this.f5530y);
                }
                Drawable mutate = newDrawable.mutate();
                mutate.setCallback(this.f5507a);
                drawableArr[keyAt] = mutate;
            }
            this.f5512f = null;
        }
    }

    public final boolean canApplyTheme() {
        int i2 = this.h;
        Drawable[] drawableArr = this.f5513g;
        for (int i3 = 0; i3 < i2; i3++) {
            Drawable drawable = drawableArr[i3];
            if (drawable == null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) this.f5512f.get(i3);
                if (constantState != null && constantState.canApplyTheme()) {
                    return true;
                }
            } else if (a.b(drawable)) {
                return true;
            }
        }
        return false;
    }

    public final Drawable d(int i2) {
        int indexOfKey;
        Drawable drawable = this.f5513g[i2];
        if (drawable != null) {
            return drawable;
        }
        SparseArray sparseArray = this.f5512f;
        if (sparseArray == null || (indexOfKey = sparseArray.indexOfKey(i2)) < 0) {
            return null;
        }
        Drawable newDrawable = ((Drawable.ConstantState) this.f5512f.valueAt(indexOfKey)).newDrawable(this.f5508b);
        if (Build.VERSION.SDK_INT >= 23) {
            c.b(newDrawable, this.f5530y);
        }
        Drawable mutate = newDrawable.mutate();
        mutate.setCallback(this.f5507a);
        this.f5513g[i2] = mutate;
        this.f5512f.removeAt(indexOfKey);
        if (this.f5512f.size() == 0) {
            this.f5512f = null;
        }
        return mutate;
    }

    public abstract void e();

    public final int getChangingConfigurations() {
        return this.f5510d | this.f5511e;
    }

    public void growArray(int i2, int i3) {
        Drawable[] drawableArr = new Drawable[i3];
        Drawable[] drawableArr2 = this.f5513g;
        if (drawableArr2 != null) {
            System.arraycopy(drawableArr2, 0, drawableArr, 0, i2);
        }
        this.f5513g = drawableArr;
    }

    public final void setConstantSize(boolean z2) {
        this.f5517l = z2;
    }

    public final void setEnterFadeDuration(int i2) {
        this.f5531z = i2;
    }

    public final void setExitFadeDuration(int i2) {
        this.f5499A = i2;
    }

    public final void setVariablePadding(boolean z2) {
        this.f5514i = z2;
    }
}
