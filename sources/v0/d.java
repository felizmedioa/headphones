package v0;

import java.io.File;

public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final String f7175a;

    /* renamed from: b  reason: collision with root package name */
    public final long[] f7176b;

    /* renamed from: c  reason: collision with root package name */
    public final File[] f7177c;

    /* renamed from: d  reason: collision with root package name */
    public final File[] f7178d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f7179e;

    /* renamed from: f  reason: collision with root package name */
    public c f7180f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ e f7181g;

    public d(e eVar, String str) {
        this.f7181g = eVar;
        this.f7175a = str;
        int i2 = eVar.f7188g;
        this.f7176b = new long[i2];
        this.f7177c = new File[i2];
        this.f7178d = new File[i2];
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        for (int i3 = 0; i3 < eVar.f7188g; i3++) {
            sb.append(i3);
            File[] fileArr = this.f7177c;
            String sb2 = sb.toString();
            File file = eVar.f7182a;
            fileArr[i3] = new File(file, sb2);
            sb.append(".tmp");
            this.f7178d[i3] = new File(file, sb.toString());
            sb.setLength(length);
        }
    }

    public final String a() {
        StringBuilder sb = new StringBuilder();
        for (long append : this.f7176b) {
            sb.append(' ');
            sb.append(append);
        }
        return sb.toString();
    }
}
