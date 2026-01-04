package g;

import android.os.Build;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.Menu;
import android.view.View;
import android.view.Window;
import java.util.List;
import l.C0497b;
import l.C0501f;
import l.j;
import l.m;
import m.l;

public final class F extends m {

    /* renamed from: b  reason: collision with root package name */
    public V f5260b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f5261c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f5262d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f5263e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ M f5264f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public F(M m2, Window.Callback callback) {
        super(callback);
        this.f5264f = m2;
    }

    /* JADX INFO: finally extract failed */
    public void bypassOnContentChanged(Window.Callback callback) {
        try {
            this.f5261c = true;
            callback.onContentChanged();
            this.f5261c = false;
        } catch (Throwable th) {
            this.f5261c = false;
            throw th;
        }
    }

    /* JADX INFO: finally extract failed */
    public void bypassOnPanelClosed(Window.Callback callback, int i2, Menu menu) {
        try {
            this.f5263e = true;
            callback.onPanelClosed(i2, menu);
            this.f5263e = false;
        } catch (Throwable th) {
            this.f5263e = false;
            throw th;
        }
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z2 = this.f5262d;
        Window.Callback callback = this.f5689a;
        if (z2) {
            return callback.dispatchKeyEvent(keyEvent);
        }
        if (this.f5264f.p(keyEvent) || callback.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        return false;
    }

    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        if (!this.f5689a.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            M m2 = this.f5264f;
            m2.w();
            C0427a aVar = m2.f5328o;
            if (aVar == null || !aVar.g(keyCode, keyEvent)) {
                K k2 = m2.N;
                if (k2 == null || !m2.A(k2, keyEvent.getKeyCode(), keyEvent)) {
                    if (m2.N == null) {
                        K v2 = m2.v(0);
                        m2.B(v2, keyEvent);
                        boolean A2 = m2.A(v2, keyEvent.getKeyCode(), keyEvent);
                        v2.f5280k = false;
                        if (A2) {
                            return true;
                        }
                    }
                    return false;
                }
                K k3 = m2.N;
                if (k3 != null) {
                    k3.f5281l = true;
                    return true;
                }
            }
        }
        return true;
    }

    public void onContentChanged() {
        if (this.f5261c) {
            this.f5689a.onContentChanged();
        }
    }

    public final boolean onCreatePanelMenu(int i2, Menu menu) {
        if (i2 != 0 || (menu instanceof l)) {
            return this.f5689a.onCreatePanelMenu(i2, menu);
        }
        return false;
    }

    public final View onCreatePanelView(int i2) {
        View view;
        V v2 = this.f5260b;
        if (v2 != null) {
            if (i2 == 0) {
                view = new View(v2.f5356a.f5360a.f2602a.getContext());
            } else {
                view = null;
            }
            if (view != null) {
                return view;
            }
        }
        return this.f5689a.onCreatePanelView(i2);
    }

    public final boolean onMenuOpened(int i2, Menu menu) {
        super.onMenuOpened(i2, menu);
        M m2 = this.f5264f;
        if (i2 == 108) {
            m2.w();
            C0427a aVar = m2.f5328o;
            if (aVar != null) {
                aVar.dispatchMenuVisibilityChanged(true);
            }
        } else {
            m2.getClass();
        }
        return true;
    }

    public void onPanelClosed(int i2, Menu menu) {
        if (this.f5263e) {
            this.f5689a.onPanelClosed(i2, menu);
            return;
        }
        super.onPanelClosed(i2, menu);
        M m2 = this.f5264f;
        if (i2 == 108) {
            m2.w();
            C0427a aVar = m2.f5328o;
            if (aVar != null) {
                aVar.dispatchMenuVisibilityChanged(false);
            }
        } else if (i2 == 0) {
            K v2 = m2.v(i2);
            if (v2.f5282m) {
                m2.n(v2, false);
            }
        } else {
            m2.getClass();
        }
    }

    public final boolean onPreparePanel(int i2, View view, Menu menu) {
        l lVar;
        if (menu instanceof l) {
            lVar = (l) menu;
        } else {
            lVar = null;
        }
        if (i2 == 0 && lVar == null) {
            return false;
        }
        if (lVar != null) {
            lVar.setOverrideVisibleItems(true);
        }
        V v2 = this.f5260b;
        if (v2 != null && i2 == 0) {
            Y y2 = v2.f5356a;
            if (!y2.f5363d) {
                y2.f5360a.setMenuPrepared();
                y2.f5363d = true;
            }
        }
        boolean onPreparePanel = this.f5689a.onPreparePanel(i2, view, menu);
        if (lVar != null) {
            lVar.setOverrideVisibleItems(false);
        }
        return onPreparePanel;
    }

    public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i2) {
        l lVar = this.f5264f.v(0).h;
        if (lVar != null) {
            super.onProvideKeyboardShortcuts(list, lVar, i2);
        } else {
            super.onProvideKeyboardShortcuts(list, menu, i2);
        }
    }

    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i2) {
        M m2 = this.f5264f;
        if (!m2.f5339z || i2 != 0) {
            return j.b(this.f5689a, callback, i2);
        }
        C0501f.a aVar = new C0501f.a(m2.f5324k, callback);
        C0497b g2 = m2.g(aVar);
        if (g2 != null) {
            return aVar.d(g2);
        }
        return null;
    }

    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        if (Build.VERSION.SDK_INT >= 23) {
            return null;
        }
        M m2 = this.f5264f;
        if (!m2.f5339z) {
            return this.f5689a.onWindowStartingActionMode(callback);
        }
        C0501f.a aVar = new C0501f.a(m2.f5324k, callback);
        C0497b g2 = m2.g(aVar);
        if (g2 != null) {
            return aVar.d(g2);
        }
        return null;
    }
}
