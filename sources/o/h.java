package O;

import android.os.Build;
import java.util.Locale;

public final class h {

    /* renamed from: b  reason: collision with root package name */
    public static final h f1318b = a(new Locale[0]);

    /* renamed from: a  reason: collision with root package name */
    public final j f1319a;

    public h(j jVar) {
        this.f1319a = jVar;
    }

    public static h a(Locale... localeArr) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new h(new l(g.a(localeArr)));
        }
        return new h(new i(localeArr));
    }

    public static h b(String str) {
        if (str == null || str.isEmpty()) {
            return f1318b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i2 = 0; i2 < length; i2++) {
            localeArr[i2] = f.a(split[i2]);
        }
        return a(localeArr);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        if (this.f1319a.equals(((h) obj).f1319a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1319a.hashCode();
    }

    public final String toString() {
        return this.f1319a.toString();
    }
}
