package S;

import I.c;
import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Locale;

/* renamed from: S.l  reason: case insensitive filesystem */
public final class C0143l implements C0141k {

    /* renamed from: a  reason: collision with root package name */
    public final ClipData f1648a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1649b;

    /* renamed from: c  reason: collision with root package name */
    public final int f1650c;

    /* renamed from: d  reason: collision with root package name */
    public final Uri f1651d;

    /* renamed from: e  reason: collision with root package name */
    public final Bundle f1652e;

    public C0143l(C0139j jVar) {
        ClipData clipData = jVar.f1638a;
        clipData.getClass();
        this.f1648a = clipData;
        int i2 = jVar.f1639b;
        if (i2 < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException("source is out of range of [0, 5] (too low)");
        } else if (i2 <= 5) {
            this.f1649b = i2;
            int i3 = jVar.f1640c;
            if ((i3 & 1) == i3) {
                this.f1650c = i3;
                this.f1651d = jVar.f1641d;
                this.f1652e = jVar.f1642e;
                return;
            }
            throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i3) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
        } else {
            Locale locale2 = Locale.US;
            throw new IllegalArgumentException("source is out of range of [0, 5] (too high)");
        }
    }

    public final Uri a() {
        return this.f1651d;
    }

    public final ClipData b() {
        return this.f1648a;
    }

    public final int d() {
        return this.f1650c;
    }

    public final ContentInfo e() {
        return null;
    }

    public final Bundle f() {
        return this.f1652e;
    }

    public final int g() {
        return this.f1649b;
    }

    public final String toString() {
        String str;
        String str2;
        String str3;
        StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
        sb.append(this.f1648a.getDescription());
        sb.append(", source=");
        int i2 = this.f1649b;
        if (i2 == 0) {
            str = "SOURCE_APP";
        } else if (i2 == 1) {
            str = "SOURCE_CLIPBOARD";
        } else if (i2 == 2) {
            str = "SOURCE_INPUT_METHOD";
        } else if (i2 == 3) {
            str = "SOURCE_DRAG_AND_DROP";
        } else if (i2 == 4) {
            str = "SOURCE_AUTOFILL";
        } else if (i2 != 5) {
            str = String.valueOf(i2);
        } else {
            str = "SOURCE_PROCESS_TEXT";
        }
        sb.append(str);
        sb.append(", flags=");
        int i3 = this.f1650c;
        if ((i3 & 1) != 0) {
            str2 = "FLAG_CONVERT_TO_PLAIN_TEXT";
        } else {
            str2 = String.valueOf(i3);
        }
        sb.append(str2);
        String str4 = "";
        Uri uri = this.f1651d;
        if (uri == null) {
            str3 = str4;
        } else {
            str3 = ", hasLinkUri(" + uri.toString().length() + ")";
        }
        sb.append(str3);
        if (this.f1652e != null) {
            str4 = ", hasExtras";
        }
        return c.m(sb, str4, "}");
    }
}
