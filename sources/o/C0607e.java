package o;

/* renamed from: o.e  reason: case insensitive filesystem */
public abstract class C0607e {
    public abstract boolean a();

    public abstract void executeOnDiskIO(Runnable runnable);

    public void executeOnMainThread(Runnable runnable) {
        if (a()) {
            runnable.run();
        } else {
            postToMainThread(runnable);
        }
    }

    public abstract void postToMainThread(Runnable runnable);
}
