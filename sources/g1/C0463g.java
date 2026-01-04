package g1;

import android.util.Property;

/* renamed from: g1.g  reason: case insensitive filesystem */
public final class C0463g extends Property {

    /* renamed from: a  reason: collision with root package name */
    public static final C0463g f5473a = new Property(Integer.class, "circularRevealScrimColor");

    public final Object get(Object obj) {
        return Integer.valueOf(((C0465i) obj).getCircularRevealScrimColor());
    }

    public void set(C0465i iVar, Integer num) {
        iVar.setCircularRevealScrimColor(num.intValue());
    }
}
