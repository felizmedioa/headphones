package m0;

/* renamed from: m0.a  reason: case insensitive filesystem */
public final class C0517a {

    /* renamed from: a  reason: collision with root package name */
    public int f5882a;

    /* renamed from: b  reason: collision with root package name */
    public int f5883b;

    /* renamed from: c  reason: collision with root package name */
    public Object f5884c;

    /* renamed from: d  reason: collision with root package name */
    public int f5885d;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || C0517a.class != obj.getClass()) {
                return false;
            }
            C0517a aVar = (C0517a) obj;
            int i2 = this.f5882a;
            if (i2 != aVar.f5882a) {
                return false;
            }
            if (!(i2 == 8 && Math.abs(this.f5885d - this.f5883b) == 1 && this.f5885d == aVar.f5883b && this.f5883b == aVar.f5885d)) {
                if (this.f5885d != aVar.f5885d || this.f5883b != aVar.f5883b) {
                    return false;
                }
                Object obj2 = this.f5884c;
                if (obj2 != null) {
                    if (!obj2.equals(aVar.f5884c)) {
                        return false;
                    }
                } else if (aVar.f5884c != null) {
                    return false;
                }
            }
        }
        return true;
    }

    public final int hashCode() {
        return (((this.f5882a * 31) + this.f5883b) * 31) + this.f5885d;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[");
        int i2 = this.f5882a;
        if (i2 == 1) {
            str = "add";
        } else if (i2 == 2) {
            str = "rm";
        } else if (i2 == 4) {
            str = "up";
        } else if (i2 != 8) {
            str = "??";
        } else {
            str = "mv";
        }
        sb.append(str);
        sb.append(",s:");
        sb.append(this.f5883b);
        sb.append("c:");
        sb.append(this.f5885d);
        sb.append(",p:");
        sb.append(this.f5884c);
        sb.append("]");
        return sb.toString();
    }
}
