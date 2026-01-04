package g;

import S.C0167x0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.Window;
import android.widget.SpinnerAdapter;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.a;
import androidx.appcompat.widget.m;
import androidx.appcompat.widget.o;
import g.C0427a;
import java.util.ArrayList;

public final class Y extends C0427a {

    /* renamed from: a  reason: collision with root package name */
    public final o f5360a;

    /* renamed from: b  reason: collision with root package name */
    public final Window.Callback f5361b;

    /* renamed from: c  reason: collision with root package name */
    public final V f5362c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f5363d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f5364e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f5365f;

    /* renamed from: g  reason: collision with root package name */
    public final ArrayList f5366g = new ArrayList();
    public final U h = new U(this);

    public Y(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        V v2 = new V(this);
        o oVar = new o(toolbar, false);
        this.f5360a = oVar;
        callback.getClass();
        this.f5361b = callback;
        oVar.setWindowCallback(callback);
        toolbar.setOnMenuItemClickListener(v2);
        oVar.setWindowTitle(charSequence);
        this.f5362c = new V(this);
    }

    public final boolean a() {
        a aVar;
        ActionMenuView actionMenuView = this.f5360a.f2602a.f2506a;
        if (actionMenuView == null || (aVar = actionMenuView.f2367t) == null || !aVar.i()) {
            return false;
        }
        return true;
    }

    public void addOnMenuVisibilityListener(C0428b bVar) {
        this.f5366g.add(bVar);
    }

    public void addTab(C0427a.b bVar) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    public final boolean b() {
        o oVar = this.f5360a;
        m mVar = oVar.f2602a.f2499M;
        if (mVar == null || mVar.f2600b == null) {
            return false;
        }
        oVar.collapseActionView();
        return true;
    }

    public final int c() {
        return this.f5360a.f2603b;
    }

    public final Context d() {
        return this.f5360a.f2602a.getContext();
    }

    public void dispatchMenuVisibilityChanged(boolean z2) {
        if (z2 != this.f5365f) {
            this.f5365f = z2;
            ArrayList arrayList = this.f5366g;
            if (arrayList.size() > 0) {
                arrayList.get(0).getClass();
                throw new ClassCastException();
            }
        }
    }

    public final boolean e() {
        o oVar = this.f5360a;
        Toolbar toolbar = oVar.f2602a;
        U u2 = this.h;
        toolbar.removeCallbacks(u2);
        C0167x0.postOnAnimation(oVar.f2602a, u2);
        return true;
    }

    public final void f() {
        this.f5360a.f2602a.removeCallbacks(this.h);
    }

    public final boolean g(int i2, KeyEvent keyEvent) {
        Menu k2 = k();
        if (k2 == null) {
            return false;
        }
        boolean z2 = true;
        if (KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() == 1) {
            z2 = false;
        }
        k2.setQwertyMode(z2);
        return k2.performShortcut(i2, keyEvent, 0);
    }

