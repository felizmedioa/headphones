package z0;

/* renamed from: z0.D  reason: case insensitive filesystem */
public final class C0826D implements Appendable {

    /* renamed from: a  reason: collision with root package name */
    public final Appendable f7881a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f7882b = true;

    public C0826D(Appendable appendable) {
        this.f7881a = appendable;
    }

    public final Appendable append(char c3) {
        boolean z2 = this.f7882b;
        Appendable appendable = this.f7881a;
        boolean z3 = false;
        if (z2) {
            this.f7882b = false;
            appendable.append("  ");
        }
        if (c3 == 10) {
            z3 = true;
        }
        this.f7882b = z3;
        appendable.append(c3);
        return this;
    }

    public final Appendable append(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        append(charSequence, 0, charSequence.length());
        return this;
    }

    public final Appendable append(CharSequence charSequence, int i2, int i3) {
        if (charSequence == null) {
            charSequence = "";
        }
        boolean z2 = this.f7882b;
        Appendable appendable = this.f7881a;
        boolean z3 = false;
        if (z2) {
            this.f7882b = false;
            appendable.append("  ");
        }
        if (charSequence.length() > 0 && charSequence.charAt(i3 - 1) == 10) {
            z3 = true;
        }
        this.f7882b = z3;
        appendable.append(charSequence, i2, i3);
        return this;
    }
}
