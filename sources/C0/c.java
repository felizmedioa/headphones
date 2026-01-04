package C0;

import android.os.StrictMode;

public final class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Runnable f683a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d f684b;

    public c(d dVar, Runnable runnable) {
        this.f684b = dVar;
        this.f683a = runnable;
    }

    public void run() {
        d dVar = this.f684b;
        if (dVar.f688d) {
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
        }
        try {
            this.f683a.run();
        } catch (Throwable th) {
            dVar.f687c.handle(th);
        }
    }
}
