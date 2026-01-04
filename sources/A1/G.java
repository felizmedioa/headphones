package A1;

import S.C0147n;
import android.animation.ValueAnimator;
import android.view.View;
import c.C0349a;
import c.C0350b;
import com.syrstore.buds3prosamsung.MainActivity;
import o1.p;
import q0.C0640D;
import q0.C0642F;
import q0.C0643G;

public final /* synthetic */ class G implements K, C0147n, C0350b, p, C0643G {

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f122f;

    public /* synthetic */ G(int i2) {
        this.f122f = i2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x005b, code lost:
        if (r2 >= 0) goto L_0x0062;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00a2, code lost:
        if (r15 >= 0) goto L_0x00a9;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void calculateFlingVelocityThresholds(android.content.Context r15, int[] r16, android.view.MotionEvent r17, int r18) {
        /*
            r14 = this;
            r0 = r18
            android.view.ViewConfiguration r1 = android.view.ViewConfiguration.get(r15)
            int r2 = r17.getDeviceId()
            int r3 = r17.getSource()
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 0
            r6 = 1
            java.lang.String r7 = "android"
            java.lang.String r8 = "dimen"
            r9 = 26
            r10 = -1
            r11 = 4194304(0x400000, float:5.877472E-39)
            r12 = 34
            if (r4 < r12) goto L_0x0026
            java.lang.reflect.Method r13 = S.B0.f1526a
            int r2 = S.A0.b(r1, r2, r0, r3)
            goto L_0x0062
        L_0x0026:
            java.lang.reflect.Method r13 = S.B0.f1526a
            android.view.InputDevice r2 = android.view.InputDevice.getDevice(r2)
            if (r2 == 0) goto L_0x0036
            android.view.InputDevice$MotionRange r2 = r2.getMotionRange(r0, r3)
            if (r2 == 0) goto L_0x0036
            r2 = 1
            goto L_0x0037
        L_0x0036:
            r2 = 0
        L_0x0037:
            r13 = 2147483647(0x7fffffff, float:NaN)
            if (r2 != 0) goto L_0x0040
        L_0x003c:
            r2 = 2147483647(0x7fffffff, float:NaN)
            goto L_0x0062
        L_0x0040:
            android.content.res.Resources r2 = r15.getResources()
            if (r3 != r11) goto L_0x004f
            if (r0 != r9) goto L_0x004f
            java.lang.String r3 = "config_viewMinRotaryEncoderFlingVelocity"
            int r3 = r2.getIdentifier(r3, r8, r7)
            goto L_0x0050
        L_0x004f:
            r3 = -1
        L_0x0050:
            java.util.Objects.requireNonNull(r1)
            if (r3 == r10) goto L_0x005e
            if (r3 == 0) goto L_0x003c
            int r2 = r2.getDimensionPixelSize(r3)
            if (r2 >= 0) goto L_0x0062
            goto L_0x003c
        L_0x005e:
            int r2 = r1.getScaledMinimumFlingVelocity()
        L_0x0062:
            r16[r5] = r2
            int r2 = r17.getDeviceId()
            int r3 = r17.getSource()
            if (r4 < r12) goto L_0x0073
            int r15 = S.A0.a(r1, r2, r0, r3)
            goto L_0x00a9
        L_0x0073:
            android.view.InputDevice r2 = android.view.InputDevice.getDevice(r2)
            if (r2 == 0) goto L_0x0080
            android.view.InputDevice$MotionRange r2 = r2.getMotionRange(r0, r3)
            if (r2 == 0) goto L_0x0080
            r5 = 1
        L_0x0080:
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r5 != 0) goto L_0x0087
        L_0x0084:
            r15 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L_0x00a9
        L_0x0087:
            android.content.res.Resources r15 = r15.getResources()
            if (r3 != r11) goto L_0x0096
            if (r0 != r9) goto L_0x0096
            java.lang.String r0 = "config_viewMaxRotaryEncoderFlingVelocity"
            int r0 = r15.getIdentifier(r0, r8, r7)
            goto L_0x0097
        L_0x0096:
            r0 = -1
        L_0x0097:
            java.util.Objects.requireNonNull(r1)
            if (r0 == r10) goto L_0x00a5
            if (r0 == 0) goto L_0x0084
            int r15 = r15.getDimensionPixelSize(r0)
            if (r15 >= 0) goto L_0x00a9
            goto L_0x0084
        L_0x00a5:
            int r15 = r1.getScaledMaximumFlingVelocity()
        L_0x00a9:
            r16[r6] = r15
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: A1.G.calculateFlingVelocityThresholds(android.content.Context, int[], android.view.MotionEvent, int):void");
    }

    public void notifyListener(C0642F f2, C0640D d3, boolean z2) {
        switch (this.f122f) {
            case 8:
                f2.onTransitionStart(d3, z2);
                return;
            case 9:
                f2.onTransitionEnd(d3, z2);
                return;
            case 10:
                f2.onTransitionCancel(d3);
                return;
            case 11:
                f2.onTransitionPause(d3);
                return;
            default:
                f2.onTransitionResume(d3);
                return;
        }
    }

    public void onActivityResult(Object obj) {
        MainActivity.lambda$new$0((C0349a) obj);
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator, View view) {
        switch (this.f122f) {
            case 4:
                view.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 5:
                view.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 6:
                Float f2 = (Float) valueAnimator.getAnimatedValue();
                view.setScaleX(f2.floatValue());
                view.setScaleY(f2.floatValue());
                return;
            default:
                view.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
