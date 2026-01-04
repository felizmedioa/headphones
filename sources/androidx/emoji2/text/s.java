package androidx.emoji2.text;

import java.util.concurrent.ThreadPoolExecutor;

public final class s extends o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f3031a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f3032b;

    public s(o oVar, ThreadPoolExecutor threadPoolExecutor) {
        this.f3031a = oVar;
        this.f3032b = threadPoolExecutor;
    }

    public void onFailed(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f3032b;
        try {
            this.f3031a.onFailed(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    public void onLoaded(F f2) {
        ThreadPoolExecutor threadPoolExecutor = this.f3032b;
        try {
            this.f3031a.onLoaded(f2);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
