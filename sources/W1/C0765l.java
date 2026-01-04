package w1;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* renamed from: w1.l  reason: case insensitive filesystem */
public class C0765l {

    /* renamed from: m  reason: collision with root package name */
    public static final C0763j f7363m = new C0763j(0.5f);

    /* renamed from: a  reason: collision with root package name */
    public C0757d f7364a = new C0764k();

    /* renamed from: b  reason: collision with root package name */
    public C0757d f7365b = new C0764k();

    /* renamed from: c  reason: collision with root package name */
    public C0757d f7366c = new C0764k();

    /* renamed from: d  reason: collision with root package name */
    public C0757d f7367d = new C0764k();

    /* renamed from: e  reason: collision with root package name */
    public C0756c f7368e = new C0754a(0.0f);

    /* renamed from: f  reason: collision with root package name */
    public C0756c f7369f = new C0754a(0.0f);

    /* renamed from: g  reason: collision with root package name */
    public C0756c f7370g = new C0754a(0.0f);
    public C0756c h = new C0754a(0.0f);

    /* renamed from: i  reason: collision with root package name */
    public C0759f f7371i = new C0759f();

    /* renamed from: j  reason: collision with root package name */
    public C0759f f7372j = new C0759f();

    /* renamed from: k  reason: collision with root package name */
    public C0759f f7373k = new C0759f();

    /* renamed from: l  reason: collision with root package name */
    public C0759f f7374l = new C0759f();

