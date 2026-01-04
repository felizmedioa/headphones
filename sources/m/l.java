package m;

import M.a;
import S.B0;
import S.C0171z0;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class l implements a {

    /* renamed from: A  reason: collision with root package name */
    public static final int[] f5799A = {1, 4, 5, 3, 2, 0};

    /* renamed from: a  reason: collision with root package name */
    public final Context f5800a;

    /* renamed from: b  reason: collision with root package name */
    public final Resources f5801b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f5802c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f5803d;

    /* renamed from: e  reason: collision with root package name */
    public j f5804e;

    /* renamed from: f  reason: collision with root package name */
    public final ArrayList f5805f;

    /* renamed from: g  reason: collision with root package name */
    public final ArrayList f5806g;
    public boolean h;

    /* renamed from: i  reason: collision with root package name */
    public final ArrayList f5807i;

    /* renamed from: j  reason: collision with root package name */
    public final ArrayList f5808j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f5809k;

    /* renamed from: l  reason: collision with root package name */
    public int f5810l = 0;

    /* renamed from: m  reason: collision with root package name */
    public ContextMenu.ContextMenuInfo f5811m;

    /* renamed from: n  reason: collision with root package name */
    public CharSequence f5812n;

    /* renamed from: o  reason: collision with root package name */
    public Drawable f5813o;

    /* renamed from: p  reason: collision with root package name */
    public View f5814p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f5815q = false;

    /* renamed from: r  reason: collision with root package name */
    public boolean f5816r = false;

    /* renamed from: s  reason: collision with root package name */
    public boolean f5817s = false;

    /* renamed from: t  reason: collision with root package name */
    public boolean f5818t = false;

    /* renamed from: u  reason: collision with root package name */
    public boolean f5819u = false;

    /* renamed from: v  reason: collision with root package name */
    public final ArrayList f5820v = new ArrayList();

    /* renamed from: w  reason: collision with root package name */
    public final CopyOnWriteArrayList f5821w = new CopyOnWriteArrayList();

    /* renamed from: x  reason: collision with root package name */
    public p f5822x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f5823y = false;

    /* renamed from: z  reason: collision with root package name */
    public boolean f5824z;

    public l(Context context) {
        this.f5800a = context;
        this.f5801b = context.getResources();
        this.f5805f = new ArrayList();
        this.f5806g = new ArrayList();
        this.h = true;
        this.f5807i = new ArrayList();
        this.f5808j = new ArrayList();
        this.f5809k = true;
        p(true);
    }

    public final p a(int i2, int i3, int i4, CharSequence charSequence) {
        int i5;
        int i6 = (-65536 & i4) >> 16;
        if (i6 < 0 || i6 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i7 = (f5799A[i6] << 16) | (65535 & i4);
        p pVar = new p(this, i2, i3, i4, i7, charSequence, this.f5810l);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f5811m;
        if (contextMenuInfo != null) {
            pVar.f5833D = contextMenuInfo;
        }
        ArrayList arrayList = this.f5805f;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i5 = 0;
                break;
            } else if (((p) arrayList.get(size)).f5837d <= i7) {
                i5 = size + 1;
                break;
            } else {
                size--;
            }
        }
        arrayList.add(i5, pVar);
        onItemsChanged(true);
        return pVar;
    }

    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    /* JADX WARNING: type inference failed for: r15v0, types: [android.view.MenuItem[]] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int addIntentOptions(int r8, int r9, int r10, android.content.ComponentName r11, android.content.Intent[] r12, android.content.Intent r13, int r14, android.view.MenuItem[] r15) {
        /*
            r7 = this;
            android.content.Context r0 = r7.f5800a
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            r1 = 0
            java.util.List r11 = r0.queryIntentActivityOptions(r11, r12, r13, r1)
            if (r11 == 0) goto L_0x0012
            int r2 = r11.size()
            goto L_0x0013
        L_0x0012:
            r2 = 0
        L_0x0013:
            r14 = r14 & 1
            if (r14 != 0) goto L_0x001a
            r7.removeGroup(r8)
        L_0x001a:
            if (r1 >= r2) goto L_0x005b
            java.lang.Object r14 = r11.get(r1)
            android.content.pm.ResolveInfo r14 = (android.content.pm.ResolveInfo) r14
            android.content.Intent r3 = new android.content.Intent
            int r4 = r14.specificIndex
            if (r4 >= 0) goto L_0x002a
            r4 = r13
            goto L_0x002c
        L_0x002a:
            r4 = r12[r4]
        L_0x002c:
            r3.<init>(r4)
            android.content.ComponentName r4 = new android.content.ComponentName
            android.content.pm.ActivityInfo r5 = r14.activityInfo
            android.content.pm.ApplicationInfo r6 = r5.applicationInfo
            java.lang.String r6 = r6.packageName
            java.lang.String r5 = r5.name
            r4.<init>(r6, r5)
            r3.setComponent(r4)
            java.lang.CharSequence r4 = r14.loadLabel(r0)
            m.p r4 = r7.a(r8, r9, r10, r4)
            android.graphics.drawable.Drawable r5 = r14.loadIcon(r0)
            r4.setIcon((android.graphics.drawable.Drawable) r5)
            r4.f5840g = r3
            if (r15 == 0) goto L_0x0058
            int r14 = r14.specificIndex
            if (r14 < 0) goto L_0x0058
            r15[r14] = r4
        L_0x0058:
            int r1 = r1 + 1
            goto L_0x001a
        L_0x005b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: m.l.addIntentOptions(int, int, int, android.content.ComponentName, android.content.Intent[], android.content.Intent, int, android.view.MenuItem[]):int");
    }

    public void addMenuPresenter(z zVar) {
        addMenuPresenter(zVar, this.f5800a);
    }

    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public boolean b(p pVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f5821w;
        boolean z2 = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f5822x == pVar) {
            stopDispatchingItemsChanged();
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                z zVar = (z) weakReference.get();
                if (zVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    z2 = zVar.g(pVar);
                    if (z2) {
                        break;
                    }
                }
            }
            startDispatchingItemsChanged();
            if (z2) {
                this.f5822x = null;
            }
        }
        return z2;
    }

    public boolean c(l lVar, MenuItem menuItem) {
        j jVar = this.f5804e;
        if (jVar == null || !jVar.a(lVar, menuItem)) {
            return false;
        }
        return true;
    }

    public void changeMenuMode() {
        j jVar = this.f5804e;
        if (jVar != null) {
            jVar.onMenuModeChange(this);
        }
    }

    public void clear() {
        p pVar = this.f5822x;
        if (pVar != null) {
            b(pVar);
        }
        this.f5805f.clear();
        onItemsChanged(true);
    }

    public void clearAll() {
        this.f5815q = true;
        clear();
        clearHeader();
        this.f5821w.clear();
        this.f5815q = false;
        this.f5816r = false;
        this.f5817s = false;
        onItemsChanged(true);
    }

    public void clearHeader() {
        this.f5813o = null;
        this.f5812n = null;
        this.f5814p = null;
        onItemsChanged(false);
    }

    public final void close(boolean z2) {
        if (!this.f5819u) {
            this.f5819u = true;
            CopyOnWriteArrayList copyOnWriteArrayList = this.f5821w;
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                z zVar = (z) weakReference.get();
                if (zVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zVar.onCloseMenu(this, z2);
                }
            }
            this.f5819u = false;
        }
    }

    public boolean d(p pVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f5821w;
        boolean z2 = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        stopDispatchingItemsChanged();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            z zVar = (z) weakReference.get();
            if (zVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                z2 = zVar.b(pVar);
                if (z2) {
                    break;
                }
            }
        }
        startDispatchingItemsChanged();
        if (z2) {
            this.f5822x = pVar;
        }
        return z2;
    }

    public final p e(int i2, KeyEvent keyEvent) {
        char c3;
        ArrayList arrayList = this.f5820v;
        arrayList.clear();
        f(arrayList, i2, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (p) arrayList.get(0);
        }
        boolean k2 = k();
        for (int i3 = 0; i3 < size; i3++) {
            p pVar = (p) arrayList.get(i3);
            if (k2) {
                c3 = pVar.f5842j;
            } else {
                c3 = pVar.h;
            }
            char[] cArr = keyData.meta;
            if ((c3 == cArr[0] && (metaState & 2) == 0) || ((c3 == cArr[2] && (metaState & 2) != 0) || (k2 && c3 == 8 && i2 == 67))) {
                return pVar;
            }
        }
        return null;
    }

    public final void f(ArrayList arrayList, int i2, KeyEvent keyEvent) {
        char c3;
        int i3;
        ArrayList arrayList2 = arrayList;
        int i4 = i2;
        KeyEvent keyEvent2 = keyEvent;
        boolean k2 = k();
        int modifiers = keyEvent2.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent2.getKeyData(keyData) || i4 == 67) {
            ArrayList arrayList3 = this.f5805f;
            int size = arrayList3.size();
            for (int i5 = 0; i5 < size; i5++) {
                p pVar = (p) arrayList3.get(i5);
                if (pVar.hasSubMenu()) {
                    pVar.f5847o.f(arrayList2, i4, keyEvent2);
                }
                if (k2) {
                    c3 = pVar.f5842j;
                } else {
                    c3 = pVar.h;
                }
                if (k2) {
                    i3 = pVar.f5843k;
                } else {
                    i3 = pVar.f5841i;
                }
                if ((modifiers & 69647) == (i3 & 69647) && c3 != 0) {
                    char[] cArr = keyData.meta;
                    if ((c3 == cArr[0] || c3 == cArr[2] || (k2 && c3 == 8 && i4 == 67)) && pVar.isEnabled()) {
                        arrayList2.add(pVar);
                    }
                }
            }
            return;
        }
    }

    public final MenuItem findItem(int i2) {
        MenuItem findItem;
        ArrayList arrayList = this.f5805f;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            p pVar = (p) arrayList.get(i3);
            if (pVar.f5834a == i2) {
                return pVar;
            }
            if (pVar.hasSubMenu() && (findItem = pVar.f5847o.findItem(i2)) != null) {
                return findItem;
            }
        }
        return null;
    }

    public void flagActionItems() {
        ArrayList i2 = i();
        if (this.f5809k) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.f5821w;
            Iterator it = copyOnWriteArrayList.iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                z zVar = (z) weakReference.get();
                if (zVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    z2 |= zVar.c();
                }
            }
            ArrayList arrayList = this.f5807i;
            ArrayList arrayList2 = this.f5808j;
            if (z2) {
                arrayList.clear();
                arrayList2.clear();
                int size = i2.size();
                for (int i3 = 0; i3 < size; i3++) {
                    p pVar = (p) i2.get(i3);
                    if ((pVar.f5856x & 32) == 32) {
                        arrayList.add(pVar);
                    } else {
                        arrayList2.add(pVar);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(i());
            }
            this.f5809k = false;
        }
    }

    public String g() {
        return "android:menu:actionviewstates";
    }

    public final MenuItem getItem(int i2) {
        return (MenuItem) this.f5805f.get(i2);
    }

    public final boolean hasVisibleItems() {
        if (this.f5824z) {
            return true;
        }
        ArrayList arrayList = this.f5805f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((p) arrayList.get(i2)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final ArrayList i() {
        boolean z2 = this.h;
        ArrayList arrayList = this.f5806g;
        if (!z2) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f5805f;
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            p pVar = (p) arrayList2.get(i2);
            if (pVar.isVisible()) {
                arrayList.add(pVar);
            }
        }
        this.h = false;
        this.f5809k = true;
        return arrayList;
    }

    public final boolean isShortcutKey(int i2, KeyEvent keyEvent) {
        if (e(i2, keyEvent) != null) {
            return true;
        }
        return false;
    }

    public boolean j() {
        return this.f5823y;
    }

    public boolean k() {
        return this.f5802c;
    }

    public boolean l() {
        return this.f5803d;
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0060  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean m(android.view.MenuItem r7, m.z r8, int r9) {
        /*
            r6 = this;
            m.p r7 = (m.p) r7
            r0 = 0
            if (r7 == 0) goto L_0x00c8
            boolean r1 = r7.isEnabled()
            if (r1 != 0) goto L_0x000d
            goto L_0x00c8
        L_0x000d:
            android.view.MenuItem$OnMenuItemClickListener r1 = r7.f5848p
            r2 = 1
            if (r1 == 0) goto L_0x001a
            boolean r1 = r1.onMenuItemClick(r7)
            if (r1 == 0) goto L_0x001a
        L_0x0018:
            r1 = 1
            goto L_0x0041
        L_0x001a:
            m.l r1 = r7.f5846n
            boolean r3 = r1.c(r1, r7)
            if (r3 == 0) goto L_0x0023
            goto L_0x0018
        L_0x0023:
            android.content.Intent r3 = r7.f5840g
            if (r3 == 0) goto L_0x0035
            android.content.Context r1 = r1.f5800a     // Catch:{ ActivityNotFoundException -> 0x002d }
            r1.startActivity(r3)     // Catch:{ ActivityNotFoundException -> 0x002d }
            goto L_0x0018
        L_0x002d:
            r1 = move-exception
            java.lang.String r3 = "MenuItemImpl"
            java.lang.String r4 = "Can't find activity to handle intent; ignoring"
            android.util.Log.e(r3, r4, r1)
        L_0x0035:
            S.e r1 = r7.f5830A
            if (r1 == 0) goto L_0x0040
            boolean r1 = r1.e()
            if (r1 == 0) goto L_0x0040
            goto L_0x0018
        L_0x0040:
            r1 = 0
        L_0x0041:
            S.e r3 = r7.f5830A
            if (r3 == 0) goto L_0x004d
            boolean r4 = r3.a()
            if (r4 == 0) goto L_0x004d
            r4 = 1
            goto L_0x004e
        L_0x004d:
            r4 = 0
        L_0x004e:
            boolean r5 = r7.e()
            if (r5 == 0) goto L_0x0060
            boolean r7 = r7.expandActionView()
            r1 = r1 | r7
            if (r1 == 0) goto L_0x00c7
            r6.close(r2)
            goto L_0x00c7
        L_0x0060:
            boolean r5 = r7.hasSubMenu()
            if (r5 != 0) goto L_0x0071
            if (r4 == 0) goto L_0x0069
            goto L_0x0071
        L_0x0069:
            r7 = r9 & 1
            if (r7 != 0) goto L_0x00c7
            r6.close(r2)
            goto L_0x00c7
        L_0x0071:
            r9 = r9 & 4
            if (r9 != 0) goto L_0x0078
            r6.close(r0)
        L_0x0078:
            boolean r9 = r7.hasSubMenu()
            if (r9 != 0) goto L_0x0088
            m.H r9 = new m.H
            android.content.Context r5 = r6.f5800a
            r9.<init>(r5, r6, r7)
            r7.setSubMenu(r9)
        L_0x0088:
            m.H r7 = r7.f5847o
            if (r4 == 0) goto L_0x008f
            r3.onPrepareSubMenu(r7)
        L_0x008f:
            java.util.concurrent.CopyOnWriteArrayList r9 = r6.f5821w
            boolean r3 = r9.isEmpty()
            if (r3 == 0) goto L_0x0098
            goto L_0x00c1
        L_0x0098:
            if (r8 == 0) goto L_0x009e
            boolean r0 = r8.e(r7)
        L_0x009e:
            java.util.Iterator r8 = r9.iterator()
        L_0x00a2:
            boolean r3 = r8.hasNext()
            if (r3 == 0) goto L_0x00c1
            java.lang.Object r3 = r8.next()
            java.lang.ref.WeakReference r3 = (java.lang.ref.WeakReference) r3
            java.lang.Object r4 = r3.get()
            m.z r4 = (m.z) r4
            if (r4 != 0) goto L_0x00ba
            r9.remove(r3)
            goto L_0x00a2
        L_0x00ba:
            if (r0 != 0) goto L_0x00a2
            boolean r0 = r4.e(r7)
            goto L_0x00a2
        L_0x00c1:
            r1 = r1 | r0
            if (r1 != 0) goto L_0x00c7
            r6.close(r2)
        L_0x00c7:
            return r1
        L_0x00c8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: m.l.m(android.view.MenuItem, m.z, int):boolean");
    }

    public final void n(int i2, boolean z2) {
        if (i2 >= 0) {
            ArrayList arrayList = this.f5805f;
            if (i2 < arrayList.size()) {
                arrayList.remove(i2);
                if (z2) {
                    onItemsChanged(true);
                }
            }
        }
    }

    public final void o(int i2, CharSequence charSequence, int i3, Drawable drawable, View view) {
        if (view != null) {
            this.f5814p = view;
            this.f5812n = null;
            this.f5813o = null;
        } else {
            if (i2 > 0) {
                this.f5812n = this.f5801b.getText(i2);
            } else if (charSequence != null) {
                this.f5812n = charSequence;
            }
            if (i3 > 0) {
                this.f5813o = I.a.b(this.f5800a, i3);
            } else if (drawable != null) {
                this.f5813o = drawable;
            }
            this.f5814p = null;
        }
        onItemsChanged(false);
    }

    public void onItemsChanged(boolean z2) {
        if (!this.f5815q) {
            if (z2) {
                this.h = true;
                this.f5809k = true;
            }
            CopyOnWriteArrayList copyOnWriteArrayList = this.f5821w;
            if (!copyOnWriteArrayList.isEmpty()) {
                stopDispatchingItemsChanged();
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    z zVar = (z) weakReference.get();
                    if (zVar == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else {
                        zVar.updateMenuView(z2);
                    }
                }
                startDispatchingItemsChanged();
                return;
            }
            return;
        }
        this.f5816r = true;
        if (z2) {
            this.f5817s = true;
        }
    }

    public final void p(boolean z2) {
        boolean z3;
        boolean z4 = false;
        if (z2 && this.f5801b.getConfiguration().keyboard != 1) {
            Context context = this.f5800a;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            Method method = B0.f1526a;
            if (Build.VERSION.SDK_INT >= 28) {
                z3 = C0171z0.b(viewConfiguration);
            } else {
                Resources resources = context.getResources();
                int identifier = resources.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                if (identifier == 0 || !resources.getBoolean(identifier)) {
                    z3 = false;
                } else {
                    z3 = true;
                }
            }
            if (z3) {
                z4 = true;
            }
        }
        this.f5803d = z4;
    }

    public final boolean performIdentifierAction(int i2, int i3) {
        return m(findItem(i2), (z) null, i3);
    }

    public final boolean performShortcut(int i2, KeyEvent keyEvent, int i3) {
        boolean z2;
        p e2 = e(i2, keyEvent);
        if (e2 != null) {
            z2 = m(e2, (z) null, i3);
        } else {
            z2 = false;
        }
        if ((i3 & 2) != 0) {
            close(true);
        }
        return z2;
    }

    public void removeGroup(int i2) {
        ArrayList arrayList = this.f5805f;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (((p) arrayList.get(i3)).f5835b == i2) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 >= 0) {
            int size2 = arrayList.size() - i3;
            int i4 = 0;
            while (true) {
                int i5 = i4 + 1;
                if (i4 >= size2 || ((p) arrayList.get(i3)).f5835b != i2) {
                    onItemsChanged(true);
                } else {
                    n(i3, false);
                    i4 = i5;
                }
            }
            onItemsChanged(true);
        }
    }

    public void removeItem(int i2) {
        ArrayList arrayList = this.f5805f;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (((p) arrayList.get(i3)).f5834a == i2) {
                break;
            } else {
                i3++;
            }
        }
        n(i3, true);
    }

    public void removeItemAt(int i2) {
        n(i2, true);
    }

    public void removeMenuPresenter(z zVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f5821w;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            z zVar2 = (z) weakReference.get();
            if (zVar2 == null || zVar2 == zVar) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    public void restoreActionViewStates(Bundle bundle) {
        MenuItem findItem;
        if (bundle != null) {
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(g());
            int size = this.f5805f.size();
            for (int i2 = 0; i2 < size; i2++) {
                MenuItem item = getItem(i2);
                View actionView = item.getActionView();
                if (!(actionView == null || actionView.getId() == -1)) {
                    actionView.restoreHierarchyState(sparseParcelableArray);
                }
                if (item.hasSubMenu()) {
                    ((H) item.getSubMenu()).restoreActionViewStates(bundle);
                }
            }
            int i3 = bundle.getInt("android:menu:expandedactionview");
            if (i3 > 0 && (findItem = findItem(i3)) != null) {
                findItem.expandActionView();
            }
        }
    }

    public void restorePresenterStates(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.f5821w;
            if (!copyOnWriteArrayList.isEmpty()) {
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    z zVar = (z) weakReference.get();
                    if (zVar == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else {
                        int id = zVar.getId();
                        if (id > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id)) != null) {
                            zVar.onRestoreInstanceState(parcelable);
                        }
                    }
                }
            }
        }
    }

    public void saveActionViewStates(Bundle bundle) {
        int size = this.f5805f.size();
        SparseArray sparseArray = null;
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = getItem(i2);
            View actionView = item.getActionView();
            if (!(actionView == null || actionView.getId() == -1)) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((H) item.getSubMenu()).saveActionViewStates(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(g(), sparseArray);
        }
    }

    public void savePresenterStates(Bundle bundle) {
        Parcelable d3;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f5821w;
        if (!copyOnWriteArrayList.isEmpty()) {
            SparseArray sparseArray = new SparseArray();
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                z zVar = (z) weakReference.get();
                if (zVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    int id = zVar.getId();
                    if (id > 0 && (d3 = zVar.d()) != null) {
                        sparseArray.put(id, d3);
                    }
                }
            }
            bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
        }
    }

    public void setCallback(j jVar) {
        this.f5804e = jVar;
    }

    public void setCurrentMenuInfo(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f5811m = contextMenuInfo;
    }

    public void setGroupCheckable(int i2, boolean z2, boolean z3) {
        ArrayList arrayList = this.f5805f;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            p pVar = (p) arrayList.get(i3);
            if (pVar.f5835b == i2) {
                pVar.setExclusiveCheckable(z3);
                pVar.setCheckable(z2);
            }
        }
    }

    public void setGroupDividerEnabled(boolean z2) {
        this.f5823y = z2;
    }

    public void setGroupEnabled(int i2, boolean z2) {
        ArrayList arrayList = this.f5805f;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            p pVar = (p) arrayList.get(i3);
            if (pVar.f5835b == i2) {
                pVar.setEnabled(z2);
            }
        }
    }

    public void setGroupVisible(int i2, boolean z2) {
        int i3;
        ArrayList arrayList = this.f5805f;
        int size = arrayList.size();
        boolean z3 = false;
        for (int i4 = 0; i4 < size; i4++) {
            p pVar = (p) arrayList.get(i4);
            if (pVar.f5835b == i2) {
                int i5 = pVar.f5856x;
                int i6 = i5 & -9;
                if (z2) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                int i7 = i6 | i3;
                pVar.f5856x = i7;
                if (i5 != i7) {
                    z3 = true;
                }
            }
        }
        if (z3) {
            onItemsChanged(true);
        }
    }

    public void setOptionalIconsVisible(boolean z2) {
        this.f5818t = z2;
    }

    public void setOverrideVisibleItems(boolean z2) {
        this.f5824z = z2;
    }

    public void setQwertyMode(boolean z2) {
        this.f5802c = z2;
        onItemsChanged(false);
    }

    public void setShortcutsVisible(boolean z2) {
        if (this.f5803d != z2) {
            p(z2);
            onItemsChanged(false);
        }
    }

    public final int size() {
        return this.f5805f.size();
    }

    public void startDispatchingItemsChanged() {
        this.f5815q = false;
        if (this.f5816r) {
            this.f5816r = false;
            onItemsChanged(this.f5817s);
        }
    }

    public void stopDispatchingItemsChanged() {
        if (!this.f5815q) {
            this.f5815q = true;
            this.f5816r = false;
            this.f5817s = false;
        }
    }

    public final MenuItem add(int i2) {
        return a(0, 0, 0, this.f5801b.getString(i2));
    }

    public void addMenuPresenter(z zVar, Context context) {
        this.f5821w.add(new WeakReference(zVar));
        zVar.initForMenu(context, this);
        this.f5809k = true;
    }

    public final SubMenu addSubMenu(int i2) {
        return addSubMenu(0, 0, 0, (CharSequence) this.f5801b.getString(i2));
    }

    public final MenuItem add(int i2, int i3, int i4, CharSequence charSequence) {
        return a(i2, i3, i4, charSequence);
    }

    public final SubMenu addSubMenu(int i2, int i3, int i4, CharSequence charSequence) {
        p a3 = a(i2, i3, i4, charSequence);
        H h2 = new H(this.f5800a, this, a3);
        a3.setSubMenu(h2);
        return h2;
    }

    public final MenuItem add(int i2, int i3, int i4, int i5) {
        return a(i2, i3, i4, this.f5801b.getString(i5));
    }

    public final SubMenu addSubMenu(int i2, int i3, int i4, int i5) {
        return addSubMenu(i2, i3, i4, (CharSequence) this.f5801b.getString(i5));
    }

    public void close() {
        close(true);
    }

    public l h() {
        return this;
    }
}
