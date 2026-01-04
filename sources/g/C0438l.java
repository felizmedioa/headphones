package g;

import H.C0090i;
import H.O;
import H.P;
import H.u;
import J.q;
import O.h;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.F;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.I;
import androidx.lifecycle.c0;
import androidx.lifecycle.d0;
import java.util.ArrayList;
import java.util.Objects;
import l.C0496a;
import l.C0497b;
import l.C0499d;
import l.C0502g;
import n.O1;
import n0.C0600e;

/* renamed from: g.l  reason: case insensitive filesystem */
public class C0438l extends I implements C0439m, O {
    private static final String DELEGATE_TAG = "androidx:appcompat";
    private C0444s mDelegate;
    private Resources mResources;

    public C0438l() {
        getSavedStateRegistry().registerSavedStateProvider(DELEGATE_TAG, new C0436j(this));
        addOnContextAvailableListener(new C0437k(this));
    }

    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        f();
        getDelegate().addContentView(view, layoutParams);
    }

    public void attachBaseContext(Context context) {
        M m2 = (M) getDelegate();
        m2.f5304P = true;
        int i2 = m2.f5308T;
        if (i2 == -100) {
            i2 = C0444s.f5436b;
        }
        int x2 = m2.x(context, i2);
        if (C0444s.d(context)) {
            C0444s.h(context);
        }
        h k2 = M.k(context);
        Configuration configuration = null;
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(M.o(context, x2, k2, (Configuration) null, false));
            } catch (IllegalStateException unused) {
            }
            super.attachBaseContext(context);
        }
        if (context instanceof C0499d) {
            try {
                ((C0499d) context).applyOverrideConfiguration(M.o(context, x2, k2, (Configuration) null, false));
            } catch (IllegalStateException unused2) {
            }
            super.attachBaseContext(context);
        }
        if (!M.f5289k0) {
            m2.attachBaseContext(context);
        } else {
            Configuration configuration2 = new Configuration();
            configuration2.uiMode = -1;
            configuration2.fontScale = 0.0f;
            Configuration configuration3 = context.createConfigurationContext(configuration2).getResources().getConfiguration();
            Configuration configuration4 = context.getResources().getConfiguration();
            configuration3.uiMode = configuration4.uiMode;
            if (!configuration3.equals(configuration4)) {
                configuration = new Configuration();
                configuration.fontScale = 0.0f;
                if (configuration3.diff(configuration4) != 0) {
                    float f2 = configuration3.fontScale;
                    float f3 = configuration4.fontScale;
                    if (f2 != f3) {
                        configuration.fontScale = f3;
                    }
                    int i3 = configuration3.mcc;
                    int i4 = configuration4.mcc;
                    if (i3 != i4) {
                        configuration.mcc = i4;
                    }
                    int i5 = configuration3.mnc;
                    int i6 = configuration4.mnc;
                    if (i5 != i6) {
                        configuration.mnc = i6;
                    }
                    int i7 = Build.VERSION.SDK_INT;
                    if (i7 >= 24) {
                        D.a(configuration3, configuration4, configuration);
                    } else if (!Objects.equals(configuration3.locale, configuration4.locale)) {
                        configuration.locale = configuration4.locale;
                    }
                    int i8 = configuration3.touchscreen;
                    int i9 = configuration4.touchscreen;
                    if (i8 != i9) {
                        configuration.touchscreen = i9;
                    }
                    int i10 = configuration3.keyboard;
                    int i11 = configuration4.keyboard;
                    if (i10 != i11) {
                        configuration.keyboard = i11;
                    }
                    int i12 = configuration3.keyboardHidden;
                    int i13 = configuration4.keyboardHidden;
                    if (i12 != i13) {
                        configuration.keyboardHidden = i13;
                    }
                    int i14 = configuration3.navigation;
                    int i15 = configuration4.navigation;
                    if (i14 != i15) {
                        configuration.navigation = i15;
                    }
                    int i16 = configuration3.navigationHidden;
                    int i17 = configuration4.navigationHidden;
                    if (i16 != i17) {
                        configuration.navigationHidden = i17;
                    }
                    int i18 = configuration3.orientation;
                    int i19 = configuration4.orientation;
                    if (i18 != i19) {
                        configuration.orientation = i19;
                    }
                    int i20 = configuration3.screenLayout & 15;
                    int i21 = configuration4.screenLayout & 15;
                    if (i20 != i21) {
                        configuration.screenLayout |= i21;
                    }
                    int i22 = configuration3.screenLayout & 192;
                    int i23 = configuration4.screenLayout & 192;
                    if (i22 != i23) {
                        configuration.screenLayout |= i23;
                    }
                    int i24 = configuration3.screenLayout & 48;
                    int i25 = configuration4.screenLayout & 48;
                    if (i24 != i25) {
                        configuration.screenLayout |= i25;
                    }
                    int i26 = configuration3.screenLayout & 768;
                    int i27 = configuration4.screenLayout & 768;
                    if (i26 != i27) {
                        configuration.screenLayout |= i27;
                    }
                    if (i7 >= 26) {
                        if ((configuration3.colorMode & 3) != (configuration4.colorMode & 3)) {
                            configuration.colorMode = configuration.colorMode | (configuration4.colorMode & 3);
                        }
                        if ((configuration3.colorMode & 12) != (configuration4.colorMode & 12)) {
                            configuration.colorMode = configuration.colorMode | (configuration4.colorMode & 12);
                        }
                    }
                    int i28 = configuration3.uiMode & 15;
                    int i29 = configuration4.uiMode & 15;
                    if (i28 != i29) {
                        configuration.uiMode |= i29;
                    }
                    int i30 = configuration3.uiMode & 48;
                    int i31 = configuration4.uiMode & 48;
                    if (i30 != i31) {
                        configuration.uiMode |= i31;
                    }
                    int i32 = configuration3.screenWidthDp;
                    int i33 = configuration4.screenWidthDp;
                    if (i32 != i33) {
                        configuration.screenWidthDp = i33;
                    }
                    int i34 = configuration3.screenHeightDp;
                    int i35 = configuration4.screenHeightDp;
                    if (i34 != i35) {
                        configuration.screenHeightDp = i35;
                    }
                    int i36 = configuration3.smallestScreenWidthDp;
                    int i37 = configuration4.smallestScreenWidthDp;
                    if (i36 != i37) {
                        configuration.smallestScreenWidthDp = i37;
                    }
                    int i38 = configuration3.densityDpi;
                    int i39 = configuration4.densityDpi;
                    if (i38 != i39) {
                        configuration.densityDpi = i39;
                    }
                }
            }
            Configuration o2 = M.o(context, x2, k2, configuration, true);
            C0499d dVar = new C0499d(context, 2131821083);
            dVar.applyOverrideConfiguration(o2);
            try {
                if (context.getTheme() != null) {
                    q.rebase(dVar.getTheme());
                }
            } catch (NullPointerException unused3) {
            }
            m2.attachBaseContext(dVar);
            context = dVar;
        }
        super.attachBaseContext(context);
    }

    public void closeOptionsMenu() {
        C0427a supportActionBar = getSupportActionBar();
        if (!getWindow().hasFeature(0)) {
            return;
        }
        if (supportActionBar == null || !supportActionBar.a()) {
            super.closeOptionsMenu();
        }
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        C0427a supportActionBar = getSupportActionBar();
        if (keyCode != 82 || supportActionBar == null || !supportActionBar.h(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    public final void f() {
        c0.set(getWindow().getDecorView(), this);
        d0.set(getWindow().getDecorView(), this);
        C0600e.set(getWindow().getDecorView(), this);
        F.set(getWindow().getDecorView(), this);
    }

    public <T extends View> T findViewById(int i2) {
        M m2 = (M) getDelegate();
        m2.r();
        return m2.f5325l.findViewById(i2);
    }

    public C0444s getDelegate() {
        if (this.mDelegate == null) {
            C0443q qVar = C0444s.f5435a;
            this.mDelegate = new M(this, (Window) null, this, this);
        }
        return this.mDelegate;
    }

    public C0430d getDrawerToggleDelegate() {
        M m2 = (M) getDelegate();
        m2.getClass();
        return new C0450y(m2);
    }

    public MenuInflater getMenuInflater() {
        Context context;
        M m2 = (M) getDelegate();
        if (m2.f5329p == null) {
            m2.w();
            C0427a aVar = m2.f5328o;
            if (aVar != null) {
                context = aVar.d();
            } else {
                context = m2.f5324k;
            }
            m2.f5329p = new C0502g(context);
        }
        return m2.f5329p;
    }

    public Resources getResources() {
        Resources resources = this.mResources;
        if (resources == null) {
            int i2 = O1.f6026c;
        }
        if (resources == null) {
            return super.getResources();
        }
        return resources;
    }

    public C0427a getSupportActionBar() {
        M m2 = (M) getDelegate();
        m2.w();
        return m2.f5328o;
    }

    public Intent getSupportParentActivityIntent() {
        return u.a(this);
    }

    public void invalidateOptionsMenu() {
        getDelegate().invalidateOptionsMenu();
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        getDelegate().onConfigurationChanged(configuration);
        if (this.mResources != null) {
            this.mResources.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    public void onContentChanged() {
        onSupportContentChanged();
    }

    public void onCreateSupportNavigateUpTaskStack(P p2) {
        p2.getClass();
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = u.a(this);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            C0438l lVar = p2.f998b;
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(lVar.getPackageManager());
            }
            ArrayList arrayList = p2.f997a;
            int size = arrayList.size();
            try {
                for (Intent b3 = u.b(lVar, component); b3 != null; b3 = u.b(lVar, b3.getComponent())) {
                    arrayList.add(size, b3);
                }
                arrayList.add(supportParentActivityIntent);
            } catch (PackageManager.NameNotFoundException e2) {
                Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                throw new IllegalArgumentException(e2);
            }
        }
    }

    public void onDestroy() {
        super.onDestroy();
        getDelegate().onDestroy();
    }

    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        Window window;
        if (Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) {
            return super.onKeyDown(i2, keyEvent);
        }
        return true;
    }

    public final boolean onMenuItemSelected(int i2, MenuItem menuItem) {
        if (super.onMenuItemSelected(i2, menuItem)) {
            return true;
        }
        C0427a supportActionBar = getSupportActionBar();
        if (menuItem.getItemId() != 16908332 || supportActionBar == null || (supportActionBar.c() & 4) == 0) {
            return false;
        }
        return onSupportNavigateUp();
    }

    public boolean onMenuOpened(int i2, Menu menu) {
        return super.onMenuOpened(i2, menu);
    }

    public void onPanelClosed(int i2, Menu menu) {
        super.onPanelClosed(i2, menu);
    }

    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        getDelegate().onPostCreate(bundle);
    }

    public void onPostResume() {
        super.onPostResume();
        getDelegate().onPostResume();
    }

    public void onStart() {
        super.onStart();
        getDelegate().onStart();
    }

    public void onStop() {
        super.onStop();
        getDelegate().onStop();
    }

    public boolean onSupportNavigateUp() {
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            return false;
        }
        if (supportShouldUpRecreateTask(supportParentActivityIntent)) {
            P p2 = new P(this);
            onCreateSupportNavigateUpTaskStack(p2);
            onPrepareSupportNavigateUpTaskStack(p2);
            p2.startActivities();
            try {
                C0090i.finishAffinity(this);
                return true;
            } catch (IllegalStateException unused) {
                finish();
                return true;
            }
        } else {
            supportNavigateUpTo(supportParentActivityIntent);
            return true;
        }
    }

    public void onTitleChanged(CharSequence charSequence, int i2) {
        super.onTitleChanged(charSequence, i2);
        getDelegate().setTitle(charSequence);
    }

    public C0497b onWindowStartingSupportActionMode(C0496a aVar) {
        return null;
    }

    public void openOptionsMenu() {
        C0427a supportActionBar = getSupportActionBar();
        if (!getWindow().hasFeature(0)) {
            return;
        }
        if (supportActionBar == null || !supportActionBar.i()) {
            super.openOptionsMenu();
        }
    }

    public void setContentView(int i2) {
        f();
        getDelegate().setContentView(i2);
    }

    public void setSupportActionBar(Toolbar toolbar) {
        getDelegate().setSupportActionBar(toolbar);
    }

    public void setTheme(int i2) {
        super.setTheme(i2);
        getDelegate().setTheme(i2);
    }

    public C0497b startSupportActionMode(C0496a aVar) {
        return getDelegate().g(aVar);
    }

    public void supportInvalidateOptionsMenu() {
        getDelegate().invalidateOptionsMenu();
    }

    public void supportNavigateUpTo(Intent intent) {
        u.navigateUpTo(this, intent);
    }

    public boolean supportRequestWindowFeature(int i2) {
        return getDelegate().f(i2);
    }

    public boolean supportShouldUpRecreateTask(Intent intent) {
        return shouldUpRecreateTask(intent);
    }

    public void setContentView(View view) {
        f();
        getDelegate().setContentView(view);
    }

    public C0438l(int i2) {
        super(i2);
        getSavedStateRegistry().registerSavedStateProvider(DELEGATE_TAG, new C0436j(this));
        addOnContextAvailableListener(new C0437k(this));
    }

    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        f();
        getDelegate().setContentView(view, layoutParams);
    }

    public void onLocalesChanged(h hVar) {
    }

    public void onNightModeChanged(int i2) {
    }

    public void onPrepareSupportNavigateUpTaskStack(P p2) {
    }

    public void onSupportActionModeFinished(C0497b bVar) {
    }

    public void onSupportActionModeStarted(C0497b bVar) {
    }

    @Deprecated
    public void setSupportProgress(int i2) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminate(boolean z2) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminateVisibility(boolean z2) {
    }

    @Deprecated
    public void setSupportProgressBarVisibility(boolean z2) {
    }

    @Deprecated
    public void onSupportContentChanged() {
    }
}
