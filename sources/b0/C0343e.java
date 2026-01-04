package b0;

import android.graphics.Rect;
import java.util.Comparator;

/* renamed from: b0.e  reason: case insensitive filesystem */
public final class C0343e implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final Rect f3968a = new Rect();

    /* renamed from: b  reason: collision with root package name */
    public final Rect f3969b = new Rect();

    /* renamed from: c  reason: collision with root package name */
    public final boolean f3970c;

    /* renamed from: d  reason: collision with root package name */
    public final C0339a f3971d;

    public C0343e(boolean z2, C0339a aVar) {
        this.f3970c = z2;
        this.f3971d = aVar;
    }

    public final int compare(Object obj, Object obj2) {
        C0339a aVar = this.f3971d;
        Rect rect = this.f3968a;
        aVar.obtainBounds(obj, rect);
        Rect rect2 = this.f3969b;
        aVar.obtainBounds(obj2, rect2);
        int i2 = rect.top;
        int i3 = rect2.top;
        if (i2 < i3) {
            return -1;
        }
        if (i2 > i3) {
            return 1;
        }
        int i4 = rect.left;
        int i5 = rect2.left;
        boolean z2 = this.f3970c;
        if (i4 < i5) {
            if (z2) {
                return 1;
            }
            return -1;
        } else if (i4 <= i5) {
            int i6 = rect.bottom;
            int i7 = rect2.bottom;
            if (i6 < i7) {
                return -1;
            }
            if (i6 > i7) {
                return 1;
            }
            int i8 = rect.right;
            int i9 = rect2.right;
            if (i8 < i9) {
                if (z2) {
                    return 1;
                }
                return -1;
            } else if (i8 <= i9) {
                return 0;
            } else {
                if (z2) {
                    return -1;
                }
                return 1;
            }
        } else if (z2) {
            return -1;
        } else {
            return 1;
        }
    }
}
