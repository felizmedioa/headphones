package g;

import B0.q;
import H.u;
import O.h;
import S.C0166x;
import S.C0167x0;
import S.H0;
import U0.d;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.o;
import androidx.fragment.app.C0275o;
import com.syrstore.buds3prosamsung.R;
import f.C0412a;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import java.util.Locale;
import l.C0497b;
import l.C0499d;
import l.C0502g;
import m.j;
import m.l;
import n.A1;
import n.C0587v0;
import n.C0592y;
import n.R1;
import s.C0709l;

public final class M extends C0444s implements j, LayoutInflater.Factory2 {

    /* renamed from: i0  reason: collision with root package name */
    public static final C0709l f5287i0 = new C0709l();

    /* renamed from: j0  reason: collision with root package name */
    public static final int[] f5288j0 = {16842836};

    /* renamed from: k0  reason: collision with root package name */
    public static final boolean f5289k0 = (!"robolectric".equals(Build.FINGERPRINT));

    /* renamed from: A  reason: collision with root package name */
    public boolean f5290A;

    /* renamed from: B  reason: collision with root package name */
    public ViewGroup f5291B;

    /* renamed from: C  reason: collision with root package name */
    public TextView f5292C;

    /* renamed from: D  reason: collision with root package name */
    public View f5293D;

    /* renamed from: E  reason: collision with root package name */
    public boolean f5294E;

    /* renamed from: F  reason: collision with root package name */
    public boolean f5295F;

    /* renamed from: G  reason: collision with root package name */
    public boolean f5296G;

    /* renamed from: H  reason: collision with root package name */
    public boolean f5297H;

    /* renamed from: I  reason: collision with root package name */
    public boolean f5298I;

    /* renamed from: J  reason: collision with root package name */
    public boolean f5299J;

    /* renamed from: K  reason: collision with root package name */
    public boolean f5300K;

    /* renamed from: L  reason: collision with root package name */
    public boolean f5301L;

    /* renamed from: M  reason: collision with root package name */
    public K[] f5302M;
    public K N;

    /* renamed from: O  reason: collision with root package name */
    public boolean f5303O;

    /* renamed from: P  reason: collision with root package name */
    public boolean f5304P;

    /* renamed from: Q  reason: collision with root package name */
    public boolean f5305Q;

    /* renamed from: R  reason: collision with root package name */
    public boolean f5306R;

    /* renamed from: S  reason: collision with root package name */
    public Configuration f5307S;

    /* renamed from: T  reason: collision with root package name */
    public int f5308T = -100;

    /* renamed from: U  reason: collision with root package name */
    public int f5309U;

    /* renamed from: V  reason: collision with root package name */
    public int f5310V;

    /* renamed from: W  reason: collision with root package name */
    public boolean f5311W;

    /* renamed from: X  reason: collision with root package name */
    public I f5312X;

    /* renamed from: Y  reason: collision with root package name */
    public G f5313Y;

    /* renamed from: Z  reason: collision with root package name */
    public boolean f5314Z;

    /* renamed from: a0  reason: collision with root package name */
    public int f5315a0;

    /* renamed from: b0  reason: collision with root package name */
    public final C0445t f5316b0 = new C0445t(this);

    /* renamed from: c0  reason: collision with root package name */
    public boolean f5317c0;

    /* renamed from: d0  reason: collision with root package name */
    public Rect f5318d0;

    /* renamed from: e0  reason: collision with root package name */
    public Rect f5319e0;

    /* renamed from: f0  reason: collision with root package name */
    public P f5320f0;

    /* renamed from: g0  reason: collision with root package name */
    public OnBackInvokedDispatcher f5321g0;

    /* renamed from: h0  reason: collision with root package name */
    public OnBackInvokedCallback f5322h0;

    /* renamed from: j  reason: collision with root package name */
    public final Object f5323j;

    /* renamed from: k  reason: collision with root package name */
    public final Context f5324k;

    /* renamed from: l  reason: collision with root package name */
    public Window f5325l;

    /* renamed from: m  reason: collision with root package name */
    public F f5326m;

    /* renamed from: n  reason: collision with root package name */
    public final Object f5327n;

    /* renamed from: o  reason: collision with root package name */
    public C0427a f5328o;

    /* renamed from: p  reason: collision with root package name */
    public C0502g f5329p;

    /* renamed from: q  reason: collision with root package name */
    public CharSequence f5330q;

    /* renamed from: r  reason: collision with root package name */
    public C0587v0 f5331r;

    /* renamed from: s  reason: collision with root package name */
    public C0451z f5332s;

    /* renamed from: t  reason: collision with root package name */
    public L f5333t;

    /* renamed from: u  reason: collision with root package name */
    public C0497b f5334u;

    /* renamed from: v  reason: collision with root package name */
    public ActionBarContextView f5335v;

    /* renamed from: w  reason: collision with root package name */
    public PopupWindow f5336w;

    /* renamed from: x  reason: collision with root package name */
    public C0448w f5337x;

    /* renamed from: y  reason: collision with root package name */
    public H0 f5338y = null;

    /* renamed from: z  reason: collision with root package name */
    public boolean f5339z = true;

