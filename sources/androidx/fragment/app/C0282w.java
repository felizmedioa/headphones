package androidx.fragment.app;

import I.c;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.n;
import androidx.lifecycle.c0;
import androidx.lifecycle.d0;
import n0.C0600e;

/* renamed from: androidx.fragment.app.w  reason: case insensitive filesystem */
public class C0282w extends D implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* renamed from: a0  reason: collision with root package name */
    public Handler f3355a0;

    /* renamed from: b0  reason: collision with root package name */
    public final r f3356b0 = new r(this);

    /* renamed from: c0  reason: collision with root package name */
    public final C0278s f3357c0 = new C0278s(this);

    /* renamed from: d0  reason: collision with root package name */
    public final C0279t f3358d0 = new C0279t(this);

    /* renamed from: e0  reason: collision with root package name */
    public int f3359e0 = 0;

    /* renamed from: f0  reason: collision with root package name */
    public int f3360f0 = 0;

    /* renamed from: g0  reason: collision with root package name */
    public boolean f3361g0 = true;

    /* renamed from: h0  reason: collision with root package name */
    public boolean f3362h0 = true;

    /* renamed from: i0  reason: collision with root package name */
    public int f3363i0 = -1;

    /* renamed from: j0  reason: collision with root package name */
    public boolean f3364j0;

    /* renamed from: k0  reason: collision with root package name */
    public final C0280u f3365k0 = new C0280u(this);

    /* renamed from: l0  reason: collision with root package name */
    public Dialog f3366l0;

    /* renamed from: m0  reason: collision with root package name */
    public boolean f3367m0;

    /* renamed from: n0  reason: collision with root package name */
    public boolean f3368n0;

    /* renamed from: o0  reason: collision with root package name */
    public boolean f3369o0;

    /* renamed from: p0  reason: collision with root package name */
    public boolean f3370p0 = false;

    public C0282w() {
    }

    public final K b() {
        return new C0281v(this, new B(this));
    }

    public void dismiss() {
        t(false, false, false);
    }

    public void dismissAllowingStateLoss() {
        t(true, false, false);
    }

    public void dismissNow() {
        t(false, false, true);
    }

    public final LayoutInflater o(Bundle bundle) {
        LayoutInflater o2 = super.o(bundle);
        boolean z2 = this.f3362h0;
        if (z2 && !this.f3364j0) {
            if (z2 && !this.f3370p0) {
                try {
                    this.f3364j0 = true;
                    Dialog u2 = u();
                    this.f3366l0 = u2;
                    if (this.f3362h0) {
                        setupDialog(u2, this.f3359e0);
                        Context e2 = e();
                        if (e2 instanceof Activity) {
                            this.f3366l0.setOwnerActivity((Activity) e2);
                        }
                        this.f3366l0.setCancelable(this.f3361g0);
                        this.f3366l0.setOnCancelListener(this.f3357c0);
                        this.f3366l0.setOnDismissListener(this.f3358d0);
                        this.f3370p0 = true;
                    } else {
                        this.f3366l0 = null;
                    }
                } finally {
                    this.f3364j0 = false;
                }
            }
            if (FragmentManager.F(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.f3366l0;
            if (dialog != null) {
                return o2.cloneInContext(dialog.getContext());
            }
        } else if (FragmentManager.F(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.f3362h0) {
                Log.d("FragmentManager", "mShowsDialog = false: " + str);
                return o2;
            }
            Log.d("FragmentManager", "mCreatingDialog = true: " + str);
        }
        return o2;
    }

    @Deprecated
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    public void onAttach(Context context) {
        super.onAttach(context);
        this.f3092T.observeForever(this.f3365k0);
        if (!this.f3369o0) {
            this.f3368n0 = false;
        }
    }

    public void onCancel(DialogInterface dialogInterface) {
    }

    public void onCreate(Bundle bundle) {
        boolean z2;
        super.onCreate(bundle);
        this.f3355a0 = new Handler();
        if (this.f3121y == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f3362h0 = z2;
        if (bundle != null) {
            this.f3359e0 = bundle.getInt("android:style", 0);
            this.f3360f0 = bundle.getInt("android:theme", 0);
            this.f3361g0 = bundle.getBoolean("android:cancelable", true);
            this.f3362h0 = bundle.getBoolean("android:showsDialog", this.f3362h0);
            this.f3363i0 = bundle.getInt("android:backStackId", -1);
        }
    }

    public void onDestroyView() {
        super.onDestroyView();
        Dialog dialog = this.f3366l0;
        if (dialog != null) {
            this.f3367m0 = true;
            dialog.setOnDismissListener((DialogInterface.OnDismissListener) null);
            this.f3366l0.dismiss();
            if (!this.f3368n0) {
                onDismiss(this.f3366l0);
            }
            this.f3366l0 = null;
            this.f3370p0 = false;
        }
    }

    public void onDetach() {
        super.onDetach();
        if (!this.f3369o0 && !this.f3368n0) {
            this.f3368n0 = true;
        }
        this.f3092T.removeObserver(this.f3365k0);
    }

    public void onDismiss(DialogInterface dialogInterface) {
        if (!this.f3367m0) {
            if (FragmentManager.F(3)) {
                Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
            }
            t(true, true, false);
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Dialog dialog = this.f3366l0;
        if (dialog != null) {
            Bundle onSaveInstanceState = dialog.onSaveInstanceState();
            onSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", onSaveInstanceState);
        }
        int i2 = this.f3359e0;
        if (i2 != 0) {
            bundle.putInt("android:style", i2);
        }
        int i3 = this.f3360f0;
        if (i3 != 0) {
            bundle.putInt("android:theme", i3);
        }
        boolean z2 = this.f3361g0;
        if (!z2) {
            bundle.putBoolean("android:cancelable", z2);
        }
        boolean z3 = this.f3362h0;
        if (!z3) {
            bundle.putBoolean("android:showsDialog", z3);
        }
        int i4 = this.f3363i0;
        if (i4 != -1) {
            bundle.putInt("android:backStackId", i4);
        }
    }

    public void onStart() {
        super.onStart();
        Dialog dialog = this.f3366l0;
        if (dialog != null) {
            this.f3367m0 = false;
            dialog.show();
            View decorView = this.f3366l0.getWindow().getDecorView();
            c0.set(decorView, this);
            d0.set(decorView, this);
            C0600e.set(decorView, this);
        }
    }

    public void onStop() {
        super.onStop();
        Dialog dialog = this.f3366l0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    public void onViewStateRestored(Bundle bundle) {
        Bundle bundle2;
        super.onViewStateRestored(bundle);
        if (this.f3366l0 != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.f3366l0.onRestoreInstanceState(bundle2);
        }
    }

    public final void p(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.p(layoutInflater, viewGroup, bundle);
        if (this.f3082I == null && this.f3366l0 != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.f3366l0.onRestoreInstanceState(bundle2);
        }
    }

    public void setCancelable(boolean z2) {
        this.f3361g0 = z2;
        Dialog dialog = this.f3366l0;
        if (dialog != null) {
            dialog.setCancelable(z2);
        }
    }

    public void setShowsDialog(boolean z2) {
        this.f3362h0 = z2;
    }

    public void setStyle(int i2, int i3) {
        if (FragmentManager.F(2)) {
            Log.d("FragmentManager", "Setting style and theme for DialogFragment " + this + " to " + i2 + ", " + i3);
        }
        this.f3359e0 = i2;
        if (i2 == 2 || i2 == 3) {
            this.f3360f0 = 16973913;
        }
        if (i3 != 0) {
            this.f3360f0 = i3;
        }
    }

    public void setupDialog(Dialog dialog, int i2) {
        if (!(i2 == 1 || i2 == 2)) {
            if (i2 == 3) {
                Window window = dialog.getWindow();
                if (window != null) {
                    window.addFlags(24);
                }
            } else {
                return;
            }
        }
        dialog.requestWindowFeature(1);
    }

    public void show(FragmentManager fragmentManager, String str) {
        this.f3368n0 = false;
        this.f3369o0 = true;
        fragmentManager.getClass();
        C0248a aVar = new C0248a(fragmentManager);
        aVar.f3384o = true;
        aVar.c(0, this, str, 1);
        aVar.e(false);
    }

    public void showNow(FragmentManager fragmentManager, String str) {
        this.f3368n0 = false;
        this.f3369o0 = true;
        fragmentManager.getClass();
        C0248a aVar = new C0248a(fragmentManager);
        aVar.f3384o = true;
        aVar.c(0, this, str, 1);
        aVar.commitNow();
    }

    public final void t(boolean z2, boolean z3, boolean z4) {
        if (!this.f3368n0) {
            this.f3368n0 = true;
            this.f3369o0 = false;
            Dialog dialog = this.f3366l0;
            if (dialog != null) {
                dialog.setOnDismissListener((DialogInterface.OnDismissListener) null);
                this.f3366l0.dismiss();
                if (!z3) {
                    if (Looper.myLooper() == this.f3355a0.getLooper()) {
                        onDismiss(this.f3366l0);
                    } else {
                        this.f3355a0.post(this.f3356b0);
                    }
                }
            }
            this.f3367m0 = true;
            if (this.f3363i0 >= 0) {
                if (z4) {
                    FragmentManager g2 = g();
                    int i2 = this.f3363i0;
                    if (i2 >= 0) {
                        g2.O(i2, 1);
                    } else {
                        throw new IllegalArgumentException(c.h(i2, "Bad id: "));
                    }
                } else {
                    g().M(this.f3363i0, 1, z2);
                }
                this.f3363i0 = -1;
                return;
            }
            C0248a aVar = new C0248a(g());
            aVar.f3384o = true;
            aVar.f(this);
            if (z4) {
                aVar.commitNow();
            } else if (z2) {
                aVar.e(true);
            } else {
                aVar.e(false);
            }
        }
    }

    public Dialog u() {
        if (FragmentManager.F(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new n(q(), this.f3360f0);
    }

    public C0282w(int i2) {
        super(i2);
    }
}
