package Q;

import android.text.TextUtils;
import java.util.Locale;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f1441a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1442b;

    /* renamed from: c  reason: collision with root package name */
    public final j f1443c;

    public a() {
        Locale locale = Locale.getDefault();
        j jVar = c.f1449d;
        this.f1441a = TextUtils.getLayoutDirectionFromLocale(locale) != 1 ? false : true;
        this.f1443c = c.f1449d;
        this.f1442b = 2;
    }

    public a(boolean z2) {
        this.f1441a = z2;
        this.f1443c = c.f1449d;
        this.f1442b = 2;
    }

    public a(Locale locale) {
        j jVar = c.f1449d;
        this.f1441a = TextUtils.getLayoutDirectionFromLocale(locale) != 1 ? false : true;
        this.f1443c = c.f1449d;
        this.f1442b = 2;
    }
}
