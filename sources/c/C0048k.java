package C;

import B.q;
import D.h;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import java.util.HashSet;
import x.C0779f;

/* renamed from: C.k  reason: case insensitive filesystem */
public class C0048k extends C0041d {

    /* renamed from: e  reason: collision with root package name */
    public int f573e = -1;

    /* renamed from: f  reason: collision with root package name */
    public String f574f = null;

    /* renamed from: g  reason: collision with root package name */
    public int f575g = -1;
    public int h = 0;

    /* renamed from: i  reason: collision with root package name */
    public float f576i = Float.NaN;

    /* renamed from: j  reason: collision with root package name */
    public float f577j = Float.NaN;

    /* renamed from: k  reason: collision with root package name */
    public float f578k = Float.NaN;

    /* renamed from: l  reason: collision with root package name */
    public float f579l = Float.NaN;

    /* renamed from: m  reason: collision with root package name */
    public float f580m = Float.NaN;

    /* renamed from: n  reason: collision with root package name */
    public float f581n = Float.NaN;

    /* renamed from: o  reason: collision with root package name */
    public int f582o = 0;

    /* renamed from: a */
    public final C0041d clone() {
        C0048k kVar = new C0048k();
        super.b(this);
        kVar.f574f = this.f574f;
        kVar.f575g = this.f575g;
        kVar.h = this.h;
        kVar.f576i = this.f576i;
        kVar.f577j = Float.NaN;
        kVar.f578k = this.f578k;
        kVar.f579l = this.f579l;
        kVar.f580m = this.f580m;
        kVar.f581n = this.f581n;
        return kVar;
    }

