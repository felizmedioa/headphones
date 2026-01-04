package Y1;

import a2.A;
import a2.s;
import c2.c;

public abstract class J {

    /* renamed from: a  reason: collision with root package name */
    public static final K f1943a;

    static {
        String str;
        boolean z2;
        I i2;
        int i3 = A.f2096a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null) {
            z2 = Boolean.parseBoolean(str);
        } else {
            z2 = false;
        }
        if (!z2) {
            i2 = I.f1941i;
        } else {
            c cVar = O.f1946a;
            Z1.c cVar2 = s.f2146a;
            Z1.c cVar3 = cVar2.f2065f;
            i2 = cVar2;
        }
        f1943a = i2;
    }

    public static /* synthetic */ void getDefaultDelay$annotations() {
    }
}
