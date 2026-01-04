package androidx.fragment.app;

import H.C0086e;
import H.C0088g;
import H.C0090i;
import H.H;
import H.J;
import H.N;
import I.j;
import I.k;
import S.A;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.D;
import androidx.activity.OnBackPressedDispatcher;
import androidx.lifecycle.C0300o;
import androidx.lifecycle.C0301p;
import androidx.lifecycle.C0302q;
import androidx.lifecycle.C0308x;
import androidx.lifecycle.C0309y;
import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import c.C0353e;
import c.C0357i;
import j0.C0486a;
import j0.C0488c;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import n0.C0599d;

public class I extends ComponentActivity implements C0086e, C0088g {
    static final String LIFECYCLE_TAG = "android:support:lifecycle";
    boolean mCreated;
    final C0309y mFragmentLifecycleRegistry = new C0309y(this);
    final L mFragments = new L(new a());
    boolean mResumed;
    boolean mStopped = true;

    public class a extends N implements j, k, H, J, b0, D, C0357i, C0599d, o0, A {
        public a() {
            super((Activity) I.this, (Context) I.this, new Handler());
        }

        public final View a(int i2) {
            return I.this.findViewById(i2);
        }

        public void addMenuProvider(S.I i2) {
            I.this.addMenuProvider(i2);
        }

        public void addOnConfigurationChangedListener(R.a aVar) {
            I.this.addOnConfigurationChangedListener(aVar);
        }

        public void addOnMultiWindowModeChangedListener(R.a aVar) {
            I.this.addOnMultiWindowModeChangedListener(aVar);
        }

        public void addOnPictureInPictureModeChangedListener(R.a aVar) {
            I.this.addOnPictureInPictureModeChangedListener(aVar);
        }

        public void addOnTrimMemoryListener(R.a aVar) {
            I.this.addOnTrimMemoryListener(aVar);
        }

        public final boolean b() {
            Window window = I.this.getWindow();
            if (window == null || window.peekDecorView() == null) {
                return false;
            }
            return true;
        }

        public final C0353e getActivityResultRegistry() {
            return I.this.getActivityResultRegistry();
        }

        public final C0302q getLifecycle() {
            return I.this.mFragmentLifecycleRegistry;
        }

        public final OnBackPressedDispatcher getOnBackPressedDispatcher() {
            return I.this.getOnBackPressedDispatcher();
        }

        public final androidx.savedstate.a getSavedStateRegistry() {
            return I.this.getSavedStateRegistry();
        }

        public final a0 getViewModelStore() {
            return I.this.getViewModelStore();
        }

        public void invalidateMenu() {
            I.this.invalidateOptionsMenu();
        }

        public void onAttachFragment(FragmentManager fragmentManager, D d3) {
            I.this.onAttachFragment(d3);
        }

        public void onDump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            I.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        public void onSupportInvalidateOptionsMenu() {
            invalidateMenu();
        }

        public void removeMenuProvider(S.I i2) {
            I.this.removeMenuProvider(i2);
        }

        public void removeOnConfigurationChangedListener(R.a aVar) {
            I.this.removeOnConfigurationChangedListener(aVar);
        }

        public void removeOnMultiWindowModeChangedListener(R.a aVar) {
            I.this.removeOnMultiWindowModeChangedListener(aVar);
        }

        public void removeOnPictureInPictureModeChangedListener(R.a aVar) {
            I.this.removeOnPictureInPictureModeChangedListener(aVar);
        }

        public void removeOnTrimMemoryListener(R.a aVar) {
            I.this.removeOnTrimMemoryListener(aVar);
        }

        public void addMenuProvider(S.I i2, C0308x xVar) {
            I.this.addMenuProvider(i2, xVar);
        }

        public void addMenuProvider(S.I i2, C0308x xVar, C0301p pVar) {
            I.this.addMenuProvider(i2, xVar, pVar);
        }
    }

    public I() {
        d();
    }

