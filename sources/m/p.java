package m;

import L.c;
import M.b;
import S.C0129e;
import Y1.H;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;

public final class p implements b {

    /* renamed from: A  reason: collision with root package name */
    public C0129e f5830A;

    /* renamed from: B  reason: collision with root package name */
    public MenuItem.OnActionExpandListener f5831B;

    /* renamed from: C  reason: collision with root package name */
    public boolean f5832C = false;

    /* renamed from: D  reason: collision with root package name */
    public ContextMenu.ContextMenuInfo f5833D;

    /* renamed from: a  reason: collision with root package name */
    public final int f5834a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5835b;

    /* renamed from: c  reason: collision with root package name */
    public final int f5836c;

    /* renamed from: d  reason: collision with root package name */
    public final int f5837d;

    /* renamed from: e  reason: collision with root package name */
    public CharSequence f5838e;

    /* renamed from: f  reason: collision with root package name */
    public CharSequence f5839f;

    /* renamed from: g  reason: collision with root package name */
    public Intent f5840g;
    public char h;

    /* renamed from: i  reason: collision with root package name */
    public int f5841i = 4096;

    /* renamed from: j  reason: collision with root package name */
    public char f5842j;

    /* renamed from: k  reason: collision with root package name */
    public int f5843k = 4096;

    /* renamed from: l  reason: collision with root package name */
    public Drawable f5844l;

    /* renamed from: m  reason: collision with root package name */
    public int f5845m = 0;

    /* renamed from: n  reason: collision with root package name */
    public final l f5846n;

    /* renamed from: o  reason: collision with root package name */
    public H f5847o;

    /* renamed from: p  reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f5848p;

    /* renamed from: q  reason: collision with root package name */
    public CharSequence f5849q;

    /* renamed from: r  reason: collision with root package name */
    public CharSequence f5850r;

    /* renamed from: s  reason: collision with root package name */
    public ColorStateList f5851s = null;

    /* renamed from: t  reason: collision with root package name */
    public PorterDuff.Mode f5852t = null;

    /* renamed from: u  reason: collision with root package name */
    public boolean f5853u = false;

    /* renamed from: v  reason: collision with root package name */
    public boolean f5854v = false;

    /* renamed from: w  reason: collision with root package name */
    public boolean f5855w = false;

    /* renamed from: x  reason: collision with root package name */
    public int f5856x = 16;

    /* renamed from: y  reason: collision with root package name */
    public int f5857y;

    /* renamed from: z  reason: collision with root package name */
    public View f5858z;

    public p(l lVar, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6) {
        this.f5846n = lVar;
        this.f5834a = i3;
        this.f5835b = i2;
        this.f5836c = i4;
        this.f5837d = i5;
        this.f5838e = charSequence;
        this.f5857y = i6;
    }

    public static void c(int i2, int i3, String str, StringBuilder sb) {
        if ((i2 & i3) == i3) {
            sb.append(str);
        }
    }

    public final b a(C0129e eVar) {
        C0129e eVar2 = this.f5830A;
        if (eVar2 != null) {
            eVar2.reset();
        }
        this.f5858z = null;
        this.f5830A = eVar;
        this.f5846n.onItemsChanged(true);
        C0129e eVar3 = this.f5830A;
        if (eVar3 != null) {
            eVar3.setVisibilityListener(new o(this));
        }
        return this;
    }

    public void actionFormatChanged() {
        l lVar = this.f5846n;
        lVar.f5809k = true;
        lVar.onItemsChanged(true);
    }

    public final C0129e b() {
        return this.f5830A;
    }

    public final boolean collapseActionView() {
        if ((this.f5857y & 8) == 0) {
            return false;
        }
        if (this.f5858z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f5831B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f5846n.b(this);
        }
        return false;
    }

    public final Drawable d(Drawable drawable) {
        if (drawable != null && this.f5855w && (this.f5853u || this.f5854v)) {
            drawable = c.d(drawable).mutate();
            if (this.f5853u) {
                c.setTintList(drawable, this.f5851s);
            }
            if (this.f5854v) {
                c.setTintMode(drawable, this.f5852t);
            }
            this.f5855w = false;
        }
        return drawable;
    }

    public final boolean e() {
        C0129e eVar;
        if ((this.f5857y & 8) == 0) {
            return false;
        }
        if (this.f5858z == null && (eVar = this.f5830A) != null) {
            this.f5858z = eVar.d(this);
        }
        if (this.f5858z != null) {
            return true;
        }
        return false;
    }

    public final boolean expandActionView() {
        if (!e()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f5831B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f5846n.d(this);
        }
        return false;
    }

    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    public final View getActionView() {
        View view = this.f5858z;
        if (view != null) {
            return view;
        }
        C0129e eVar = this.f5830A;
        if (eVar == null) {
            return null;
        }
        View d3 = eVar.d(this);
        this.f5858z = d3;
        return d3;
    }

    public final int getAlphabeticModifiers() {
        return this.f5843k;
    }

    public final char getAlphabeticShortcut() {
        return this.f5842j;
    }

