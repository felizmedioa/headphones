package v;

import x.C0769B;
import y.C0804d;

public class g implements C0769B {

    /* renamed from: a  reason: collision with root package name */
    public C0804d f7162a = new C0804d();

    /* renamed from: b  reason: collision with root package name */
    public final a f7163b = new a();

    /* renamed from: c  reason: collision with root package name */
    public final b f7164c = new b();

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f7165a = null;

        /* renamed from: b  reason: collision with root package name */
        public String f7166b = null;

        /* renamed from: c  reason: collision with root package name */
        public int f7167c = -1;

        /* renamed from: d  reason: collision with root package name */
        public float f7168d = Float.NaN;
    }

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public int f7169a = 4;
    }

    public g() {
    }

    public final boolean a(int i2, int i3) {
        if (f(i2, (float) i3)) {
            return true;
        }
        a aVar = this.f7163b;
        switch (i2) {
            case 606:
                aVar.getClass();
                break;
            case 607:
                aVar.f7167c = i3;
                break;
            case 608:
                aVar.getClass();
                break;
            case 609:
                aVar.getClass();
                break;
            case 610:
                aVar.getClass();
                break;
            case 611:
                aVar.getClass();
                break;
            case 612:
                aVar.getClass();
                break;
            default:
                return false;
        }
        return true;
    }

    public final boolean b(int i2, float f2) {
        if (f(i2, f2)) {
            return true;
        }
        a aVar = this.f7163b;
        switch (i2) {
            case 600:
                aVar.getClass();
                break;
            case 601:
                aVar.f7168d = f2;
                break;
            case 602:
                aVar.getClass();
                break;
            default:
                return false;
        }
        return true;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int c(java.lang.String r3) {
        /*
            r2 = this;
            int r0 = I.c.d(r3)
            r1 = -1
            if (r0 == r1) goto L_0x0008
            return r0
        L_0x0008:
            int r0 = r3.hashCode()
            switch(r0) {
                case -2033446275: goto L_0x00a2;
                case -1532277420: goto L_0x0096;
                case -1529145600: goto L_0x008a;
                case -1498310144: goto L_0x007f;
                case -1030753096: goto L_0x0074;
                case -762370135: goto L_0x0069;
                case -232872051: goto L_0x005e;
                case 1138491429: goto L_0x0053;
                case 1539234834: goto L_0x0046;
                case 1583722451: goto L_0x0039;
                case 1639368448: goto L_0x002c;
                case 1900899336: goto L_0x001f;
                case 2109694967: goto L_0x0012;
                default: goto L_0x000f;
            }
        L_0x000f:
            r3 = -1
            goto L_0x00ad
        L_0x0012:
            java.lang.String r0 = "PathMotionArc"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x001b
            goto L_0x000f
        L_0x001b:
            r3 = 12
            goto L_0x00ad
        L_0x001f:
            java.lang.String r0 = "AnimateRelativeTo"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x0028
            goto L_0x000f
        L_0x0028:
            r3 = 11
            goto L_0x00ad
        L_0x002c:
            java.lang.String r0 = "TransitionEasing"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x0035
            goto L_0x000f
        L_0x0035:
            r3 = 10
            goto L_0x00ad
        L_0x0039:
            java.lang.String r0 = "QuantizeInterpolatorID"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x0042
            goto L_0x000f
        L_0x0042:
            r3 = 9
            goto L_0x00ad
        L_0x0046:
            java.lang.String r0 = "QuantizeInterpolatorType"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x004f
            goto L_0x000f
        L_0x004f:
            r3 = 8
            goto L_0x00ad
        L_0x0053:
            java.lang.String r0 = "PolarRelativeTo"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x005c
            goto L_0x000f
        L_0x005c:
            r3 = 7
            goto L_0x00ad
        L_0x005e:
            java.lang.String r0 = "Stagger"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x0067
            goto L_0x000f
        L_0x0067:
            r3 = 6
            goto L_0x00ad
        L_0x0069:
            java.lang.String r0 = "DrawPath"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x0072
            goto L_0x000f
        L_0x0072:
            r3 = 5
            goto L_0x00ad
        L_0x0074:
            java.lang.String r0 = "QuantizeInterpolator"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x007d
            goto L_0x000f
        L_0x007d:
            r3 = 4
            goto L_0x00ad
        L_0x007f:
            java.lang.String r0 = "PathRotate"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x0088
            goto L_0x000f
        L_0x0088:
            r3 = 3
            goto L_0x00ad
        L_0x008a:
            java.lang.String r0 = "QuantizeMotionSteps"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x0094
            goto L_0x000f
        L_0x0094:
            r3 = 2
            goto L_0x00ad
        L_0x0096:
            java.lang.String r0 = "QuantizeMotionPhase"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x00a0
            goto L_0x000f
        L_0x00a0:
            r3 = 1
            goto L_0x00ad
        L_0x00a2:
            java.lang.String r0 = "AnimateCircleAngleTo"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x00ac
            goto L_0x000f
        L_0x00ac:
            r3 = 0
        L_0x00ad:
            switch(r3) {
                case 0: goto L_0x00d5;
                case 1: goto L_0x00d2;
                case 2: goto L_0x00cf;
                case 3: goto L_0x00cc;
                case 4: goto L_0x00c9;
                case 5: goto L_0x00c6;
                case 6: goto L_0x00c3;
                case 7: goto L_0x00c0;
                case 8: goto L_0x00bd;
                case 9: goto L_0x00ba;
                case 10: goto L_0x00b7;
                case 11: goto L_0x00b4;
                case 12: goto L_0x00b1;
                default: goto L_0x00b0;
            }
        L_0x00b0:
            return r1
        L_0x00b1:
            r3 = 607(0x25f, float:8.5E-43)
            return r3
        L_0x00b4:
            r3 = 605(0x25d, float:8.48E-43)
            return r3
        L_0x00b7:
            r3 = 603(0x25b, float:8.45E-43)
            return r3
        L_0x00ba:
            r3 = 612(0x264, float:8.58E-43)
            return r3
        L_0x00bd:
            r3 = 611(0x263, float:8.56E-43)
            return r3
        L_0x00c0:
            r3 = 609(0x261, float:8.53E-43)
            return r3
        L_0x00c3:
            r3 = 600(0x258, float:8.41E-43)
            return r3
        L_0x00c6:
            r3 = 608(0x260, float:8.52E-43)
            return r3
        L_0x00c9:
            r3 = 604(0x25c, float:8.46E-43)
            return r3
        L_0x00cc:
            r3 = 601(0x259, float:8.42E-43)
            return r3
        L_0x00cf:
            r3 = 610(0x262, float:8.55E-43)
            return r3
        L_0x00d2:
            r3 = 602(0x25a, float:8.44E-43)
            return r3
        L_0x00d5:
            r3 = 606(0x25e, float:8.49E-43)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: v.g.c(java.lang.String):int");
    }

    public final boolean d(int i2, String str) {
        a aVar = this.f7163b;
        if (i2 == 605) {
            aVar.f7165a = str;
            return true;
        }
        if (i2 == 603) {
            aVar.f7166b = str;
        } else if (i2 != 604) {
            return false;
        } else {
            aVar.getClass();
        }
        return true;
    }

    public final boolean e(int i2, boolean z2) {
        return false;
    }

    public final boolean f(int i2, float f2) {
        switch (i2) {
            case 303:
                this.f7162a.f7638p = f2;
                return true;
            case 304:
                this.f7162a.f7633k = f2;
                return true;
            case 305:
                this.f7162a.f7634l = f2;
                return true;
            case 306:
                this.f7162a.f7635m = f2;
                return true;
            case 308:
                this.f7162a.h = f2;
                return true;
            case 309:
                this.f7162a.f7631i = f2;
                return true;
            case 310:
                this.f7162a.f7632j = f2;
                return true;
            case 311:
                this.f7162a.f7636n = f2;
                return true;
            case 312:
                this.f7162a.f7637o = f2;
                return true;
            case 313:
                this.f7162a.f7629f = f2;
                return true;
            case 314:
                this.f7162a.f7630g = f2;
                return true;
            case 315:
            case 316:
                return true;
            default:
                return false;
        }
    }

    public void layout(int i2, int i3, int i4, int i5) {
        setBounds(i2, i3, i4, i5);
    }

    public void setBounds(int i2, int i3, int i4, int i5) {
        if (this.f7162a == null) {
            this.f7162a = new C0804d((z.g) null);
        }
        C0804d dVar = this.f7162a;
        dVar.f7626c = i3;
        dVar.f7625b = i2;
        dVar.f7627d = i4;
        dVar.f7628e = i5;
    }

    public void setCustomAttribute(String str, int i2, float f2) {
        this.f7162a.setCustomAttribute(str, i2, f2);
    }

    public void setInterpolatedValue(b bVar, float[] fArr) {
        this.f7162a.setCustomAttribute(bVar.f7094a, 901, fArr[0]);
    }

    public void setPivotX(float f2) {
        this.f7162a.f7629f = f2;
    }

    public void setPivotY(float f2) {
        this.f7162a.f7630g = f2;
    }

    public void setRotationX(float f2) {
        this.f7162a.h = f2;
    }

    public void setRotationY(float f2) {
        this.f7162a.f7631i = f2;
    }

    public void setRotationZ(float f2) {
        this.f7162a.f7632j = f2;
    }

    public void setScaleX(float f2) {
        this.f7162a.f7636n = f2;
    }

    public void setScaleY(float f2) {
        this.f7162a.f7637o = f2;
    }

    public void setTranslationX(float f2) {
        this.f7162a.f7633k = f2;
    }

    public void setTranslationY(float f2) {
        this.f7162a.f7634l = f2;
    }

    public void setTranslationZ(float f2) {
        this.f7162a.f7635m = f2;
    }

    public void setVisibility(int i2) {
        this.f7164c.f7169a = i2;
    }

    public final String toString() {
        return this.f7162a.f7625b + ", " + this.f7162a.f7626c + ", " + this.f7162a.f7627d + ", " + this.f7162a.f7628e;
    }

    public void updateMotion(C0769B b3) {
        this.f7162a.getClass();
    }

    public void setCustomAttribute(String str, int i2, int i3) {
        this.f7162a.setCustomAttribute(str, i2, i3);
    }

    public void setCustomAttribute(String str, int i2, boolean z2) {
        this.f7162a.setCustomAttribute(str, i2, z2);
    }

    public void setCustomAttribute(String str, int i2, String str2) {
        this.f7162a.setCustomAttribute(str, i2, str2);
    }

    public g(C0804d dVar) {
        this.f7162a = dVar;
    }
}
