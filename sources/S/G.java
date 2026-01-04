package S;

import M.b;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.view.MenuItem;

public abstract class G {
    public static void setAlphabeticShortcut(MenuItem menuItem, char c3, int i2) {
        if (menuItem instanceof b) {
            ((b) menuItem).setAlphabeticShortcut(c3, i2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            F.g(menuItem, c3, i2);
        }
    }

    public static void setContentDescription(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof b) {
            ((b) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            F.h(menuItem, charSequence);
        }
    }

    public static void setIconTintList(MenuItem menuItem, ColorStateList colorStateList) {
        if (menuItem instanceof b) {
            ((b) menuItem).setIconTintList(colorStateList);
        } else if (Build.VERSION.SDK_INT >= 26) {
            F.i(menuItem, colorStateList);
        }
    }

    public static void setIconTintMode(MenuItem menuItem, PorterDuff.Mode mode) {
        if (menuItem instanceof b) {
            ((b) menuItem).setIconTintMode(mode);
        } else if (Build.VERSION.SDK_INT >= 26) {
            F.j(menuItem, mode);
        }
    }

    public static void setNumericShortcut(MenuItem menuItem, char c3, int i2) {
        if (menuItem instanceof b) {
            ((b) menuItem).setNumericShortcut(c3, i2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            F.k(menuItem, c3, i2);
        }
    }

    public static void setShortcut(MenuItem menuItem, char c3, char c4, int i2, int i3) {
        if (menuItem instanceof b) {
            ((b) menuItem).setShortcut(c3, c4, i2, i3);
        } else if (Build.VERSION.SDK_INT >= 26) {
            F.l(menuItem, c3, c4, i2, i3);
        }
    }

    @Deprecated
    public static void setShowAsAction(MenuItem menuItem, int i2) {
        menuItem.setShowAsAction(i2);
    }

    public static void setTooltipText(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof b) {
            ((b) menuItem).setTooltipText(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            F.m(menuItem, charSequence);
        }
    }
}