    public final CharSequence getContentDescription() {
        return this.f5849q;
    }

    public final int getGroupId() {
        return this.f5835b;
    }

    public final Drawable getIcon() {
        Drawable drawable = this.f5844l;
        if (drawable != null) {
            return d(drawable);
        }
        int i2 = this.f5845m;
        if (i2 == 0) {
            return null;
        }
        Drawable q2 = H.q(this.f5846n.f5800a, i2);
        this.f5845m = 0;
        this.f5844l = q2;
        return d(q2);
    }

    public final ColorStateList getIconTintList() {
        return this.f5851s;
    }

    public final PorterDuff.Mode getIconTintMode() {
        return this.f5852t;
    }

    public final Intent getIntent() {
        return this.f5840g;
    }

    public final int getItemId() {
        return this.f5834a;
    }

    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f5833D;
    }

    public final int getNumericModifiers() {
        return this.f5841i;
    }

    public final char getNumericShortcut() {
        return this.h;
    }

    public final int getOrder() {
        return this.f5836c;
    }

    public final SubMenu getSubMenu() {
        return this.f5847o;
    }

    public final CharSequence getTitle() {
        return this.f5838e;
    }

    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f5839f;
        if (charSequence != null) {
            return charSequence;
        }
        return this.f5838e;
    }

    public final CharSequence getTooltipText() {
        return this.f5850r;
    }

    public final boolean hasSubMenu() {
        if (this.f5847o != null) {
            return true;
        }
        return false;
    }

    public final boolean isActionViewExpanded() {
        return this.f5832C;
    }

    public final boolean isCheckable() {
        if ((this.f5856x & 1) == 1) {
            return true;
        }
        return false;
    }

    public final boolean isChecked() {
        if ((this.f5856x & 2) == 2) {
            return true;
        }
        return false;
    }

    public final boolean isEnabled() {
        if ((this.f5856x & 16) != 0) {
            return true;
        }
        return false;
    }

    public final boolean isVisible() {
        C0129e eVar = this.f5830A;
        if (eVar == null || !eVar.f()) {
            if ((this.f5856x & 8) == 0) {
                return true;
            }
            return false;
        } else if ((this.f5856x & 8) != 0 || !this.f5830A.b()) {
            return false;
        } else {
            return true;
        }
    }

    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    public final MenuItem setActionView(View view) {
        int i2;
        this.f5858z = view;
        this.f5830A = null;
        if (view != null && view.getId() == -1 && (i2 = this.f5834a) > 0) {
            view.setId(i2);
        }
        l lVar = this.f5846n;
        lVar.f5809k = true;
        lVar.onItemsChanged(true);
        return this;
    }

    public void setActionViewExpanded(boolean z2) {
        this.f5832C = z2;
        this.f5846n.onItemsChanged(false);
    }

    public final MenuItem setAlphabeticShortcut(char c3) {
        if (this.f5842j == c3) {
            return this;
        }
        this.f5842j = Character.toLowerCase(c3);
        this.f5846n.onItemsChanged(false);
        return this;
    }

    public final MenuItem setCheckable(boolean z2) {
        int i2 = this.f5856x;
        boolean z3 = z2 | (i2 & true);
        this.f5856x = z3 ? 1 : 0;
        if (i2 != z3) {
            this.f5846n.onItemsChanged(false);
        }
        return this;
    }

    public final MenuItem setChecked(boolean z2) {
        boolean z3;
        int i2;
        int i3 = this.f5856x;
        int i4 = 2;
        if ((i3 & 4) != 0) {
            l lVar = this.f5846n;
            lVar.getClass();
            ArrayList arrayList = lVar.f5805f;
            int size = arrayList.size();
            lVar.stopDispatchingItemsChanged();
            for (int i5 = 0; i5 < size; i5++) {
                p pVar = (p) arrayList.get(i5);
                if (pVar.f5835b == this.f5835b && (pVar.f5856x & 4) != 0 && pVar.isCheckable()) {
                    if (pVar == this) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int i6 = pVar.f5856x;
                    int i7 = i6 & -3;
                    if (z3) {
                        i2 = 2;
                    } else {
                        i2 = 0;
                    }
                    int i8 = i2 | i7;
                    pVar.f5856x = i8;
                    if (i6 != i8) {
                        pVar.f5846n.onItemsChanged(false);
                    }
                }
            }
            lVar.startDispatchingItemsChanged();
            return this;
        }
        int i9 = i3 & -3;
        if (!z2) {
            i4 = 0;
        }
        int i10 = i9 | i4;
        this.f5856x = i10;
        if (i3 != i10) {
            this.f5846n.onItemsChanged(false);
        }
        return this;
    }

    public final MenuItem setEnabled(boolean z2) {
        if (z2) {
            this.f5856x |= 16;
        } else {
            this.f5856x &= -17;
        }
        this.f5846n.onItemsChanged(false);
        return this;
    }

    public void setExclusiveCheckable(boolean z2) {
        int i2;
        int i3 = this.f5856x & -5;
        if (z2) {
            i2 = 4;
        } else {
            i2 = 0;
        }
        this.f5856x = i2 | i3;
    }

    public final MenuItem setIcon(Drawable drawable) {
        this.f5845m = 0;
        this.f5844l = drawable;
        this.f5855w = true;
        this.f5846n.onItemsChanged(false);
        return this;
    }

    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f5851s = colorStateList;
        this.f5853u = true;
        this.f5855w = true;
        this.f5846n.onItemsChanged(false);
        return this;
    }

    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f5852t = mode;
        this.f5854v = true;
        this.f5855w = true;
        this.f5846n.onItemsChanged(false);
        return this;
    }

    public final MenuItem setIntent(Intent intent) {
        this.f5840g = intent;
        return this;
    }

    public void setIsActionButton(boolean z2) {
        if (z2) {
            this.f5856x |= 32;
        } else {
            this.f5856x &= -33;
        }
    }

    public final MenuItem setNumericShortcut(char c3) {
        if (this.h == c3) {
            return this;
        }
        this.h = c3;
        this.f5846n.onItemsChanged(false);
        return this;
    }

    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f5831B = onActionExpandListener;
        return this;
    }

    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f5848p = onMenuItemClickListener;
        return this;
    }

    public final MenuItem setShortcut(char c3, char c4) {
        this.h = c3;
        this.f5842j = Character.toLowerCase(c4);
        this.f5846n.onItemsChanged(false);
        return this;
    }

    public void setShowAsAction(int i2) {
        int i3 = i2 & 3;
        if (i3 == 0 || i3 == 1 || i3 == 2) {
            this.f5857y = i2;
            l lVar = this.f5846n;
            lVar.f5809k = true;
            lVar.onItemsChanged(true);
            return;
        }
        throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
    }

    public final MenuItem setShowAsActionFlags(int i2) {
        setShowAsAction(i2);
        return this;
    }

    public void setSubMenu(H h2) {
        this.f5847o = h2;
        h2.setHeaderTitle(this.f5838e);
    }

    public final MenuItem setTitle(CharSequence charSequence) {
        this.f5838e = charSequence;
        this.f5846n.onItemsChanged(false);
        H h2 = this.f5847o;
        if (h2 != null) {
            h2.setHeaderTitle(charSequence);
        }
        return this;
    }

    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f5839f = charSequence;
        this.f5846n.onItemsChanged(false);
        return this;
    }

    public final MenuItem setVisible(boolean z2) {
        int i2;
        int i3 = this.f5856x;
        int i4 = i3 & -9;
        if (z2) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        int i5 = i2 | i4;
        this.f5856x = i5;
        if (i3 != i5) {
            l lVar = this.f5846n;
            lVar.h = true;
            lVar.onItemsChanged(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f5838e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public final b setContentDescription(CharSequence charSequence) {
        this.f5849q = charSequence;
        this.f5846n.onItemsChanged(false);
        return this;
    }

    public final b setTooltipText(CharSequence charSequence) {
        this.f5850r = charSequence;
        this.f5846n.onItemsChanged(false);
        return this;
    }

    public final MenuItem setAlphabeticShortcut(char c3, int i2) {
        if (this.f5842j == c3 && this.f5843k == i2) {
            return this;
        }
        this.f5842j = Character.toLowerCase(c3);
        this.f5843k = KeyEvent.normalizeMetaState(i2);
        this.f5846n.onItemsChanged(false);
        return this;
    }

    public final MenuItem setNumericShortcut(char c3, int i2) {
        if (this.h == c3 && this.f5841i == i2) {
            return this;
        }
        this.h = c3;
        this.f5841i = KeyEvent.normalizeMetaState(i2);
        this.f5846n.onItemsChanged(false);
        return this;
    }

    public final MenuItem setShortcut(char c3, char c4, int i2, int i3) {
        this.h = c3;
        this.f5841i = KeyEvent.normalizeMetaState(i2);
        this.f5842j = Character.toLowerCase(c4);
        this.f5843k = KeyEvent.normalizeMetaState(i3);
        this.f5846n.onItemsChanged(false);
        return this;
    }

    public final MenuItem setIcon(int i2) {
        this.f5844l = null;
        this.f5845m = i2;
        this.f5855w = true;
        this.f5846n.onItemsChanged(false);
        return this;
    }

    public final MenuItem setTitle(int i2) {
        setTitle((CharSequence) this.f5846n.f5800a.getString(i2));
        return this;
    }

    public final MenuItem setActionView(int i2) {
        int i3;
        Context context = this.f5846n.f5800a;
        View inflate = LayoutInflater.from(context).inflate(i2, new LinearLayout(context), false);
        this.f5858z = inflate;
        this.f5830A = null;
        if (inflate != null && inflate.getId() == -1 && (i3 = this.f5834a) > 0) {
            inflate.setId(i3);
        }
        l lVar = this.f5846n;
        lVar.f5809k = true;
        lVar.onItemsChanged(true);
        return this;
    }
}
