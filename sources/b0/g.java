package B0;

import G0.c;
import J0.a;
import P.b;
import P.l;
import P.p;
import S.S;
import S.Y0;
import android.animation.Animator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.ImageDecoder;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.Spannable;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.emoji2.text.C0246k;
import androidx.emoji2.text.I;
import androidx.emoji2.text.J;
import androidx.emoji2.text.L;
import androidx.emoji2.text.w;
import androidx.fragment.app.D;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.C0309y;
import com.bumptech.glide.d;
import com.bumptech.glide.manager.o;
import com.bumptech.glide.manager.q;
import com.google.android.material.datepicker.C0375c;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.syrstore.buds3prosamsung.R;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import m0.r;
import m0.s;
import n1.e;
import n1.j;
import o1.K;
import s1.C0716c;
import x0.k;

public final class g implements i, w, q, j, S {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f261a;

    /* renamed from: b  reason: collision with root package name */
    public Object f262b;

    /* renamed from: c  reason: collision with root package name */
    public Object f263c;

    public /* synthetic */ g(int i2, Object obj, Object obj2) {
        this.f261a = i2;
        this.f262b = obj;
        this.f263c = obj2;
    }

    public static a j(ImageDecoder.Source source, int i2, int i3, k kVar) {
        Drawable i4 = ImageDecoder.decodeDrawable(source, new c(i2, i3, kVar));
        if (G0.a.x(i4)) {
            return new a(G0.a.h(i4));
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + i4);
    }

    public Object a() {
        return (L) this.f262b;
    }

