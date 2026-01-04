package i;

/* renamed from: i.h  reason: case insensitive filesystem */
public final class C0478h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f5497a;

    public C0478h(p pVar) {
        this.f5497a = pVar;
    }

    public void run() {
        p pVar = this.f5497a;
        pVar.a(true);
        pVar.invalidateSelf();
    }
}