    public void load(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.f734i);
        SparseIntArray sparseIntArray = C0047j.f572a;
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            SparseIntArray sparseIntArray2 = C0047j.f572a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    if (!H.f320O0) {
                        if (obtainStyledAttributes.peekValue(index).type != 3) {
                            this.f533b = obtainStyledAttributes.getResourceId(index, this.f533b);
                            break;
                        } else {
                            this.f534c = obtainStyledAttributes.getString(index);
                            break;
                        }
                    } else {
                        int resourceId = obtainStyledAttributes.getResourceId(index, this.f533b);
                        this.f533b = resourceId;
                        if (resourceId != -1) {
                            break;
                        } else {
                            this.f534c = obtainStyledAttributes.getString(index);
                            break;
                        }
                    }
                case 2:
                    this.f532a = obtainStyledAttributes.getInt(index, this.f532a);
                    break;
                case 3:
                    if (obtainStyledAttributes.peekValue(index).type != 3) {
                        this.f574f = C0779f.f7487c[obtainStyledAttributes.getInteger(index, 0)];
                        break;
                    } else {
                        this.f574f = obtainStyledAttributes.getString(index);
                        break;
                    }
                case 4:
                    this.f573e = obtainStyledAttributes.getInteger(index, this.f573e);
                    break;
                case 5:
                    this.h = obtainStyledAttributes.getInt(index, this.h);
                    break;
                case 6:
                    this.f578k = obtainStyledAttributes.getFloat(index, this.f578k);
                    break;
                case 7:
                    this.f579l = obtainStyledAttributes.getFloat(index, this.f579l);
                    break;
                case 8:
                    float f2 = obtainStyledAttributes.getFloat(index, this.f577j);
                    this.f576i = f2;
                    this.f577j = f2;
                    break;
                case 9:
                    this.f582o = obtainStyledAttributes.getInt(index, this.f582o);
                    break;
                case 10:
                    this.f575g = obtainStyledAttributes.getInt(index, this.f575g);
                    break;
                case 11:
                    this.f576i = obtainStyledAttributes.getFloat(index, this.f576i);
                    break;
                case 12:
                    this.f577j = obtainStyledAttributes.getFloat(index, this.f577j);
                    break;
                default:
                    Log.e("KeyPosition", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray2.get(index));
                    break;
            }
        }
        if (this.f532a == -1) {
            Log.e("KeyPosition", "no frame position");
        }
    }

    public void positionAttributes(View view, RectF rectF, RectF rectF2, float f2, float f3, String[] strArr, float[] fArr) {
        int i2 = this.f582o;
        if (i2 == 1) {
            float centerX = rectF.centerX();
            float centerY = rectF.centerY();
            float centerX2 = rectF2.centerX() - centerX;
            float centerY2 = rectF2.centerY() - centerY;
            float hypot = (float) Math.hypot((double) centerX2, (double) centerY2);
            if (((double) hypot) < 1.0E-4d) {
                System.out.println("distance ~ 0");
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                return;
            }
            float f4 = centerX2 / hypot;
            float f5 = centerY2 / hypot;
            float f6 = f3 - centerY;
            float f7 = f2 - centerX;
            float f8 = ((f4 * f6) - (f7 * f5)) / hypot;
            float f9 = ((f5 * f6) + (f4 * f7)) / hypot;
            String str = strArr[0];
            if (str == null) {
                strArr[0] = "percentX";
                strArr[1] = "percentY";
                fArr[0] = f9;
                fArr[1] = f8;
            } else if ("percentX".equals(str)) {
                fArr[0] = f9;
                fArr[1] = f8;
            }
        } else if (i2 == 2) {
            rectF.centerX();
            rectF.centerY();
            rectF2.centerX();
            rectF2.centerY();
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            int width = viewGroup.getWidth();
            int height = viewGroup.getHeight();
            String str2 = strArr[0];
            if (str2 == null) {
                strArr[0] = "percentX";
                fArr[0] = f2 / ((float) width);
                strArr[1] = "percentY";
                fArr[1] = f3 / ((float) height);
            } else if ("percentX".equals(str2)) {
                fArr[0] = f2 / ((float) width);
                fArr[1] = f3 / ((float) height);
            } else {
                fArr[1] = f2 / ((float) width);
                fArr[0] = f3 / ((float) height);
            }
        } else if (i2 != 3) {
            float centerX3 = rectF.centerX();
            float centerY3 = rectF.centerY();
            float centerX4 = rectF2.centerX() - centerX3;
            float centerY4 = rectF2.centerY() - centerY3;
            String str3 = strArr[0];
            if (str3 == null) {
                strArr[0] = "percentX";
                fArr[0] = (f2 - centerX3) / centerX4;
                strArr[1] = "percentY";
                fArr[1] = (f3 - centerY3) / centerY4;
            } else if ("percentX".equals(str3)) {
                fArr[0] = (f2 - centerX3) / centerX4;
                fArr[1] = (f3 - centerY3) / centerY4;
            } else {
                fArr[1] = (f2 - centerX3) / centerX4;
                fArr[0] = (f3 - centerY3) / centerY4;
            }
        } else {
            float centerX5 = rectF.centerX();
            float centerY5 = rectF.centerY();
            float centerX6 = rectF2.centerX();
            float centerY6 = rectF2.centerY();
            if (centerX5 > centerX6) {
                float f10 = centerX6;
                centerX6 = centerX5;
                centerX5 = f10;
            }
            if (centerY5 <= centerY6) {
                float f11 = centerY6;
                centerY6 = centerY5;
                centerY5 = f11;
            }
            float f12 = centerX6 - centerX5;
            float f13 = centerY5 - centerY6;
            String str4 = strArr[0];
            if (str4 == null) {
                strArr[0] = "percentX";
                fArr[0] = (f2 - centerX5) / f12;
                strArr[1] = "percentY";
                fArr[1] = (f3 - centerY6) / f13;
            } else if ("percentX".equals(str4)) {
                fArr[0] = (f2 - centerX5) / f12;
                fArr[1] = (f3 - centerY6) / f13;
            } else {
                fArr[1] = (f2 - centerX5) / f12;
                fArr[0] = (f3 - centerY6) / f13;
            }
        }
    }

    public void setType(int i2) {
        this.f582o = i2;
    }

    public void setValue(String str, Object obj) {
        str.getClass();
        char c3 = 65535;
        switch (str.hashCode()) {
            case -1812823328:
                if (str.equals("transitionEasing")) {
                    c3 = 0;
                    break;
                }
                break;
            case -1127236479:
                if (str.equals("percentWidth")) {
                    c3 = 1;
                    break;
                }
                break;
            case -1017587252:
                if (str.equals("percentHeight")) {
                    c3 = 2;
                    break;
                }
                break;
            case -827014263:
                if (str.equals("drawPath")) {
                    c3 = 3;
                    break;
                }
                break;
            case -200259324:
                if (str.equals("sizePercent")) {
                    c3 = 4;
                    break;
                }
                break;
            case 428090547:
                if (str.equals("percentX")) {
                    c3 = 5;
                    break;
                }
                break;
            case 428090548:
                if (str.equals("percentY")) {
                    c3 = 6;
                    break;
                }
                break;
        }
        switch (c3) {
            case 0:
                this.f574f = obj.toString();
                return;
            case 1:
                this.f576i = C0041d.c(obj);
                return;
            case 2:
                this.f577j = C0041d.c(obj);
                return;
            case 3:
                this.h = C0041d.d(obj);
                return;
            case 4:
                float c4 = C0041d.c(obj);
                this.f576i = c4;
                this.f577j = c4;
                return;
            case 5:
                this.f578k = C0041d.c(obj);
                return;
            case 6:
                this.f579l = C0041d.c(obj);
                return;
            default:
                return;
        }
    }

    public void addValues(HashMap<String, q> hashMap) {
    }

    public final void getAttributeNames(HashSet hashSet) {
    }
}
