package R;

import Q1.l;

public class e implements d {

    /* renamed from: a  reason: collision with root package name */
    public final Object[] f1518a;

    /* renamed from: b  reason: collision with root package name */
    public int f1519b;

    public e(int i2) {
        if (i2 > 0) {
            this.f1518a = new Object[i2];
            return;
        }
        throw new IllegalArgumentException("The max pool size must be > 0");
    }

    public boolean a(Object obj) {
        Object[] objArr;
        boolean z2;
        l.checkNotNullParameter(obj, "instance");
        int i2 = this.f1519b;
        int i3 = 0;
        while (true) {
            objArr = this.f1518a;
            if (i3 >= i2) {
                z2 = false;
                break;
            } else if (objArr[i3] == obj) {
                z2 = true;
                break;
            } else {
                i3++;
            }
        }
        if (!z2) {
            int i4 = this.f1519b;
            if (i4 >= objArr.length) {
                return false;
            }
            objArr[i4] = obj;
            this.f1519b = i4 + 1;
            return true;
        }
        throw new IllegalStateException("Already in the pool!");
    }

    public Object e() {
        int i2 = this.f1519b;
        if (i2 <= 0) {
            return null;
        }
        int i3 = i2 - 1;
        Object[] objArr = this.f1518a;
        Object obj = objArr[i3];
        l.checkNotNull(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        objArr[i3] = null;
        this.f1519b--;
        return obj;
    }
}