    public int b() {
        int i2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) this.f263c;
        boolean z2 = extendedFloatingActionButton.getParent() instanceof View;
        e eVar = (e) this.f262b;
        if (!z2) {
            return eVar.b();
        }
        View view = (View) extendedFloatingActionButton.getParent();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null && layoutParams.width == -2) {
            return eVar.b();
        }
        int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
        if (!(extendedFloatingActionButton.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) extendedFloatingActionButton.getLayoutParams()) == null) {
            i2 = 0;
        } else {
            i2 = marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
        }
        return (view.getWidth() - i2) - paddingRight;
    }

    public int c() {
        int i2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) this.f263c;
        int i3 = extendedFloatingActionButton.f4656H;
        ExtendedFloatingActionButton extendedFloatingActionButton2 = ((e) this.f262b).f6301b;
        if (i3 == -1) {
            if (!(extendedFloatingActionButton.getParent() instanceof View)) {
                return extendedFloatingActionButton2.getMeasuredHeight();
            }
            View view = (View) extendedFloatingActionButton.getParent();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null && layoutParams.height == -2) {
                return extendedFloatingActionButton2.getMeasuredHeight();
            }
            int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
            if (!(extendedFloatingActionButton.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) extendedFloatingActionButton.getLayoutParams()) == null) {
                i2 = 0;
            } else {
                i2 = marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            }
            return (view.getHeight() - i2) - paddingBottom;
        } else if (i3 == 0 || i3 == -2) {
            return extendedFloatingActionButton2.getMeasuredHeight();
        } else {
            return i3;
        }
    }

    public int d() {
        return ((ExtendedFloatingActionButton) this.f263c).f4649A;
    }

    public boolean e(CharSequence charSequence, int i2, int i3, I i4) {
        boolean z2;
        Spannable spannable;
        if ((i4.f2995c & 4) > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            return true;
        }
        if (((L) this.f262b) == null) {
            if (charSequence instanceof Spannable) {
                spannable = (Spannable) charSequence;
            } else {
                spannable = new SpannableString(charSequence);
            }
            this.f262b = new L(spannable);
        }
        ((C0246k) this.f263c).getClass();
        ((L) this.f262b).setSpan(new J(i4), i2, i3, 33);
        return true;
    }

    public int f() {
        return ((ExtendedFloatingActionButton) this.f263c).f4663z;
    }

    public ViewGroup.LayoutParams g() {
        int i2 = ((ExtendedFloatingActionButton) this.f263c).f4656H;
        if (i2 == 0) {
            i2 = -2;
        }
        return new ViewGroup.LayoutParams(-1, i2);
    }

    public File h() {
        switch (this.f261a) {
            case 1:
                return new File((String) this.f262b, (String) this.f263c);
            default:
                File cacheDir = ((Context) this.f262b).getCacheDir();
                if (cacheDir == null) {
                    return null;
                }
                String str = (String) this.f263c;
                if (str != null) {
                    return new File(cacheDir, str);
                }
                return cacheDir;
        }
    }

    public Y0 i(View view, Y0 y02) {
        return ((K) this.f262b).h(view, y02, new o1.L((o1.L) this.f263c));
    }

    public Set k() {
        HashSet hashSet = new HashSet();
        m((FragmentManager) this.f262b, hashSet);
        return hashSet;
    }

    public View l(int i2, int i3, int i4, int i5) {
        int i6;
        s sVar = (s) this.f262b;
        int c3 = sVar.c();
        int b3 = sVar.b();
        if (i3 > i2) {
            i6 = 1;
        } else {
            i6 = -1;
        }
        View view = null;
        while (i2 != i3) {
            View a3 = sVar.a(i2);
            int e2 = sVar.e(a3);
            int d3 = sVar.d(a3);
            r rVar = (r) this.f263c;
            rVar.f5917b = c3;
            rVar.f5918c = b3;
            rVar.f5919d = e2;
            rVar.f5920e = d3;
            if (i4 != 0) {
                rVar.f5916a = i4;
                if (rVar.a()) {
                    return a3;
                }
            }
            if (i5 != 0) {
                rVar.f5916a = i5;
                if (rVar.a()) {
                    view = a3;
                }
            }
            i2 += i6;
        }
        return view;
    }

    public void m(FragmentManager fragmentManager, HashSet hashSet) {
        List f2 = fragmentManager.f3160c.f();
        int size = f2.size();
        for (int i2 = 0; i2 < size; i2++) {
            D d3 = (D) f2.get(i2);
            m(d3.d(), hashSet);
            C0309y yVar = d3.f3090R;
            g gVar = (g) this.f263c;
            gVar.getClass();
            T0.s.assertMainThread();
            com.bumptech.glide.r rVar = (com.bumptech.glide.r) ((HashMap) gVar.f262b).get(yVar);
            if (rVar != null) {
                hashSet.add(rVar);
            }
        }
    }

    public boolean n(View view) {
        s sVar = (s) this.f262b;
        int c3 = sVar.c();
        int b3 = sVar.b();
        int e2 = sVar.e(view);
        int d3 = sVar.d(view);
        r rVar = (r) this.f263c;
        rVar.f5917b = c3;
        rVar.f5918c = b3;
        rVar.f5919d = e2;
        rVar.f5920e = d3;
        rVar.f5916a = 24579;
        return rVar.a();
    }

    public void o(l lVar) {
        int i2 = lVar.f1366b;
        Handler handler = (Handler) this.f263c;
        p pVar = (p) this.f262b;
        if (i2 == 0) {
            handler.post(new P.a(pVar, lVar.f1365a));
        } else {
            handler.post(new b(pVar, i2));
        }
    }

    public void p(String str) {
        e eVar;
        synchronized (this) {
            try {
                Object obj = ((HashMap) this.f262b).get(str);
                T0.q.b(obj, "Argument must not be null");
                eVar = (e) obj;
                int i2 = eVar.f259b;
                if (i2 >= 1) {
                    int i3 = i2 - 1;
                    eVar.f259b = i3;
                    if (i3 == 0) {
                        e eVar2 = (e) ((HashMap) this.f262b).remove(str);
                        if (eVar2.equals(eVar)) {
                            ((f) this.f263c).b(eVar2);
                        } else {
                            throw new IllegalStateException("Removed the wrong lock, expected to remove: " + eVar + ", but actually removed: " + eVar2 + ", safeKey: " + str);
                        }
                    }
                } else {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + eVar.f259b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        eVar.f258a.unlock();
    }

    public /* synthetic */ g(Object obj, Object obj2, int i2, boolean z2) {
        this.f261a = i2;
        this.f263c = obj;
        this.f262b = obj2;
    }

    public g(int i2) {
        this.f261a = i2;
        switch (i2) {
            case 3:
                return;
            default:
                this.f262b = new HashMap();
                this.f263c = new f(0);
                return;
        }
    }

    public g(o oVar) {
        this.f261a = 10;
        this.f262b = new HashMap();
        this.f263c = oVar;
    }

    public g(Context context) {
        this.f261a = 11;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(C0716c.c(context, R.attr.materialCalendarStyle, com.google.android.material.datepicker.s.class.getCanonicalName()).data, V0.a.f1796u);
        C0375c.a(context, obtainStyledAttributes.getResourceId(4, 0));
        C0375c.a(context, obtainStyledAttributes.getResourceId(2, 0));
        C0375c.a(context, obtainStyledAttributes.getResourceId(3, 0));
        C0375c.a(context, obtainStyledAttributes.getResourceId(5, 0));
        ColorStateList s2 = d.s(context, obtainStyledAttributes, 7);
        this.f262b = C0375c.a(context, obtainStyledAttributes.getResourceId(9, 0));
        C0375c.a(context, obtainStyledAttributes.getResourceId(8, 0));
        this.f263c = C0375c.a(context, obtainStyledAttributes.getResourceId(10, 0));
        new Paint().setColor(s2.getDefaultColor());
        obtainStyledAttributes.recycle();
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [m0.r, java.lang.Object] */
    public g(s sVar) {
        this.f261a = 14;
        this.f262b = sVar;
        ? obj = new Object();
        obj.f5916a = 0;
        this.f263c = obj;
    }

    public g(Animation animation) {
        this.f261a = 8;
        this.f262b = animation;
        this.f263c = null;
    }

    public g(Animator animator) {
        this.f261a = 8;
        this.f262b = null;
        this.f263c = animator;
    }

    public g(ArrayList arrayList, ArrayList arrayList2) {
        this.f261a = 4;
        int size = arrayList.size();
        this.f262b = new int[size];
        this.f263c = new float[size];
        for (int i2 = 0; i2 < size; i2++) {
            ((int[]) this.f262b)[i2] = ((Integer) arrayList.get(i2)).intValue();
            ((float[]) this.f263c)[i2] = ((Float) arrayList2.get(i2)).floatValue();
        }
    }

    public g(int i2, int i3) {
        this.f261a = 4;
        this.f262b = new int[]{i2, i3};
        this.f263c = new float[]{0.0f, 1.0f};
    }

    public g(int i2, int i3, int i4) {
        this.f261a = 4;
        this.f262b = new int[]{i2, i3, i4};
        this.f263c = new float[]{0.0f, 0.5f, 1.0f};
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [android.text.Editable$Factory, d0.b] */
    /* JADX WARNING: Can't wrap try/catch for region: R(6:7|8|9|10|11|12) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0032 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public g(android.widget.EditText r5, boolean r6) {
        /*
            r4 = this;
            r0 = 12
            r4.f261a = r0
            r0 = 0
            r4.<init>()
            r4.f262b = r5
            d0.m r1 = new d0.m
            r1.<init>(r5, r6)
            r4.f263c = r1
            r5.addTextChangedListener(r1)
            d0.b r6 = d0.C0387b.f4977b
            if (r6 != 0) goto L_0x003b
            java.lang.Object r6 = d0.C0387b.f4976a
            monitor-enter(r6)
            d0.b r1 = d0.C0387b.f4977b     // Catch:{ all -> 0x0035 }
            if (r1 != 0) goto L_0x0037
            d0.b r1 = new d0.b     // Catch:{ all -> 0x0035 }
            r1.<init>()     // Catch:{ all -> 0x0035 }
            java.lang.String r2 = "android.text.DynamicLayout$ChangeWatcher"
            java.lang.Class<d0.b> r3 = d0.C0387b.class
            java.lang.ClassLoader r3 = r3.getClassLoader()     // Catch:{ all -> 0x0032 }
            java.lang.Class r0 = java.lang.Class.forName(r2, r0, r3)     // Catch:{ all -> 0x0032 }
            d0.C0387b.f4978c = r0     // Catch:{ all -> 0x0032 }
        L_0x0032:
            d0.C0387b.f4977b = r1     // Catch:{ all -> 0x0035 }
            goto L_0x0037
        L_0x0035:
            r5 = move-exception
            goto L_0x0039
        L_0x0037:
            monitor-exit(r6)     // Catch:{ all -> 0x0035 }
            goto L_0x003b
        L_0x0039:
            monitor-exit(r6)     // Catch:{ all -> 0x0035 }
            throw r5
        L_0x003b:
            d0.b r6 = d0.C0387b.f4977b
            r5.setEditableFactory(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B0.g.<init>(android.widget.EditText, boolean):void");
    }

    public g(d1.k kVar, d1.k kVar2) {
        this.f261a = 13;
        R.g.checkArgument(kVar.f5027a <= kVar2.f5027a);
        this.f262b = kVar;
        this.f263c = kVar2;
    }
}
