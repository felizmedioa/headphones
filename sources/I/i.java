package I;

import android.content.LocusId;
import android.os.Build;
import android.text.TextUtils;

public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final String f1113a;

    /* renamed from: b  reason: collision with root package name */
    public final LocusId f1114b;

    public i(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f1113a = str;
            if (Build.VERSION.SDK_INT >= 29) {
                this.f1114b = h.a(str);
            } else {
                this.f1114b = null;
            }
        } else {
            throw new IllegalArgumentException("id cannot be empty");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        String str = ((i) obj).f1113a;
        String str2 = this.f1113a;
        if (str2 != null) {
            return str2.equals(str);
        }
        if (str == null) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i2;
        String str = this.f1113a;
        if (str == null) {
            i2 = 0;
        } else {
            i2 = str.hashCode();
        }
        return 31 + i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LocusIdCompat[");
        int length = this.f1113a.length();
        sb.append(length + "_chars");
        sb.append("]");
        return sb.toString();
    }
}
