package Q;

public final class b {

    /* renamed from: e  reason: collision with root package name */
    public static final byte[] f1444e = new byte[1792];

    /* renamed from: a  reason: collision with root package name */
    public final CharSequence f1445a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1446b;

    /* renamed from: c  reason: collision with root package name */
    public int f1447c;

    /* renamed from: d  reason: collision with root package name */
    public char f1448d;

    static {
        for (int i2 = 0; i2 < 1792; i2++) {
            f1444e[i2] = Character.getDirectionality(i2);
        }
    }

    public b(CharSequence charSequence) {
        this.f1445a = charSequence;
        this.f1446b = charSequence.length();
    }

    public final byte a() {
        CharSequence charSequence = this.f1445a;
        char charAt = charSequence.charAt(this.f1447c - 1);
        this.f1448d = charAt;
        if (Character.isLowSurrogate(charAt)) {
            int codePointBefore = Character.codePointBefore(charSequence, this.f1447c);
            this.f1447c -= Character.charCount(codePointBefore);
            return Character.getDirectionality(codePointBefore);
        }
        this.f1447c--;
        char c3 = this.f1448d;
        if (c3 < 1792) {
            return f1444e[c3];
        }
        return Character.getDirectionality(c3);
    }
}
