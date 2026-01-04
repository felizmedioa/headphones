package n;

/* renamed from: n.f1  reason: case insensitive filesystem */
public final class C0544f1 {

    /* renamed from: a  reason: collision with root package name */
    public int f6132a;

    /* renamed from: b  reason: collision with root package name */
    public int f6133b;

    /* renamed from: c  reason: collision with root package name */
    public int f6134c;

    /* renamed from: d  reason: collision with root package name */
    public int f6135d;

    /* renamed from: e  reason: collision with root package name */
    public int f6136e;

    /* renamed from: f  reason: collision with root package name */
    public int f6137f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f6138g;
    public boolean h;

    public void setAbsolute(int i2, int i3) {
        this.h = false;
        if (i2 != Integer.MIN_VALUE) {
            this.f6136e = i2;
            this.f6132a = i2;
        }
        if (i3 != Integer.MIN_VALUE) {
            this.f6137f = i3;
            this.f6133b = i3;
        }
    }

    public void setDirection(boolean z2) {
        if (z2 != this.f6138g) {
            this.f6138g = z2;
            if (!this.h) {
                this.f6132a = this.f6136e;
                this.f6133b = this.f6137f;
            } else if (z2) {
                int i2 = this.f6135d;
                if (i2 == Integer.MIN_VALUE) {
                    i2 = this.f6136e;
                }
                this.f6132a = i2;
                int i3 = this.f6134c;
                if (i3 == Integer.MIN_VALUE) {
                    i3 = this.f6137f;
                }
                this.f6133b = i3;
            } else {
                int i4 = this.f6134c;
                if (i4 == Integer.MIN_VALUE) {
                    i4 = this.f6136e;
                }
                this.f6132a = i4;
                int i5 = this.f6135d;
                if (i5 == Integer.MIN_VALUE) {
                    i5 = this.f6137f;
                }
                this.f6133b = i5;
            }
        }
    }

    public void setRelative(int i2, int i3) {
        this.f6134c = i2;
        this.f6135d = i3;
        this.h = true;
        if (this.f6138g) {
            if (i3 != Integer.MIN_VALUE) {
                this.f6132a = i3;
            }
            if (i2 != Integer.MIN_VALUE) {
                this.f6133b = i2;
                return;
            }
            return;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f6132a = i2;
        }
        if (i3 != Integer.MIN_VALUE) {
            this.f6133b = i3;
        }
    }
}
