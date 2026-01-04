package n;

import android.os.LocaleList;
import android.widget.TextView;

/* renamed from: n.e0  reason: case insensitive filesystem */
public abstract class C0540e0 {
    public static LocaleList a(String str) {
        return LocaleList.forLanguageTags(str);
    }

    public static void b(TextView textView, LocaleList localeList) {
        textView.setTextLocales(localeList);
    }
}
