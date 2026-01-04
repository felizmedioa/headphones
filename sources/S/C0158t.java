package S;

import android.graphics.Rect;
import android.os.Build;
import android.view.DisplayCutout;
import java.util.List;
import java.util.Objects;

/* renamed from: S.t  reason: case insensitive filesystem */
public final class C0158t {

    /* renamed from: a  reason: collision with root package name */
    public final DisplayCutout f1668a;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C0158t(Rect rect, List<Rect> list) {
        this(Build.VERSION.SDK_INT >= 28 ? C0153q.a(rect, list) : null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0158t.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f1668a, ((C0158t) obj).f1668a);
    }

    public final int hashCode() {
        DisplayCutout displayCutout = this.f1668a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f1668a + "}";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0158t(K.c r4, android.graphics.Rect r5, android.graphics.Rect r6, android.graphics.Rect r7, android.graphics.Rect r8, K.c r9) {
        /*
            r3 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 < r1) goto L_0x0013
            android.graphics.Insets r4 = r4.d()
            android.graphics.Insets r9 = r9.d()
            android.view.DisplayCutout r4 = S.C0156s.a(r4, r5, r6, r7, r8, r9)
            goto L_0x0050
        L_0x0013:
            r9 = 29
            if (r0 < r9) goto L_0x0020
            android.graphics.Insets r4 = r4.d()
            android.view.DisplayCutout r4 = S.r.a(r4, r5, r6, r7, r8)
            goto L_0x0050
        L_0x0020:
            r9 = 28
            if (r0 < r9) goto L_0x004f
            android.graphics.Rect r9 = new android.graphics.Rect
            int r0 = r4.f1196a
            int r1 = r4.f1199d
            int r2 = r4.f1197b
            int r4 = r4.f1198c
            r9.<init>(r0, r2, r4, r1)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            if (r5 == 0) goto L_0x003b
            r4.add(r5)
        L_0x003b:
            if (r6 == 0) goto L_0x0040
            r4.add(r6)
        L_0x0040:
            if (r7 == 0) goto L_0x0045
            r4.add(r7)
        L_0x0045:
            if (r8 == 0) goto L_0x004a
            r4.add(r8)
        L_0x004a:
            android.view.DisplayCutout r4 = S.C0153q.a(r9, r4)
            goto L_0x0050
        L_0x004f:
            r4 = 0
        L_0x0050:
            r3.<init>(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: S.C0158t.<init>(K.c, android.graphics.Rect, android.graphics.Rect, android.graphics.Rect, android.graphics.Rect, K.c):void");
    }

    public C0158t(DisplayCutout displayCutout) {
        this.f1668a = displayCutout;
    }
}