    public M(Context context, Window window, C0439m mVar, Object obj) {
        C0438l lVar;
        this.f5324k = context;
        this.f5327n = mVar;
        this.f5323j = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (!(context instanceof C0438l)) {
                        if (!(context instanceof ContextWrapper)) {
                            break;
                        }
                        context = ((ContextWrapper) context).getBaseContext();
                    } else {
                        lVar = (C0438l) context;
                        break;
                    }
                } else {
                    break;
                }
            }
            lVar = null;
            if (lVar != null) {
                this.f5308T = ((M) lVar.getDelegate()).f5308T;
            }
        }
        if (this.f5308T == -100) {
            C0709l lVar2 = f5287i0;
            Integer num = (Integer) lVar2.getOrDefault(this.f5323j.getClass().getName(), (Object) null);
            if (num != null) {
                this.f5308T = num.intValue();
                lVar2.remove(this.f5323j.getClass().getName());
            }
        }
        if (window != null) {
            j(window);
        }
        C0592y.preload();
    }

    public static h k(Context context) {
        h hVar;
        h hVar2;
        Locale locale;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33 || (hVar = C0444s.f5437c) == null) {
            return null;
        }
        h u2 = u(context.getApplicationContext().getResources().getConfiguration());
        O.j jVar = hVar.f1319a;
        int i3 = 0;
        if (i2 >= 24) {
            if (jVar.isEmpty()) {
                hVar2 = h.f1318b;
            } else {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                while (true) {
                    if (i3 >= u2.f1319a.size() + jVar.size()) {
                        break;
                    }
                    if (i3 < jVar.size()) {
                        locale = jVar.get(i3);
                    } else {
                        locale = u2.f1319a.get(i3 - jVar.size());
                    }
                    if (locale != null) {
                        linkedHashSet.add(locale);
                    }
                    i3++;
                }
                hVar2 = h.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
            }
        } else if (jVar.isEmpty()) {
            hVar2 = h.f1318b;
        } else {
            hVar2 = h.b(C.b(jVar.get(0)));
        }
        if (hVar2.f1319a.isEmpty()) {
            return u2;
        }
        return hVar2;
    }

    public static Configuration o(Context context, int i2, h hVar, Configuration configuration, boolean z2) {
        int i3;
        if (i2 == 1) {
            i3 = 16;
        } else if (i2 == 2) {
            i3 = 32;
        } else if (z2) {
            i3 = 0;
        } else {
            i3 = context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i3 | (configuration2.uiMode & -49);
        if (hVar != null) {
            if (Build.VERSION.SDK_INT >= 24) {
                D.c(configuration2, hVar);
                return configuration2;
            }
            O.j jVar = hVar.f1319a;
            configuration2.setLocale(jVar.get(0));
            configuration2.setLayoutDirection(jVar.get(0));
        }
        return configuration2;
    }

    public static h u(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return D.b(configuration);
        }
        return h.b(C.b(configuration.locale));
    }

    public final boolean A(K k2, int i2, KeyEvent keyEvent) {
        l lVar;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((k2.f5280k || B(k2, keyEvent)) && (lVar = k2.h) != null) {
            return lVar.performShortcut(i2, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00cc, code lost:
        if (r13.h == null) goto L_0x010d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean B(g.K r13, android.view.KeyEvent r14) {
        /*
            r12 = this;
            boolean r0 = r12.f5306R
            r1 = 0
            if (r0 == 0) goto L_0x0007
            goto L_0x010d
        L_0x0007:
            boolean r0 = r13.f5280k
            r2 = 1
            if (r0 == 0) goto L_0x000d
            return r2
        L_0x000d:
            g.K r0 = r12.N
            if (r0 == 0) goto L_0x0016
            if (r0 == r13) goto L_0x0016
            r12.n(r0, r1)
        L_0x0016:
            android.view.Window r0 = r12.f5325l
            android.view.Window$Callback r0 = r0.getCallback()
            int r3 = r13.f5271a
            if (r0 == 0) goto L_0x0026
            android.view.View r4 = r0.onCreatePanelView(r3)
            r13.f5277g = r4
        L_0x0026:
            r4 = 108(0x6c, float:1.51E-43)
            if (r3 == 0) goto L_0x002f
            if (r3 != r4) goto L_0x002d
            goto L_0x002f
        L_0x002d:
            r5 = 0
            goto L_0x0030
        L_0x002f:
            r5 = 1
        L_0x0030:
            if (r5 == 0) goto L_0x0039
            n.v0 r6 = r12.f5331r
            if (r6 == 0) goto L_0x0039
            r6.setMenuPrepared()
        L_0x0039:
            android.view.View r6 = r13.f5277g
            if (r6 != 0) goto L_0x015a
            if (r5 == 0) goto L_0x0045
            g.a r6 = r12.f5328o
            boolean r6 = r6 instanceof g.Y
            if (r6 != 0) goto L_0x015a
        L_0x0045:
            m.l r6 = r13.h
            r7 = 0
            if (r6 == 0) goto L_0x004e
            boolean r8 = r13.f5284o
            if (r8 == 0) goto L_0x0110
        L_0x004e:
            if (r6 != 0) goto L_0x00cf
            android.content.Context r6 = r12.f5324k
            if (r3 == 0) goto L_0x0056
            if (r3 != r4) goto L_0x00ad
        L_0x0056:
            n.v0 r4 = r12.f5331r
            if (r4 == 0) goto L_0x00ad
            android.util.TypedValue r4 = new android.util.TypedValue
            r4.<init>()
            android.content.res.Resources$Theme r8 = r6.getTheme()
            r9 = 2130903051(0x7f03000b, float:1.741291E38)
            r8.resolveAttribute(r9, r4, r2)
            int r9 = r4.resourceId
            r10 = 2130903052(0x7f03000c, float:1.7412911E38)
            if (r9 == 0) goto L_0x0084
            android.content.res.Resources r9 = r6.getResources()
            android.content.res.Resources$Theme r9 = r9.newTheme()
            r9.setTo(r8)
            int r11 = r4.resourceId
            r9.applyStyle(r11, r2)
            r9.resolveAttribute(r10, r4, r2)
            goto L_0x0088
        L_0x0084:
            r8.resolveAttribute(r10, r4, r2)
            r9 = r7
        L_0x0088:
            int r10 = r4.resourceId
            if (r10 == 0) goto L_0x009e
            if (r9 != 0) goto L_0x0099
            android.content.res.Resources r9 = r6.getResources()
            android.content.res.Resources$Theme r9 = r9.newTheme()
            r9.setTo(r8)
        L_0x0099:
            int r4 = r4.resourceId
            r9.applyStyle(r4, r2)
        L_0x009e:
            if (r9 == 0) goto L_0x00ad
            l.d r4 = new l.d
            r4.<init>((android.content.Context) r6, (int) r1)
            android.content.res.Resources$Theme r6 = r4.getTheme()
            r6.setTo(r9)
            r6 = r4
        L_0x00ad:
            m.l r4 = new m.l
            r4.<init>(r6)
            r4.setCallback(r12)
            m.l r6 = r13.h
            if (r4 != r6) goto L_0x00ba
            goto L_0x00ca
        L_0x00ba:
            if (r6 == 0) goto L_0x00c1
            m.h r8 = r13.f5278i
            r6.removeMenuPresenter(r8)
        L_0x00c1:
            r13.h = r4
            m.h r6 = r13.f5278i
            if (r6 == 0) goto L_0x00ca
            r4.addMenuPresenter(r6)
        L_0x00ca:
            m.l r4 = r13.h
            if (r4 != 0) goto L_0x00cf
            goto L_0x010d
        L_0x00cf:
            if (r5 == 0) goto L_0x00e7
            n.v0 r4 = r12.f5331r
            if (r4 == 0) goto L_0x00e7
            g.z r6 = r12.f5332s
            if (r6 != 0) goto L_0x00e0
            g.z r6 = new g.z
            r6.<init>(r12)
            r12.f5332s = r6
        L_0x00e0:
            m.l r6 = r13.h
            g.z r8 = r12.f5332s
            r4.setMenu(r6, r8)
        L_0x00e7:
            m.l r4 = r13.h
            r4.stopDispatchingItemsChanged()
            m.l r4 = r13.h
            boolean r3 = r0.onCreatePanelMenu(r3, r4)
            if (r3 != 0) goto L_0x010e
            m.l r14 = r13.h
            if (r14 != 0) goto L_0x00f9
            goto L_0x0102
        L_0x00f9:
            if (r14 == 0) goto L_0x0100
            m.h r0 = r13.f5278i
            r14.removeMenuPresenter(r0)
        L_0x0100:
            r13.h = r7
        L_0x0102:
            if (r5 == 0) goto L_0x010d
            n.v0 r13 = r12.f5331r
            if (r13 == 0) goto L_0x010d
            g.z r14 = r12.f5332s
            r13.setMenu(r7, r14)
        L_0x010d:
            return r1
        L_0x010e:
            r13.f5284o = r1
        L_0x0110:
            m.l r3 = r13.h
            r3.stopDispatchingItemsChanged()
            android.os.Bundle r3 = r13.f5285p
            if (r3 == 0) goto L_0x0120
            m.l r4 = r13.h
            r4.restoreActionViewStates(r3)
            r13.f5285p = r7
        L_0x0120:
            android.view.View r3 = r13.f5277g
            m.l r4 = r13.h
            boolean r0 = r0.onPreparePanel(r1, r3, r4)
            if (r0 != 0) goto L_0x013b
            if (r5 == 0) goto L_0x0135
            n.v0 r14 = r12.f5331r
            if (r14 == 0) goto L_0x0135
            g.z r0 = r12.f5332s
            r14.setMenu(r7, r0)
        L_0x0135:
            m.l r13 = r13.h
            r13.startDispatchingItemsChanged()
            return r1
        L_0x013b:
            if (r14 == 0) goto L_0x0142
            int r14 = r14.getDeviceId()
            goto L_0x0143
        L_0x0142:
            r14 = -1
        L_0x0143:
            android.view.KeyCharacterMap r14 = android.view.KeyCharacterMap.load(r14)
            int r14 = r14.getKeyboardType()
            if (r14 == r2) goto L_0x014f
            r14 = 1
            goto L_0x0150
        L_0x014f:
            r14 = 0
        L_0x0150:
            m.l r0 = r13.h
            r0.setQwertyMode(r14)
            m.l r14 = r13.h
            r14.startDispatchingItemsChanged()
        L_0x015a:
            r13.f5280k = r2
            r13.f5281l = r1
            r12.N = r13
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: g.M.B(g.K, android.view.KeyEvent):boolean");
    }

    public final void C() {
        if (this.f5290A) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void D() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z2 = false;
            if (this.f5321g0 != null && (v(0).f5282m || this.f5334u != null)) {
                z2 = true;
            }
            if (z2 && this.f5322h0 == null) {
                this.f5322h0 = E.b(this.f5321g0, this);
            } else if (!z2 && (onBackInvokedCallback = this.f5322h0) != null) {
                E.c(this.f5321g0, onBackInvokedCallback);
                this.f5322h0 = null;
            }
        }
    }

    public final boolean a(l lVar, MenuItem menuItem) {
        int i2;
        K k2;
        Window.Callback callback = this.f5325l.getCallback();
        if (callback != null && !this.f5306R) {
            l h = lVar.h();
            K[] kArr = this.f5302M;
            if (kArr != null) {
                i2 = kArr.length;
            } else {
                i2 = 0;
            }
            int i3 = 0;
            while (true) {
                if (i3 < i2) {
                    k2 = kArr[i3];
                    if (k2 != null && k2.h == h) {
                        break;
                    }
                    i3++;
                } else {
                    k2 = null;
                    break;
                }
            }
            if (k2 != null) {
                return callback.onMenuItemSelected(k2.f5271a, menuItem);
            }
        }
        return false;
    }

    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        r();
        ((ViewGroup) this.f5291B.findViewById(16908290)).addView(view, layoutParams);
        this.f5326m.bypassOnContentChanged(this.f5325l.getCallback());
    }

    public final boolean f(int i2) {
        if (i2 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i2 = 108;
        } else if (i2 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i2 = 109;
        }
        if (this.f5300K && i2 == 108) {
            return false;
        }
        if (this.f5296G && i2 == 1) {
            this.f5296G = false;
        }
        if (i2 == 1) {
            C();
            this.f5300K = true;
            return true;
        } else if (i2 == 2) {
            C();
            this.f5294E = true;
            return true;
        } else if (i2 == 5) {
            C();
            this.f5295F = true;
            return true;
        } else if (i2 == 10) {
            C();
            this.f5298I = true;
            return true;
        } else if (i2 == 108) {
            C();
            this.f5296G = true;
            return true;
        } else if (i2 != 109) {
            return this.f5325l.requestFeature(i2);
        } else {
            C();
            this.f5297H = true;
            return true;
        }
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [g.m, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0197  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final l.C0497b g(l.C0496a r9) {
        /*
            r8 = this;
            if (r9 == 0) goto L_0x01a7
            l.b r0 = r8.f5334u
            if (r0 == 0) goto L_0x0009
            r0.finish()
        L_0x0009:
            g.B r0 = new g.B
            r0.<init>(r8, r9)
            r8.w()
            g.a r9 = r8.f5328o
            java.lang.Object r1 = r8.f5327n
            if (r9 == 0) goto L_0x0022
            l.b r9 = r9.j(r0)
            r8.f5334u = r9
            if (r9 == 0) goto L_0x0022
            r1.onSupportActionModeStarted(r9)
        L_0x0022:
            l.b r9 = r8.f5334u
            if (r9 != 0) goto L_0x01a1
            S.H0 r9 = r8.f5338y
            if (r9 == 0) goto L_0x002d
            r9.cancel()
        L_0x002d:
            l.b r9 = r8.f5334u
            if (r9 == 0) goto L_0x0034
            r9.finish()
        L_0x0034:
            boolean r9 = r8.f5306R
            r2 = 0
            if (r9 != 0) goto L_0x003f
            l.b r9 = r1.onWindowStartingSupportActionMode(r0)     // Catch:{ AbstractMethodError -> 0x003e }
            goto L_0x0040
        L_0x003e:
        L_0x003f:
            r9 = r2
        L_0x0040:
            if (r9 == 0) goto L_0x0046
            r8.f5334u = r9
            goto L_0x0193
        L_0x0046:
            androidx.appcompat.widget.ActionBarContextView r9 = r8.f5335v
            r3 = 1
            r4 = 0
            if (r9 != 0) goto L_0x00fc
            boolean r9 = r8.f5299J
            android.content.Context r5 = r8.f5324k
            if (r9 == 0) goto L_0x00cf
            android.util.TypedValue r9 = new android.util.TypedValue
            r9.<init>()
            android.content.res.Resources$Theme r6 = r5.getTheme()
            r7 = 2130903051(0x7f03000b, float:1.741291E38)
            r6.resolveAttribute(r7, r9, r3)
            int r7 = r9.resourceId
            if (r7 == 0) goto L_0x0082
            android.content.res.Resources r7 = r5.getResources()
            android.content.res.Resources$Theme r7 = r7.newTheme()
            r7.setTo(r6)
            int r6 = r9.resourceId
            r7.applyStyle(r6, r3)
            l.d r6 = new l.d
            r6.<init>((android.content.Context) r5, (int) r4)
            android.content.res.Resources$Theme r5 = r6.getTheme()
            r5.setTo(r7)
            r5 = r6
        L_0x0082:
            androidx.appcompat.widget.ActionBarContextView r6 = new androidx.appcompat.widget.ActionBarContextView
            r6.<init>(r5)
            r8.f5335v = r6
            android.widget.PopupWindow r6 = new android.widget.PopupWindow
            r7 = 2130903066(0x7f03001a, float:1.741294E38)
            r6.<init>(r5, r2, r7)
            r8.f5336w = r6
            r7 = 2
            Y.v.setWindowLayoutType(r6, r7)
            android.widget.PopupWindow r6 = r8.f5336w
            androidx.appcompat.widget.ActionBarContextView r7 = r8.f5335v
            r6.setContentView(r7)
            android.widget.PopupWindow r6 = r8.f5336w
            r7 = -1
            r6.setWidth(r7)
            android.content.res.Resources$Theme r6 = r5.getTheme()
            r7 = 2130903045(0x7f030005, float:1.7412897E38)
            r6.resolveAttribute(r7, r9, r3)
            int r9 = r9.data
            android.content.res.Resources r5 = r5.getResources()
            android.util.DisplayMetrics r5 = r5.getDisplayMetrics()
            int r9 = android.util.TypedValue.complexToDimensionPixelSize(r9, r5)
            androidx.appcompat.widget.ActionBarContextView r5 = r8.f5335v
            r5.setContentHeight(r9)
            android.widget.PopupWindow r9 = r8.f5336w
            r5 = -2
            r9.setHeight(r5)
            g.w r9 = new g.w
            r9.<init>(r8)
            r8.f5337x = r9
            goto L_0x00fc
        L_0x00cf:
            android.view.ViewGroup r9 = r8.f5291B
            r6 = 2131230786(0x7f080042, float:1.8077635E38)
            android.view.View r9 = r9.findViewById(r6)
            androidx.appcompat.widget.ViewStubCompat r9 = (androidx.appcompat.widget.ViewStubCompat) r9
            if (r9 == 0) goto L_0x00fc
            r8.w()
            g.a r6 = r8.f5328o
            if (r6 == 0) goto L_0x00e8
            android.content.Context r6 = r6.d()
            goto L_0x00e9
        L_0x00e8:
            r6 = r2
        L_0x00e9:
            if (r6 != 0) goto L_0x00ec
            goto L_0x00ed
        L_0x00ec:
            r5 = r6
        L_0x00ed:
            android.view.LayoutInflater r5 = android.view.LayoutInflater.from(r5)
            r9.setLayoutInflater(r5)
            android.view.View r9 = r9.a()
            androidx.appcompat.widget.ActionBarContextView r9 = (androidx.appcompat.widget.ActionBarContextView) r9
            r8.f5335v = r9
        L_0x00fc:
            androidx.appcompat.widget.ActionBarContextView r9 = r8.f5335v
            if (r9 == 0) goto L_0x0193
            S.H0 r9 = r8.f5338y
            if (r9 == 0) goto L_0x0107
            r9.cancel()
        L_0x0107:
            androidx.appcompat.widget.ActionBarContextView r9 = r8.f5335v
            r9.killMode()
            l.e r9 = new l.e
            androidx.appcompat.widget.ActionBarContextView r5 = r8.f5335v
            android.content.Context r5 = r5.getContext()
            androidx.appcompat.widget.ActionBarContextView r6 = r8.f5335v
            android.widget.PopupWindow r7 = r8.f5336w
            if (r7 != 0) goto L_0x011c
            r7 = 1
            goto L_0x011d
        L_0x011c:
            r7 = 0
        L_0x011d:
            r9.<init>(r5, r6, r0, r7)
            m.l r5 = r9.h
            l.a r0 = r0.f5258a
            boolean r0 = r0.a(r9, r5)
            if (r0 == 0) goto L_0x0191
            r9.invalidate()
            androidx.appcompat.widget.ActionBarContextView r0 = r8.f5335v
            r0.initForMode(r9)
            r8.f5334u = r9
            boolean r9 = r8.f5290A
            if (r9 == 0) goto L_0x0143
            android.view.ViewGroup r9 = r8.f5291B
            if (r9 == 0) goto L_0x0143
            boolean r9 = r9.isLaidOut()
            if (r9 == 0) goto L_0x0143
            goto L_0x0144
        L_0x0143:
            r3 = 0
        L_0x0144:
            r9 = 1065353216(0x3f800000, float:1.0)
            if (r3 == 0) goto L_0x0162
            androidx.appcompat.widget.ActionBarContextView r0 = r8.f5335v
            r2 = 0
            r0.setAlpha(r2)
            androidx.appcompat.widget.ActionBarContextView r0 = r8.f5335v
            S.H0 r0 = S.C0167x0.a(r0)
            r0.a(r9)
            r8.f5338y = r0
            g.x r9 = new g.x
            r9.<init>(r8)
            r0.c(r9)
            goto L_0x0181
        L_0x0162:
            androidx.appcompat.widget.ActionBarContextView r0 = r8.f5335v
            r0.setAlpha(r9)
            androidx.appcompat.widget.ActionBarContextView r9 = r8.f5335v
            r9.setVisibility(r4)
            androidx.appcompat.widget.ActionBarContextView r9 = r8.f5335v
            android.view.ViewParent r9 = r9.getParent()
            boolean r9 = r9 instanceof android.view.View
            if (r9 == 0) goto L_0x0181
            androidx.appcompat.widget.ActionBarContextView r9 = r8.f5335v
            android.view.ViewParent r9 = r9.getParent()
            android.view.View r9 = (android.view.View) r9
            S.C0167x0.requestApplyInsets(r9)
        L_0x0181:
            android.widget.PopupWindow r9 = r8.f5336w
            if (r9 == 0) goto L_0x0193
            android.view.Window r9 = r8.f5325l
            android.view.View r9 = r9.getDecorView()
            g.w r0 = r8.f5337x
            r9.post(r0)
            goto L_0x0193
        L_0x0191:
            r8.f5334u = r2
        L_0x0193:
            l.b r9 = r8.f5334u
            if (r9 == 0) goto L_0x019a
            r1.onSupportActionModeStarted(r9)
        L_0x019a:
            r8.D()
            l.b r9 = r8.f5334u
            r8.f5334u = r9
        L_0x01a1:
            r8.D()
            l.b r9 = r8.f5334u
            return r9
        L_0x01a7:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "ActionMode callback can not be null."
            r9.<init>(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: g.M.g(l.a):l.b");
    }

    /* JADX WARNING: Removed duplicated region for block: B:119:0x01a1  */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x01ce A[SYNTHETIC, Splitter:B:136:0x01ce] */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x01db  */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x01fb A[SYNTHETIC, Splitter:B:157:0x01fb] */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x0216  */
    /* JADX WARNING: Removed duplicated region for block: B:176:0x0238  */
    /* JADX WARNING: Removed duplicated region for block: B:179:0x024f  */
    /* JADX WARNING: Removed duplicated region for block: B:191:0x0269  */
    /* JADX WARNING: Removed duplicated region for block: B:194:0x0273  */
    /* JADX WARNING: Removed duplicated region for block: B:196:0x027a  */
    /* JADX WARNING: Removed duplicated region for block: B:201:0x029c  */
    /* JADX WARNING: Removed duplicated region for block: B:202:0x02a4  */
    /* JADX WARNING: Removed duplicated region for block: B:207:0x02ae  */
    /* JADX WARNING: Removed duplicated region for block: B:211:0x02bf  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00cd  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x00ee A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean i(boolean r20, boolean r21) {
        /*
            r19 = this;
            r1 = r19
            boolean r0 = r1.f5306R
            r2 = 0
            if (r0 == 0) goto L_0x0008
            return r2
        L_0x0008:
            int r0 = r1.f5308T
            r3 = -100
            if (r0 == r3) goto L_0x0010
        L_0x000e:
            r3 = r0
            goto L_0x0013
        L_0x0010:
            int r0 = g.C0444s.f5436b
            goto L_0x000e
        L_0x0013:
            android.content.Context r4 = r1.f5324k
            int r5 = r1.x(r4, r3)
            int r0 = android.os.Build.VERSION.SDK_INT
            r6 = 33
            r7 = 0
            if (r0 >= r6) goto L_0x0025
            O.h r6 = k(r4)
            goto L_0x0026
        L_0x0025:
            r6 = r7
        L_0x0026:
            if (r21 != 0) goto L_0x0036
            if (r6 == 0) goto L_0x0036
            android.content.res.Resources r6 = r4.getResources()
            android.content.res.Configuration r6 = r6.getConfiguration()
            O.h r6 = u(r6)
        L_0x0036:
            android.content.res.Configuration r8 = o(r4, r5, r6, r7, r2)
            boolean r9 = r1.f5311W
            java.lang.Object r10 = r1.f5323j
            r11 = 24
            r12 = 1
            if (r9 != 0) goto L_0x007a
            boolean r9 = r10 instanceof android.app.Activity
            if (r9 == 0) goto L_0x007a
            android.content.pm.PackageManager r9 = r4.getPackageManager()
            if (r9 != 0) goto L_0x004f
            r0 = 0
            goto L_0x007e
        L_0x004f:
            r13 = 29
            if (r0 < r13) goto L_0x0056
            r0 = 269221888(0x100c0000, float:2.7610132E-29)
            goto L_0x005c
        L_0x0056:
            if (r0 < r11) goto L_0x005b
            r0 = 786432(0xc0000, float:1.102026E-39)
            goto L_0x005c
        L_0x005b:
            r0 = 0
        L_0x005c:
            android.content.ComponentName r13 = new android.content.ComponentName     // Catch:{ NameNotFoundException -> 0x0070 }
            java.lang.Class r14 = r10.getClass()     // Catch:{ NameNotFoundException -> 0x0070 }
            r13.<init>(r4, r14)     // Catch:{ NameNotFoundException -> 0x0070 }
            android.content.pm.ActivityInfo r0 = r9.getActivityInfo(r13, r0)     // Catch:{ NameNotFoundException -> 0x0070 }
            if (r0 == 0) goto L_0x007a
            int r0 = r0.configChanges     // Catch:{ NameNotFoundException -> 0x0070 }
            r1.f5310V = r0     // Catch:{ NameNotFoundException -> 0x0070 }
            goto L_0x007a
        L_0x0070:
            r0 = move-exception
            java.lang.String r9 = "AppCompatDelegate"
            java.lang.String r13 = "Exception while getting ActivityInfo"
            android.util.Log.d(r9, r13, r0)
            r1.f5310V = r2
        L_0x007a:
            r1.f5311W = r12
            int r0 = r1.f5310V
        L_0x007e:
            android.content.res.Configuration r9 = r1.f5307S
            if (r9 != 0) goto L_0x008a
            android.content.res.Resources r9 = r4.getResources()
            android.content.res.Configuration r9 = r9.getConfiguration()
        L_0x008a:
            int r13 = r9.uiMode
            r13 = r13 & 48
            int r14 = r8.uiMode
            r14 = r14 & 48
            O.h r9 = u(r9)
            if (r6 != 0) goto L_0x009a
            r15 = r7
            goto L_0x009e
        L_0x009a:
            O.h r15 = u(r8)
        L_0x009e:
            if (r13 == r14) goto L_0x00a3
            r13 = 512(0x200, float:7.175E-43)
            goto L_0x00a4
        L_0x00a3:
            r13 = 0
        L_0x00a4:
            if (r15 == 0) goto L_0x00ae
            boolean r9 = r9.equals(r15)
            if (r9 != 0) goto L_0x00ae
            r13 = r13 | 8196(0x2004, float:1.1485E-41)
        L_0x00ae:
            int r9 = ~r0
            r9 = r9 & r13
            if (r9 == 0) goto L_0x00eb
            if (r20 == 0) goto L_0x00eb
            boolean r9 = r1.f5304P
            if (r9 == 0) goto L_0x00eb
            boolean r9 = f5289k0
            if (r9 != 0) goto L_0x00c0
            boolean r9 = r1.f5305Q
            if (r9 == 0) goto L_0x00eb
        L_0x00c0:
            boolean r9 = r10 instanceof android.app.Activity
            if (r9 == 0) goto L_0x00eb
            r9 = r10
            android.app.Activity r9 = (android.app.Activity) r9
            boolean r16 = r9.isChild()
            if (r16 != 0) goto L_0x00eb
            int r12 = android.os.Build.VERSION.SDK_INT
            r7 = 31
            if (r12 < r7) goto L_0x00e6
            r7 = r13 & 8192(0x2000, float:1.14794E-41)
            if (r7 == 0) goto L_0x00e6
            android.view.Window r7 = r9.getWindow()
            android.view.View r7 = r7.getDecorView()
            int r8 = r8.getLayoutDirection()
            r7.setLayoutDirection(r8)
        L_0x00e6:
            H.C0090i.recreate(r9)
            r7 = 1
            goto L_0x00ec
        L_0x00eb:
            r7 = 0
        L_0x00ec:
            if (r7 != 0) goto L_0x025c
            if (r13 == 0) goto L_0x025c
            r0 = r0 & r13
            if (r0 != r13) goto L_0x00f5
            r7 = 1
            goto L_0x00f6
        L_0x00f5:
            r7 = 0
        L_0x00f6:
            android.content.res.Resources r8 = r4.getResources()
            android.content.res.Configuration r9 = new android.content.res.Configuration
            android.content.res.Configuration r0 = r8.getConfiguration()
            r9.<init>(r0)
            android.content.res.Configuration r0 = r8.getConfiguration()
            int r0 = r0.uiMode
            r0 = r0 & -49
            r0 = r0 | r14
            r9.uiMode = r0
            if (r15 == 0) goto L_0x0128
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r11) goto L_0x0118
            g.D.c(r9, r15)
            goto L_0x0128
        L_0x0118:
            O.j r0 = r15.f1319a
            java.util.Locale r12 = r0.get(r2)
            r9.setLocale(r12)
            java.util.Locale r0 = r0.get(r2)
            r9.setLayoutDirection(r0)
        L_0x0128:
            r12 = 0
            r8.updateConfiguration(r9, r12)
            int r0 = android.os.Build.VERSION.SDK_INT
            r14 = 26
            if (r0 >= r14) goto L_0x020e
            r14 = 28
            if (r0 < r14) goto L_0x0138
            goto L_0x020e
        L_0x0138:
            java.lang.String r14 = "mDrawableCache"
            java.lang.Class<android.content.res.Resources> r2 = android.content.res.Resources.class
            java.lang.String r12 = "ResourcesFlusher"
            if (r0 < r11) goto L_0x01a6
            boolean r0 = Y1.H.f1940l
            if (r0 != 0) goto L_0x015b
            java.lang.String r0 = "mResourcesImpl"
            java.lang.reflect.Field r0 = r2.getDeclaredField(r0)     // Catch:{ NoSuchFieldException -> 0x0152 }
            Y1.H.f1939k = r0     // Catch:{ NoSuchFieldException -> 0x0152 }
            r2 = 1
            r0.setAccessible(r2)     // Catch:{ NoSuchFieldException -> 0x0152 }
        L_0x0150:
            r2 = 1
            goto L_0x0159
        L_0x0152:
            r0 = move-exception
            java.lang.String r2 = "Could not retrieve Resources#mResourcesImpl field"
            android.util.Log.e(r12, r2, r0)
            goto L_0x0150
        L_0x0159:
            Y1.H.f1940l = r2
        L_0x015b:
            java.lang.reflect.Field r0 = Y1.H.f1939k
            if (r0 != 0) goto L_0x0161
            goto L_0x020e
        L_0x0161:
            java.lang.Object r0 = r0.get(r8)     // Catch:{ IllegalAccessException -> 0x0167 }
            r2 = r0
            goto L_0x016e
        L_0x0167:
            r0 = move-exception
            java.lang.String r2 = "Could not retrieve value from Resources#mResourcesImpl"
            android.util.Log.e(r12, r2, r0)
            r2 = 0
        L_0x016e:
            if (r2 != 0) goto L_0x0172
            goto L_0x020e
        L_0x0172:
            boolean r0 = Y1.H.f1935f
            if (r0 != 0) goto L_0x018f
            java.lang.Class r0 = r2.getClass()     // Catch:{ NoSuchFieldException -> 0x0186 }
            java.lang.reflect.Field r0 = r0.getDeclaredField(r14)     // Catch:{ NoSuchFieldException -> 0x0186 }
            Y1.H.f1934e = r0     // Catch:{ NoSuchFieldException -> 0x0186 }
            r8 = 1
            r0.setAccessible(r8)     // Catch:{ NoSuchFieldException -> 0x0186 }
        L_0x0184:
            r8 = 1
            goto L_0x018d
        L_0x0186:
            r0 = move-exception
            java.lang.String r8 = "Could not retrieve ResourcesImpl#mDrawableCache field"
            android.util.Log.e(r12, r8, r0)
            goto L_0x0184
        L_0x018d:
            Y1.H.f1935f = r8
        L_0x018f:
            java.lang.reflect.Field r0 = Y1.H.f1934e
            if (r0 == 0) goto L_0x019e
            java.lang.Object r0 = r0.get(r2)     // Catch:{ IllegalAccessException -> 0x0198 }
            goto L_0x019f
        L_0x0198:
            r0 = move-exception
            java.lang.String r2 = "Could not retrieve value from ResourcesImpl#mDrawableCache"
            android.util.Log.e(r12, r2, r0)
        L_0x019e:
            r0 = 0
        L_0x019f:
            if (r0 == 0) goto L_0x020e
            Y1.H.o(r0)
            goto L_0x020e
        L_0x01a6:
            java.lang.String r11 = "Could not retrieve value from Resources#mDrawableCache"
            r17 = r7
            java.lang.String r7 = "Could not retrieve Resources#mDrawableCache field"
            r18 = r15
            r15 = 23
            if (r0 < r15) goto L_0x01df
            boolean r0 = Y1.H.f1935f
            if (r0 != 0) goto L_0x01ca
            java.lang.reflect.Field r0 = r2.getDeclaredField(r14)     // Catch:{ NoSuchFieldException -> 0x01c3 }
            Y1.H.f1934e = r0     // Catch:{ NoSuchFieldException -> 0x01c3 }
            r2 = 1
            r0.setAccessible(r2)     // Catch:{ NoSuchFieldException -> 0x01c1 }
            goto L_0x01c8
        L_0x01c1:
            r0 = move-exception
            goto L_0x01c5
        L_0x01c3:
            r0 = move-exception
            r2 = 1
        L_0x01c5:
            android.util.Log.e(r12, r7, r0)
        L_0x01c8:
            Y1.H.f1935f = r2
        L_0x01ca:
            java.lang.reflect.Field r0 = Y1.H.f1934e
            if (r0 == 0) goto L_0x01d7
            java.lang.Object r7 = r0.get(r8)     // Catch:{ IllegalAccessException -> 0x01d3 }
            goto L_0x01d8
        L_0x01d3:
            r0 = move-exception
            android.util.Log.e(r12, r11, r0)
        L_0x01d7:
            r7 = 0
        L_0x01d8:
            if (r7 != 0) goto L_0x01db
            goto L_0x0212
        L_0x01db:
            Y1.H.o(r7)
            goto L_0x0212
        L_0x01df:
            boolean r0 = Y1.H.f1935f
            if (r0 != 0) goto L_0x01f7
            java.lang.reflect.Field r0 = r2.getDeclaredField(r14)     // Catch:{ NoSuchFieldException -> 0x01f0 }
            Y1.H.f1934e = r0     // Catch:{ NoSuchFieldException -> 0x01f0 }
            r2 = 1
            r0.setAccessible(r2)     // Catch:{ NoSuchFieldException -> 0x01ee }
            goto L_0x01f5
        L_0x01ee:
            r0 = move-exception
            goto L_0x01f2
        L_0x01f0:
            r0 = move-exception
            r2 = 1
        L_0x01f2:
            android.util.Log.e(r12, r7, r0)
        L_0x01f5:
            Y1.H.f1935f = r2
        L_0x01f7:
            java.lang.reflect.Field r0 = Y1.H.f1934e
            if (r0 == 0) goto L_0x0212
            java.lang.Object r0 = r0.get(r8)     // Catch:{ IllegalAccessException -> 0x0203 }
            java.util.Map r0 = (java.util.Map) r0     // Catch:{ IllegalAccessException -> 0x0203 }
            r7 = r0
            goto L_0x0208
        L_0x0203:
            r0 = move-exception
            android.util.Log.e(r12, r11, r0)
            r7 = 0
        L_0x0208:
            if (r7 == 0) goto L_0x0212
            r7.clear()
            goto L_0x0212
        L_0x020e:
            r17 = r7
            r18 = r15
        L_0x0212:
            int r0 = r1.f5309U
            if (r0 == 0) goto L_0x022a
            r4.setTheme(r0)
            int r0 = android.os.Build.VERSION.SDK_INT
            r15 = 23
            if (r0 < r15) goto L_0x022a
            android.content.res.Resources$Theme r0 = r4.getTheme()
            int r2 = r1.f5309U
            r8 = 1
            r0.applyStyle(r2, r8)
            goto L_0x022b
        L_0x022a:
            r8 = 1
        L_0x022b:
            if (r17 == 0) goto L_0x025a
            boolean r0 = r10 instanceof android.app.Activity
            if (r0 == 0) goto L_0x025a
            r0 = r10
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r2 = r0 instanceof androidx.lifecycle.C0308x
            if (r2 == 0) goto L_0x024f
            r2 = r0
            androidx.lifecycle.x r2 = (androidx.lifecycle.C0308x) r2
            androidx.lifecycle.q r2 = r2.getLifecycle()
            androidx.lifecycle.p r2 = r2.a()
            androidx.lifecycle.p r7 = androidx.lifecycle.C0301p.f3486c
            boolean r2 = r2.a(r7)
            if (r2 == 0) goto L_0x025a
            r0.onConfigurationChanged(r9)
            goto L_0x025a
        L_0x024f:
            boolean r2 = r1.f5305Q
            if (r2 == 0) goto L_0x025a
            boolean r2 = r1.f5306R
            if (r2 != 0) goto L_0x025a
            r0.onConfigurationChanged(r9)
        L_0x025a:
            r12 = 1
            goto L_0x025f
        L_0x025c:
            r18 = r15
            r12 = r7
        L_0x025f:
            if (r12 == 0) goto L_0x0278
            boolean r0 = r10 instanceof g.C0438l
            if (r0 == 0) goto L_0x0278
            r0 = r13 & 512(0x200, float:7.175E-43)
            if (r0 == 0) goto L_0x026f
            r0 = r10
            g.l r0 = (g.C0438l) r0
            r0.onNightModeChanged(r5)
        L_0x026f:
            r0 = r13 & 4
            if (r0 == 0) goto L_0x0278
            g.l r10 = (g.C0438l) r10
            r10.onLocalesChanged(r6)
        L_0x0278:
            if (r18 == 0) goto L_0x029a
            android.content.res.Resources r0 = r4.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            O.h r0 = u(r0)
            int r2 = android.os.Build.VERSION.SDK_INT
            r5 = 24
            if (r2 < r5) goto L_0x0290
            g.D.setDefaultLocales(r0)
            goto L_0x029a
        L_0x0290:
            O.j r0 = r0.f1319a
            r2 = 0
            java.util.Locale r0 = r0.get(r2)
            java.util.Locale.setDefault(r0)
        L_0x029a:
            if (r3 != 0) goto L_0x02a4
            androidx.fragment.app.o r0 = r1.t(r4)
            r0.i()
            goto L_0x02ab
        L_0x02a4:
            g.I r0 = r1.f5312X
            if (r0 == 0) goto L_0x02ab
            r0.c()
        L_0x02ab:
            r0 = 3
            if (r3 != r0) goto L_0x02bf
            g.G r0 = r1.f5313Y
            if (r0 != 0) goto L_0x02b9
            g.G r0 = new g.G
            r0.<init>(r1, r4)
            r1.f5313Y = r0
        L_0x02b9:
            g.G r0 = r1.f5313Y
            r0.i()
            goto L_0x02c6
        L_0x02bf:
            g.G r0 = r1.f5313Y
            if (r0 == 0) goto L_0x02c6
            r0.c()
        L_0x02c6:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: g.M.i(boolean, boolean):boolean");
    }

    public void installViewFactory() {
        LayoutInflater from = LayoutInflater.from(this.f5324k);
        if (from.getFactory() == null) {
            C0166x.setFactory2(from, this);
        } else if (!(from.getFactory2() instanceof M)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    public void invalidateOptionsMenu() {
        if (this.f5328o != null) {
            w();
            if (!this.f5328o.e()) {
                this.f5315a0 |= 1;
                if (!this.f5314Z) {
                    C0167x0.postOnAnimation(this.f5325l.getDecorView(), this.f5316b0);
                    this.f5314Z = true;
                }
            }
        }
    }

    public final void j(Window window) {
        if (this.f5325l == null) {
            Window.Callback callback = window.getCallback();
            if (!(callback instanceof F)) {
                F f2 = new F(this, callback);
                this.f5326m = f2;
                window.setCallback(f2);
                Context context = this.f5324k;
                A1 a12 = new A1(context, context.obtainStyledAttributes((AttributeSet) null, f5288j0));
                Drawable c3 = a12.c(0);
                if (c3 != null) {
                    window.setBackgroundDrawable(c3);
                }
                a12.recycle();
                this.f5325l = window;
                if (Build.VERSION.SDK_INT >= 33 && this.f5321g0 == null) {
                    setOnBackInvokedDispatcher((OnBackInvokedDispatcher) null);
                    return;
                }
                return;
            }
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    }

    public final void l(int i2, K k2, l lVar) {
        if (lVar == null) {
            if (k2 == null && i2 >= 0) {
                K[] kArr = this.f5302M;
                if (i2 < kArr.length) {
                    k2 = kArr[i2];
                }
            }
            if (k2 != null) {
                lVar = k2.h;
            }
        }
        if ((k2 == null || k2.f5282m) && !this.f5306R) {
            this.f5326m.bypassOnPanelClosed(this.f5325l.getCallback(), i2, lVar);
        }
    }

    public final void m(l lVar) {
        if (!this.f5301L) {
            this.f5301L = true;
            this.f5331r.dismissPopups();
            Window.Callback callback = this.f5325l.getCallback();
            if (callback != null && !this.f5306R) {
                callback.onPanelClosed(108, lVar);
            }
            this.f5301L = false;
        }
    }

    public final void n(K k2, boolean z2) {
        J j2;
        C0587v0 v0Var;
        if (z2 && k2.f5271a == 0 && (v0Var = this.f5331r) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) v0Var;
            actionBarOverlayLayout.e();
            if (((o) actionBarOverlayLayout.f2341e).f2602a.n()) {
                m(k2.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.f5324k.getSystemService("window");
        if (!(windowManager == null || !k2.f5282m || (j2 = k2.f5275e) == null)) {
            windowManager.removeView(j2);
            if (z2) {
                l(k2.f5271a, k2, (l) null);
            }
        }
        k2.f5280k = false;
        k2.f5281l = false;
        k2.f5282m = false;
        k2.f5276f = null;
        k2.f5283n = true;
        if (this.N == k2) {
            this.N = null;
        }
        if (k2.f5271a == 0) {
            D();
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        if (this.f5296G && this.f5290A) {
            w();
            C0427a aVar = this.f5328o;
            if (aVar != null) {
                aVar.onConfigurationChanged(configuration);
            }
        }
        C0592y a3 = C0592y.a();
        Context context = this.f5324k;
        a3.onConfigurationChanged(context);
        this.f5307S = new Configuration(context.getResources().getConfiguration());
        i(false, false);
    }

    public void onCreate(Bundle bundle) {
        String str;
        this.f5304P = true;
        i(false, true);
        s();
        Object obj = this.f5323j;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                str = u.c(activity, activity.getComponentName());
            } catch (PackageManager.NameNotFoundException e2) {
                throw new IllegalArgumentException(e2);
            } catch (IllegalArgumentException unused) {
                str = null;
            }
            if (str != null) {
                C0427a aVar = this.f5328o;
                if (aVar == null) {
                    this.f5317c0 = true;
                } else {
                    aVar.setDefaultDisplayHomeAsUpEnabled(true);
                }
            }
            synchronized (C0444s.h) {
                C0444s.e(this);
                C0444s.f5441g.add(new WeakReference(this));
            }
        }
        this.f5307S = new Configuration(this.f5324k.getResources().getConfiguration());
        this.f5305Q = true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v67, resolved type: n.K} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v68, resolved type: n.v} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v69, resolved type: n.F} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v70, resolved type: n.m0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v71, resolved type: n.C} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v72, resolved type: n.M} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v73, resolved type: n.T} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v74, resolved type: n.J} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v75, resolved type: n.t0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v76, resolved type: n.E} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v77, resolved type: n.s} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v78, resolved type: n.u} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v79, resolved type: n.A} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v80, resolved type: androidx.appcompat.widget.AppCompatButton} */
    /* JADX WARNING: type inference failed for: r1v2 */
    /* JADX WARNING: type inference failed for: r1v3, types: [android.view.View] */
    /* JADX WARNING: type inference failed for: r1v6 */
    /* JADX WARNING: type inference failed for: r10v12, types: [android.view.View] */
    /* JADX WARNING: type inference failed for: r1v11, types: [android.view.View] */
    /* JADX WARNING: type inference failed for: r1v26 */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0110, code lost:
        if (r11.equals("ImageButton") == false) goto L_0x0099;
     */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View onCreateView(android.view.View r10, java.lang.String r11, android.content.Context r12, android.util.AttributeSet r13) {
        /*
            r9 = this;
            r10 = 3
            r0 = -1
            r1 = 4
            r2 = 0
            r3 = 1
            g.P r4 = r9.f5320f0
            if (r4 != 0) goto L_0x005d
            int[] r4 = f.C0412a.f5163j
            android.content.Context r5 = r9.f5324k
            android.content.res.TypedArray r4 = r5.obtainStyledAttributes(r4)
            r6 = 116(0x74, float:1.63E-43)
            java.lang.String r6 = r4.getString(r6)
            r4.recycle()
            if (r6 != 0) goto L_0x0024
            g.P r4 = new g.P
            r4.<init>()
            r9.f5320f0 = r4
            goto L_0x005d
        L_0x0024:
            java.lang.ClassLoader r4 = r5.getClassLoader()     // Catch:{ all -> 0x003d }
            java.lang.Class r4 = r4.loadClass(r6)     // Catch:{ all -> 0x003d }
            java.lang.Class[] r5 = new java.lang.Class[r2]     // Catch:{ all -> 0x003d }
            java.lang.reflect.Constructor r4 = r4.getDeclaredConstructor(r5)     // Catch:{ all -> 0x003d }
            java.lang.Object[] r5 = new java.lang.Object[r2]     // Catch:{ all -> 0x003d }
            java.lang.Object r4 = r4.newInstance(r5)     // Catch:{ all -> 0x003d }
            g.P r4 = (g.P) r4     // Catch:{ all -> 0x003d }
            r9.f5320f0 = r4     // Catch:{ all -> 0x003d }
            goto L_0x005d
        L_0x003d:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "Failed to instantiate custom view inflater "
            r5.<init>(r7)
            r5.append(r6)
            java.lang.String r6 = ". Falling back to default."
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "AppCompatDelegate"
            android.util.Log.i(r6, r5, r4)
            g.P r4 = new g.P
            r4.<init>()
            r9.f5320f0 = r4
        L_0x005d:
            g.P r4 = r9.f5320f0
            int r5 = n.O1.f6026c
            r4.getClass()
            int[] r5 = f.C0412a.f5152A
            android.content.res.TypedArray r5 = r12.obtainStyledAttributes(r13, r5, r2, r2)
            int r6 = r5.getResourceId(r1, r2)
            if (r6 == 0) goto L_0x0077
            java.lang.String r7 = "AppCompatViewInflater"
            java.lang.String r8 = "app:theme is now deprecated. Please move to using android:theme instead."
            android.util.Log.i(r7, r8)
        L_0x0077:
            r5.recycle()
            if (r6 == 0) goto L_0x008d
            boolean r5 = r12 instanceof l.C0499d
            if (r5 == 0) goto L_0x0087
            r5 = r12
            l.d r5 = (l.C0499d) r5
            int r5 = r5.f5625a
            if (r5 == r6) goto L_0x008d
        L_0x0087:
            l.d r5 = new l.d
            r5.<init>((android.content.Context) r12, (int) r6)
            goto L_0x008e
        L_0x008d:
            r5 = r12
        L_0x008e:
            r11.getClass()
            r6 = 0
            int r7 = r11.hashCode()
            switch(r7) {
                case -1946472170: goto L_0x0137;
                case -1455429095: goto L_0x012b;
                case -1346021293: goto L_0x011f;
                case -938935918: goto L_0x0113;
                case -937446323: goto L_0x010a;
                case -658531749: goto L_0x00ff;
                case -339785223: goto L_0x00f4;
                case 776382189: goto L_0x00e9;
                case 799298502: goto L_0x00dd;
                case 1125864064: goto L_0x00d0;
                case 1413872058: goto L_0x00c3;
                case 1601505219: goto L_0x00b6;
                case 1666676343: goto L_0x00a9;
                case 2001146706: goto L_0x009c;
                default: goto L_0x0099;
            }
        L_0x0099:
            r1 = -1
            goto L_0x0142
        L_0x009c:
            java.lang.String r1 = "Button"
            boolean r1 = r11.equals(r1)
            if (r1 != 0) goto L_0x00a5
            goto L_0x0099
        L_0x00a5:
            r1 = 13
            goto L_0x0142
        L_0x00a9:
            java.lang.String r1 = "EditText"
            boolean r1 = r11.equals(r1)
            if (r1 != 0) goto L_0x00b2
            goto L_0x0099
        L_0x00b2:
            r1 = 12
            goto L_0x0142
        L_0x00b6:
            java.lang.String r1 = "CheckBox"
            boolean r1 = r11.equals(r1)
            if (r1 != 0) goto L_0x00bf
            goto L_0x0099
        L_0x00bf:
            r1 = 11
            goto L_0x0142
        L_0x00c3:
            java.lang.String r1 = "AutoCompleteTextView"
            boolean r1 = r11.equals(r1)
            if (r1 != 0) goto L_0x00cc
            goto L_0x0099
        L_0x00cc:
            r1 = 10
            goto L_0x0142
        L_0x00d0:
            java.lang.String r1 = "ImageView"
            boolean r1 = r11.equals(r1)
            if (r1 != 0) goto L_0x00d9
            goto L_0x0099
        L_0x00d9:
            r1 = 9
            goto L_0x0142
        L_0x00dd:
            java.lang.String r1 = "ToggleButton"
            boolean r1 = r11.equals(r1)
            if (r1 != 0) goto L_0x00e6
            goto L_0x0099
        L_0x00e6:
            r1 = 8
            goto L_0x0142
        L_0x00e9:
            java.lang.String r1 = "RadioButton"
            boolean r1 = r11.equals(r1)
            if (r1 != 0) goto L_0x00f2
            goto L_0x0099
        L_0x00f2:
            r1 = 7
            goto L_0x0142
        L_0x00f4:
            java.lang.String r1 = "Spinner"
            boolean r1 = r11.equals(r1)
            if (r1 != 0) goto L_0x00fd
            goto L_0x0099
        L_0x00fd:
            r1 = 6
            goto L_0x0142
        L_0x00ff:
            java.lang.String r1 = "SeekBar"
            boolean r1 = r11.equals(r1)
            if (r1 != 0) goto L_0x0108
            goto L_0x0099
        L_0x0108:
            r1 = 5
            goto L_0x0142
        L_0x010a:
            java.lang.String r7 = "ImageButton"
            boolean r7 = r11.equals(r7)
            if (r7 != 0) goto L_0x0142
            goto L_0x0099
        L_0x0113:
            java.lang.String r1 = "TextView"
            boolean r1 = r11.equals(r1)
            if (r1 != 0) goto L_0x011d
            goto L_0x0099
        L_0x011d:
            r1 = 3
            goto L_0x0142
        L_0x011f:
            java.lang.String r1 = "MultiAutoCompleteTextView"
            boolean r1 = r11.equals(r1)
            if (r1 != 0) goto L_0x0129
            goto L_0x0099
        L_0x0129:
            r1 = 2
            goto L_0x0142
        L_0x012b:
            java.lang.String r1 = "CheckedTextView"
            boolean r1 = r11.equals(r1)
            if (r1 != 0) goto L_0x0135
            goto L_0x0099
        L_0x0135:
            r1 = 1
            goto L_0x0142
        L_0x0137:
            java.lang.String r1 = "RatingBar"
            boolean r1 = r11.equals(r1)
            if (r1 != 0) goto L_0x0141
            goto L_0x0099
        L_0x0141:
            r1 = 0
        L_0x0142:
            switch(r1) {
                case 0: goto L_0x0190;
                case 1: goto L_0x018a;
                case 2: goto L_0x0184;
                case 3: goto L_0x017f;
                case 4: goto L_0x0179;
                case 5: goto L_0x0173;
                case 6: goto L_0x016d;
                case 7: goto L_0x0168;
                case 8: goto L_0x0162;
                case 9: goto L_0x015c;
                case 10: goto L_0x0157;
                case 11: goto L_0x0152;
                case 12: goto L_0x014c;
                case 13: goto L_0x0147;
                default: goto L_0x0145;
            }
        L_0x0145:
            r1 = r6
            goto L_0x0195
        L_0x0147:
            androidx.appcompat.widget.AppCompatButton r1 = r4.b(r5, r13)
            goto L_0x0195
        L_0x014c:
            n.A r1 = new n.A
            r1.<init>(r5, r13)
            goto L_0x0195
        L_0x0152:
            n.u r1 = r4.c(r5, r13)
            goto L_0x0195
        L_0x0157:
            n.s r1 = r4.a(r5, r13)
            goto L_0x0195
        L_0x015c:
            n.E r1 = new n.E
            r1.<init>(r5, r13)
            goto L_0x0195
        L_0x0162:
            n.t0 r1 = new n.t0
            r1.<init>(r5, r13)
            goto L_0x0195
        L_0x0168:
            n.J r1 = r4.d(r5, r13)
            goto L_0x0195
        L_0x016d:
            n.T r1 = new n.T
            r1.<init>((android.content.Context) r5, (android.util.AttributeSet) r13)
            goto L_0x0195
        L_0x0173:
            n.M r1 = new n.M
            r1.<init>(r5, r13)
            goto L_0x0195
        L_0x0179:
            n.C r1 = new n.C
            r1.<init>(r5, r13)
            goto L_0x0195
        L_0x017f:
            n.m0 r1 = r4.e(r5, r13)
            goto L_0x0195
        L_0x0184:
            n.F r1 = new n.F
            r1.<init>(r5, r13)
            goto L_0x0195
        L_0x018a:
            n.v r1 = new n.v
            r1.<init>(r5, r13)
            goto L_0x0195
        L_0x0190:
            n.K r1 = new n.K
            r1.<init>(r5, r13)
        L_0x0195:
            if (r1 != 0) goto L_0x01e5
            if (r12 == r5) goto L_0x01e5
            java.lang.Object[] r12 = r4.f5349a
            java.lang.String r1 = "view"
            boolean r1 = r11.equals(r1)
            if (r1 == 0) goto L_0x01a9
            java.lang.String r11 = "class"
            java.lang.String r11 = r13.getAttributeValue(r6, r11)
        L_0x01a9:
            r12[r2] = r5     // Catch:{ Exception -> 0x01e0, all -> 0x01ca }
            r12[r3] = r13     // Catch:{ Exception -> 0x01e0, all -> 0x01ca }
            r1 = 46
            int r1 = r11.indexOf(r1)     // Catch:{ Exception -> 0x01e0, all -> 0x01ca }
            if (r0 != r1) goto L_0x01d1
            r0 = 0
        L_0x01b6:
            java.lang.String[] r1 = g.P.f5348g     // Catch:{ Exception -> 0x01e0, all -> 0x01ca }
            if (r0 >= r10) goto L_0x01cc
            r1 = r1[r0]     // Catch:{ Exception -> 0x01e0, all -> 0x01ca }
            android.view.View r1 = r4.f(r5, r11, r1)     // Catch:{ Exception -> 0x01e0, all -> 0x01ca }
            if (r1 == 0) goto L_0x01c8
            r12[r2] = r6
            r12[r3] = r6
            r6 = r1
            goto L_0x01e4
        L_0x01c8:
            int r0 = r0 + r3
            goto L_0x01b6
        L_0x01ca:
            r10 = move-exception
            goto L_0x01db
        L_0x01cc:
            r12[r2] = r6
            r12[r3] = r6
            goto L_0x01e4
        L_0x01d1:
            android.view.View r10 = r4.f(r5, r11, r6)     // Catch:{ Exception -> 0x01e0, all -> 0x01ca }
            r12[r2] = r6
            r12[r3] = r6
            r6 = r10
            goto L_0x01e4
        L_0x01db:
            r12[r2] = r6
            r12[r3] = r6
            throw r10
        L_0x01e0:
            r12[r2] = r6
            r12[r3] = r6
        L_0x01e4:
            r1 = r6
        L_0x01e5:
            if (r1 == 0) goto L_0x0256
            android.content.Context r10 = r1.getContext()
            boolean r11 = r10 instanceof android.content.ContextWrapper
            if (r11 == 0) goto L_0x020d
            boolean r11 = r1.hasOnClickListeners()
            if (r11 != 0) goto L_0x01f6
            goto L_0x020d
        L_0x01f6:
            int[] r11 = g.P.f5344c
            android.content.res.TypedArray r10 = r10.obtainStyledAttributes(r13, r11)
            java.lang.String r11 = r10.getString(r2)
            if (r11 == 0) goto L_0x020a
            g.P$a r12 = new g.P$a
            r12.<init>(r1, r11)
            r1.setOnClickListener(r12)
        L_0x020a:
            r10.recycle()
        L_0x020d:
            int r10 = android.os.Build.VERSION.SDK_INT
            r11 = 28
            if (r10 <= r11) goto L_0x0214
            goto L_0x0256
        L_0x0214:
            int[] r10 = g.P.f5345d
            android.content.res.TypedArray r10 = r5.obtainStyledAttributes(r13, r10)
            boolean r11 = r10.hasValue(r2)
            if (r11 == 0) goto L_0x0227
            boolean r11 = r10.getBoolean(r2, r2)
            S.C0167x0.setAccessibilityHeading(r1, r11)
        L_0x0227:
            r10.recycle()
            int[] r10 = g.P.f5346e
            android.content.res.TypedArray r10 = r5.obtainStyledAttributes(r13, r10)
            boolean r11 = r10.hasValue(r2)
            if (r11 == 0) goto L_0x023d
            java.lang.String r11 = r10.getString(r2)
            S.C0167x0.setAccessibilityPaneTitle(r1, r11)
        L_0x023d:
            r10.recycle()
            int[] r10 = g.P.f5347f
            android.content.res.TypedArray r10 = r5.obtainStyledAttributes(r13, r10)
            boolean r11 = r10.hasValue(r2)
            if (r11 == 0) goto L_0x0253
            boolean r11 = r10.getBoolean(r2, r2)
            S.C0167x0.setScreenReaderFocusable(r1, r11)
        L_0x0253:
            r10.recycle()
        L_0x0256:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: g.M.onCreateView(android.view.View, java.lang.String, android.content.Context, android.util.AttributeSet):android.view.View");
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onDestroy() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f5323j
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L_0x0011
            java.lang.Object r0 = g.C0444s.h
            monitor-enter(r0)
            g.C0444s.e(r3)     // Catch:{ all -> 0x000e }
            monitor-exit(r0)     // Catch:{ all -> 0x000e }
            goto L_0x0011
        L_0x000e:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x000e }
            throw r1
        L_0x0011:
            boolean r0 = r3.f5314Z
            if (r0 == 0) goto L_0x0020
            android.view.Window r0 = r3.f5325l
            android.view.View r0 = r0.getDecorView()
            g.t r1 = r3.f5316b0
            r0.removeCallbacks(r1)
        L_0x0020:
            r0 = 1
            r3.f5306R = r0
            int r0 = r3.f5308T
            r1 = -100
            if (r0 == r1) goto L_0x004d
            java.lang.Object r0 = r3.f5323j
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L_0x004d
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L_0x004d
            s.l r0 = f5287i0
            java.lang.Object r1 = r3.f5323j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.f5308T
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L_0x005c
        L_0x004d:
            s.l r0 = f5287i0
            java.lang.Object r1 = r3.f5323j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L_0x005c:
            g.a r0 = r3.f5328o
            if (r0 == 0) goto L_0x0063
            r0.f()
        L_0x0063:
            g.I r0 = r3.f5312X
            if (r0 == 0) goto L_0x006a
            r0.c()
        L_0x006a:
            g.G r0 = r3.f5313Y
            if (r0 == 0) goto L_0x0071
            r0.c()
        L_0x0071:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g.M.onDestroy():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0048, code lost:
        if (r6.j() != false) goto L_0x004a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onMenuModeChange(m.l r6) {
        /*
            r5 = this;
            n.v0 r6 = r5.f5331r
            r0 = 1
            r1 = 0
            if (r6 == 0) goto L_0x00d3
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = (androidx.appcompat.widget.ActionBarOverlayLayout) r6
            r6.e()
            n.w0 r6 = r6.f2341e
            androidx.appcompat.widget.o r6 = (androidx.appcompat.widget.o) r6
            androidx.appcompat.widget.Toolbar r6 = r6.f2602a
            int r2 = r6.getVisibility()
            if (r2 != 0) goto L_0x00d3
            androidx.appcompat.widget.ActionMenuView r6 = r6.f2506a
            if (r6 == 0) goto L_0x00d3
            boolean r6 = r6.f2366s
            if (r6 == 0) goto L_0x00d3
            android.content.Context r6 = r5.f5324k
            android.view.ViewConfiguration r6 = android.view.ViewConfiguration.get(r6)
            boolean r6 = r6.hasPermanentMenuKey()
            if (r6 == 0) goto L_0x004a
            n.v0 r6 = r5.f5331r
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = (androidx.appcompat.widget.ActionBarOverlayLayout) r6
            r6.e()
            n.w0 r6 = r6.f2341e
            androidx.appcompat.widget.o r6 = (androidx.appcompat.widget.o) r6
            androidx.appcompat.widget.Toolbar r6 = r6.f2602a
            androidx.appcompat.widget.ActionMenuView r6 = r6.f2506a
            if (r6 == 0) goto L_0x00d3
            androidx.appcompat.widget.a r6 = r6.f2367t
            if (r6 == 0) goto L_0x00d3
            androidx.appcompat.widget.a$b r2 = r6.f2557z
            if (r2 != 0) goto L_0x004a
            boolean r6 = r6.j()
            if (r6 == 0) goto L_0x00d3
        L_0x004a:
            android.view.Window r6 = r5.f5325l
            android.view.Window$Callback r6 = r6.getCallback()
            n.v0 r2 = r5.f5331r
            androidx.appcompat.widget.ActionBarOverlayLayout r2 = (androidx.appcompat.widget.ActionBarOverlayLayout) r2
            r2.e()
            n.w0 r2 = r2.f2341e
            androidx.appcompat.widget.o r2 = (androidx.appcompat.widget.o) r2
            androidx.appcompat.widget.Toolbar r2 = r2.f2602a
            boolean r2 = r2.n()
            r3 = 108(0x6c, float:1.51E-43)
            if (r2 == 0) goto L_0x008c
            n.v0 r0 = r5.f5331r
            androidx.appcompat.widget.ActionBarOverlayLayout r0 = (androidx.appcompat.widget.ActionBarOverlayLayout) r0
            r0.e()
            n.w0 r0 = r0.f2341e
            androidx.appcompat.widget.o r0 = (androidx.appcompat.widget.o) r0
            androidx.appcompat.widget.Toolbar r0 = r0.f2602a
            androidx.appcompat.widget.ActionMenuView r0 = r0.f2506a
            if (r0 == 0) goto L_0x007e
            androidx.appcompat.widget.a r0 = r0.f2367t
            if (r0 == 0) goto L_0x007e
            boolean r0 = r0.i()
        L_0x007e:
            boolean r0 = r5.f5306R
            if (r0 != 0) goto L_0x00d2
            g.K r0 = r5.v(r1)
            m.l r0 = r0.h
            r6.onPanelClosed(r3, r0)
            return
        L_0x008c:
            if (r6 == 0) goto L_0x00d2
            boolean r2 = r5.f5306R
            if (r2 != 0) goto L_0x00d2
            boolean r2 = r5.f5314Z
            if (r2 == 0) goto L_0x00a9
            int r2 = r5.f5315a0
            r0 = r0 & r2
            if (r0 == 0) goto L_0x00a9
            android.view.Window r0 = r5.f5325l
            android.view.View r0 = r0.getDecorView()
            g.t r2 = r5.f5316b0
            r0.removeCallbacks(r2)
            r2.run()
        L_0x00a9:
            g.K r0 = r5.v(r1)
            m.l r2 = r0.h
            if (r2 == 0) goto L_0x00d2
            boolean r4 = r0.f5284o
            if (r4 != 0) goto L_0x00d2
            android.view.View r4 = r0.f5277g
            boolean r1 = r6.onPreparePanel(r1, r4, r2)
            if (r1 == 0) goto L_0x00d2
            m.l r0 = r0.h
            r6.onMenuOpened(r3, r0)
            n.v0 r6 = r5.f5331r
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = (androidx.appcompat.widget.ActionBarOverlayLayout) r6
            r6.e()
            n.w0 r6 = r6.f2341e
            androidx.appcompat.widget.o r6 = (androidx.appcompat.widget.o) r6
            androidx.appcompat.widget.Toolbar r6 = r6.f2602a
            r6.t()
        L_0x00d2:
            return
        L_0x00d3:
            g.K r6 = r5.v(r1)
            r6.f5283n = r0
            r5.n(r6, r1)
            r0 = 0
            r5.z(r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g.M.onMenuModeChange(m.l):void");
    }

    public void onPostCreate(Bundle bundle) {
        r();
    }

    public void onPostResume() {
        w();
        C0427a aVar = this.f5328o;
        if (aVar != null) {
            aVar.setShowHideAnimationEnabled(true);
        }
    }

    public void onStart() {
        i(true, false);
    }

    public void onStop() {
        w();
        C0427a aVar = this.f5328o;
        if (aVar != null) {
            aVar.setShowHideAnimationEnabled(false);
        }
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0037, code lost:
        if (r4 != false) goto L_0x013b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00f0, code lost:
        if (r7.i() != false) goto L_0x0111;
     */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x011b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean p(android.view.KeyEvent r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.f5323j
            boolean r1 = r0 instanceof S.C0162v
            r2 = 1
            if (r1 != 0) goto L_0x000b
            boolean r0 = r0 instanceof g.O
            if (r0 == 0) goto L_0x001b
        L_0x000b:
            android.view.Window r0 = r6.f5325l
            android.view.View r0 = r0.getDecorView()
            if (r0 == 0) goto L_0x001b
            boolean r0 = Y1.H.l(r0, r7)
            if (r0 == 0) goto L_0x001b
            goto L_0x013b
        L_0x001b:
            int r0 = r7.getKeyCode()
            r1 = 0
            r3 = 82
            if (r0 != r3) goto L_0x003f
            g.F r0 = r6.f5326m
            android.view.Window r4 = r6.f5325l
            android.view.Window$Callback r4 = r4.getCallback()
            r0.getClass()
            r0.f5262d = r2     // Catch:{ all -> 0x003b }
            boolean r4 = r4.dispatchKeyEvent(r7)     // Catch:{ all -> 0x003b }
            r0.f5262d = r1
            if (r4 == 0) goto L_0x003f
            goto L_0x013b
        L_0x003b:
            r7 = move-exception
            r0.f5262d = r1
            throw r7
        L_0x003f:
            int r0 = r7.getKeyCode()
            int r4 = r7.getAction()
            r5 = 4
            if (r4 != 0) goto L_0x006f
            if (r0 == r5) goto L_0x0062
            if (r0 == r3) goto L_0x0050
            goto L_0x013c
        L_0x0050:
            int r0 = r7.getRepeatCount()
            if (r0 != 0) goto L_0x013b
            g.K r0 = r6.v(r1)
            boolean r1 = r0.f5282m
            if (r1 != 0) goto L_0x013b
            r6.B(r0, r7)
            return r2
        L_0x0062:
            int r7 = r7.getFlags()
            r7 = r7 & 128(0x80, float:1.794E-43)
            if (r7 == 0) goto L_0x006b
            goto L_0x006c
        L_0x006b:
            r2 = 0
        L_0x006c:
            r6.f5303O = r2
            return r1
        L_0x006f:
            if (r0 == r5) goto L_0x0135
            if (r0 == r3) goto L_0x0075
            goto L_0x013c
        L_0x0075:
            l.b r0 = r6.f5334u
            if (r0 == 0) goto L_0x007b
            goto L_0x013b
        L_0x007b:
            g.K r0 = r6.v(r1)
            n.v0 r3 = r6.f5331r
            android.content.Context r4 = r6.f5324k
            if (r3 == 0) goto L_0x00f3
            androidx.appcompat.widget.ActionBarOverlayLayout r3 = (androidx.appcompat.widget.ActionBarOverlayLayout) r3
            r3.e()
            n.w0 r3 = r3.f2341e
            androidx.appcompat.widget.o r3 = (androidx.appcompat.widget.o) r3
            androidx.appcompat.widget.Toolbar r3 = r3.f2602a
            int r5 = r3.getVisibility()
            if (r5 != 0) goto L_0x00f3
            androidx.appcompat.widget.ActionMenuView r3 = r3.f2506a
            if (r3 == 0) goto L_0x00f3
            boolean r3 = r3.f2366s
            if (r3 == 0) goto L_0x00f3
            android.view.ViewConfiguration r3 = android.view.ViewConfiguration.get(r4)
            boolean r3 = r3.hasPermanentMenuKey()
            if (r3 != 0) goto L_0x00f3
            n.v0 r3 = r6.f5331r
            androidx.appcompat.widget.ActionBarOverlayLayout r3 = (androidx.appcompat.widget.ActionBarOverlayLayout) r3
            r3.e()
            n.w0 r3 = r3.f2341e
            androidx.appcompat.widget.o r3 = (androidx.appcompat.widget.o) r3
            androidx.appcompat.widget.Toolbar r3 = r3.f2602a
            boolean r3 = r3.n()
            if (r3 != 0) goto L_0x00d7
            boolean r3 = r6.f5306R
            if (r3 != 0) goto L_0x0113
            boolean r7 = r6.B(r0, r7)
            if (r7 == 0) goto L_0x0113
            n.v0 r7 = r6.f5331r
            androidx.appcompat.widget.ActionBarOverlayLayout r7 = (androidx.appcompat.widget.ActionBarOverlayLayout) r7
            r7.e()
            n.w0 r7 = r7.f2341e
            androidx.appcompat.widget.o r7 = (androidx.appcompat.widget.o) r7
            androidx.appcompat.widget.Toolbar r7 = r7.f2602a
            boolean r7 = r7.t()
            goto L_0x0119
        L_0x00d7:
            n.v0 r7 = r6.f5331r
            androidx.appcompat.widget.ActionBarOverlayLayout r7 = (androidx.appcompat.widget.ActionBarOverlayLayout) r7
            r7.e()
            n.w0 r7 = r7.f2341e
            androidx.appcompat.widget.o r7 = (androidx.appcompat.widget.o) r7
            androidx.appcompat.widget.Toolbar r7 = r7.f2602a
            androidx.appcompat.widget.ActionMenuView r7 = r7.f2506a
            if (r7 == 0) goto L_0x0113
            androidx.appcompat.widget.a r7 = r7.f2367t
            if (r7 == 0) goto L_0x0113
            boolean r7 = r7.i()
            if (r7 == 0) goto L_0x0113
            goto L_0x0111
        L_0x00f3:
            boolean r3 = r0.f5282m
            if (r3 != 0) goto L_0x0115
            boolean r5 = r0.f5281l
            if (r5 == 0) goto L_0x00fc
            goto L_0x0115
        L_0x00fc:
            boolean r3 = r0.f5280k
            if (r3 == 0) goto L_0x0113
            boolean r3 = r0.f5284o
            if (r3 == 0) goto L_0x010b
            r0.f5280k = r1
            boolean r3 = r6.B(r0, r7)
            goto L_0x010c
        L_0x010b:
            r3 = 1
        L_0x010c:
            if (r3 == 0) goto L_0x0113
            r6.z(r0, r7)
        L_0x0111:
            r7 = 1
            goto L_0x0119
        L_0x0113:
            r7 = 0
            goto L_0x0119
        L_0x0115:
            r6.n(r0, r2)
            r7 = r3
        L_0x0119:
            if (r7 == 0) goto L_0x013b
            android.content.Context r7 = r4.getApplicationContext()
            java.lang.String r0 = "audio"
            java.lang.Object r7 = r7.getSystemService(r0)
            android.media.AudioManager r7 = (android.media.AudioManager) r7
            if (r7 == 0) goto L_0x012d
            r7.playSoundEffect(r1)
            return r2
        L_0x012d:
            java.lang.String r7 = "AppCompatDelegate"
            java.lang.String r0 = "Couldn't get audio manager"
            android.util.Log.w(r7, r0)
            return r2
        L_0x0135:
            boolean r7 = r6.y()
            if (r7 == 0) goto L_0x013c
        L_0x013b:
            return r2
        L_0x013c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: g.M.p(android.view.KeyEvent):boolean");
    }

    public final void q(int i2) {
        K v2 = v(i2);
        if (v2.h != null) {
            Bundle bundle = new Bundle();
            v2.h.saveActionViewStates(bundle);
            if (bundle.size() > 0) {
                v2.f5285p = bundle;
            }
            v2.h.stopDispatchingItemsChanged();
            v2.h.clear();
        }
        v2.f5284o = true;
        v2.f5283n = true;
        if ((i2 == 108 || i2 == 0) && this.f5331r != null) {
            K v3 = v(0);
            v3.f5280k = false;
            B(v3, (KeyEvent) null);
        }
    }

    public final void r() {
        ViewGroup viewGroup;
        CharSequence charSequence;
        Context context;
        if (!this.f5290A) {
            int[] iArr = C0412a.f5163j;
            Context context2 = this.f5324k;
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            if (obtainStyledAttributes.hasValue(117)) {
                if (obtainStyledAttributes.getBoolean(126, false)) {
                    f(1);
                } else if (obtainStyledAttributes.getBoolean(117, false)) {
                    f(108);
                }
                if (obtainStyledAttributes.getBoolean(118, false)) {
                    f(109);
                }
                if (obtainStyledAttributes.getBoolean(119, false)) {
                    f(10);
                }
                this.f5299J = obtainStyledAttributes.getBoolean(0, false);
                obtainStyledAttributes.recycle();
                s();
                this.f5325l.getDecorView();
                LayoutInflater from = LayoutInflater.from(context2);
                if (this.f5300K) {
                    viewGroup = this.f5298I ? (ViewGroup) from.inflate(R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) from.inflate(R.layout.abc_screen_simple, (ViewGroup) null);
                } else if (this.f5299J) {
                    viewGroup = (ViewGroup) from.inflate(R.layout.abc_dialog_title_material, (ViewGroup) null);
                    this.f5297H = false;
                    this.f5296G = false;
                } else if (this.f5296G) {
                    TypedValue typedValue = new TypedValue();
                    context2.getTheme().resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        context = new C0499d(context2, typedValue.resourceId);
                    } else {
                        context = context2;
                    }
                    viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.abc_screen_toolbar, (ViewGroup) null);
                    C0587v0 v0Var = (C0587v0) viewGroup.findViewById(R.id.decor_content_parent);
                    this.f5331r = v0Var;
                    v0Var.setWindowCallback(this.f5325l.getCallback());
                    if (this.f5297H) {
                        this.f5331r.initFeature(109);
                    }
                    if (this.f5294E) {
                        this.f5331r.initFeature(2);
                    }
                    if (this.f5295F) {
                        this.f5331r.initFeature(5);
                    }
                } else {
                    viewGroup = null;
                }
                if (viewGroup != null) {
                    C0167x0.setOnApplyWindowInsetsListener(viewGroup, new q(9, this));
                    if (this.f5331r == null) {
                        this.f5292C = (TextView) viewGroup.findViewById(R.id.title);
                    }
                    R1.makeOptionalFitsSystemWindows(viewGroup);
                    ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(R.id.action_bar_activity_content);
                    ViewGroup viewGroup2 = (ViewGroup) this.f5325l.findViewById(16908290);
                    if (viewGroup2 != null) {
                        while (viewGroup2.getChildCount() > 0) {
                            View childAt = viewGroup2.getChildAt(0);
                            viewGroup2.removeViewAt(0);
                            contentFrameLayout.addView(childAt);
                        }
                        viewGroup2.setId(-1);
                        contentFrameLayout.setId(16908290);
                        if (viewGroup2 instanceof FrameLayout) {
                            ((FrameLayout) viewGroup2).setForeground((Drawable) null);
                        }
                    }
                    this.f5325l.setContentView(viewGroup);
                    contentFrameLayout.setAttachListener(new C0446u(this));
                    this.f5291B = viewGroup;
                    Object obj = this.f5323j;
                    if (obj instanceof Activity) {
                        charSequence = ((Activity) obj).getTitle();
                    } else {
                        charSequence = this.f5330q;
                    }
                    if (!TextUtils.isEmpty(charSequence)) {
                        C0587v0 v0Var2 = this.f5331r;
                        if (v0Var2 != null) {
                            v0Var2.setWindowTitle(charSequence);
                        } else {
                            C0427a aVar = this.f5328o;
                            if (aVar != null) {
                                aVar.setWindowTitle(charSequence);
                            } else {
                                TextView textView = this.f5292C;
                                if (textView != null) {
                                    textView.setText(charSequence);
                                }
                            }
                        }
                    }
                    ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.f5291B.findViewById(16908290);
                    View decorView = this.f5325l.getDecorView();
                    contentFrameLayout2.setDecorPadding(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
                    TypedArray obtainStyledAttributes2 = context2.obtainStyledAttributes(iArr);
                    obtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
                    obtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
                    if (obtainStyledAttributes2.hasValue(122)) {
                        obtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
                    }
                    if (obtainStyledAttributes2.hasValue(123)) {
                        obtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
                    }
                    if (obtainStyledAttributes2.hasValue(120)) {
                        obtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
                    }
                    if (obtainStyledAttributes2.hasValue(121)) {
                        obtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
                    }
                    obtainStyledAttributes2.recycle();
                    contentFrameLayout2.requestLayout();
                    this.f5290A = true;
                    K v2 = v(0);
                    if (!this.f5306R && v2.h == null) {
                        this.f5315a0 |= 4096;
                        if (!this.f5314Z) {
                            C0167x0.postOnAnimation(this.f5325l.getDecorView(), this.f5316b0);
                            this.f5314Z = true;
                            return;
                        }
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f5296G + ", windowActionBarOverlay: " + this.f5297H + ", android:windowIsFloating: " + this.f5299J + ", windowActionModeOverlay: " + this.f5298I + ", windowNoTitle: " + this.f5300K + " }");
            }
            obtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
    }

    public final void s() {
        if (this.f5325l == null) {
            Object obj = this.f5323j;
            if (obj instanceof Activity) {
                j(((Activity) obj).getWindow());
            }
        }
        if (this.f5325l == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public void setContentView(View view) {
        r();
        ViewGroup viewGroup = (ViewGroup) this.f5291B.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f5326m.bypassOnContentChanged(this.f5325l.getCallback());
    }

    public void setHandleNativeActionModesEnabled(boolean z2) {
        this.f5339z = z2;
    }

    public void setLocalNightMode(int i2) {
        if (this.f5308T != i2) {
            this.f5308T = i2;
            if (this.f5304P) {
                i(true, true);
            }
        }
    }

    public void setOnBackInvokedDispatcher(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.setOnBackInvokedDispatcher(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.f5321g0;
        if (!(onBackInvokedDispatcher2 == null || (onBackInvokedCallback = this.f5322h0) == null)) {
            E.c(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.f5322h0 = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.f5323j;
            if ((obj instanceof Activity) && ((Activity) obj).getWindow() != null) {
                this.f5321g0 = E.a((Activity) obj);
                D();
            }
        }
        this.f5321g0 = onBackInvokedDispatcher;
        D();
    }

    public void setSupportActionBar(Toolbar toolbar) {
        CharSequence charSequence;
        Object obj = this.f5323j;
        if (obj instanceof Activity) {
            w();
            C0427a aVar = this.f5328o;
            if (!(aVar instanceof e0)) {
                this.f5329p = null;
                if (aVar != null) {
                    aVar.f();
                }
                this.f5328o = null;
                if (toolbar != null) {
                    if (obj instanceof Activity) {
                        charSequence = ((Activity) obj).getTitle();
                    } else {
                        charSequence = this.f5330q;
                    }
                    Y y2 = new Y(toolbar, charSequence, this.f5326m);
                    this.f5328o = y2;
                    this.f5326m.f5260b = y2.f5362c;
                    toolbar.setBackInvokedCallbackEnabled(true);
                } else {
                    this.f5326m.f5260b = null;
                }
                invalidateOptionsMenu();
                return;
            }
            throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
        }
    }

    public void setTheme(int i2) {
        this.f5309U = i2;
    }

    public final void setTitle(CharSequence charSequence) {
        this.f5330q = charSequence;
        C0587v0 v0Var = this.f5331r;
        if (v0Var != null) {
            v0Var.setWindowTitle(charSequence);
            return;
        }
        C0427a aVar = this.f5328o;
        if (aVar != null) {
            aVar.setWindowTitle(charSequence);
            return;
        }
        TextView textView = this.f5292C;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [U0.d, java.lang.Object] */
    public final C0275o t(Context context) {
        if (this.f5312X == null) {
            if (d.f1751d == null) {
                Context applicationContext = context.getApplicationContext();
                ? obj = new Object();
                obj.f1754c = new Object();
                obj.f1752a = applicationContext;
                obj.f1753b = (LocationManager) applicationContext.getSystemService("location");
                d.f1751d = obj;
            }
            this.f5312X = new I(this, d.f1751d);
        }
        return this.f5312X;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v0, resolved type: g.K[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: g.K} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: g.K[]} */
    /* JADX WARNING: type inference failed for: r2v1, types: [g.K, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final g.K v(int r5) {
        /*
            r4 = this;
            g.K[] r0 = r4.f5302M
            r1 = 0
            if (r0 == 0) goto L_0x0008
            int r2 = r0.length
            if (r2 > r5) goto L_0x0015
        L_0x0008:
            int r2 = r5 + 1
            g.K[] r2 = new g.K[r2]
            if (r0 == 0) goto L_0x0012
            int r3 = r0.length
            java.lang.System.arraycopy(r0, r1, r2, r1, r3)
        L_0x0012:
            r4.f5302M = r2
            r0 = r2
        L_0x0015:
            r2 = r0[r5]
            if (r2 != 0) goto L_0x0024
            g.K r2 = new g.K
            r2.<init>()
            r2.f5271a = r5
            r2.f5283n = r1
            r0[r5] = r2
        L_0x0024:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: g.M.v(int):g.K");
    }

    public final void w() {
        r();
        if (this.f5296G && this.f5328o == null) {
            Object obj = this.f5323j;
            if (obj instanceof Activity) {
                this.f5328o = new e0((Activity) obj, this.f5297H);
            } else if (obj instanceof Dialog) {
                this.f5328o = new e0((Dialog) obj);
            }
            C0427a aVar = this.f5328o;
            if (aVar != null) {
                aVar.setDefaultDisplayHomeAsUpEnabled(this.f5317c0);
            }
        }
    }

    public final int x(Context context, int i2) {
        if (i2 != -100) {
            if (i2 != -1) {
                if (i2 != 0) {
                    if (!(i2 == 1 || i2 == 2)) {
                        if (i2 == 3) {
                            if (this.f5313Y == null) {
                                this.f5313Y = new G(this, context);
                            }
                            return this.f5313Y.f();
                        }
                        throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                    }
                } else if (Build.VERSION.SDK_INT < 23 || ((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return t(context).f();
                }
            }
            return i2;
        }
        return -1;
    }

    public final boolean y() {
        boolean z2 = this.f5303O;
        this.f5303O = false;
        K v2 = v(0);
        if (!v2.f5282m) {
            C0497b bVar = this.f5334u;
            if (bVar != null) {
                bVar.finish();
                return true;
            }
            w();
            C0427a aVar = this.f5328o;
            if (aVar == null || !aVar.b()) {
                return false;
            }
        } else if (!z2) {
            n(v2, true);
            return true;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0159, code lost:
        if (r3 != null) goto L_0x015b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0179, code lost:
        if (r3.f5789i.getCount() > 0) goto L_0x017b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x01d6  */
    /* JADX WARNING: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void z(g.K r18, android.view.KeyEvent r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            boolean r2 = r1.f5282m
            if (r2 != 0) goto L_0x01dc
            boolean r2 = r0.f5306R
            if (r2 == 0) goto L_0x000e
            goto L_0x01dc
        L_0x000e:
            int r2 = r1.f5271a
            android.content.Context r3 = r0.f5324k
            if (r2 != 0) goto L_0x0025
            android.content.res.Resources r4 = r3.getResources()
            android.content.res.Configuration r4 = r4.getConfiguration()
            int r4 = r4.screenLayout
            r4 = r4 & 15
            r5 = 4
            if (r4 != r5) goto L_0x0025
            goto L_0x01dc
        L_0x0025:
            android.view.Window r4 = r0.f5325l
            android.view.Window$Callback r4 = r4.getCallback()
            r5 = 1
            if (r4 == 0) goto L_0x003a
            m.l r6 = r1.h
            boolean r4 = r4.onMenuOpened(r2, r6)
            if (r4 != 0) goto L_0x003a
            r0.n(r1, r5)
            return
        L_0x003a:
            java.lang.String r4 = "window"
            java.lang.Object r4 = r3.getSystemService(r4)
            android.view.WindowManager r4 = (android.view.WindowManager) r4
            if (r4 != 0) goto L_0x0046
            goto L_0x01dc
        L_0x0046:
            boolean r6 = r17.B(r18, r19)
            if (r6 != 0) goto L_0x004e
            goto L_0x01dc
        L_0x004e:
            g.J r6 = r1.f5275e
            r7 = 0
            r8 = -2
            if (r6 == 0) goto L_0x006b
            boolean r9 = r1.f5283n
            if (r9 == 0) goto L_0x0059
            goto L_0x006b
        L_0x0059:
            android.view.View r3 = r1.f5277g
            if (r3 == 0) goto L_0x01b4
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            if (r3 == 0) goto L_0x01b4
            int r3 = r3.width
            r6 = -1
            if (r3 != r6) goto L_0x01b4
            r10 = -1
            goto L_0x01b5
        L_0x006b:
            if (r6 != 0) goto L_0x00e6
            r0.w()
            g.a r6 = r0.f5328o
            if (r6 == 0) goto L_0x0079
            android.content.Context r6 = r6.d()
            goto L_0x007a
        L_0x0079:
            r6 = 0
        L_0x007a:
            if (r6 != 0) goto L_0x007d
            goto L_0x007e
        L_0x007d:
            r3 = r6
        L_0x007e:
            android.util.TypedValue r6 = new android.util.TypedValue
            r6.<init>()
            android.content.res.Resources r9 = r3.getResources()
            android.content.res.Resources$Theme r9 = r9.newTheme()
            android.content.res.Resources$Theme r10 = r3.getTheme()
            r9.setTo(r10)
            r10 = 2130903044(0x7f030004, float:1.7412895E38)
            r9.resolveAttribute(r10, r6, r5)
            int r10 = r6.resourceId
            if (r10 == 0) goto L_0x009f
            r9.applyStyle(r10, r5)
        L_0x009f:
            r10 = 2130903924(0x7f030374, float:1.741468E38)
            r9.resolveAttribute(r10, r6, r5)
            int r6 = r6.resourceId
            if (r6 == 0) goto L_0x00ad
            r9.applyStyle(r6, r5)
            goto L_0x00b3
        L_0x00ad:
            r6 = 2131821071(0x7f11020f, float:1.9274875E38)
            r9.applyStyle(r6, r5)
        L_0x00b3:
            l.d r6 = new l.d
            r6.<init>((android.content.Context) r3, (int) r7)
            android.content.res.Resources$Theme r3 = r6.getTheme()
            r3.setTo(r9)
            r1.f5279j = r6
            int[] r3 = f.C0412a.f5163j
            android.content.res.TypedArray r3 = r6.obtainStyledAttributes(r3)
            r6 = 86
            int r6 = r3.getResourceId(r6, r7)
            r1.f5272b = r6
            int r6 = r3.getResourceId(r5, r7)
            r1.f5274d = r6
            r3.recycle()
            g.J r3 = new g.J
            l.d r6 = r1.f5279j
            r3.<init>(r0, r6)
            r1.f5275e = r3
            r3 = 81
            r1.f5273c = r3
            goto L_0x00f5
        L_0x00e6:
            boolean r3 = r1.f5283n
            if (r3 == 0) goto L_0x00f5
            int r3 = r6.getChildCount()
            if (r3 <= 0) goto L_0x00f5
            g.J r3 = r1.f5275e
            r3.removeAllViews()
        L_0x00f5:
            android.view.View r3 = r1.f5277g
            if (r3 == 0) goto L_0x00fc
            r1.f5276f = r3
            goto L_0x015b
        L_0x00fc:
            m.l r3 = r1.h
            if (r3 != 0) goto L_0x0102
            goto L_0x01da
        L_0x0102:
            g.L r3 = r0.f5333t
            if (r3 != 0) goto L_0x010d
            g.L r3 = new g.L
            r3.<init>(r0)
            r0.f5333t = r3
        L_0x010d:
            g.L r3 = r0.f5333t
            m.h r6 = r1.f5278i
            if (r6 != 0) goto L_0x0129
            m.h r6 = new m.h
            l.d r9 = r1.f5279j
            r10 = 2131427344(0x7f0b0010, float:1.8476302E38)
            r6.<init>((android.content.Context) r9, (int) r10)
            r1.f5278i = r6
            r6.setCallback(r3)
            m.l r3 = r1.h
            m.h r6 = r1.f5278i
            r3.addMenuPresenter(r6)
        L_0x0129:
            m.h r3 = r1.f5278i
            g.J r6 = r1.f5275e
            androidx.appcompat.view.menu.ExpandedMenuView r9 = r3.f5785d
            if (r9 != 0) goto L_0x0155
            android.view.LayoutInflater r9 = r3.f5783b
            r10 = 2131427341(0x7f0b000d, float:1.8476296E38)
            android.view.View r6 = r9.inflate(r10, r6, r7)
            androidx.appcompat.view.menu.ExpandedMenuView r6 = (androidx.appcompat.view.menu.ExpandedMenuView) r6
            r3.f5785d = r6
            m.h$a r6 = r3.f5789i
            if (r6 != 0) goto L_0x0149
            m.h$a r6 = new m.h$a
            r6.<init>()
            r3.f5789i = r6
        L_0x0149:
            androidx.appcompat.view.menu.ExpandedMenuView r6 = r3.f5785d
            m.h$a r9 = r3.f5789i
            r6.setAdapter(r9)
            androidx.appcompat.view.menu.ExpandedMenuView r6 = r3.f5785d
            r6.setOnItemClickListener(r3)
        L_0x0155:
            androidx.appcompat.view.menu.ExpandedMenuView r3 = r3.f5785d
            r1.f5276f = r3
            if (r3 == 0) goto L_0x01da
        L_0x015b:
            android.view.View r3 = r1.f5276f
            if (r3 != 0) goto L_0x0161
            goto L_0x01da
        L_0x0161:
            android.view.View r3 = r1.f5277g
            if (r3 == 0) goto L_0x0166
            goto L_0x017b
        L_0x0166:
            m.h r3 = r1.f5278i
            m.h$a r6 = r3.f5789i
            if (r6 != 0) goto L_0x0173
            m.h$a r6 = new m.h$a
            r6.<init>()
            r3.f5789i = r6
        L_0x0173:
            m.h$a r3 = r3.f5789i
            int r3 = r3.getCount()
            if (r3 <= 0) goto L_0x01da
        L_0x017b:
            android.view.View r3 = r1.f5276f
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            if (r3 != 0) goto L_0x0188
            android.view.ViewGroup$LayoutParams r3 = new android.view.ViewGroup$LayoutParams
            r3.<init>(r8, r8)
        L_0x0188:
            int r6 = r1.f5272b
            g.J r9 = r1.f5275e
            r9.setBackgroundResource(r6)
            android.view.View r6 = r1.f5276f
            android.view.ViewParent r6 = r6.getParent()
            boolean r9 = r6 instanceof android.view.ViewGroup
            if (r9 == 0) goto L_0x01a0
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            android.view.View r9 = r1.f5276f
            r6.removeView(r9)
        L_0x01a0:
            g.J r6 = r1.f5275e
            android.view.View r9 = r1.f5276f
            r6.addView(r9, r3)
            android.view.View r3 = r1.f5276f
            boolean r3 = r3.hasFocus()
            if (r3 != 0) goto L_0x01b4
            android.view.View r3 = r1.f5276f
            r3.requestFocus()
        L_0x01b4:
            r10 = -2
        L_0x01b5:
            r1.f5281l = r7
            android.view.WindowManager$LayoutParams r9 = new android.view.WindowManager$LayoutParams
            r13 = 0
            r14 = 1002(0x3ea, float:1.404E-42)
            r11 = -2
            r12 = 0
            r15 = 8519680(0x820000, float:1.1938615E-38)
            r16 = -3
            r9.<init>(r10, r11, r12, r13, r14, r15, r16)
            int r3 = r1.f5273c
            r9.gravity = r3
            int r3 = r1.f5274d
            r9.windowAnimations = r3
            g.J r3 = r1.f5275e
            r4.addView(r3, r9)
            r1.f5282m = r5
            if (r2 != 0) goto L_0x01dc
            r0.D()
            return
        L_0x01da:
            r1.f5283n = r5
        L_0x01dc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g.M.z(g.K, android.view.KeyEvent):void");
    }

    public void setContentView(int i2) {
        r();
        ViewGroup viewGroup = (ViewGroup) this.f5291B.findViewById(16908290);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f5324k).inflate(i2, viewGroup);
        this.f5326m.bypassOnContentChanged(this.f5325l.getCallback());
    }

    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        r();
        ViewGroup viewGroup = (ViewGroup) this.f5291B.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f5326m.bypassOnContentChanged(this.f5325l.getCallback());
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView((View) null, str, context, attributeSet);
    }
}
