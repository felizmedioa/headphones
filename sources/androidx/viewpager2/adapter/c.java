package androidx.viewpager2.adapter;

public final class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f3936a;

    public c(h hVar) {
        this.f3936a = hVar;
    }

    public void run() {
        h hVar = this.f3936a;
        hVar.f3950i = false;
        hVar.h();
    }
}
