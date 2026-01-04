package E0;

import android.content.res.Resources;
import com.bumptech.glide.i;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.e;
import java.io.IOException;
import x0.C0783a;

public final class r implements e {

    /* renamed from: a  reason: collision with root package name */
    public final Resources.Theme f881a;

    /* renamed from: b  reason: collision with root package name */
    public final Resources f882b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f883c;

    /* renamed from: d  reason: collision with root package name */
    public final int f884d;

    /* renamed from: e  reason: collision with root package name */
    public Object f885e;

    public r(Resources.Theme theme, Resources resources, C0074s sVar, int i2) {
        this.f881a = theme;
        this.f882b = resources;
        this.f883c = sVar;
        this.f884d = i2;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [E0.s, java.lang.Object] */
    public final Class a() {
        return this.f883c.a();
    }

    public final C0783a b() {
        return C0783a.f7579a;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [E0.s, java.lang.Object] */
    public void cleanup() {
        Object obj = this.f885e;
        if (obj != null) {
            try {
                this.f883c.close(obj);
            } catch (IOException unused) {
            }
        }
    }

    /* JADX WARNING: type inference failed for: r4v2, types: [E0.s, java.lang.Object] */
    public void loadData(i iVar, d dVar) {
        try {
            Object c3 = this.f883c.c(this.f882b, this.f884d, this.f881a);
            this.f885e = c3;
            dVar.onDataReady(c3);
        } catch (Resources.NotFoundException e2) {
            dVar.onLoadFailed(e2);
        }
    }

    public void cancel() {
    }
}
