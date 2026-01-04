package m;

import M.b;
import S.C0129e;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.CollapsibleActionView;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.fragment.app.C0275o;
import java.lang.reflect.Method;

public class u extends C0275o implements MenuItem {

    /* renamed from: c  reason: collision with root package name */
    public final b f5867c;

    /* renamed from: d  reason: collision with root package name */
    public Method f5868d;

    public u(Context context, b bVar) {
        super(context);
        if (bVar != null) {
            this.f5867c = bVar;
            return;
        }
        throw new IllegalArgumentException("Wrapped Object can not be null.");
    }

    public final boolean collapseActionView() {
        return this.f5867c.collapseActionView();
    }

    public final boolean expandActionView() {
        return this.f5867c.expandActionView();
    }

    public final ActionProvider getActionProvider() {
        C0129e b3 = this.f5867c.b();
        if (b3 instanceof q) {
            return ((q) b3).f5860d;
        }
        return null;
    }

    public final View getActionView() {
        View actionView = this.f5867c.getActionView();
        if (actionView instanceof r) {
            return (View) ((r) actionView).f5862a;
        }
        return actionView;
    }

    public final int getAlphabeticModifiers() {
        return this.f5867c.getAlphabeticModifiers();
    }

    public final char getAlphabeticShortcut() {
        return this.f5867c.getAlphabeticShortcut();
    }

    public final CharSequence getContentDescription() {
        return this.f5867c.getContentDescription();
    }

    public final int getGroupId() {
        return this.f5867c.getGroupId();
    }

    public final Drawable getIcon() {
        return this.f5867c.getIcon();
    }

    public final ColorStateList getIconTintList() {
        return this.f5867c.getIconTintList();
    }

    public final PorterDuff.Mode getIconTintMode() {
        return this.f5867c.getIconTintMode();
    }

    public final Intent getIntent() {
        return this.f5867c.getIntent();
    }

    public final int getItemId() {
        return this.f5867c.getItemId();
    }

    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f5867c.getMenuInfo();
    }

    public final int getNumericModifiers() {
        return this.f5867c.getNumericModifiers();
    }

    public final char getNumericShortcut() {
        return this.f5867c.getNumericShortcut();
    }

    public final int getOrder() {
        return this.f5867c.getOrder();
    }

    public final SubMenu getSubMenu() {
        return this.f5867c.getSubMenu();
    }

    public final CharSequence getTitle() {
        return this.f5867c.getTitle();
    }

    public final CharSequence getTitleCondensed() {
        return this.f5867c.getTitleCondensed();
    }

    public final CharSequence getTooltipText() {
        return this.f5867c.getTooltipText();
    }

    public final boolean hasSubMenu() {
        return this.f5867c.hasSubMenu();
    }

    public final boolean isActionViewExpanded() {
        return this.f5867c.isActionViewExpanded();
    }

    public final boolean isCheckable() {
        return this.f5867c.isCheckable();
    }

    public final boolean isChecked() {
        return this.f5867c.isChecked();
    }

    public final boolean isEnabled() {
        return this.f5867c.isEnabled();
    }

    public final boolean isVisible() {
        return this.f5867c.isVisible();
    }

    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        q qVar = new q(this, (Context) this.f3309a, actionProvider);
        if (actionProvider == null) {
            qVar = null;
        }
        this.f5867c.a(qVar);
        return this;
    }

    public final MenuItem setActionView(View view) {
        if (view instanceof CollapsibleActionView) {
            view = new r(view);
        }
        this.f5867c.setActionView(view);
        return this;
    }

    public final MenuItem setAlphabeticShortcut(char c3) {
        this.f5867c.setAlphabeticShortcut(c3);
        return this;
    }

    public final MenuItem setCheckable(boolean z2) {
        this.f5867c.setCheckable(z2);
        return this;
    }

    public final MenuItem setChecked(boolean z2) {
        this.f5867c.setChecked(z2);
        return this;
    }

    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.f5867c.setContentDescription(charSequence);
        return this;
    }

    public final MenuItem setEnabled(boolean z2) {
        this.f5867c.setEnabled(z2);
        return this;
    }

    public void setExclusiveCheckable(boolean z2) {
        try {
            Method method = this.f5868d;
            b bVar = this.f5867c;
            if (method == null) {
                this.f5868d = bVar.getClass().getDeclaredMethod("setExclusiveCheckable", new Class[]{Boolean.TYPE});
            }
            this.f5868d.invoke(bVar, new Object[]{Boolean.valueOf(z2)});
        } catch (Exception e2) {
            Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e2);
        }
    }

    public final MenuItem setIcon(Drawable drawable) {
        this.f5867c.setIcon(drawable);
        return this;
    }

    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f5867c.setIconTintList(colorStateList);
        return this;
    }

    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f5867c.setIconTintMode(mode);
        return this;
    }

    public final MenuItem setIntent(Intent intent) {
        this.f5867c.setIntent(intent);
        return this;
    }

    public final MenuItem setNumericShortcut(char c3) {
        this.f5867c.setNumericShortcut(c3);
        return this;
    }

    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        s sVar;
        if (onActionExpandListener != null) {
            sVar = new s(this, onActionExpandListener);
        } else {
            sVar = null;
        }
        this.f5867c.setOnActionExpandListener(sVar);
        return this;
    }

    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        t tVar;
        if (onMenuItemClickListener != null) {
            tVar = new t(this, onMenuItemClickListener);
        } else {
            tVar = null;
        }
        this.f5867c.setOnMenuItemClickListener(tVar);
        return this;
    }

    public final MenuItem setShortcut(char c3, char c4) {
        this.f5867c.setShortcut(c3, c4);
        return this;
    }

    public void setShowAsAction(int i2) {
        this.f5867c.setShowAsAction(i2);
    }

    public final MenuItem setShowAsActionFlags(int i2) {
        this.f5867c.setShowAsActionFlags(i2);
        return this;
    }

    public final MenuItem setTitle(CharSequence charSequence) {
        this.f5867c.setTitle(charSequence);
        return this;
    }

    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f5867c.setTitleCondensed(charSequence);
        return this;
    }

    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.f5867c.setTooltipText(charSequence);
        return this;
    }

    public final MenuItem setVisible(boolean z2) {
        return this.f5867c.setVisible(z2);
    }

    public final MenuItem setAlphabeticShortcut(char c3, int i2) {
        this.f5867c.setAlphabeticShortcut(c3, i2);
        return this;
    }

    public final MenuItem setIcon(int i2) {
        this.f5867c.setIcon(i2);
        return this;
    }

    public final MenuItem setNumericShortcut(char c3, int i2) {
        this.f5867c.setNumericShortcut(c3, i2);
        return this;
    }

    public final MenuItem setShortcut(char c3, char c4, int i2, int i3) {
        this.f5867c.setShortcut(c3, c4, i2, i3);
        return this;
    }

    public final MenuItem setTitle(int i2) {
        this.f5867c.setTitle(i2);
        return this;
    }

    public final MenuItem setActionView(int i2) {
        b bVar = this.f5867c;
        bVar.setActionView(i2);
        View actionView = bVar.getActionView();
        if (actionView instanceof CollapsibleActionView) {
            bVar.setActionView(new r(actionView));
        }
        return this;
    }
}
