package W0;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;

public class i {

    /* renamed from: a  reason: collision with root package name */
    public final long f1817a;

    /* renamed from: b  reason: collision with root package name */
    public final long f1818b;

    /* renamed from: c  reason: collision with root package name */
    public final TimeInterpolator f1819c;

    /* renamed from: d  reason: collision with root package name */
    public int f1820d;

    /* renamed from: e  reason: collision with root package name */
    public int f1821e;

    public i(long j2, long j3) {
        this.f1819c = null;
        this.f1820d = 0;
        this.f1821e = 1;
        this.f1817a = j2;
        this.f1818b = j3;
    }

    public final TimeInterpolator a() {
        TimeInterpolator timeInterpolator = this.f1819c;
        if (timeInterpolator != null) {
            return timeInterpolator;
        }
        return a.f1804b;
    }

    public void apply(Animator animator) {
        animator.setStartDelay(this.f1817a);
        animator.setDuration(this.f1818b);
        animator.setInterpolator(a());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(this.f1820d);
            valueAnimator.setRepeatMode(this.f1821e);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f1817a == iVar.f1817a && this.f1818b == iVar.f1818b && this.f1820d == iVar.f1820d && this.f1821e == iVar.f1821e) {
            return a().getClass().equals(iVar.a().getClass());
        }
        return false;
    }

    public final int hashCode() {
        long j2 = this.f1817a;
        long j3 = this.f1818b;
        return ((((a().getClass().hashCode() + (((((int) (j2 ^ (j2 >>> 32))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31)) * 31) + this.f1820d) * 31) + this.f1821e;
    }

    public final String toString() {
        return "\n" + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + this.f1817a + " duration: " + this.f1818b + " interpolator: " + a().getClass() + " repeatCount: " + this.f1820d + " repeatMode: " + this.f1821e + "}\n";
    }

    public i(long j2, long j3, TimeInterpolator timeInterpolator) {
        this.f1820d = 0;
        this.f1821e = 1;
        this.f1817a = j2;
        this.f1818b = j3;
        this.f1819c = timeInterpolator;
    }
}
