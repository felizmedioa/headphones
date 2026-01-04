package androidx.emoji2.text;

import com.bumptech.glide.d;
import java.util.concurrent.ThreadPoolExecutor;

public final /* synthetic */ class r implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t f3028a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ o f3029b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f3030c;

    public /* synthetic */ r(t tVar, o oVar, ThreadPoolExecutor threadPoolExecutor) {
        this.f3028a = tVar;
        this.f3029b = oVar;
        this.f3030c = threadPoolExecutor;
    }

    public final void run() {
        o oVar = this.f3029b;
        ThreadPoolExecutor threadPoolExecutor = this.f3030c;
        try {
            y m2 = d.m(this.f3028a.f3033a);
            if (m2 != null) {
                n nVar = m2.f3011a;
                ((B) nVar).setExecutor(threadPoolExecutor);
                nVar.load(new s(oVar, threadPoolExecutor));
                return;
            }
            throw new RuntimeException("EmojiCompat font provider not available on this device.");
        } catch (Throwable th) {
            oVar.onFailed(th);
            threadPoolExecutor.shutdown();
        }
    }
}
