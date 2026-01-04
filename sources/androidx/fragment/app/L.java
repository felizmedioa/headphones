package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.content.res.Configuration;
import android.os.Parcelable;
import android.view.Menu;
import androidx.fragment.app.I;
import androidx.lifecycle.b0;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.List;
import n0.C0599d;
import s.C0709l;

public final class L {

    /* renamed from: a  reason: collision with root package name */
    public final I.a f3203a;

    public L(I.a aVar) {
        this.f3203a = aVar;
    }

    public void attachHost(D d3) {
        I.a aVar = this.f3203a;
        aVar.f3215d.b(aVar, aVar, d3);
    }

    public void dispatchActivityCreated() {
        C0267j0 j0Var = this.f3203a.f3215d;
        j0Var.f3149H = false;
        j0Var.f3150I = false;
        j0Var.f3155O.f3308i = false;
        j0Var.t(4);
    }

    @Deprecated
    public void dispatchConfigurationChanged(Configuration configuration) {
        this.f3203a.f3215d.h(true, configuration);
    }

    public void dispatchCreate() {
        C0267j0 j0Var = this.f3203a.f3215d;
        j0Var.f3149H = false;
        j0Var.f3150I = false;
        j0Var.f3155O.f3308i = false;
        j0Var.t(1);
    }

    public void dispatchDestroy() {
        this.f3203a.f3215d.k();
    }

    public void dispatchDestroyView() {
        this.f3203a.f3215d.t(1);
    }

    @Deprecated
    public void dispatchLowMemory() {
        this.f3203a.f3215d.l(true);
    }

    @Deprecated
    public void dispatchMultiWindowModeChanged(boolean z2) {
        this.f3203a.f3215d.m(z2, true);
    }

    @Deprecated
    public void dispatchOptionsMenuClosed(Menu menu) {
        this.f3203a.f3215d.p(menu);
    }

    public void dispatchPause() {
        this.f3203a.f3215d.t(5);
    }

    @Deprecated
    public void dispatchPictureInPictureModeChanged(boolean z2) {
        this.f3203a.f3215d.r(z2, true);
    }

    @Deprecated
    public void dispatchReallyStop() {
    }

    public void dispatchResume() {
        C0267j0 j0Var = this.f3203a.f3215d;
        j0Var.f3149H = false;
        j0Var.f3150I = false;
        j0Var.f3155O.f3308i = false;
        j0Var.t(7);
    }

    public void dispatchStart() {
        C0267j0 j0Var = this.f3203a.f3215d;
        j0Var.f3149H = false;
        j0Var.f3150I = false;
        j0Var.f3155O.f3308i = false;
        j0Var.t(5);
    }

    public void dispatchStop() {
        C0267j0 j0Var = this.f3203a.f3215d;
        j0Var.f3150I = true;
        j0Var.f3155O.f3308i = true;
        j0Var.t(4);
    }

    @Deprecated
    public void doLoaderDestroy() {
    }

    @Deprecated
    public void doLoaderRetain() {
    }

    @Deprecated
    public void doLoaderStart() {
    }

    @Deprecated
    public void doLoaderStop(boolean z2) {
    }

    @Deprecated
    public void dumpLoaders(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public void noteStateNotSaved() {
        this.f3203a.f3215d.L();
    }

    @Deprecated
    public void reportLoaderStart() {
    }

    @Deprecated
    public void restoreAllState(Parcelable parcelable, List<D> list) {
        C0267j0 j0Var = this.f3203a.f3215d;
        if (!(j0Var.f3178v instanceof b0)) {
            n0 n0Var = j0Var.f3155O;
            HashMap hashMap = n0Var.f3304d;
            hashMap.clear();
            n0Var.f3305e.clear();
            n0Var.f3306f.clear();
            if (list != null) {
                for (D next : list) {
                    if (next != null) {
                        hashMap.put(next.f3103f, next);
                    }
                }
            }
            j0Var.T(parcelable);
            return;
        }
        j0Var.b0(new IllegalStateException("You must use restoreSaveState when your FragmentHostCallback implements ViewModelStoreOwner"));
        throw null;
    }

    @Deprecated
    public void restoreSaveState(Parcelable parcelable) {
        C0267j0 j0Var = this.f3203a.f3215d;
        if (!(j0Var.f3178v instanceof C0599d)) {
            j0Var.T(parcelable);
        } else {
            j0Var.b0(new IllegalStateException("You cannot use restoreSaveState when your FragmentHostCallback implements SavedStateRegistryOwner."));
            throw null;
        }
    }

    @Deprecated
    public void restoreAllState(Parcelable parcelable, C0269k0 k0Var) {
        C0267j0 j0Var = this.f3203a.f3215d;
        if (!(j0Var.f3178v instanceof b0)) {
            n0 n0Var = j0Var.f3155O;
            n0Var.f3304d.clear();
            n0Var.f3305e.clear();
            n0Var.f3306f.clear();
            j0Var.T(parcelable);
            return;
        }
        j0Var.b0(new IllegalStateException("You must use restoreSaveState when your FragmentHostCallback implements ViewModelStoreOwner"));
        throw null;
    }

    @Deprecated
    public void restoreLoaderNonConfig(@SuppressLint({"UnknownNullness"}) C0709l lVar) {
    }
}
