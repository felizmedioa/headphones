package r0;

import J.b;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import s.C0699b;

public class n extends o {

    /* renamed from: a  reason: collision with root package name */
    public final Matrix f6765a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f6766b;

    /* renamed from: c  reason: collision with root package name */
    public float f6767c;

    /* renamed from: d  reason: collision with root package name */
    public float f6768d;

    /* renamed from: e  reason: collision with root package name */
    public float f6769e;

    /* renamed from: f  reason: collision with root package name */
    public float f6770f;

    /* renamed from: g  reason: collision with root package name */
    public float f6771g;
    public float h;

    /* renamed from: i  reason: collision with root package name */
    public float f6772i;

    /* renamed from: j  reason: collision with root package name */
    public final Matrix f6773j;

    /* renamed from: k  reason: collision with root package name */
    public String f6774k;

    public n() {
        this.f6765a = new Matrix();
        this.f6766b = new ArrayList();
        this.f6767c = 0.0f;
        this.f6768d = 0.0f;
        this.f6769e = 0.0f;
        this.f6770f = 1.0f;
        this.f6771g = 1.0f;
        this.h = 0.0f;
        this.f6772i = 0.0f;
        this.f6773j = new Matrix();
        this.f6774k = null;
    }

    public final boolean a() {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f6766b;
            if (i2 >= arrayList.size()) {
                return false;
            }
            if (((o) arrayList.get(i2)).a()) {
                return true;
            }
            i2++;
        }
    }

    public final boolean b(int[] iArr) {
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            ArrayList arrayList = this.f6766b;
            if (i2 >= arrayList.size()) {
                return z2;
            }
            z2 |= ((o) arrayList.get(i2)).b(iArr);
            i2++;
        }
    }

    public final void c() {
        Matrix matrix = this.f6773j;
        matrix.reset();
        matrix.postTranslate(-this.f6768d, -this.f6769e);
        matrix.postScale(this.f6770f, this.f6771g);
        matrix.postRotate(this.f6767c, 0.0f, 0.0f);
        matrix.postTranslate(this.h + this.f6768d, this.f6772i + this.f6769e);
    }

    public String getGroupName() {
        return this.f6774k;
    }

    public Matrix getLocalMatrix() {
        return this.f6773j;
    }

    public float getPivotX() {
        return this.f6768d;
    }

    public float getPivotY() {
        return this.f6769e;
    }

    public float getRotation() {
        return this.f6767c;
    }

    public float getScaleX() {
        return this.f6770f;
    }

    public float getScaleY() {
        return this.f6771g;
    }

    public float getTranslateX() {
        return this.h;
    }

    public float getTranslateY() {
        return this.f6772i;
    }

    public void inflate(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
        TypedArray h2 = b.h(resources, theme, attributeSet, C0694a.f6729b);
        float f2 = this.f6767c;
        if (b.d(xmlPullParser, "rotation")) {
            f2 = h2.getFloat(5, f2);
        }
        this.f6767c = f2;
        this.f6768d = h2.getFloat(1, this.f6768d);
        this.f6769e = h2.getFloat(2, this.f6769e);
        float f3 = this.f6770f;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
            f3 = h2.getFloat(3, f3);
        }
        this.f6770f = f3;
        float f4 = this.f6771g;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
            f4 = h2.getFloat(4, f4);
        }
        this.f6771g = f4;
        float f5 = this.h;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
            f5 = h2.getFloat(6, f5);
        }
        this.h = f5;
        float f6 = this.f6772i;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
            f6 = h2.getFloat(7, f6);
        }
        this.f6772i = f6;
        String string = h2.getString(0);
        if (string != null) {
            this.f6774k = string;
        }
        c();
        h2.recycle();
    }

    public void setPivotX(float f2) {
        if (f2 != this.f6768d) {
            this.f6768d = f2;
            c();
        }
    }

    public void setPivotY(float f2) {
        if (f2 != this.f6769e) {
            this.f6769e = f2;
            c();
        }
    }

    public void setRotation(float f2) {
        if (f2 != this.f6767c) {
            this.f6767c = f2;
            c();
        }
    }

    public void setScaleX(float f2) {
        if (f2 != this.f6770f) {
            this.f6770f = f2;
            c();
        }
    }

    public void setScaleY(float f2) {
        if (f2 != this.f6771g) {
            this.f6771g = f2;
            c();
        }
    }

    public void setTranslateX(float f2) {
        if (f2 != this.h) {
            this.h = f2;
            c();
        }
    }

    public void setTranslateY(float f2) {
        if (f2 != this.f6772i) {
            this.f6772i = f2;
            c();
        }
    }

    /* JADX WARNING: type inference failed for: r4v5, types: [r0.p, r0.m] */
    public n(n nVar, C0699b bVar) {
        p pVar;
        this.f6765a = new Matrix();
        this.f6766b = new ArrayList();
        this.f6767c = 0.0f;
        this.f6768d = 0.0f;
        this.f6769e = 0.0f;
        this.f6770f = 1.0f;
        this.f6771g = 1.0f;
        this.h = 0.0f;
        this.f6772i = 0.0f;
        Matrix matrix = new Matrix();
        this.f6773j = matrix;
        this.f6774k = null;
        this.f6767c = nVar.f6767c;
        this.f6768d = nVar.f6768d;
        this.f6769e = nVar.f6769e;
        this.f6770f = nVar.f6770f;
        this.f6771g = nVar.f6771g;
        this.h = nVar.h;
        this.f6772i = nVar.f6772i;
        String str = nVar.f6774k;
        this.f6774k = str;
        if (str != null) {
            bVar.put(str, this);
        }
        matrix.set(nVar.f6773j);
        ArrayList arrayList = nVar.f6766b;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = arrayList.get(i2);
            if (obj instanceof n) {
                this.f6766b.add(new n((n) obj, bVar));
            } else {
                if (obj instanceof m) {
                    m mVar = (m) obj;
                    ? pVar2 = new p(mVar);
                    pVar2.f6756e = 0.0f;
                    pVar2.f6758g = 1.0f;
                    pVar2.h = 1.0f;
                    pVar2.f6759i = 0.0f;
                    pVar2.f6760j = 1.0f;
                    pVar2.f6761k = 0.0f;
                    pVar2.f6762l = Paint.Cap.BUTT;
                    pVar2.f6763m = Paint.Join.MITER;
                    pVar2.f6764n = 4.0f;
                    mVar.getClass();
                    pVar2.f6755d = mVar.f6755d;
                    pVar2.f6756e = mVar.f6756e;
                    pVar2.f6758g = mVar.f6758g;
                    pVar2.f6757f = mVar.f6757f;
                    pVar2.f6777c = mVar.f6777c;
                    pVar2.h = mVar.h;
                    pVar2.f6759i = mVar.f6759i;
                    pVar2.f6760j = mVar.f6760j;
                    pVar2.f6761k = mVar.f6761k;
                    pVar2.f6762l = mVar.f6762l;
                    pVar2.f6763m = mVar.f6763m;
                    pVar2.f6764n = mVar.f6764n;
                    pVar = pVar2;
                } else if (obj instanceof l) {
                    pVar = new p((l) obj);
                } else {
                    throw new IllegalStateException("Unknown object in the tree!");
                }
                this.f6766b.add(pVar);
                String str2 = pVar.f6776b;
                if (str2 != null) {
                    bVar.put(str2, pVar);
                }
            }
        }
    }
}
