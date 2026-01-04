package C;

import android.os.Bundle;

public final class E {

    /* renamed from: a  reason: collision with root package name */
    public float f310a = Float.NaN;

    /* renamed from: b  reason: collision with root package name */
    public float f311b = Float.NaN;

    /* renamed from: c  reason: collision with root package name */
    public int f312c = -1;

    /* renamed from: d  reason: collision with root package name */
    public int f313d = -1;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ H f314e;

    public E(H h) {
        this.f314e = h;
    }

    public final void a() {
        int i2 = this.f312c;
        H h = this.f314e;
        if (!(i2 == -1 && this.f313d == -1)) {
            if (i2 == -1) {
                h.transitionToState(this.f313d);
            } else {
                int i3 = this.f313d;
                if (i3 == -1) {
                    h.setState(i2, -1, -1);
                } else {
                    h.setTransition(i2, i3);
                }
            }
            h.setState(G.f316b);
        }
        if (!Float.isNaN(this.f311b)) {
            h.setProgress(this.f310a, this.f311b);
            this.f310a = Float.NaN;
            this.f311b = Float.NaN;
            this.f312c = -1;
            this.f313d = -1;
        } else if (!Float.isNaN(this.f310a)) {
            h.setProgress(this.f310a);
        }
    }

    public void recordState() {
        H h = this.f314e;
        this.f313d = h.f387y;
        this.f312c = h.f383w;
        this.f311b = h.getVelocity();
        this.f310a = h.getProgress();
    }

    public void setEndState(int i2) {
        this.f313d = i2;
    }

    public void setProgress(float f2) {
        this.f310a = f2;
    }

    public void setStartState(int i2) {
        this.f312c = i2;
    }

    public void setTransitionState(Bundle bundle) {
        this.f310a = bundle.getFloat("motion.progress");
        this.f311b = bundle.getFloat("motion.velocity");
        this.f312c = bundle.getInt("motion.StartState");
        this.f313d = bundle.getInt("motion.EndState");
    }

    public void setVelocity(float f2) {
        this.f311b = f2;
    }
}