    public static a a(Context context, int i2, int i3, C0756c cVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i2);
        if (i3 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i3);
        }
        TypedArray obtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(V0.a.f1771H);
        try {
            int i4 = obtainStyledAttributes.getInt(0, 0);
            int i5 = obtainStyledAttributes.getInt(3, i4);
            int i6 = obtainStyledAttributes.getInt(4, i4);
            int i7 = obtainStyledAttributes.getInt(2, i4);
            int i8 = obtainStyledAttributes.getInt(1, i4);
            C0756c d3 = d(obtainStyledAttributes, 5, cVar);
            C0756c d4 = d(obtainStyledAttributes, 8, d3);
            C0756c d5 = d(obtainStyledAttributes, 9, d3);
            C0756c d6 = d(obtainStyledAttributes, 7, d3);
            C0756c d7 = d(obtainStyledAttributes, 6, d3);
            a aVar = new a();
            C0757d a3 = C0762i.a(i5);
            aVar.f7375a = a3;
            float b3 = a.b(a3);
            if (b3 != -1.0f) {
                aVar.e(b3);
            }
            aVar.f7379e = d4;
            C0757d a4 = C0762i.a(i6);
            aVar.f7376b = a4;
            float b4 = a.b(a4);
            if (b4 != -1.0f) {
                aVar.f(b4);
            }
            aVar.f7380f = d5;
            C0757d a5 = C0762i.a(i7);
            aVar.f7377c = a5;
            float b5 = a.b(a5);
            if (b5 != -1.0f) {
                aVar.d(b5);
            }
            aVar.f7381g = d6;
            C0757d a6 = C0762i.a(i8);
            aVar.f7378d = a6;
            float b6 = a.b(a6);
            if (b6 != -1.0f) {
                aVar.c(b6);
            }
            aVar.h = d7;
            return aVar;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static a b(Context context, AttributeSet attributeSet, int i2, int i3) {
        return c(context, attributeSet, i2, i3, new C0754a((float) 0));
    }

    public static a c(Context context, AttributeSet attributeSet, int i2, int i3, C0756c cVar) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, V0.a.f1801z, i2, i3);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, cVar);
    }

    public static C0756c d(TypedArray typedArray, int i2, C0756c cVar) {
        TypedValue peekValue = typedArray.peekValue(i2);
        if (peekValue != null) {
            int i3 = peekValue.type;
            if (i3 == 5) {
                return new C0754a((float) TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i3 == 6) {
                return new C0763j(peekValue.getFraction(1.0f, 1.0f));
            }
        }
        return cVar;
    }

    public final boolean e(RectF rectF) {
        boolean z2;
        boolean z3;
        boolean z4;
        Class<C0759f> cls = C0759f.class;
        if (!this.f7374l.getClass().equals(cls) || !this.f7372j.getClass().equals(cls) || !this.f7371i.getClass().equals(cls) || !this.f7373k.getClass().equals(cls)) {
            z2 = false;
        } else {
            z2 = true;
        }
        float a3 = this.f7368e.a(rectF);
        if (this.f7369f.a(rectF) == a3 && this.h.a(rectF) == a3 && this.f7370g.a(rectF) == a3) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!(this.f7365b instanceof C0764k) || !(this.f7364a instanceof C0764k) || !(this.f7366c instanceof C0764k) || !(this.f7367d instanceof C0764k)) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z2 || !z3 || !z4) {
            return false;
        }
        return true;
    }

    public final C0765l f(float f2) {
        a aVar = new a(this);
        aVar.e(f2);
        aVar.f(f2);
        aVar.d(f2);
        aVar.c(f2);
        return aVar.a();
    }

    /* renamed from: w1.l$a */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public C0757d f7375a = new C0764k();

        /* renamed from: b  reason: collision with root package name */
        public C0757d f7376b = new C0764k();

        /* renamed from: c  reason: collision with root package name */
        public C0757d f7377c = new C0764k();

        /* renamed from: d  reason: collision with root package name */
        public C0757d f7378d = new C0764k();

        /* renamed from: e  reason: collision with root package name */
        public C0756c f7379e = new C0754a(0.0f);

        /* renamed from: f  reason: collision with root package name */
        public C0756c f7380f = new C0754a(0.0f);

        /* renamed from: g  reason: collision with root package name */
        public C0756c f7381g = new C0754a(0.0f);
        public C0756c h = new C0754a(0.0f);

        /* renamed from: i  reason: collision with root package name */
        public C0759f f7382i = new C0759f();

        /* renamed from: j  reason: collision with root package name */
        public final C0759f f7383j = new C0759f();

        /* renamed from: k  reason: collision with root package name */
        public final C0759f f7384k = new C0759f();

        /* renamed from: l  reason: collision with root package name */
        public final C0759f f7385l = new C0759f();

        public a() {
        }

        public static float b(C0757d dVar) {
            if (dVar instanceof C0764k) {
                return ((C0764k) dVar).f7362a;
            }
            if (dVar instanceof C0758e) {
                return ((C0758e) dVar).f7316a;
            }
            return -1.0f;
        }

        /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, w1.l] */
        public final C0765l a() {
            ? obj = new Object();
            obj.f7364a = this.f7375a;
            obj.f7365b = this.f7376b;
            obj.f7366c = this.f7377c;
            obj.f7367d = this.f7378d;
            obj.f7368e = this.f7379e;
            obj.f7369f = this.f7380f;
            obj.f7370g = this.f7381g;
            obj.h = this.h;
            obj.f7371i = this.f7382i;
            obj.f7372j = this.f7383j;
            obj.f7373k = this.f7384k;
            obj.f7374l = this.f7385l;
            return obj;
        }

        public final void c(float f2) {
            this.h = new C0754a(f2);
        }

        public final void d(float f2) {
            this.f7381g = new C0754a(f2);
        }

        public final void e(float f2) {
            this.f7379e = new C0754a(f2);
        }

        public final void f(float f2) {
            this.f7380f = new C0754a(f2);
        }

        public a(C0765l lVar) {
            this.f7375a = lVar.f7364a;
            this.f7376b = lVar.f7365b;
            this.f7377c = lVar.f7366c;
            this.f7378d = lVar.f7367d;
            this.f7379e = lVar.f7368e;
            this.f7380f = lVar.f7369f;
            this.f7381g = lVar.f7370g;
            this.h = lVar.h;
            this.f7382i = lVar.f7371i;
            this.f7383j = lVar.f7372j;
            this.f7384k = lVar.f7373k;
            this.f7385l = lVar.f7374l;
        }
    }
}
