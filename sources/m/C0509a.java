package m;

import I.a;
import L.c;
import M.b;
import S.C0129e;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* renamed from: m.a  reason: case insensitive filesystem */
public class C0509a implements b {

    /* renamed from: a  reason: collision with root package name */
    public final int f5721a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5722b;

    /* renamed from: c  reason: collision with root package name */
    public final int f5723c;

    /* renamed from: d  reason: collision with root package name */
    public CharSequence f5724d;

    /* renamed from: e  reason: collision with root package name */
    public CharSequence f5725e;

    /* renamed from: f  reason: collision with root package name */
    public Intent f5726f;

    /* renamed from: g  reason: collision with root package name */
    public char f5727g;
    public int h = 4096;

    /* renamed from: i  reason: collision with root package name */
    public char f5728i;

    /* renamed from: j  reason: collision with root package name */
    public int f5729j = 4096;

    /* renamed from: k  reason: collision with root package name */
    public Drawable f5730k;

    /* renamed from: l  reason: collision with root package name */
    public final Context f5731l;

    /* renamed from: m  reason: collision with root package name */
    public CharSequence f5732m;

    /* renamed from: n  reason: collision with root package name */
    public CharSequence f5733n;

    /* renamed from: o  reason: collision with root package name */
    public ColorStateList f5734o = null;

    /* renamed from: p  reason: collision with root package name */
    public PorterDuff.Mode f5735p = null;

    /* renamed from: q  reason: collision with root package name */
    public boolean f5736q = false;

    /* renamed from: r  reason: collision with root package name */
    public boolean f5737r = false;

    /* renamed from: s  reason: collision with root package name */
    public int f5738s = 16;

    public C0509a(Context context, int i2, int i3, int i4, int i5, CharSequence charSequence) {
        this.f5731l = context;
        this.f5721a = i3;
        this.f5722b = i2;
        this.f5723c = i5;
        this.f5724d = charSequence;
    }

    public final b a(C0129e eVar) {
        throw new UnsupportedOperationException();
    }

    public final C0129e b() {
        return null;
    }

    public final void c() {
        Drawable drawable = this.f5730k;
        if (drawable == null) {
            return;
        }
        if (this.f5736q || this.f5737r) {
            Drawable d3 = c.d(drawable);
            this.f5730k = d3;
            Drawable mutate = d3.mutate();
            this.f5730k = mutate;
            if (this.f5736q) {
                c.setTintList(mutate, this.f5734o);
            }
            if (this.f5737r) {
                c.setTintMode(this.f5730k, this.f5735p);
            }
        }
    }

    public final boolean collapseActionView() {
        return false;
    }

    public final boolean expandActionView() {
        return false;
    }

    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    public final View getActionView() {
        return null;
    }

    public final int getAlphabeticModifiers() {
        return this.f5729j;
    }

    public final char getAlphabeticShortcut() {
        return this.f5728i;
    }

    public final CharSequence getContentDescription() {
        return this.f5732m;
    }

    public final int getGroupId() {
        return this.f5722b;
    }

    public final Drawable getIcon() {
        return this.f5730k;
    }

    public final ColorStateList getIconTintList() {
        return this.f5734o;
    }

    public final PorterDuff.Mode getIconTintMode() {
        return this.f5735p;
    }

    public final Intent getIntent() {
        return this.f5726f;
    }

    public final int getItemId() {
        return this.f5721a;
    }

    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    public final int getNumericModifiers() {
        return this.h;
    }

    public final char getNumericShortcut() {
        return this.f5727g;
    }

    public final int getOrder() {
        return this.f5723c;
    }

    public final SubMenu getSubMenu() {
        return null;
    }

