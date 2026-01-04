package a2;

import Q1.l;
import W1.j;
import W1.n;
import Z1.a;
import Z1.c;
import Z1.g;
import android.os.Looper;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;

public abstract class s {

    /* renamed from: a  reason: collision with root package name */
    public static final c f2146a;

    static {
        String str;
        Object obj;
        int i2 = A.f2096a;
        try {
            str = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null) {
            Boolean.parseBoolean(str);
        }
        try {
            Iterator it = Arrays.asList(new r[]{new a()}).iterator();
            l.checkNotNullParameter(it, "<this>");
            j jVar = new j(it);
            l.checkNotNullParameter(jVar, "<this>");
            Iterator it2 = n.a(new W1.a(jVar)).iterator();
            if (!it2.hasNext()) {
                obj = null;
            } else {
                obj = it2.next();
                if (it2.hasNext()) {
                    ((r) obj).getClass();
                    do {
                        ((r) it2.next()).getClass();
                    } while (it2.hasNext());
                }
            }
            if (((r) obj) != null) {
                Looper mainLooper = Looper.getMainLooper();
                if (mainLooper != null) {
                    f2146a = new c(g.a(mainLooper), (String) null, 2, (Q1.g) null);
                    return;
                }
                throw new IllegalStateException("The main looper is not available");
            }
            throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
