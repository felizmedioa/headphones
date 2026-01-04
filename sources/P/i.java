package P;

import android.content.Context;
import java.util.concurrent.Callable;

public final class i implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1358a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f1359b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Context f1360c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ h f1361d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f1362e;

    public /* synthetic */ i(String str, Context context, h hVar, int i2, int i3) {
        this.f1358a = i3;
        this.f1359b = str;
        this.f1360c = context;
        this.f1361d = hVar;
        this.f1362e = i2;
    }

    public final Object call() {
        switch (this.f1358a) {
            case 0:
                return m.a(this.f1359b, this.f1360c, this.f1361d, this.f1362e);
            default:
                try {
                    return m.a(this.f1359b, this.f1360c, this.f1361d, this.f1362e);
                } catch (Throwable unused) {
                    return new l(-3);
                }
        }
    }
}
