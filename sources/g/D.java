package g;

import O.h;
import android.content.res.Configuration;
import android.os.LocaleList;

public abstract class D {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList g2 = configuration.getLocales();
        LocaleList g3 = configuration2.getLocales();
        if (!g2.equals(g3)) {
            configuration3.setLocales(g3);
            configuration3.locale = configuration2.locale;
        }
    }

    public static h b(Configuration configuration) {
        return h.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(Configuration configuration, h hVar) {
        configuration.setLocales(LocaleList.forLanguageTags(hVar.f1319a.b()));
    }

    public static void setDefaultLocales(h hVar) {
        LocaleList.setDefault(LocaleList.forLanguageTags(hVar.f1319a.b()));
    }
}
