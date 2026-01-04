package P;

import R.g;
import android.util.Base64;
import java.util.List;

public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final String f1352a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1353b;

    /* renamed from: c  reason: collision with root package name */
    public final String f1354c;

    /* renamed from: d  reason: collision with root package name */
    public final List f1355d;

    /* renamed from: e  reason: collision with root package name */
    public final int f1356e;

    /* renamed from: f  reason: collision with root package name */
    public final String f1357f;

    public h(String str, String str2, String str3, List<List<byte[]>> list) {
        str.getClass();
        this.f1352a = str;
        str2.getClass();
        this.f1353b = str2;
        str3.getClass();
        this.f1354c = str3;
        list.getClass();
        this.f1355d = list;
        this.f1356e = 0;
        this.f1357f = str + "-" + str2 + "-" + str3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f1352a + ", mProviderPackage: " + this.f1353b + ", mQuery: " + this.f1354c + ", mCertificates:");
        int i2 = 0;
        while (true) {
            List list = this.f1355d;
            if (i2 < list.size()) {
                sb.append(" [");
                List list2 = (List) list.get(i2);
                for (int i3 = 0; i3 < list2.size(); i3++) {
                    sb.append(" \"");
                    sb.append(Base64.encodeToString((byte[]) list2.get(i3), 0));
                    sb.append("\"");
                }
                sb.append(" ]");
                i2++;
            } else {
                sb.append("}");
                sb.append("mCertificatesArray: " + this.f1356e);
                return sb.toString();
            }
        }
    }

    public h(String str, String str2, String str3, int i2) {
        str.getClass();
        this.f1352a = str;
        str2.getClass();
        this.f1353b = str2;
        str3.getClass();
        this.f1354c = str3;
        this.f1355d = null;
        g.checkArgument(i2 != 0);
        this.f1356e = i2;
        this.f1357f = str + "-" + str2 + "-" + str3;
    }
}
