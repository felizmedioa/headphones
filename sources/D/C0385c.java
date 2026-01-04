package d;

import Q1.g;
import Q1.l;
import android.content.Context;
import android.content.Intent;
import c.C0349a;

/* renamed from: d.c  reason: case insensitive filesystem */
public final class C0385c extends C0383a {

    /* renamed from: d.c$a */
    public static final class a {
        public a(g gVar) {
        }
    }

    static {
        new a((g) null);
    }

    public final Intent a(Context context, Object obj) {
        Intent intent = (Intent) obj;
        l.checkNotNullParameter(context, "context");
        l.checkNotNullParameter(intent, "input");
        return intent;
    }

    public final Object c(int i2, Intent intent) {
        return new C0349a(i2, intent);
    }
}
