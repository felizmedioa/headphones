package androidx.lifecycle;

public abstract class C {

    /* renamed from: a  reason: collision with root package name */
    public final F f3395a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f3396b;

    /* renamed from: c  reason: collision with root package name */
    public int f3397c = -1;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ LiveData f3398d;

    public C(LiveData liveData, F f2) {
        this.f3398d = liveData;
        this.f3395a = f2;
    }

    public final void a(boolean z2) {
        int i2;
        if (z2 != this.f3396b) {
            this.f3396b = z2;
            if (z2) {
                i2 = 1;
            } else {
                i2 = -1;
            }
            LiveData liveData = this.f3398d;
            int i3 = liveData.f3419c;
            liveData.f3419c = i2 + i3;
            if (!liveData.f3420d) {
                liveData.f3420d = true;
                while (true) {
                    try {
                        int i4 = liveData.f3419c;
                        if (i3 == i4) {
                            break;
                        }
                        i3 = i4;
                    } finally {
                        liveData.f3420d = false;
                    }
                }
            }
            if (this.f3396b) {
                liveData.c(this);
            }
        }
    }

    public void b() {
    }

    public boolean c(C0308x xVar) {
        return false;
    }

    public abstract boolean d();
}
