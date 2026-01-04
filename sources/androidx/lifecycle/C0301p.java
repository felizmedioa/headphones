package androidx.lifecycle;

import Q1.l;

/* renamed from: androidx.lifecycle.p  reason: case insensitive filesystem */
public enum C0301p {
    ;

    public final boolean a(C0301p pVar) {
        l.checkNotNullParameter(pVar, "state");
        if (compareTo(pVar) >= 0) {
            return true;
        }
        return false;
    }
}
