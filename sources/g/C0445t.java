package g;

/* renamed from: g.t  reason: case insensitive filesystem */
public final class C0445t implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ M f5443a;

    public C0445t(M m2) {
        this.f5443a = m2;
    }

    public void run() {
        M m2 = this.f5443a;
        if ((m2.f5315a0 & 1) != 0) {
            m2.q(0);
        }
        if ((m2.f5315a0 & 4096) != 0) {
            m2.q(108);
        }
        m2.f5314Z = false;
        m2.f5315a0 = 0;
    }
}
