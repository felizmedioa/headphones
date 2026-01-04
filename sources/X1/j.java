package X1;

import Q1.l;
import U1.c;

public class j extends i {
    public static final int a(int i2, String str, String str2) {
        l.checkNotNullParameter(str, "<this>");
        l.checkNotNullParameter(str2, "string");
        if (str instanceof String) {
            return str.indexOf(str2, i2);
        }
        int length = str.length();
        if (i2 < 0) {
            i2 = 0;
        }
        int length2 = str.length();
        if (length > length2) {
            length = length2;
        }
        c cVar = new c(i2, length);
        int i3 = cVar.f1759c;
        int i4 = cVar.f1758b;
        int i5 = cVar.f1757a;
        if ((i3 <= 0 || i5 > i4) && (i3 >= 0 || i4 > i5)) {
            return -1;
        }
        while (true) {
            int length3 = str2.length();
            l.checkNotNullParameter(str2, "<this>");
            l.checkNotNullParameter(str, "other");
            if (str2.regionMatches(0, str, i5, length3)) {
                return i5;
            }
            if (i5 == i4) {
                return -1;
            }
            i5 += i3;
        }
    }

    public static String b(String str) {
        l.checkNotNullParameter(str, "<this>");
        l.checkNotNullParameter(str, "missingDelimiterValue");
        l.checkNotNullParameter(str, "<this>");
        l.checkNotNullParameter(str, "<this>");
        int lastIndexOf = str.lastIndexOf(46, str.length() - 1);
        if (lastIndexOf == -1) {
            return str;
        }
        String substring = str.substring(lastIndexOf + 1, str.length());
        l.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static final void requireNonNegativeLimit(int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException(I.c.h(i2, "Limit must be non-negative, but was ").toString());
        }
    }
}