    public static boolean e(FragmentManager fragmentManager) {
        I i2;
        C0301p pVar = C0301p.f3486c;
        boolean z2 = false;
        for (D d3 : fragmentManager.f3160c.f()) {
            if (d3 != null) {
                a aVar = d3.f3117u;
                if (aVar == null) {
                    i2 = null;
                } else {
                    i2 = I.this;
                }
                if (i2 != null) {
                    z2 |= e(d3.d());
                }
                F0 f02 = d3.f3091S;
                C0301p pVar2 = C0301p.f3487d;
                if (f02 != null) {
                    f02.b();
                    if (f02.f3134d.f3496c.a(pVar2)) {
                        d3.f3091S.f3134d.setCurrentState(pVar);
                        z2 = true;
                    }
                }
                if (d3.f3090R.f3496c.a(pVar2)) {
                    d3.f3090R.setCurrentState(pVar);
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final void d() {
        getSavedStateRegistry().registerSavedStateProvider(LIFECYCLE_TAG, new F(0, this));
        addOnConfigurationChangedListener(new G(this, 0));
        addOnNewIntentListener(new G(this, 1));
        addOnContextAvailableListener(new H(this));
    }

    public final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.f3203a.f3215d.f3163f.onCreateView(view, str, context, attributeSet);
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (shouldDumpInternalState(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.mCreated);
            printWriter.print(" mResumed=");
            printWriter.print(this.mResumed);
            printWriter.print(" mStopped=");
            printWriter.print(this.mStopped);
            if (getApplication() != null) {
                new C0488c(this, getViewModelStore()).dump(str2, fileDescriptor, printWriter, strArr);
            }
            this.mFragments.f3203a.f3215d.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    public FragmentManager getSupportFragmentManager() {
        return this.mFragments.f3203a.f3215d;
    }

    @Deprecated
    public C0486a getSupportLoaderManager() {
        return new C0488c(this, getViewModelStore());
    }

    public void markFragmentsCreated() {
        do {
        } while (e(getSupportFragmentManager()));
    }

    public void onActivityResult(int i2, int i3, Intent intent) {
        this.mFragments.noteStateNotSaved();
        super.onActivityResult(i2, i3, intent);
    }

    @Deprecated
    public void onAttachFragment(D d3) {
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(C0300o.ON_CREATE);
        this.mFragments.dispatchCreate();
    }

    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View dispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return dispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : dispatchFragmentsOnCreateView;
    }

    public void onDestroy() {
        super.onDestroy();
        this.mFragments.dispatchDestroy();
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(C0300o.ON_DESTROY);
    }

    public boolean onMenuItemSelected(int i2, MenuItem menuItem) {
        if (super.onMenuItemSelected(i2, menuItem)) {
            return true;
        }
        if (i2 == 6) {
            return this.mFragments.f3203a.f3215d.i();
        }
        return false;
    }

    public void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.dispatchPause();
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(C0300o.ON_PAUSE);
    }

    public void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        this.mFragments.noteStateNotSaved();
        super.onRequestPermissionsResult(i2, strArr, iArr);
    }

    public void onResume() {
        this.mFragments.noteStateNotSaved();
        super.onResume();
        this.mResumed = true;
        this.mFragments.f3203a.f3215d.w(true);
    }

    public void onResumeFragments() {
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(C0300o.ON_RESUME);
        this.mFragments.dispatchResume();
    }

    public void onStart() {
        this.mFragments.noteStateNotSaved();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            this.mFragments.dispatchActivityCreated();
        }
        this.mFragments.f3203a.f3215d.w(true);
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(C0300o.ON_START);
        this.mFragments.dispatchStart();
    }

    public void onStateNotSaved() {
        this.mFragments.noteStateNotSaved();
    }

    public void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        this.mFragments.dispatchStop();
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(C0300o.ON_STOP);
    }

    public void setEnterSharedElementCallback(N n2) {
        C0090i.setEnterSharedElementCallback(this, n2);
    }

    public void setExitSharedElementCallback(N n2) {
        C0090i.setExitSharedElementCallback(this, n2);
    }

    public void startActivityFromFragment(D d3, @SuppressLint({"UnknownNullness"}) Intent intent, int i2) {
        startActivityFromFragment(d3, intent, i2, (Bundle) null);
    }

    @Deprecated
    public void startIntentSenderFromFragment(D d3, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5, Bundle bundle) {
        if (i2 == -1) {
            C0090i.startIntentSenderForResult(this, intentSender, i2, intent, i3, i4, i5, bundle);
        } else {
            d3.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5, bundle);
        }
    }

    public void supportFinishAfterTransition() {
        C0090i.finishAfterTransition(this);
    }

    @Deprecated
    public void supportInvalidateOptionsMenu() {
        invalidateOptionsMenu();
    }

    public void supportPostponeEnterTransition() {
        C0090i.postponeEnterTransition(this);
    }

    public void supportStartPostponedEnterTransition() {
        C0090i.startPostponedEnterTransition(this);
    }

    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i2) {
    }

    public void startActivityFromFragment(D d3, @SuppressLint({"UnknownNullness"}) Intent intent, int i2, Bundle bundle) {
        if (i2 == -1) {
            C0090i.startActivityForResult(this, intent, -1, bundle);
        } else {
            d3.startActivityForResult(intent, i2, bundle);
        }
    }

    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View dispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView((View) null, str, context, attributeSet);
        return dispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : dispatchFragmentsOnCreateView;
    }

    public I(int i2) {
        super(i2);
        d();
    }
}
