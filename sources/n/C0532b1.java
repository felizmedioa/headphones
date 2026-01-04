package n;

import L.c;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.TypedValue;
import com.syrstore.buds3prosamsung.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import r0.t;
import s.C0702e;
import s.C0703f;
import s.C0709l;
import s.C0710m;

/* renamed from: n.b1  reason: case insensitive filesystem */
public final class C0532b1 {
    public static final PorterDuff.Mode h = PorterDuff.Mode.SRC_IN;

    /* renamed from: i  reason: collision with root package name */
    public static C0532b1 f6110i;

    /* renamed from: j  reason: collision with root package name */
    public static final a f6111j = new a(6);

    /* renamed from: a  reason: collision with root package name */
    public WeakHashMap f6112a;

    /* renamed from: b  reason: collision with root package name */
    public C0709l f6113b;

    /* renamed from: c  reason: collision with root package name */
    public C0710m f6114c;

    /* renamed from: d  reason: collision with root package name */
    public final WeakHashMap f6115d = new WeakHashMap(0);

    /* renamed from: e  reason: collision with root package name */
    public TypedValue f6116e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f6117f;

    /* renamed from: g  reason: collision with root package name */
    public C0538d1 f6118g;

    /* renamed from: n.b1$a */
    public static class a extends C0703f {
        public a(int i2) {
            super(i2);
        }
    }

