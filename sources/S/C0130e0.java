package S;

import android.os.Build;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: S.e0  reason: case insensitive filesystem */
public abstract class C0130e0 {

    /* renamed from: a  reason: collision with root package name */
    public static final Map f1619a = Collections.synchronizedMap(new WeakHashMap());

    public static void addMovement(VelocityTracker velocityTracker, MotionEvent motionEvent) {
        velocityTracker.addMovement(motionEvent);
        if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
            Map map = f1619a;
            if (!map.containsKey(velocityTracker)) {
                map.put(velocityTracker, new C0132f0());
            }
            C0132f0 f0Var = (C0132f0) map.get(velocityTracker);
            f0Var.getClass();
            long eventTime = motionEvent.getEventTime();
            int i2 = f0Var.f1624d;
            long[] jArr = f0Var.f1622b;
            if (i2 != 0 && eventTime - jArr[f0Var.f1625e] > 40) {
                f0Var.f1624d = 0;
                f0Var.f1623c = 0.0f;
            }
            int i3 = (f0Var.f1625e + 1) % 20;
            f0Var.f1625e = i3;
            int i4 = f0Var.f1624d;
            if (i4 != 20) {
                f0Var.f1624d = i4 + 1;
            }
            f0Var.f1621a[i3] = motionEvent.getAxisValue(26);
            jArr[f0Var.f1625e] = eventTime;
        }
    }

    public static void clear(VelocityTracker velocityTracker) {
        velocityTracker.clear();
        f1619a.remove(velocityTracker);
    }

    public static void computeCurrentVelocity(VelocityTracker velocityTracker, int i2, float f2) {
        long j2;
        float f3;
        int i3;
        velocityTracker.computeCurrentVelocity(i2, f2);
        C0132f0 f0Var = (C0132f0) f1619a.get(velocityTracker);
        if (f0Var != null) {
            int i4 = f0Var.f1624d;
            float f4 = 0.0f;
            if (i4 >= 2) {
                int i5 = f0Var.f1625e;
                int i6 = ((i5 + 20) - (i4 - 1)) % 20;
                long[] jArr = f0Var.f1622b;
                long j3 = jArr[i5];
                while (true) {
                    j2 = jArr[i6];
                    if (j3 - j2 <= 100) {
                        break;
                    }
                    f0Var.f1624d--;
                    i6 = (i6 + 1) % 20;
                }
                int i7 = f0Var.f1624d;
                if (i7 >= 2) {
                    float[] fArr = f0Var.f1621a;
                    if (i7 == 2) {
                        int i8 = (i6 + 1) % 20;
                        long j4 = jArr[i8];
                        if (j2 != j4) {
                            f4 = fArr[i8] / ((float) (j4 - j2));
                        }
                    } else {
                        int i9 = 0;
                        int i10 = 0;
                        float f5 = 0.0f;
                        while (true) {
                            f3 = 1.0f;
                            if (i9 >= f0Var.f1624d - 1) {
                                break;
                            }
                            int i11 = i9 + i6;
                            long j5 = jArr[i11 % 20];
                            int i12 = (i11 + 1) % 20;
                            if (jArr[i12] == j5) {
                                i3 = i9;
                            } else {
                                i10++;
                                if (f5 < f4) {
                                    f3 = -1.0f;
                                }
                                i3 = i9;
                                float sqrt = f3 * ((float) Math.sqrt((double) (Math.abs(f5) * 2.0f)));
                                float f6 = fArr[i12] / ((float) (jArr[i12] - j5));
                                f5 += Math.abs(f6) * (f6 - sqrt);
                                if (i10 == 1) {
                                    f5 *= 0.5f;
                                }
                            }
                            i9 = i3 + 1;
                            f4 = 0.0f;
                        }
                        if (f5 < 0.0f) {
                            f3 = -1.0f;
                        }
                        f4 = f3 * ((float) Math.sqrt((double) (Math.abs(f5) * 2.0f)));
                    }
                }
            }
            float f7 = f4 * ((float) i2);
            f0Var.f1623c = f7;
            if (f7 < (-Math.abs(f2))) {
                f0Var.f1623c = -Math.abs(f2);
            } else if (f0Var.f1623c > Math.abs(f2)) {
                f0Var.f1623c = Math.abs(f2);
            }
        }
    }

    public static void recycle(VelocityTracker velocityTracker) {
        velocityTracker.recycle();
        f1619a.remove(velocityTracker);
    }

    public static void computeCurrentVelocity(VelocityTracker velocityTracker, int i2) {
        computeCurrentVelocity(velocityTracker, i2, Float.MAX_VALUE);
    }
}
