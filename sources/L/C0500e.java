package l;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.a;
import java.lang.ref.WeakReference;
import m.H;
import m.j;
import m.l;

/* renamed from: l.e  reason: case insensitive filesystem */
public class C0500e extends C0497b implements j {

    /* renamed from: c  reason: collision with root package name */
    public final Context f5630c;

    /* renamed from: d  reason: collision with root package name */
    public final ActionBarContextView f5631d;

    /* renamed from: e  reason: collision with root package name */
    public final C0496a f5632e;

    /* renamed from: f  reason: collision with root package name */
    public WeakReference f5633f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f5634g;
    public final l h;

    public C0500e(Context context, ActionBarContextView actionBarContextView, C0496a aVar, boolean z2) {
        this.f5630c = context;
        this.f5631d = actionBarContextView;
        this.f5632e = aVar;
        l lVar = new l(actionBarContextView.getContext());
        lVar.f5810l = 1;
        this.h = lVar;
        lVar.setCallback(this);
    }

    public final boolean a(l lVar, MenuItem menuItem) {
        return this.f5632e.c(this, menuItem);
    }

    public final View b() {
        WeakReference weakReference = this.f5633f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    public final l c() {
        return this.h;
    }

    public final MenuInflater d() {
        return new C0502g(this.f5631d.getContext());
    }

    public final CharSequence e() {
        return this.f5631d.getSubtitle();
    }

    public final CharSequence f() {
        return this.f5631d.getTitle();
    }

    public void finish() {
        if (!this.f5634g) {
            this.f5634g = true;
            this.f5632e.onDestroyActionMode(this);
        }
    }

    public final boolean g() {
        return this.f5631d.f2330s;
    }

    public void invalidate() {
        this.f5632e.b(this, this.h);
    }

    public void onMenuModeChange(l lVar) {
        invalidate();
        a aVar = this.f5631d.f6122d;
        if (aVar != null) {
            aVar.k();
        }
    }

    public void setCustomView(View view) {
        WeakReference weakReference;
        this.f5631d.setCustomView(view);
        if (view != null) {
            weakReference = new WeakReference(view);
        } else {
            weakReference = null;
        }
        this.f5633f = weakReference;
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f5631d.setSubtitle(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.f5631d.setTitle(charSequence);
    }

    public void setTitleOptionalHint(boolean z2) {
        super.setTitleOptionalHint(z2);
        this.f5631d.setTitleOptional(z2);
    }

    public void setSubtitle(int i2) {
        setSubtitle((CharSequence) this.f5630c.getString(i2));
    }

    public void setTitle(int i2) {
        setTitle((CharSequence) this.f5630c.getString(i2));
    }

    public void onCloseSubMenu(H h2) {
    }

    public void onCloseMenu(l lVar, boolean z2) {
    }
}
