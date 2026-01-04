package P0;

import H0.C0103f;
import H0.C0111n;
import H0.C0116t;
import J0.e;
import L0.g;
import S0.c;
import T0.d;
import T0.s;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.i;
import x0.C0789g;
import x0.C0792j;
import x0.k;
import x0.o;
import z0.q;

public abstract class a implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    public int f1384a;

    /* renamed from: b  reason: collision with root package name */
    public q f1385b = q.f8006c;

    /* renamed from: c  reason: collision with root package name */
    public i f1386c = i.f4186c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1387d = true;

    /* renamed from: e  reason: collision with root package name */
    public int f1388e = -1;

    /* renamed from: f  reason: collision with root package name */
    public int f1389f = -1;

    /* renamed from: g  reason: collision with root package name */
    public C0789g f1390g = c.f1688b;
    public boolean h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f1391i = true;

    /* renamed from: j  reason: collision with root package name */
    public k f1392j = new k();

    /* renamed from: k  reason: collision with root package name */
    public d f1393k = new d();

    /* renamed from: l  reason: collision with root package name */
    public Class f1394l = Object.class;

    /* renamed from: m  reason: collision with root package name */
    public boolean f1395m;

    /* renamed from: n  reason: collision with root package name */
    public Resources.Theme f1396n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f1397o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f1398p = true;

    /* renamed from: q  reason: collision with root package name */
    public boolean f1399q;

    public static boolean f(int i2, int i3) {
        if ((i2 & i3) != 0) {
            return true;
        }
        return false;
    }

    public a a(a aVar) {
        if (this.f1397o) {
            return clone().a(aVar);
        }
        int i2 = aVar.f1384a;
        if (f(aVar.f1384a, 1048576)) {
            this.f1399q = aVar.f1399q;
        }
        if (f(aVar.f1384a, 4)) {
            this.f1385b = aVar.f1385b;
        }
        if (f(aVar.f1384a, 8)) {
            this.f1386c = aVar.f1386c;
        }
        if (f(aVar.f1384a, 16)) {
            this.f1384a &= -33;
        }
        if (f(aVar.f1384a, 32)) {
            this.f1384a &= -17;
        }
        if (f(aVar.f1384a, 64)) {
            this.f1384a &= -129;
        }
        if (f(aVar.f1384a, 128)) {
            this.f1384a &= -65;
        }
        if (f(aVar.f1384a, 256)) {
            this.f1387d = aVar.f1387d;
        }
        if (f(aVar.f1384a, 512)) {
            this.f1389f = aVar.f1389f;
            this.f1388e = aVar.f1388e;
        }
        if (f(aVar.f1384a, 1024)) {
            this.f1390g = aVar.f1390g;
        }
        if (f(aVar.f1384a, 4096)) {
            this.f1394l = aVar.f1394l;
        }
        if (f(aVar.f1384a, 8192)) {
            this.f1384a &= -16385;
        }
        if (f(aVar.f1384a, 16384)) {
            this.f1384a &= -8193;
        }
        if (f(aVar.f1384a, 32768)) {
            this.f1396n = aVar.f1396n;
        }
        if (f(aVar.f1384a, 65536)) {
            this.f1391i = aVar.f1391i;
        }
        if (f(aVar.f1384a, 131072)) {
            this.h = aVar.h;
        }
        if (f(aVar.f1384a, 2048)) {
            this.f1393k.putAll(aVar.f1393k);
            this.f1398p = aVar.f1398p;
        }
        if (!this.f1391i) {
            this.f1393k.clear();
            int i3 = this.f1384a;
            this.h = false;
            this.f1384a = i3 & -133121;
            this.f1398p = true;
        }
        this.f1384a |= aVar.f1384a;
        this.f1392j.putAll(aVar.f1392j);
        k();
        return this;
    }

    /* renamed from: b */
    public a clone() {
        try {
            a aVar = (a) super.clone();
            k kVar = new k();
            aVar.f1392j = kVar;
            kVar.putAll(this.f1392j);
            d dVar = new d();
            aVar.f1393k = dVar;
            dVar.putAll(this.f1393k);
            aVar.f1395m = false;
            aVar.f1397o = false;
            return aVar;
        } catch (CloneNotSupportedException e2) {
            throw new RuntimeException(e2);
        }
    }

    public final a c(Class cls) {
        if (this.f1397o) {
            return clone().c(cls);
        }
        this.f1394l = cls;
        this.f1384a |= 4096;
        k();
        return this;
    }

    public final a d(q qVar) {
        if (this.f1397o) {
            return clone().d(qVar);
        }
        T0.q.b(qVar, "Argument must not be null");
        this.f1385b = qVar;
        this.f1384a |= 4;
        k();
        return this;
    }

    public final boolean e(a aVar) {
        aVar.getClass();
        if (Float.compare(1.0f, 1.0f) != 0) {
            return false;
        }
        char[] cArr = s.f1748a;
        if (this.f1387d != aVar.f1387d || this.f1388e != aVar.f1388e || this.f1389f != aVar.f1389f || this.h != aVar.h || this.f1391i != aVar.f1391i || !this.f1385b.equals(aVar.f1385b) || this.f1386c != aVar.f1386c || !this.f1392j.equals(aVar.f1392j) || !this.f1393k.equals(aVar.f1393k) || !this.f1394l.equals(aVar.f1394l) || !s.a(this.f1390g, aVar.f1390g) || !s.a(this.f1396n, aVar.f1396n)) {
            return false;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return e((a) obj);
        }
        return false;
    }

    public final a g(C0111n nVar, C0103f fVar) {
        if (this.f1397o) {
            return clone().g(nVar, fVar);
        }
        C0792j jVar = C0111n.f1074f;
        T0.q.b(nVar, "Argument must not be null");
        l(jVar, nVar);
        return q(fVar, false);
    }

    public final a h(int i2, int i3) {
        if (this.f1397o) {
            return clone().h(i2, i3);
        }
        this.f1389f = i2;
        this.f1388e = i3;
        this.f1384a |= 512;
        k();
        return this;
    }

    public int hashCode() {
        char[] cArr = s.f1748a;
        return s.g(s.g(s.g(s.g(s.g(s.g(s.g(s.f(0, s.f(0, s.f(this.f1391i ? 1 : 0, s.f(this.h ? 1 : 0, s.f(this.f1389f, s.f(this.f1388e, s.f(this.f1387d ? 1 : 0, s.g(s.f(0, s.g(s.f(0, s.g(s.f(0, s.f(Float.floatToIntBits(1.0f), 17)), (Object) null)), (Object) null)), (Object) null)))))))), this.f1385b), this.f1386c), this.f1392j), this.f1393k), this.f1394l), this.f1390g), this.f1396n);
    }

    public final a i() {
        i iVar = i.f4187d;
        if (this.f1397o) {
            return clone().i();
        }
        this.f1386c = iVar;
        this.f1384a |= 8;
        k();
        return this;
    }

    public final a j(C0792j jVar) {
        if (this.f1397o) {
            return clone().j(jVar);
        }
        this.f1392j.f7596b.remove(jVar);
        k();
        return this;
    }

    public final void k() {
        if (this.f1395m) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
    }

    public final a l(C0792j jVar, Object obj) {
        if (this.f1397o) {
            return clone().l(jVar, obj);
        }
        T0.q.a(jVar);
        T0.q.a(obj);
        this.f1392j.f7596b.put(jVar, obj);
        k();
        return this;
    }

    public final a m(C0789g gVar) {
        if (this.f1397o) {
            return clone().m(gVar);
        }
        this.f1390g = gVar;
        this.f1384a |= 1024;
        k();
        return this;
    }

    public final a n() {
        if (this.f1397o) {
            return clone().n();
        }
        this.f1387d = false;
        this.f1384a |= 256;
        k();
        return this;
    }

    public final a o(Resources.Theme theme) {
        if (this.f1397o) {
            return clone().o(theme);
        }
        this.f1396n = theme;
        if (theme != null) {
            this.f1384a |= 32768;
            return l(e.f1180b, theme);
        }
        this.f1384a &= -32769;
        return j(e.f1180b);
    }

    public final a p(Class cls, o oVar, boolean z2) {
        if (this.f1397o) {
            return clone().p(cls, oVar, z2);
        }
        T0.q.a(oVar);
        this.f1393k.put(cls, oVar);
        int i2 = this.f1384a;
        this.f1391i = true;
        this.f1384a = 67584 | i2;
        this.f1398p = false;
        if (z2) {
            this.f1384a = i2 | 198656;
            this.h = true;
        }
        k();
        return this;
    }

    public final a q(o oVar, boolean z2) {
        if (this.f1397o) {
            return clone().q(oVar, z2);
        }
        C0116t tVar = new C0116t(oVar, z2);
        p(Bitmap.class, oVar, z2);
        p(Drawable.class, tVar, z2);
        p(BitmapDrawable.class, tVar, z2);
        p(L0.d.class, new g(oVar), z2);
        k();
        return this;
    }

    public final a r() {
        if (this.f1397o) {
            return clone().r();
        }
        this.f1399q = true;
        this.f1384a |= 1048576;
        k();
        return this;
    }
}
