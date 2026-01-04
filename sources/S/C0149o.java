package S;

import A1.G;
import Y.q;
import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
import android.view.VelocityTracker;

/* renamed from: S.o  reason: case insensitive filesystem */
public class C0149o {

    /* renamed from: a  reason: collision with root package name */
    public final Context f1656a;

    /* renamed from: b  reason: collision with root package name */
    public final C0151p f1657b;

    /* renamed from: c  reason: collision with root package name */
    public final G f1658c;

    /* renamed from: d  reason: collision with root package name */
    public VelocityTracker f1659d;

    /* renamed from: e  reason: collision with root package name */
    public float f1660e;

    /* renamed from: f  reason: collision with root package name */
    public int f1661f = -1;

    /* renamed from: g  reason: collision with root package name */
    public int f1662g = -1;
    public int h = -1;

    /* renamed from: i  reason: collision with root package name */
    public final int[] f1663i = {Integer.MAX_VALUE, 0};

    public C0149o(Context context, C0151p pVar) {
        G g2 = new G(1);
        this.f1656a = context;
        this.f1657b = pVar;
        this.f1658c = g2;
    }

    public void onMotionEvent(MotionEvent motionEvent, int i2) {
        boolean z2;
        float f2;
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        int i3 = this.f1662g;
        int[] iArr = this.f1663i;
        if (i3 == source && this.h == deviceId && this.f1661f == i2) {
            z2 = false;
        } else {
            this.f1658c.calculateFlingVelocityThresholds(this.f1656a, iArr, motionEvent, i2);
            this.f1662g = source;
            this.h = deviceId;
            this.f1661f = i2;
            z2 = true;
        }
        if (iArr[0] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.f1659d;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f1659d = null;
                return;
            }
            return;
        }
        if (this.f1659d == null) {
            this.f1659d = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker2 = this.f1659d;
        C0130e0.addMovement(velocityTracker2, motionEvent);
        C0130e0.computeCurrentVelocity(velocityTracker2, 1000);
        float f3 = 0.0f;
        if (Build.VERSION.SDK_INT >= 34) {
            f2 = C0128d0.a(velocityTracker2, i2);
        } else if (i2 == 0) {
            f2 = velocityTracker2.getXVelocity();
        } else if (i2 == 1) {
            f2 = velocityTracker2.getYVelocity();
        } else {
            C0132f0 f0Var = (C0132f0) C0130e0.f1619a.get(velocityTracker2);
            if (f0Var == null || i2 != 26) {
                f2 = 0.0f;
            } else {
                f2 = f0Var.f1623c;
            }
        }
        q qVar = (q) this.f1657b;
        float f4 = f2 * (-qVar.f1908a.getVerticalScrollFactorCompat());
        float signum = Math.signum(f4);
        if (z2 || !(signum == Math.signum(this.f1660e) || signum == 0.0f)) {
            qVar.stopDifferentialMotionFling();
        }
        if (Math.abs(f4) >= ((float) iArr[0])) {
            int i4 = iArr[1];
            float max = Math.max((float) (-i4), Math.min(f4, (float) i4));
            if (max == 0.0f) {
                qVar.getClass();
            } else {
                qVar.stopDifferentialMotionFling();
                qVar.f1908a.fling((int) max);
                f3 = max;
            }
            this.f1660e = f3;
        }
    }
}