    public static synchronized C0532b1 d() {
        C0532b1 b1Var;
        synchronized (C0532b1.class) {
            try {
                if (f6110i == null) {
                    C0532b1 b1Var2 = new C0532b1();
                    f6110i = b1Var2;
                    j(b1Var2);
                }
                b1Var = f6110i;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return b1Var;
    }

    public static synchronized PorterDuffColorFilter h(int i2, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        synchronized (C0532b1.class) {
            a aVar = f6111j;
            aVar.getClass();
            int i3 = (31 + i2) * 31;
            porterDuffColorFilter = (PorterDuffColorFilter) aVar.a(Integer.valueOf(mode.hashCode() + i3));
            if (porterDuffColorFilter == null) {
                porterDuffColorFilter = new PorterDuffColorFilter(i2, mode);
                PorterDuffColorFilter porterDuffColorFilter2 = (PorterDuffColorFilter) aVar.b(Integer.valueOf(mode.hashCode() + i3), porterDuffColorFilter);
            }
        }
        return porterDuffColorFilter;
    }

    public static void j(C0532b1 b1Var) {
        if (Build.VERSION.SDK_INT < 24) {
            b1Var.a("vector", new C0535c1(3));
            b1Var.a("animated-vector", new C0535c1(2));
            b1Var.a("animated-selector", new C0535c1(1));
            b1Var.a("drawable", new C0535c1(0));
        }
    }

    public final void a(String str, C0535c1 c1Var) {
        if (this.f6113b == null) {
            this.f6113b = new C0709l();
        }
        this.f6113b.put(str, c1Var);
    }

    public final synchronized void b(Context context, long j2, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                C0702e eVar = (C0702e) this.f6115d.get(context);
                if (eVar == null) {
                    eVar = new C0702e();
                    this.f6115d.put(context, eVar);
                }
                eVar.put(j2, new WeakReference(constantState));
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final Drawable c(Context context, int i2) {
        if (this.f6116e == null) {
            this.f6116e = new TypedValue();
        }
        TypedValue typedValue = this.f6116e;
        context.getResources().getValue(i2, typedValue, true);
        long j2 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        Drawable e2 = e(context, j2);
        if (e2 != null) {
            return e2;
        }
        LayerDrawable layerDrawable = null;
        if (this.f6118g != null) {
            if (i2 == R.drawable.abc_cab_background_top_material) {
                layerDrawable = new LayerDrawable(new Drawable[]{f(context, R.drawable.abc_cab_background_internal_bg), f(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            } else if (i2 == R.drawable.abc_ratingbar_material) {
                layerDrawable = C0590x.c(this, context, R.dimen.abc_star_big);
            } else if (i2 == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawable = C0590x.c(this, context, R.dimen.abc_star_medium);
            } else if (i2 == R.drawable.abc_ratingbar_small_material) {
                layerDrawable = C0590x.c(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawable != null) {
            layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
            b(context, j2, layerDrawable);
        }
        return layerDrawable;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x002e, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized android.graphics.drawable.Drawable e(android.content.Context r4, long r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.WeakHashMap r0 = r3.f6115d     // Catch:{ all -> 0x0028 }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ all -> 0x0028 }
            s.e r0 = (s.C0702e) r0     // Catch:{ all -> 0x0028 }
            r1 = 0
            if (r0 != 0) goto L_0x000e
            monitor-exit(r3)
            return r1
        L_0x000e:
            java.lang.Object r2 = r0.c(r5, r1)     // Catch:{ all -> 0x0028 }
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2     // Catch:{ all -> 0x0028 }
            if (r2 == 0) goto L_0x002d
            java.lang.Object r2 = r2.get()     // Catch:{ all -> 0x0028 }
            android.graphics.drawable.Drawable$ConstantState r2 = (android.graphics.drawable.Drawable.ConstantState) r2     // Catch:{ all -> 0x0028 }
            if (r2 == 0) goto L_0x002a
            android.content.res.Resources r4 = r4.getResources()     // Catch:{ all -> 0x0028 }
            android.graphics.drawable.Drawable r4 = r2.newDrawable(r4)     // Catch:{ all -> 0x0028 }
            monitor-exit(r3)
            return r4
        L_0x0028:
            r4 = move-exception
            goto L_0x002f
        L_0x002a:
            r0.remove(r5)     // Catch:{ all -> 0x0028 }
        L_0x002d:
            monitor-exit(r3)
            return r1
        L_0x002f:
            monitor-exit(r3)     // Catch:{ all -> 0x0028 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: n.C0532b1.e(android.content.Context, long):android.graphics.drawable.Drawable");
    }

    public final synchronized Drawable f(Context context, int i2) {
        return g(context, i2, false);
    }

    public final synchronized Drawable g(Context context, int i2, boolean z2) {
        Drawable k2;
        try {
            if (!this.f6117f) {
                this.f6117f = true;
                Drawable f2 = f(context, R.drawable.abc_vector_test);
                if (f2 == null || (!(f2 instanceof t) && !"android.graphics.drawable.VectorDrawable".equals(f2.getClass().getName()))) {
                    this.f6117f = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            k2 = k(context, i2);
            if (k2 == null) {
                k2 = c(context, i2);
            }
            if (k2 == null) {
                k2 = I.a.b(context, i2);
            }
            if (k2 != null) {
                k2 = l(context, i2, z2, k2);
            }
            if (k2 != null) {
                C0595z0.a(k2);
            }
        } catch (Throwable th) {
            throw th;
        }
        return k2;
    }

    public final synchronized ColorStateList i(Context context, int i2) {
        ColorStateList colorStateList;
        C0710m mVar;
        WeakHashMap weakHashMap = this.f6112a;
        ColorStateList colorStateList2 = null;
        if (weakHashMap == null || (mVar = (C0710m) weakHashMap.get(context)) == null) {
            colorStateList = null;
        } else {
            colorStateList = (ColorStateList) mVar.c(i2, (Integer) null);
        }
        if (colorStateList == null) {
            C0538d1 d1Var = this.f6118g;
            if (d1Var != null) {
                colorStateList2 = ((C0590x) d1Var).d(context, i2);
            }
            if (colorStateList2 != null) {
                if (this.f6112a == null) {
                    this.f6112a = new WeakHashMap();
                }
                C0710m mVar2 = (C0710m) this.f6112a.get(context);
                if (mVar2 == null) {
                    mVar2 = new C0710m();
                    this.f6112a.put(context, mVar2);
                }
                mVar2.append(i2, colorStateList2);
            }
            colorStateList = colorStateList2;
        }
        return colorStateList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0025, code lost:
        if (r11.f6113b.getOrDefault(r0, (java.lang.Object) null) != null) goto L_0x0030;
     */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x007a A[Catch:{ Exception -> 0x0096 }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00a3 A[Catch:{ Exception -> 0x0096 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.drawable.Drawable k(android.content.Context r12, int r13) {
        /*
            r11 = this;
            s.l r0 = r11.f6113b
            r1 = 0
            if (r0 == 0) goto L_0x00ba
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x00ba
            s.m r0 = r11.f6114c
            java.lang.String r2 = "appcompat_skip_skip"
            if (r0 == 0) goto L_0x0029
            java.lang.Object r0 = r0.c(r13, r1)
            java.lang.String r0 = (java.lang.String) r0
            boolean r3 = r2.equals(r0)
            if (r3 != 0) goto L_0x00ba
            if (r0 == 0) goto L_0x0030
            s.l r3 = r11.f6113b
            java.lang.Object r0 = r3.getOrDefault(r0, r1)
            if (r0 != 0) goto L_0x0030
            goto L_0x00ba
        L_0x0029:
            s.m r0 = new s.m
            r0.<init>()
            r11.f6114c = r0
        L_0x0030:
            android.util.TypedValue r0 = r11.f6116e
            if (r0 != 0) goto L_0x003b
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            r11.f6116e = r0
        L_0x003b:
            android.util.TypedValue r0 = r11.f6116e
            android.content.res.Resources r3 = r12.getResources()
            r4 = 1
            r3.getValue(r13, r0, r4)
            int r5 = r0.assetCookie
            long r5 = (long) r5
            r7 = 32
            long r5 = r5 << r7
            int r7 = r0.data
            long r7 = (long) r7
            long r5 = r5 | r7
            android.graphics.drawable.Drawable r7 = r11.e(r12, r5)
            if (r7 == 0) goto L_0x0056
            return r7
        L_0x0056:
            java.lang.CharSequence r8 = r0.string
            if (r8 == 0) goto L_0x00b2
            java.lang.String r8 = r8.toString()
            java.lang.String r9 = ".xml"
            boolean r8 = r8.endsWith(r9)
            if (r8 == 0) goto L_0x00b2
            android.content.res.XmlResourceParser r3 = r3.getXml(r13)     // Catch:{ Exception -> 0x0096 }
            android.util.AttributeSet r8 = android.util.Xml.asAttributeSet(r3)     // Catch:{ Exception -> 0x0096 }
        L_0x006e:
            int r9 = r3.next()     // Catch:{ Exception -> 0x0096 }
            r10 = 2
            if (r9 == r10) goto L_0x0078
            if (r9 == r4) goto L_0x0078
            goto L_0x006e
        L_0x0078:
            if (r9 != r10) goto L_0x00a3
            java.lang.String r4 = r3.getName()     // Catch:{ Exception -> 0x0096 }
            s.m r9 = r11.f6114c     // Catch:{ Exception -> 0x0096 }
            r9.append(r13, r4)     // Catch:{ Exception -> 0x0096 }
            s.l r9 = r11.f6113b     // Catch:{ Exception -> 0x0096 }
            java.lang.Object r1 = r9.getOrDefault(r4, r1)     // Catch:{ Exception -> 0x0096 }
            n.c1 r1 = (n.C0535c1) r1     // Catch:{ Exception -> 0x0096 }
            if (r1 == 0) goto L_0x0098
            android.content.res.Resources$Theme r4 = r12.getTheme()     // Catch:{ Exception -> 0x0096 }
            android.graphics.drawable.Drawable r7 = r1.a(r12, r3, r8, r4)     // Catch:{ Exception -> 0x0096 }
            goto L_0x0098
        L_0x0096:
            r12 = move-exception
            goto L_0x00ab
        L_0x0098:
            if (r7 == 0) goto L_0x00b2
            int r0 = r0.changingConfigurations     // Catch:{ Exception -> 0x0096 }
            r7.setChangingConfigurations(r0)     // Catch:{ Exception -> 0x0096 }
            r11.b(r12, r5, r7)     // Catch:{ Exception -> 0x0096 }
            goto L_0x00b2
        L_0x00a3:
            org.xmlpull.v1.XmlPullParserException r12 = new org.xmlpull.v1.XmlPullParserException     // Catch:{ Exception -> 0x0096 }
            java.lang.String r0 = "No start tag found"
            r12.<init>(r0)     // Catch:{ Exception -> 0x0096 }
            throw r12     // Catch:{ Exception -> 0x0096 }
        L_0x00ab:
            java.lang.String r0 = "ResourceManagerInternal"
            java.lang.String r1 = "Exception while inflating drawable"
            android.util.Log.e(r0, r1, r12)
        L_0x00b2:
            if (r7 != 0) goto L_0x00b9
            s.m r12 = r11.f6114c
            r12.append(r13, r2)
        L_0x00b9:
            return r7
        L_0x00ba:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: n.C0532b1.k(android.content.Context, int):android.graphics.drawable.Drawable");
    }

    public final Drawable l(Context context, int i2, boolean z2, Drawable drawable) {
        ColorStateList i3 = i(context, i2);
        PorterDuff.Mode mode = null;
        if (i3 != null) {
            Drawable d3 = c.d(drawable.mutate());
            c.setTintList(d3, i3);
            if (this.f6118g != null && i2 == R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                c.setTintMode(d3, mode);
            }
            return d3;
        }
        if (this.f6118g != null) {
            if (i2 == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId = layerDrawable.findDrawableByLayerId(16908288);
                int b3 = w1.b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = C0592y.f6261b;
                C0590x.e(findDrawableByLayerId, b3, mode2);
                C0590x.e(layerDrawable.findDrawableByLayerId(16908303), w1.b(context, R.attr.colorControlNormal), mode2);
                C0590x.e(layerDrawable.findDrawableByLayerId(16908301), w1.b(context, R.attr.colorControlActivated), mode2);
                return drawable;
            } else if (i2 == R.drawable.abc_ratingbar_material || i2 == R.drawable.abc_ratingbar_indicator_material || i2 == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(16908288);
                int a3 = w1.a(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = C0592y.f6261b;
                C0590x.e(findDrawableByLayerId2, a3, mode3);
                C0590x.e(layerDrawable2.findDrawableByLayerId(16908303), w1.b(context, R.attr.colorControlActivated), mode3);
                C0590x.e(layerDrawable2.findDrawableByLayerId(16908301), w1.b(context, R.attr.colorControlActivated), mode3);
                return drawable;
            }
        }
        if (m(context, i2, drawable) || !z2) {
            return drawable;
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0055  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean m(android.content.Context r7, int r8, android.graphics.drawable.Drawable r9) {
        /*
            r6 = this;
            n.d1 r0 = r6.f6118g
            r1 = 0
            if (r0 == 0) goto L_0x006a
            n.x r0 = (n.C0590x) r0
            android.graphics.PorterDuff$Mode r2 = n.C0592y.f6261b
            int[] r3 = r0.f6248a
            boolean r3 = n.C0590x.a(r3, r8)
            r4 = 1
            r5 = -1
            if (r3 == 0) goto L_0x0019
            r8 = 2130903289(0x7f0300f9, float:1.7413392E38)
        L_0x0016:
            r0 = -1
        L_0x0017:
            r3 = 1
            goto L_0x0053
        L_0x0019:
            int[] r3 = r0.f6250c
            boolean r3 = n.C0590x.a(r3, r8)
            if (r3 == 0) goto L_0x0025
            r8 = 2130903287(0x7f0300f7, float:1.7413388E38)
            goto L_0x0016
        L_0x0025:
            int[] r0 = r0.f6251d
            boolean r0 = n.C0590x.a(r0, r8)
            r3 = 16842801(0x1010031, float:2.3693695E-38)
            if (r0 == 0) goto L_0x0036
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.MULTIPLY
        L_0x0032:
            r8 = 16842801(0x1010031, float:2.3693695E-38)
            goto L_0x0016
        L_0x0036:
            r0 = 2131165262(0x7f07004e, float:1.7944736E38)
            if (r8 != r0) goto L_0x004a
            r8 = 1109603123(0x42233333, float:40.8)
            int r8 = java.lang.Math.round(r8)
            r0 = 16842800(0x1010030, float:2.3693693E-38)
            r0 = r8
            r8 = 16842800(0x1010030, float:2.3693693E-38)
            goto L_0x0017
        L_0x004a:
            r0 = 2131165244(0x7f07003c, float:1.79447E38)
            if (r8 != r0) goto L_0x0050
            goto L_0x0032
        L_0x0050:
            r8 = 0
            r0 = -1
            r3 = 0
        L_0x0053:
            if (r3 == 0) goto L_0x006a
            android.graphics.drawable.Drawable r9 = r9.mutate()
            int r7 = n.w1.b(r7, r8)
            android.graphics.PorterDuffColorFilter r7 = n.C0592y.c(r7, r2)
            r9.setColorFilter(r7)
            if (r0 == r5) goto L_0x0069
            r9.setAlpha(r0)
        L_0x0069:
            return r4
        L_0x006a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: n.C0532b1.m(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
    }

    public synchronized void onConfigurationChanged(Context context) {
        C0702e eVar = (C0702e) this.f6115d.get(context);
        if (eVar != null) {
            eVar.clear();
        }
    }

    public synchronized void setHooks(C0538d1 d1Var) {
        this.f6118g = d1Var;
    }
}
