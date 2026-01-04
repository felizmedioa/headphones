package U0;

public final class i extends j {

    /* renamed from: a  reason: collision with root package name */
    public volatile boolean f1756a;

    public void setRecycled(boolean z2) {
        this.f1756a = z2;
    }

    public void throwIfRecycled() {
        if (this.f1756a) {
            throw new IllegalStateException("Already released");
        }
    }
}
