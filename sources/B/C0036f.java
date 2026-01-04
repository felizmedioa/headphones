package B;

import android.view.View;
import x.k;

/* renamed from: B.f  reason: case insensitive filesystem */
public abstract class C0036f extends k {
    /* JADX WARNING: type inference failed for: r3v6, types: [B.f, B.g] */
    public static C0036f d(String str) {
        if (str.startsWith("CUSTOM")) {
            return new C0034d();
        }
        char c3 = 65535;
        switch (str.hashCode()) {
            case -1249320806:
                if (str.equals("rotationX")) {
                    c3 = 0;
                    break;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    c3 = 1;
                    break;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    c3 = 2;
                    break;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c3 = 3;
                    break;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    c3 = 4;
                    break;
                }
                break;
            case -1001078227:
                if (str.equals("progress")) {
                    c3 = 5;
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c3 = 6;
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c3 = 7;
                    break;
                }
                break;
            case -797520672:
                if (str.equals("waveVariesBy")) {
                    c3 = 8;
                    break;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    c3 = 9;
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c3 = 10;
                    break;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c3 = 11;
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c3 = 12;
                    break;
                }
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
                    c3 = 13;
                    break;
                }
                break;
        }
        switch (c3) {
            case 0:
                return new C0036f();
            case 1:
                return new C0036f();
            case 2:
                return new C0036f();
            case 3:
                return new C0036f();
            case 4:
                return new C0036f();
            case 5:
                ? fVar = new C0036f();
                fVar.f254g = false;
                return fVar;
            case 6:
                return new C0036f();
            case 7:
                return new C0036f();
            case 8:
                return new C0036f();
            case 9:
                return new C0036f();
            case 10:
                return new C0036f();
            case 11:
                return new a();
            case 12:
                return new C0036f();
            case 13:
                return new C0036f();
            default:
                return null;
        }
    }

    public abstract void setProperty(View view, float f2);

    /* renamed from: B.f$a */
    public static class a extends C0036f {
        public void setPathRotate(View view, float f2, double d3, double d4) {
            view.setRotation(a(f2) + ((float) Math.toDegrees(Math.atan2(d4, d3))));
        }

        public void setProperty(View view, float f2) {
        }
    }
}
