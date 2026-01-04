package g;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SpinnerAdapter;
import f.C0412a;
import l.C0497b;

/* renamed from: g.a  reason: case insensitive filesystem */
public abstract class C0427a {

    /* renamed from: g.a$b */
    public static abstract class b {
        public abstract int a();

        public abstract void select();
    }

    public boolean a() {
        return false;
    }

    public abstract void addOnMenuVisibilityListener(C0428b bVar);

    @Deprecated
    public abstract void addTab(b bVar);

    @Deprecated
    public abstract void addTab(b bVar, int i2);

    @Deprecated
    public abstract void addTab(b bVar, int i2, boolean z2);

    @Deprecated
    public abstract void addTab(b bVar, boolean z2);

    public boolean b() {
        return false;
    }

    public abstract int c();

    public Context d() {
        return null;
    }

    public boolean e() {
        return false;
    }

    public boolean g(int i2, KeyEvent keyEvent) {
        return false;
    }

    public boolean h(KeyEvent keyEvent) {
        return false;
    }

    public abstract void hide();

    public boolean i() {
        return false;
    }

    public C0497b j(B b3) {
        return null;
    }

    @Deprecated
    public abstract void removeAllTabs();

    public abstract void removeOnMenuVisibilityListener(C0428b bVar);

    @Deprecated
    public abstract void removeTab(b bVar);

    @Deprecated
    public abstract void removeTabAt(int i2);

    @Deprecated
    public abstract void selectTab(b bVar);

    public abstract void setBackgroundDrawable(Drawable drawable);

    public abstract void setCustomView(int i2);

    public abstract void setCustomView(View view);

    public abstract void setCustomView(View view, C0014a aVar);

    public abstract void setDisplayHomeAsUpEnabled(boolean z2);

    public abstract void setDisplayOptions(int i2);

    public abstract void setDisplayOptions(int i2, int i3);

    public abstract void setDisplayShowCustomEnabled(boolean z2);

    public abstract void setDisplayShowHomeEnabled(boolean z2);

    public abstract void setDisplayShowTitleEnabled(boolean z2);

    public abstract void setDisplayUseLogoEnabled(boolean z2);

    public void setElevation(float f2) {
        if (f2 != 0.0f) {
            throw new UnsupportedOperationException("Setting a non-zero elevation is not supported in this action bar configuration.");
        }
    }

    public void setHideOffset(int i2) {
        if (i2 != 0) {
            throw new UnsupportedOperationException("Setting an explicit action bar hide offset is not supported in this action bar configuration.");
        }
    }

    public void setHideOnContentScrollEnabled(boolean z2) {
        if (z2) {
            throw new UnsupportedOperationException("Hide on content scroll is not supported in this action bar configuration.");
        }
    }

    public void setHomeActionContentDescription(CharSequence charSequence) {
    }

    public void setHomeAsUpIndicator(Drawable drawable) {
    }

    public abstract void setIcon(int i2);

    public abstract void setIcon(Drawable drawable);

    @Deprecated
    public abstract void setListNavigationCallbacks(SpinnerAdapter spinnerAdapter, C0429c cVar);

    public abstract void setLogo(int i2);

    public abstract void setLogo(Drawable drawable);

    @Deprecated
    public abstract void setNavigationMode(int i2);

    @Deprecated
    public abstract void setSelectedNavigationItem(int i2);

    public abstract void setSubtitle(int i2);

    public abstract void setSubtitle(CharSequence charSequence);

    public abstract void setTitle(int i2);

    public abstract void setTitle(CharSequence charSequence);

    public abstract void show();

    public void setHomeActionContentDescription(int i2) {
    }

    public void setHomeAsUpIndicator(int i2) {
    }

    /* renamed from: g.a$a  reason: collision with other inner class name */
    public static class C0014a extends ViewGroup.MarginLayoutParams {

        /* renamed from: a  reason: collision with root package name */
        public int f5371a;

        public C0014a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f5371a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0412a.f5156b);
            this.f5371a = obtainStyledAttributes.getInt(0, 0);
            obtainStyledAttributes.recycle();
        }

        public C0014a(int i2, int i3) {
            super(i2, i3);
            this.f5371a = 8388627;
        }

        public C0014a(int i2, int i3, int i4) {
            super(i2, i3);
            this.f5371a = i4;
        }

        public C0014a(int i2) {
            this(-2, -1, i2);
        }

        public C0014a(C0014a aVar) {
            super(aVar);
            this.f5371a = 0;
            this.f5371a = aVar.f5371a;
        }

        public C0014a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f5371a = 0;
        }
    }

    public void dispatchMenuVisibilityChanged(boolean z2) {
    }

    public void onConfigurationChanged(Configuration configuration) {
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

    public void setWindowTitle(CharSequence charSequence) {
    }

    public void f() {
    }
}
