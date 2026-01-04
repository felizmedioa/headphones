package i;

import L.e;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: i.g  reason: case insensitive filesystem */
public class C0477g extends p implements e {

    /* renamed from: p  reason: collision with root package name */
    public C0472b f5492p;

    /* renamed from: q  reason: collision with root package name */
    public C0476f f5493q;

    /* renamed from: r  reason: collision with root package name */
    public int f5494r;

    /* renamed from: s  reason: collision with root package name */
    public int f5495s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f5496t;

    public C0477g() {
        this((C0472b) null, (Resources) null);
    }

    public static C0477g h(Context context, Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
        String name = xmlResourceParser.getName();
        if (name.equals("animated-selector")) {
            C0477g gVar = new C0477g();
            gVar.inflate(context, resources, xmlResourceParser, attributeSet, theme);
            return gVar;
        }
        throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    public void addState(int[] iArr, Drawable drawable, int i2) {
        drawable.getClass();
        C0472b bVar = this.f5492p;
        int a3 = bVar.a(drawable);
        bVar.f5557I[a3] = iArr;
        bVar.f5485K.put(a3, Integer.valueOf(i2));
        onStateChange(getState());
    }

    public <T extends Drawable & Animatable> void addTransition(int i2, int i3, T t2, boolean z2) {
        t2.getClass();
        this.f5492p.g(i2, i3, t2, z2);
    }

    public final C0481k b() {
        return new C0472b(this.f5492p, this, (Resources) null);
    }

    public final void e(C0481k kVar) {
        super.e(kVar);
        if (kVar instanceof C0472b) {
            this.f5492p = (C0472b) kVar;
        }
    }

    public final o f() {
        return new C0472b(this.f5492p, this, (Resources) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:64:0x01ea, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void inflate(android.content.Context r17, android.content.res.Resources r18, org.xmlpull.v1.XmlPullParser r19, android.util.AttributeSet r20, android.content.res.Resources.Theme r21) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r21
            int[] r6 = j.C0485b.f5566a
            android.content.res.TypedArray r6 = J.b.h(r2, r5, r4, r6)
            r7 = 1
            boolean r8 = r6.getBoolean(r7, r7)
            r0.setVisible(r8, r7)
            i.b r8 = r0.f5492p
            int r9 = r8.f5510d
            int r10 = j.C0484a.b(r6)
            r9 = r9 | r10
            r8.f5510d = r9
            boolean r9 = r8.f5514i
            r10 = 2
            boolean r9 = r6.getBoolean(r10, r9)
            r8.setVariablePadding(r9)
            boolean r9 = r8.f5517l
            r11 = 3
            boolean r9 = r6.getBoolean(r11, r9)
            r8.setConstantSize(r9)
            int r9 = r8.f5531z
            r12 = 4
            int r9 = r6.getInt(r12, r9)
            r8.setEnterFadeDuration(r9)
            r9 = 5
            int r13 = r8.f5499A
            int r9 = r6.getInt(r9, r13)
            r8.setExitFadeDuration(r9)
            boolean r8 = r8.f5529x
            r9 = 0
            boolean r8 = r6.getBoolean(r9, r8)
            r0.setDither(r8)
            i.k r8 = r0.f5533a
            if (r2 == 0) goto L_0x0072
            r8.f5508b = r2
            android.util.DisplayMetrics r13 = r2.getDisplayMetrics()
            int r13 = r13.densityDpi
            if (r13 != 0) goto L_0x0067
            r13 = 160(0xa0, float:2.24E-43)
        L_0x0067:
            int r14 = r8.f5509c
            r8.f5509c = r13
            if (r14 == r13) goto L_0x0075
            r8.f5518m = r9
            r8.f5515j = r9
            goto L_0x0075
        L_0x0072:
            r8.getClass()
        L_0x0075:
            r6.recycle()
            int r6 = r3.getDepth()
            int r6 = r6 + r7
        L_0x007d:
            int r8 = r3.next()
            if (r8 == r7) goto L_0x01e3
            int r13 = r3.getDepth()
            if (r13 >= r6) goto L_0x008b
            if (r8 == r11) goto L_0x01e3
        L_0x008b:
            if (r8 == r10) goto L_0x008e
            goto L_0x007d
        L_0x008e:
            if (r13 <= r6) goto L_0x0091
            goto L_0x007d
        L_0x0091:
            java.lang.String r8 = r3.getName()
            java.lang.String r13 = "item"
            boolean r8 = r8.equals(r13)
            r13 = 0
            r14 = -1
            if (r8 == 0) goto L_0x012f
            int[] r8 = j.C0485b.f5567b
            android.content.res.TypedArray r8 = J.b.h(r2, r5, r4, r8)
            int r15 = r8.getResourceId(r9, r9)
            int r14 = r8.getResourceId(r7, r14)
            if (r14 <= 0) goto L_0x00b7
            n.b1 r13 = n.C0532b1.d()
            android.graphics.drawable.Drawable r13 = r13.f(r1, r14)
        L_0x00b7:
            r8.recycle()
            int[] r8 = i.p.g(r4)
            java.lang.String r14 = ": <item> tag requires a 'drawable' attribute or child tag defining a drawable"
            if (r13 != 0) goto L_0x00fe
        L_0x00c2:
            int r13 = r3.next()
            if (r13 != r12) goto L_0x00c9
            goto L_0x00c2
        L_0x00c9:
            if (r13 != r10) goto L_0x00e5
            java.lang.String r13 = r3.getName()
            java.lang.String r12 = "vector"
            boolean r12 = r13.equals(r12)
            if (r12 == 0) goto L_0x00e0
            r0.t r13 = new r0.t
            r13.<init>()
            r13.inflate(r2, r3, r4, r5)
            goto L_0x00fe
        L_0x00e0:
            android.graphics.drawable.Drawable r13 = j.C0484a.a(r18, r19, r20, r21)
            goto L_0x00fe
        L_0x00e5:
            org.xmlpull.v1.XmlPullParserException r1 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r3.getPositionDescription()
            r2.append(r3)
            r2.append(r14)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x00fe:
            if (r13 == 0) goto L_0x0116
            i.b r12 = r0.f5492p
            int r13 = r12.a(r13)
            int[][] r14 = r12.f5557I
            r14[r13] = r8
            s.m r8 = r12.f5485K
            java.lang.Integer r12 = java.lang.Integer.valueOf(r15)
            r8.put(r13, r12)
        L_0x0113:
            r12 = 4
            goto L_0x007d
        L_0x0116:
            org.xmlpull.v1.XmlPullParserException r1 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r3.getPositionDescription()
            r2.append(r3)
            r2.append(r14)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x012f:
            java.lang.String r8 = r3.getName()
            java.lang.String r12 = "transition"
            boolean r8 = r8.equals(r12)
            if (r8 == 0) goto L_0x0113
            int[] r8 = j.C0485b.f5568c
            android.content.res.TypedArray r8 = J.b.h(r2, r5, r4, r8)
            int r12 = r8.getResourceId(r10, r14)
            int r15 = r8.getResourceId(r7, r14)
            int r7 = r8.getResourceId(r9, r14)
            if (r7 <= 0) goto L_0x0157
            n.b1 r13 = n.C0532b1.d()
            android.graphics.drawable.Drawable r13 = r13.f(r1, r7)
        L_0x0157:
            boolean r7 = r8.getBoolean(r11, r9)
            r8.recycle()
            java.lang.String r8 = ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable"
            if (r13 != 0) goto L_0x01a0
        L_0x0162:
            int r13 = r3.next()
            r9 = 4
            if (r13 != r9) goto L_0x016b
            r9 = 0
            goto L_0x0162
        L_0x016b:
            if (r13 != r10) goto L_0x0187
            java.lang.String r13 = r3.getName()
            java.lang.String r9 = "animated-vector"
            boolean r9 = r13.equals(r9)
            if (r9 == 0) goto L_0x0182
            r0.i r13 = new r0.i
            r13.<init>(r1)
            r13.inflate(r2, r3, r4, r5)
            goto L_0x01a0
        L_0x0182:
            android.graphics.drawable.Drawable r13 = j.C0484a.a(r18, r19, r20, r21)
            goto L_0x01a0
        L_0x0187:
            org.xmlpull.v1.XmlPullParserException r1 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r3.getPositionDescription()
            r2.append(r3)
            r2.append(r8)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x01a0:
            if (r13 == 0) goto L_0x01ca
            if (r12 == r14) goto L_0x01af
            if (r15 == r14) goto L_0x01af
            i.b r8 = r0.f5492p
            r8.g(r12, r15, r13, r7)
            r7 = 1
            r9 = 0
            goto L_0x0113
        L_0x01af:
            org.xmlpull.v1.XmlPullParserException r1 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r3.getPositionDescription()
            r2.append(r3)
            java.lang.String r3 = ": <transition> tag requires 'fromId' & 'toId' attributes"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x01ca:
            org.xmlpull.v1.XmlPullParserException r1 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r3.getPositionDescription()
            r2.append(r3)
            r2.append(r8)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x01e3:
            int[] r1 = r0.getState()
            r0.onStateChange(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i.C0477g.inflate(android.content.Context, android.content.res.Resources, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.content.res.Resources$Theme):void");
    }

    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        C0476f fVar = this.f5493q;
        if (fVar != null) {
            fVar.stop();
            this.f5493q = null;
            d(this.f5494r);
            this.f5494r = -1;
            this.f5495s = -1;
        }
    }

    public final Drawable mutate() {
        if (!this.f5496t) {
            super.mutate();
            this.f5492p.e();
            this.f5496t = true;
        }
        return this;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0104, code lost:
        if (d(r3) != false) goto L_0x0106;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onStateChange(int[] r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            i.b r2 = r0.f5492p
            int r3 = r2.f(r1)
            if (r3 < 0) goto L_0x000d
            goto L_0x0013
        L_0x000d:
            int[] r3 = android.util.StateSet.WILD_CARD
            int r3 = r2.f(r3)
        L_0x0013:
            int r2 = r0.f5539g
            r4 = 0
            if (r3 == r2) goto L_0x0107
            i.f r5 = r0.f5493q
            r6 = 1
            if (r5 == 0) goto L_0x003d
            int r2 = r0.f5494r
            if (r3 != r2) goto L_0x0023
            goto L_0x0106
        L_0x0023:
            int r2 = r0.f5495s
            if (r3 != r2) goto L_0x0038
            boolean r2 = r5.a()
            if (r2 == 0) goto L_0x0038
            r5.reverse()
            int r2 = r0.f5495s
            r0.f5494r = r2
            r0.f5495s = r3
            goto L_0x0106
        L_0x0038:
            int r2 = r0.f5494r
            r5.stop()
        L_0x003d:
            r5 = 0
            r0.f5493q = r5
            r5 = -1
            r0.f5495s = r5
            r0.f5494r = r5
            i.b r5 = r0.f5492p
            if (r2 >= 0) goto L_0x004e
            r5.getClass()
            r7 = 0
            goto L_0x005e
        L_0x004e:
            s.m r7 = r5.f5485K
            java.lang.Integer r8 = java.lang.Integer.valueOf(r4)
            java.lang.Object r7 = r7.c(r2, r8)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
        L_0x005e:
            if (r3 >= 0) goto L_0x0062
            r8 = 0
            goto L_0x0072
        L_0x0062:
            s.m r8 = r5.f5485K
            java.lang.Integer r9 = java.lang.Integer.valueOf(r4)
            java.lang.Object r8 = r8.c(r3, r9)
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
        L_0x0072:
            if (r8 == 0) goto L_0x0100
            if (r7 != 0) goto L_0x0078
            goto L_0x0100
        L_0x0078:
            long r9 = (long) r7
            r7 = 32
            long r9 = r9 << r7
            long r7 = (long) r8
            long r7 = r7 | r9
            s.e r9 = r5.f5484J
            r10 = -1
            java.lang.Long r12 = java.lang.Long.valueOf(r10)
            java.lang.Object r9 = r9.c(r7, r12)
            java.lang.Long r9 = (java.lang.Long) r9
            long r12 = r9.longValue()
            int r9 = (int) r12
            if (r9 >= 0) goto L_0x0094
            goto L_0x0100
        L_0x0094:
            s.e r12 = r5.f5484J
            java.lang.Long r13 = java.lang.Long.valueOf(r10)
            java.lang.Object r12 = r12.c(r7, r13)
            java.lang.Long r12 = (java.lang.Long) r12
            long r12 = r12.longValue()
            r14 = 8589934592(0x200000000, double:4.243991582E-314)
            long r12 = r12 & r14
            r14 = 0
            int r16 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r16 == 0) goto L_0x00b2
            r12 = 1
            goto L_0x00b3
        L_0x00b2:
            r12 = 0
        L_0x00b3:
            r0.d(r9)
            android.graphics.drawable.Drawable r9 = r0.f5535c
            boolean r13 = r9 instanceof android.graphics.drawable.AnimationDrawable
            if (r13 == 0) goto L_0x00df
            s.e r5 = r5.f5484J
            java.lang.Long r10 = java.lang.Long.valueOf(r10)
            java.lang.Object r5 = r5.c(r7, r10)
            java.lang.Long r5 = (java.lang.Long) r5
            long r7 = r5.longValue()
            r10 = 4294967296(0x100000000, double:2.121995791E-314)
            long r7 = r7 & r10
            int r5 = (r7 > r14 ? 1 : (r7 == r14 ? 0 : -1))
            if (r5 == 0) goto L_0x00d7
            r4 = 1
        L_0x00d7:
            i.d r5 = new i.d
            android.graphics.drawable.AnimationDrawable r9 = (android.graphics.drawable.AnimationDrawable) r9
            r5.<init>(r9, r4, r12)
            goto L_0x00f6
        L_0x00df:
            boolean r5 = r9 instanceof r0.i
            if (r5 == 0) goto L_0x00eb
            i.c r5 = new i.c
            r0.i r9 = (r0.i) r9
            r5.<init>(r9)
            goto L_0x00f6
        L_0x00eb:
            boolean r5 = r9 instanceof android.graphics.drawable.Animatable
            if (r5 == 0) goto L_0x0100
            i.a r5 = new i.a
            android.graphics.drawable.Animatable r9 = (android.graphics.drawable.Animatable) r9
            r5.<init>(r9)
        L_0x00f6:
            r5.start()
            r0.f5493q = r5
            r0.f5495s = r2
            r0.f5494r = r3
            goto L_0x0106
        L_0x0100:
            boolean r2 = r0.d(r3)
            if (r2 == 0) goto L_0x0107
        L_0x0106:
            r4 = 1
        L_0x0107:
            android.graphics.drawable.Drawable r2 = r0.f5535c
            if (r2 == 0) goto L_0x0111
            boolean r1 = r2.setState(r1)
            r1 = r1 | r4
            return r1
        L_0x0111:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: i.C0477g.onStateChange(int[]):boolean");
    }

    public final boolean setVisible(boolean z2, boolean z3) {
        boolean visible = super.setVisible(z2, z3);
        C0476f fVar = this.f5493q;
        if (fVar != null && (visible || z3)) {
            if (z2) {
                fVar.start();
                return visible;
            }
            jumpToCurrentState();
        }
        return visible;
    }

    public C0477g(C0472b bVar, Resources resources) {
        this.f5494r = -1;
        this.f5495s = -1;
        e(new C0472b(bVar, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }
}
