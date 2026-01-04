package com.google.android.material.bottomsheet;

import C.L;
import S.C0167x0;
import S.M0;
import a1.C0221h;
import a1.C0222i;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.syrstore.buds3prosamsung.R;
import g.O;
import q1.C0681g;

public class e extends O {

    /* renamed from: f  reason: collision with root package name */
    public BottomSheetBehavior f4476f;

    /* renamed from: g  reason: collision with root package name */
    public FrameLayout f4477g;
    public CoordinatorLayout h;

    /* renamed from: i  reason: collision with root package name */
    public FrameLayout f4478i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f4479j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f4480k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f4481l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f4482m;

    /* renamed from: n  reason: collision with root package name */
    public d f4483n;

    /* renamed from: o  reason: collision with root package name */
    public final boolean f4484o;

    /* renamed from: p  reason: collision with root package name */
    public C0681g f4485p;

    /* renamed from: q  reason: collision with root package name */
    public final c f4486q;

    public e(Context context) {
        this(context, 0);
        this.f4484o = getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge}).getBoolean(0, false);
    }

    @Deprecated
    public static void setLightStatusBar(View view, boolean z2) {
        int i2;
        if (Build.VERSION.SDK_INT >= 23) {
            int systemUiVisibility = view.getSystemUiVisibility();
            if (z2) {
                i2 = systemUiVisibility | 8192;
            } else {
                i2 = systemUiVisibility & -8193;
            }
            view.setSystemUiVisibility(i2);
        }
    }

    public void cancel() {
        if (this.f4476f == null) {
            e();
        }
        BottomSheetBehavior bottomSheetBehavior = this.f4476f;
        if (!this.f4479j || bottomSheetBehavior.f4421M == 5) {
            super.cancel();
        } else {
            bottomSheetBehavior.setState(5);
        }
    }

    public final void e() {
        if (this.f4477g == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), R.layout.design_bottom_sheet_dialog, (ViewGroup) null);
            this.f4477g = frameLayout;
            this.h = (CoordinatorLayout) frameLayout.findViewById(R.id.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.f4477g.findViewById(R.id.design_bottom_sheet);
            this.f4478i = frameLayout2;
            BottomSheetBehavior q2 = BottomSheetBehavior.q(frameLayout2);
            this.f4476f = q2;
            q2.addBottomSheetCallback(this.f4486q);
            this.f4476f.setHideable(this.f4480k);
            this.f4485p = new C0681g(this.f4476f, this.f4478i);
        }
    }

    public final FrameLayout f(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        e();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f4477g.findViewById(R.id.coordinator);
        if (i2 != 0 && view == null) {
            view = getLayoutInflater().inflate(i2, coordinatorLayout, false);
        }
        if (this.f4484o) {
            C0167x0.setOnApplyWindowInsetsListener(this.f4478i, new b(this));
        }
        this.f4478i.removeAllViews();
        if (layoutParams == null) {
            this.f4478i.addView(view);
        } else {
            this.f4478i.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(R.id.touch_outside).setOnClickListener(new C0221h(this));
        C0167x0.setAccessibilityDelegate(this.f4478i, new C0222i(this));
        this.f4478i.setOnTouchListener(new L(1));
        return this.f4477g;
    }

    public void onAttachedToWindow() {
        boolean z2;
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            if (!this.f4484o || Color.alpha(window.getNavigationBarColor()) >= 255) {
                z2 = false;
            } else {
                z2 = true;
            }
            FrameLayout frameLayout = this.f4477g;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z2);
            }
            CoordinatorLayout coordinatorLayout = this.h;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z2);
            }
            M0.setDecorFitsSystemWindows(window, !z2);
            d dVar = this.f4483n;
            if (dVar != null) {
                dVar.c(window);
            }
        }
        C0681g gVar = this.f4485p;
        if (gVar != null) {
            if (this.f4480k) {
                gVar.startListeningForBackCallbacks();
            } else {
                gVar.stopListeningForBackCallbacks();
            }
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            int i2 = Build.VERSION.SDK_INT;
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            if (i2 < 23) {
                window.addFlags(67108864);
            }
            window.setLayout(-1, -1);
        }
    }

    public void onDetachedFromWindow() {
        d dVar = this.f4483n;
        if (dVar != null) {
            dVar.c((Window) null);
        }
        C0681g gVar = this.f4485p;
        if (gVar != null) {
            gVar.stopListeningForBackCallbacks();
        }
    }

    public final void onStart() {
        super.onStart();
        BottomSheetBehavior bottomSheetBehavior = this.f4476f;
        if (bottomSheetBehavior != null && bottomSheetBehavior.f4421M == 5) {
            bottomSheetBehavior.setState(4);
        }
    }

    public void setCancelable(boolean z2) {
        C0681g gVar;
        super.setCancelable(z2);
        if (this.f4480k != z2) {
            this.f4480k = z2;
            BottomSheetBehavior bottomSheetBehavior = this.f4476f;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.setHideable(z2);
            }
            if (getWindow() != null && (gVar = this.f4485p) != null) {
                if (this.f4480k) {
                    gVar.startListeningForBackCallbacks();
                } else {
                    gVar.stopListeningForBackCallbacks();
                }
            }
        }
    }

    public void setCanceledOnTouchOutside(boolean z2) {
        super.setCanceledOnTouchOutside(z2);
        if (z2 && !this.f4480k) {
            this.f4480k = true;
        }
        this.f4481l = z2;
        this.f4482m = true;
    }

    public void setContentView(int i2) {
        super.setContentView((View) f((View) null, i2, (ViewGroup.LayoutParams) null));
    }

    public void setDismissWithAnimation(boolean z2) {
        this.f4479j = z2;
    }

    public void setContentView(View view) {
        super.setContentView((View) f(view, 0, (ViewGroup.LayoutParams) null));
    }

    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView((View) f(view, 0, layoutParams));
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public e(android.content.Context r4, int r5) {
        /*
            r3 = this;
            r0 = 1
            if (r5 != 0) goto L_0x001b
            android.util.TypedValue r5 = new android.util.TypedValue
            r5.<init>()
            android.content.res.Resources$Theme r1 = r4.getTheme()
            r2 = 2130903163(0x7f03007b, float:1.7413136E38)
            boolean r1 = r1.resolveAttribute(r2, r5, r0)
            if (r1 == 0) goto L_0x0018
            int r5 = r5.resourceId
            goto L_0x001b
        L_0x0018:
            r5 = 2131821095(0x7f110227, float:1.9274923E38)
        L_0x001b:
            r3.<init>(r4, r5)
            r3.f4480k = r0
            r3.f4481l = r0
            com.google.android.material.bottomsheet.c r4 = new com.google.android.material.bottomsheet.c
            r4.<init>(r3)
            r3.f4486q = r4
            g.s r4 = r3.b()
            r4.f(r0)
            android.content.Context r4 = r3.getContext()
            android.content.res.Resources$Theme r4 = r4.getTheme()
            r5 = 2130903457(0x7f0301a1, float:1.7413733E38)
            int[] r5 = new int[]{r5}
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5)
            r5 = 0
            boolean r4 = r4.getBoolean(r5, r5)
            r3.f4484o = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.e.<init>(android.content.Context, int):void");
    }
}