    public final CharSequence getTitle() {
        return this.f5724d;
    }

    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f5725e;
        if (charSequence != null) {
            return charSequence;
        }
        return this.f5724d;
    }

    public final CharSequence getTooltipText() {
        return this.f5733n;
    }

    public final boolean hasSubMenu() {
        return false;
    }

    public final boolean isActionViewExpanded() {
        return false;
    }

    public final boolean isCheckable() {
        if ((this.f5738s & 1) != 0) {
            return true;
        }
        return false;
    }

    public final boolean isChecked() {
        if ((this.f5738s & 2) != 0) {
            return true;
        }
        return false;
    }

    public final boolean isEnabled() {
        if ((this.f5738s & 16) != 0) {
            return true;
        }
        return false;
    }

    public final boolean isVisible() {
        if ((this.f5738s & 8) == 0) {
            return true;
        }
        return false;
    }

    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    public final MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    public final MenuItem setAlphabeticShortcut(char c3) {
        this.f5728i = Character.toLowerCase(c3);
        return this;
    }

    public final MenuItem setCheckable(boolean z2) {
        this.f5738s = z2 | (this.f5738s & true) ? 1 : 0;
        return this;
    }

    public final MenuItem setChecked(boolean z2) {
        int i2;
        int i3 = this.f5738s & -3;
        if (z2) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        this.f5738s = i2 | i3;
        return this;
    }

    public final b setContentDescription(CharSequence charSequence) {
        this.f5732m = charSequence;
        return this;
    }

    public final MenuItem setEnabled(boolean z2) {
        int i2;
        int i3 = this.f5738s & -17;
        if (z2) {
            i2 = 16;
        } else {
            i2 = 0;
        }
        this.f5738s = i2 | i3;
        return this;
    }

    public final MenuItem setIcon(Drawable drawable) {
        this.f5730k = drawable;
        c();
        return this;
    }

    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f5734o = colorStateList;
        this.f5736q = true;
        c();
        return this;
    }

    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f5735p = mode;
        this.f5737r = true;
        c();
        return this;
    }

    public final MenuItem setIntent(Intent intent) {
        this.f5726f = intent;
        return this;
    }

    public final MenuItem setNumericShortcut(char c3) {
        this.f5727g = c3;
        return this;
    }

    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    public final MenuItem setShortcut(char c3, char c4) {
        this.f5727g = c3;
        this.f5728i = Character.toLowerCase(c4);
        return this;
    }

    public final MenuItem setShowAsActionFlags(int i2) {
        setShowAsAction(i2);
        return this;
    }

    public final MenuItem setTitle(CharSequence charSequence) {
        this.f5724d = charSequence;
        return this;
    }

    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f5725e = charSequence;
        return this;
    }

    public final b setTooltipText(CharSequence charSequence) {
        this.f5733n = charSequence;
        return this;
    }

    public final MenuItem setVisible(boolean z2) {
        int i2 = 8;
        int i3 = this.f5738s & 8;
        if (z2) {
            i2 = 0;
        }
        this.f5738s = i3 | i2;
        return this;
    }

    public final MenuItem setActionView(int i2) {
        throw new UnsupportedOperationException();
    }

    public final MenuItem setAlphabeticShortcut(char c3, int i2) {
        this.f5728i = Character.toLowerCase(c3);
        this.f5729j = KeyEvent.normalizeMetaState(i2);
        return this;
    }

    /* renamed from: setContentDescription  reason: collision with other method in class */
    public final MenuItem m12setContentDescription(CharSequence charSequence) {
        this.f5732m = charSequence;
        return this;
    }

    public final MenuItem setNumericShortcut(char c3, int i2) {
        this.f5727g = c3;
        this.h = KeyEvent.normalizeMetaState(i2);
        return this;
    }

    public final MenuItem setTitle(int i2) {
        this.f5724d = this.f5731l.getResources().getString(i2);
        return this;
    }

    /* renamed from: setTooltipText  reason: collision with other method in class */
    public final MenuItem m13setTooltipText(CharSequence charSequence) {
        this.f5733n = charSequence;
        return this;
    }

    public final MenuItem setIcon(int i2) {
        this.f5730k = a.b(this.f5731l, i2);
        c();
        return this;
    }

    public final MenuItem setShortcut(char c3, char c4, int i2, int i3) {
        this.f5727g = c3;
        this.h = KeyEvent.normalizeMetaState(i2);
        this.f5728i = Character.toLowerCase(c4);
        this.f5729j = KeyEvent.normalizeMetaState(i3);
        return this;
    }

    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    public void setShowAsAction(int i2) {
    }
}
