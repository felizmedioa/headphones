package O;

import android.os.LocaleList;
import java.util.Locale;

public final class l implements j {

    /* renamed from: a  reason: collision with root package name */
    public final LocaleList f1323a;

    public l(Object obj) {
        this.f1323a = k.i(obj);
    }

    public final Object a() {
        return this.f1323a;
    }

    public final String b() {
        return this.f1323a.toLanguageTags();
    }

    public final boolean equals(Object obj) {
        return this.f1323a.equals(((j) obj).a());
    }

    public final Locale get(int i2) {
        return this.f1323a.get(i2);
    }

    public final int hashCode() {
        return this.f1323a.hashCode();
    }

    public final boolean isEmpty() {
        return this.f1323a.isEmpty();
    }

    public final int size() {
        return this.f1323a.size();
    }

    public final String toString() {
        return this.f1323a.toString();
    }
}
