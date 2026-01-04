package H;

import Q1.l;
import S.C0162v;
import Y1.H;
import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.C0301p;
import androidx.lifecycle.C0302q;
import androidx.lifecycle.C0308x;
import androidx.lifecycle.C0309y;
import androidx.lifecycle.M;
import s.C0709l;

public class s extends Activity implements C0308x, C0162v {
    private final C0709l extraDataMap = new C0709l();
    private final C0309y lifecycleRegistry = new C0309y(this);

    public static class a {
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        l.checkNotNullParameter(keyEvent, "event");
        View decorView = getWindow().getDecorView();
        l.checkNotNullExpressionValue(decorView, "window.decorView");
        if (H.l(decorView, keyEvent)) {
            return true;
        }
        return H.m(this, decorView, this, keyEvent);
    }

    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        l.checkNotNullParameter(keyEvent, "event");
        View decorView = getWindow().getDecorView();
        l.checkNotNullExpressionValue(decorView, "window.decorView");
        if (H.l(decorView, keyEvent)) {
            return true;
        }
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    public <T extends a> T getExtraData(Class<T> cls) {
        l.checkNotNullParameter(cls, "extraDataClass");
        return (a) this.extraDataMap.getOrDefault(cls, (Object) null);
    }

    public C0302q getLifecycle() {
        return this.lifecycleRegistry;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        M.f3428b.injectIfNeededIn(this);
    }

    public void onSaveInstanceState(Bundle bundle) {
        l.checkNotNullParameter(bundle, "outState");
        this.lifecycleRegistry.setCurrentState(C0301p.f3486c);
        super.onSaveInstanceState(bundle);
    }

    public void putExtraData(a aVar) {
        l.checkNotNullParameter(aVar, "extraData");
        this.extraDataMap.put(aVar.getClass(), aVar);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0021, code lost:
        r1 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0030, code lost:
        if (android.os.Build.VERSION.SDK_INT < 29) goto L_0x005c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0039, code lost:
        if (r4.equals("--list-dumpables") == false) goto L_0x005c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0042, code lost:
        if (r4.equals("--dump-dumpable") == false) goto L_0x005c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0049, code lost:
        if (android.os.Build.VERSION.SDK_INT < 33) goto L_0x005c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0059, code lost:
        if (android.os.Build.VERSION.SDK_INT < 31) goto L_0x005c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001f, code lost:
        if (android.os.Build.VERSION.SDK_INT < 26) goto L_0x005c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean shouldDumpInternalState(java.lang.String[] r4) {
        /*
            r3 = this;
            r0 = 1
            r1 = 0
            if (r4 == 0) goto L_0x005c
            int r2 = r4.length
            if (r2 != 0) goto L_0x0008
            goto L_0x005c
        L_0x0008:
            r4 = r4[r1]
            int r2 = r4.hashCode()
            switch(r2) {
                case -645125871: goto L_0x004c;
                case 100470631: goto L_0x003c;
                case 472614934: goto L_0x0033;
                case 1159329357: goto L_0x0023;
                case 1455016274: goto L_0x0012;
                default: goto L_0x0011;
            }
        L_0x0011:
            goto L_0x005c
        L_0x0012:
            java.lang.String r2 = "--autofill"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L_0x001b
            goto L_0x005c
        L_0x001b:
            int r4 = android.os.Build.VERSION.SDK_INT
            r2 = 26
            if (r4 < r2) goto L_0x005c
        L_0x0021:
            r1 = 1
            goto L_0x005c
        L_0x0023:
            java.lang.String r2 = "--contentcapture"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L_0x002c
            goto L_0x005c
        L_0x002c:
            int r4 = android.os.Build.VERSION.SDK_INT
            r2 = 29
            if (r4 < r2) goto L_0x005c
            goto L_0x0021
        L_0x0033:
            java.lang.String r2 = "--list-dumpables"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L_0x0045
            goto L_0x005c
        L_0x003c:
            java.lang.String r2 = "--dump-dumpable"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L_0x0045
            goto L_0x005c
        L_0x0045:
            int r4 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            if (r4 < r2) goto L_0x005c
            goto L_0x0021
        L_0x004c:
            java.lang.String r2 = "--translation"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L_0x0055
            goto L_0x005c
        L_0x0055:
            int r4 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r4 < r2) goto L_0x005c
            goto L_0x0021
        L_0x005c:
            r4 = r1 ^ 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: H.s.shouldDumpInternalState(java.lang.String[]):boolean");
    }

    public boolean superDispatchKeyEvent(KeyEvent keyEvent) {
        l.checkNotNullParameter(keyEvent, "event");
        return super.dispatchKeyEvent(keyEvent);
    }
}
