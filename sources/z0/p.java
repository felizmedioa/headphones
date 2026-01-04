package z0;

import x0.C0783a;

public final class p extends q {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f8003d;

    public /* synthetic */ p(int i2) {
        this.f8003d = i2;
    }

    public final boolean a() {
        switch (this.f8003d) {
            case 0:
                return true;
            case 1:
                return false;
            case 2:
                return true;
            case 3:
                return false;
            default:
                return true;
        }
    }

    public final boolean b() {
        switch (this.f8003d) {
            case 0:
                return true;
            case 1:
                return false;
            case 2:
                return false;
            case 3:
                return true;
            default:
                return true;
        }
    }

    public final boolean c(C0783a aVar) {
        switch (this.f8003d) {
            case 0:
                if (aVar == C0783a.f7580b) {
                    return true;
                }
                return false;
            case 1:
                return false;
            case 2:
                if (aVar == C0783a.f7581c || aVar == C0783a.f7583e) {
                    return false;
                }
                return true;
            case 3:
                return false;
            default:
                if (aVar == C0783a.f7580b) {
                    return true;
                }
                return false;
        }
    }

    public final boolean d(boolean z2, C0783a aVar, int i2) {
        switch (this.f8003d) {
            case 0:
                if (aVar == C0783a.f7582d || aVar == C0783a.f7583e) {
                    return false;
                }
                return true;
            case 1:
                return false;
            case 2:
                return false;
            case 3:
                if (aVar == C0783a.f7582d || aVar == C0783a.f7583e) {
                    return false;
                }
                return true;
            default:
                if (((!z2 || aVar != C0783a.f7581c) && aVar != C0783a.f7579a) || i2 != 2) {
                    return false;
                }
                return true;
        }
    }
}
