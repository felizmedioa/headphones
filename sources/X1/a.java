package X1;

import P1.l;

public class a {
    public static final <T> void appendElement(Appendable appendable, T t2, l lVar) {
        boolean z2;
        Q1.l.checkNotNullParameter(appendable, "<this>");
        if (lVar != null) {
            appendable.append((CharSequence) lVar.g(t2));
            return;
        }
        if (t2 == null) {
            z2 = true;
        } else {
            z2 = t2 instanceof CharSequence;
        }
        if (z2) {
            appendable.append((CharSequence) t2);
        } else if (t2 instanceof Character) {
            appendable.append(((Character) t2).charValue());
        } else {
            appendable.append(String.valueOf(t2));
        }
    }
}
