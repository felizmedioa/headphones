package S;

import T.h;
import T.p;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeProvider;

/* renamed from: S.b  reason: case insensitive filesystem */
public class C0123b {

    /* renamed from: c  reason: collision with root package name */
    public static final View.AccessibilityDelegate f1602c = new View.AccessibilityDelegate();

    /* renamed from: a  reason: collision with root package name */
    public final View.AccessibilityDelegate f1603a;

    /* renamed from: b  reason: collision with root package name */
    public final C0121a f1604b;

    public C0123b() {
        this(f1602c);
    }

    public boolean a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f1603a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public p b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f1603a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new p(accessibilityNodeProvider);
        }
        return null;
    }

    public boolean c(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f1603a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0053, code lost:
        r0 = false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean d(android.view.View r6, int r7, android.os.Bundle r8) {
        /*
            r5 = this;
            r0 = 2131231187(0x7f0801d3, float:1.8078448E38)
            java.lang.Object r0 = r6.getTag(r0)
            java.util.List r0 = (java.util.List) r0
            if (r0 != 0) goto L_0x000d
            java.util.List r0 = java.util.Collections.EMPTY_LIST
        L_0x000d:
            r1 = 0
            r2 = 0
        L_0x000f:
            int r3 = r0.size()
            if (r2 >= r3) goto L_0x0053
            java.lang.Object r3 = r0.get(r2)
            T.h$a r3 = (T.h.a) r3
            int r4 = r3.a()
            if (r4 != r7) goto L_0x0050
            T.z r0 = r3.f1711d
            if (r0 == 0) goto L_0x0053
            java.lang.Class r2 = r3.f1710c
            if (r2 == 0) goto L_0x004b
            java.lang.Class[] r3 = new java.lang.Class[r1]     // Catch:{ Exception -> 0x003b }
            java.lang.reflect.Constructor r3 = r2.getDeclaredConstructor(r3)     // Catch:{ Exception -> 0x003b }
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch:{ Exception -> 0x003b }
            java.lang.Object r3 = r3.newInstance(r4)     // Catch:{ Exception -> 0x003b }
            T.r r3 = (T.r) r3     // Catch:{ Exception -> 0x003b }
            r3.setBundle(r8)     // Catch:{ Exception -> 0x003b }
            goto L_0x004b
        L_0x003b:
            r3 = move-exception
            java.lang.String r2 = r2.getName()
            java.lang.String r4 = "Failed to execute command with argument class ViewCommandArgument: "
            java.lang.String r2 = r4.concat(r2)
            java.lang.String r4 = "A11yActionCompat"
            android.util.Log.e(r4, r2, r3)
        L_0x004b:
            boolean r0 = r0.c(r6)
            goto L_0x0054
        L_0x0050:
            int r2 = r2 + 1
            goto L_0x000f
        L_0x0053:
            r0 = 0
        L_0x0054:
            if (r0 != 0) goto L_0x005c
            android.view.View$AccessibilityDelegate r0 = r5.f1603a
            boolean r0 = r0.performAccessibilityAction(r6, r7, r8)
        L_0x005c:
            if (r0 != 0) goto L_0x00bb
            r2 = 2131230736(0x7f080010, float:1.8077533E38)
            if (r7 != r2) goto L_0x00bb
            if (r8 == 0) goto L_0x00bb
            java.lang.String r7 = "ACCESSIBILITY_CLICKABLE_SPAN_ID"
            r0 = -1
            int r7 = r8.getInt(r7, r0)
            r8 = 2131231188(0x7f0801d4, float:1.807845E38)
            java.lang.Object r8 = r6.getTag(r8)
            android.util.SparseArray r8 = (android.util.SparseArray) r8
            if (r8 == 0) goto L_0x00ba
            java.lang.Object r7 = r8.get(r7)
            java.lang.ref.WeakReference r7 = (java.lang.ref.WeakReference) r7
            if (r7 == 0) goto L_0x00ba
            java.lang.Object r7 = r7.get()
            android.text.style.ClickableSpan r7 = (android.text.style.ClickableSpan) r7
            if (r7 == 0) goto L_0x00ba
            android.view.accessibility.AccessibilityNodeInfo r8 = r6.createAccessibilityNodeInfo()
            java.lang.CharSequence r8 = r8.getText()
            boolean r0 = r8 instanceof android.text.Spanned
            if (r0 == 0) goto L_0x00a3
            r0 = r8
            android.text.Spanned r0 = (android.text.Spanned) r0
            int r8 = r8.length()
            java.lang.Class<android.text.style.ClickableSpan> r2 = android.text.style.ClickableSpan.class
            java.lang.Object[] r8 = r0.getSpans(r1, r8, r2)
            android.text.style.ClickableSpan[] r8 = (android.text.style.ClickableSpan[]) r8
            goto L_0x00a4
        L_0x00a3:
            r8 = 0
        L_0x00a4:
            r0 = 0
        L_0x00a5:
            if (r8 == 0) goto L_0x00ba
            int r2 = r8.length
            if (r0 >= r2) goto L_0x00ba
            r2 = r8[r0]
            boolean r2 = r7.equals(r2)
            if (r2 == 0) goto L_0x00b7
            r7.onClick(r6)
            r1 = 1
            goto L_0x00ba
        L_0x00b7:
            int r0 = r0 + 1
            goto L_0x00a5
        L_0x00ba:
            r0 = r1
        L_0x00bb:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: S.C0123b.d(android.view.View, int, android.os.Bundle):boolean");
    }

    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.f1603a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void onInitializeAccessibilityNodeInfo(View view, h hVar) {
        this.f1603a.onInitializeAccessibilityNodeInfo(view, hVar.f1698a);
    }

    public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.f1603a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public void sendAccessibilityEvent(View view, int i2) {
        this.f1603a.sendAccessibilityEvent(view, i2);
    }

    public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
        this.f1603a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public C0123b(View.AccessibilityDelegate accessibilityDelegate) {
        this.f1603a = accessibilityDelegate;
        this.f1604b = new C0121a(this);
    }
}
