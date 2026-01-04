package m;

import M.a;
import M.b;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.fragment.app.C0275o;
import s.C0709l;

public class C extends C0275o implements Menu {

    /* renamed from: c  reason: collision with root package name */
    public final a f5697c;

    public C(Context context, a aVar) {
        super(context);
        if (aVar != null) {
            this.f5697c = aVar;
            return;
        }
        throw new IllegalArgumentException("Wrapped Object can not be null.");
    }

    public final MenuItem add(CharSequence charSequence) {
        return g(this.f5697c.add(charSequence));
    }

    public final int addIntentOptions(int i2, int i3, int i4, ComponentName componentName, Intent[] intentArr, Intent intent, int i5, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2;
        MenuItem[] menuItemArr3 = menuItemArr;
        if (menuItemArr3 != null) {
            menuItemArr2 = new MenuItem[menuItemArr3.length];
        } else {
            menuItemArr2 = null;
        }
        MenuItem[] menuItemArr4 = menuItemArr2;
        int addIntentOptions = this.f5697c.addIntentOptions(i2, i3, i4, componentName, intentArr, intent, i5, menuItemArr4);
        if (menuItemArr4 != null) {
            int length = menuItemArr4.length;
            for (int i6 = 0; i6 < length; i6++) {
                menuItemArr3[i6] = g(menuItemArr4[i6]);
            }
        }
        return addIntentOptions;
    }

    public final SubMenu addSubMenu(CharSequence charSequence) {
        return this.f5697c.addSubMenu(charSequence);
    }

    public void clear() {
        C0709l lVar = (C0709l) this.f3310b;
        if (lVar != null) {
            lVar.clear();
        }
        this.f5697c.clear();
    }

    public void close() {
        this.f5697c.close();
    }

    public final MenuItem findItem(int i2) {
        return g(this.f5697c.findItem(i2));
    }

    public final MenuItem getItem(int i2) {
        return g(this.f5697c.getItem(i2));
    }

    public final boolean hasVisibleItems() {
        return this.f5697c.hasVisibleItems();
    }

    public final boolean isShortcutKey(int i2, KeyEvent keyEvent) {
        return this.f5697c.isShortcutKey(i2, keyEvent);
    }

    public final boolean performIdentifierAction(int i2, int i3) {
        return this.f5697c.performIdentifierAction(i2, i3);
    }

    public final boolean performShortcut(int i2, KeyEvent keyEvent, int i3) {
        return this.f5697c.performShortcut(i2, keyEvent, i3);
    }

    public void removeGroup(int i2) {
        if (((C0709l) this.f3310b) != null) {
            int i3 = 0;
            while (true) {
                C0709l lVar = (C0709l) this.f3310b;
                if (i3 >= lVar.f6861c) {
                    break;
                }
                if (((b) lVar.g(i3)).getGroupId() == i2) {
                    ((C0709l) this.f3310b).h(i3);
                    i3--;
                }
                i3++;
            }
        }
        this.f5697c.removeGroup(i2);
    }

    public void removeItem(int i2) {
        if (((C0709l) this.f3310b) != null) {
            int i3 = 0;
            while (true) {
                C0709l lVar = (C0709l) this.f3310b;
                if (i3 >= lVar.f6861c) {
                    break;
                } else if (((b) lVar.g(i3)).getItemId() == i2) {
                    ((C0709l) this.f3310b).h(i3);
                    break;
                } else {
                    i3++;
                }
            }
        }
        this.f5697c.removeItem(i2);
    }

    public void setGroupCheckable(int i2, boolean z2, boolean z3) {
        this.f5697c.setGroupCheckable(i2, z2, z3);
    }

    public void setGroupEnabled(int i2, boolean z2) {
        this.f5697c.setGroupEnabled(i2, z2);
    }

    public void setGroupVisible(int i2, boolean z2) {
        this.f5697c.setGroupVisible(i2, z2);
    }

    public void setQwertyMode(boolean z2) {
        this.f5697c.setQwertyMode(z2);
    }

    public final int size() {
        return this.f5697c.size();
    }

    public final MenuItem add(int i2) {
        return g(this.f5697c.add(i2));
    }

    public final SubMenu addSubMenu(int i2) {
        return this.f5697c.addSubMenu(i2);
    }

    public final MenuItem add(int i2, int i3, int i4, CharSequence charSequence) {
        return g(this.f5697c.add(i2, i3, i4, charSequence));
    }

    public final SubMenu addSubMenu(int i2, int i3, int i4, CharSequence charSequence) {
        return this.f5697c.addSubMenu(i2, i3, i4, charSequence);
    }

    public final MenuItem add(int i2, int i3, int i4, int i5) {
        return g(this.f5697c.add(i2, i3, i4, i5));
    }

    public final SubMenu addSubMenu(int i2, int i3, int i4, int i5) {
        return this.f5697c.addSubMenu(i2, i3, i4, i5);
    }
}