    public final boolean h(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            i();
        }
        return true;
    }

    public void hide() {
        this.f5360a.setVisibility(8);
    }

    public final boolean i() {
        return this.f5360a.f2602a.t();
    }

    public final Menu k() {
        boolean z2 = this.f5364e;
        o oVar = this.f5360a;
        if (!z2) {
            oVar.setMenuCallbacks(new W(this), new X(this));
            this.f5364e = true;
        }
        return oVar.f2602a.getMenu();
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public void removeAllTabs() {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    public void removeOnMenuVisibilityListener(C0428b bVar) {
        this.f5366g.remove(bVar);
    }

    public void removeTab(C0427a.b bVar) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    public void removeTabAt(int i2) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    public void selectTab(C0427a.b bVar) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    public void setBackgroundDrawable(Drawable drawable) {
        this.f5360a.setBackgroundDrawable(drawable);
    }

    public void setCustomView(View view) {
        setCustomView(view, new C0427a.C0014a(-2, -2));
    }

    public void setDisplayHomeAsUpEnabled(boolean z2) {
        int i2;
        if (z2) {
            i2 = 4;
        } else {
            i2 = 0;
        }
        setDisplayOptions(i2, 4);
    }

    @SuppressLint({"WrongConstant"})
    public void setDisplayOptions(int i2) {
        setDisplayOptions(i2, -1);
    }

    public void setDisplayShowCustomEnabled(boolean z2) {
        int i2;
        if (z2) {
            i2 = 16;
        } else {
            i2 = 0;
        }
        setDisplayOptions(i2, 16);
    }

    public void setDisplayShowHomeEnabled(boolean z2) {
        int i2;
        if (z2) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        setDisplayOptions(i2, 2);
    }

    public void setDisplayShowTitleEnabled(boolean z2) {
        int i2;
        if (z2) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        setDisplayOptions(i2, 8);
    }

    public void setDisplayUseLogoEnabled(boolean z2) {
        setDisplayOptions(z2 ? 1 : 0, 1);
    }

    public void setElevation(float f2) {
        C0167x0.setElevation(this.f5360a.f2602a, f2);
    }

    public void setHomeActionContentDescription(CharSequence charSequence) {
        this.f5360a.setNavigationContentDescription(charSequence);
    }

    public void setHomeAsUpIndicator(Drawable drawable) {
        this.f5360a.setNavigationIcon(drawable);
    }

    public void setIcon(int i2) {
        this.f5360a.setIcon(i2);
    }

    public void setListNavigationCallbacks(SpinnerAdapter spinnerAdapter, C0429c cVar) {
        this.f5360a.setDropdownParams(spinnerAdapter, new T(cVar));
    }

    public void setLogo(int i2) {
        this.f5360a.setLogo(i2);
    }

    public void setNavigationMode(int i2) {
        if (i2 != 2) {
            this.f5360a.setNavigationMode(i2);
            return;
        }
        throw new IllegalArgumentException("Tabs not supported in this configuration");
    }

    public void setSelectedNavigationItem(int i2) {
        o oVar = this.f5360a;
        if (oVar.f2616p == 1) {
            oVar.setDropdownSelectedPosition(i2);
            return;
        }
        throw new IllegalStateException("setSelectedNavigationIndex not valid for current navigation mode");
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f5360a.setSubtitle(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.f5360a.setTitle(charSequence);
    }

    public void setWindowTitle(CharSequence charSequence) {
        this.f5360a.setWindowTitle(charSequence);
    }

    public void show() {
        this.f5360a.setVisibility(0);
    }

    public void addTab(C0427a.b bVar, boolean z2) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    public void setCustomView(View view, C0427a.C0014a aVar) {
        if (view != null) {
            view.setLayoutParams(aVar);
        }
        this.f5360a.setCustomView(view);
    }

    public void setDisplayOptions(int i2, int i3) {
        o oVar = this.f5360a;
        oVar.setDisplayOptions((i2 & i3) | ((~i3) & oVar.f2603b));
    }

    public void setHomeActionContentDescription(int i2) {
        this.f5360a.setNavigationContentDescription(i2);
    }

    public void setHomeAsUpIndicator(int i2) {
        this.f5360a.setNavigationIcon(i2);
    }

    public void setIcon(Drawable drawable) {
        this.f5360a.setIcon(drawable);
    }

    public void setLogo(Drawable drawable) {
        this.f5360a.setLogo(drawable);
    }

    public void setSubtitle(int i2) {
        o oVar = this.f5360a;
        oVar.setSubtitle(i2 != 0 ? oVar.f2602a.getContext().getText(i2) : null);
    }

    public void setTitle(int i2) {
        o oVar = this.f5360a;
        oVar.setTitle(i2 != 0 ? oVar.f2602a.getContext().getText(i2) : null);
    }

    public void addTab(C0427a.b bVar, int i2) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    public void addTab(C0427a.b bVar, int i2, boolean z2) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    public void setCustomView(int i2) {
        o oVar = this.f5360a;
        setCustomView(LayoutInflater.from(oVar.f2602a.getContext()).inflate(i2, oVar.f2602a, false));
    }

    public void setDefaultDisplayHomeAsUpEnabled(boolean z2) {
    }

    public void setHomeButtonEnabled(boolean z2) {
    }

    public void setShowHideAnimationEnabled(boolean z2) {
    }

    public void setSplitBackgroundDrawable(Drawable drawable) {
    }

    public void setStackedBackgroundDrawable(Drawable drawable) {
    }
}
