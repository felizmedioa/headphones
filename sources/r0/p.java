package r0;

import I.c;
import K.f;
import K.g;
import android.content.res.Resources;
import android.graphics.Path;
import android.util.Log;

public abstract class p extends o {

    /* renamed from: a  reason: collision with root package name */
    public f[] f6775a = null;

    /* renamed from: b  reason: collision with root package name */
    public String f6776b;

    /* renamed from: c  reason: collision with root package name */
    public int f6777c = 0;

    public p() {
    }

    public static String c(f[] fVarArr) {
        String str = " ";
        for (int i2 = 0; i2 < fVarArr.length; i2++) {
            StringBuilder n2 = c.n(str);
            n2.append(fVarArr[i2].f1201a);
            n2.append(":");
            str = n2.toString();
            float[] fArr = fVarArr[i2].f1202b;
            for (float append : fArr) {
                StringBuilder n3 = c.n(str);
                n3.append(append);
                n3.append(",");
                str = n3.toString();
            }
        }
        return str;
    }

    public f[] getPathData() {
        return this.f6775a;
    }

    public String getPathName() {
        return this.f6776b;
    }

    public void printVPath(int i2) {
        String str = "";
        for (int i3 = 0; i3 < i2; i3++) {
            str = c.k(str, "    ");
        }
        Log.v("VectorDrawableCompat", str + "current path is :" + this.f6776b + " pathData is " + c(this.f6775a));
    }

    public void setPathData(f[] fVarArr) {
        if (!g.a(this.f6775a, fVarArr)) {
            this.f6775a = g.e(fVarArr);
        } else {
            g.updateNodes(this.f6775a, fVarArr);
        }
    }

    public void toPath(Path path) {
        path.reset();
        f[] fVarArr = this.f6775a;
        if (fVarArr != null) {
            f.nodesToPath(fVarArr, path);
        }
    }

    public p(p pVar) {
        this.f6776b = pVar.f6776b;
        this.f6775a = g.e(pVar.f6775a);
    }

    public void applyTheme(Resources.Theme theme) {
    }
}
