package Y1;

public final class S implements C0181a0 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f1949a;

    public S(boolean z2) {
        this.f1949a = z2;
    }

    public final boolean a() {
        return this.f1949a;
    }

    public final r0 e() {
        return null;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Empty{");
        if (this.f1949a) {
            str = "Active";
        } else {
            str = "New";
        }
        sb.append(str);
        sb.append('}');
        return sb.toString();
    }
}
