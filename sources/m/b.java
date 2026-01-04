package M;

import S.C0129e;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.MenuItem;

public interface b extends MenuItem {
    b a(C0129e eVar);

    C0129e b();

    int getAlphabeticModifiers();

    CharSequence getContentDescription();

    ColorStateList getIconTintList();

    PorterDuff.Mode getIconTintMode();

    int getNumericModifiers();

    CharSequence getTooltipText();

    MenuItem setAlphabeticShortcut(char c3, int i2);

    b setContentDescription(CharSequence charSequence);

    MenuItem setIconTintList(ColorStateList colorStateList);

    MenuItem setIconTintMode(PorterDuff.Mode mode);

    MenuItem setNumericShortcut(char c3, int i2);

    MenuItem setShortcut(char c3, char c4, int i2, int i3);

    void setShowAsAction(int i2);

    b setTooltipText(CharSequence charSequence);
}
