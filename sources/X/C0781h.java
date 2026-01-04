package x;

import android.view.View;
import java.util.Arrays;
import java.util.HashMap;

/* renamed from: x.h  reason: case insensitive filesystem */
public class C0781h {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f7489a = new HashMap();

    public final float a(View view, String str) {
        HashMap hashMap;
        float[] fArr;
        HashMap hashMap2 = this.f7489a;
        if (hashMap2.containsKey(view) && (hashMap = (HashMap) hashMap2.get(view)) != null && hashMap.containsKey(str) && (fArr = (float[]) hashMap.get(str)) != null && fArr.length > 0) {
            return fArr[0];
        }
        return Float.NaN;
    }

    public void setFloatValue(Object obj, String str, int i2, float f2) {
        HashMap hashMap = this.f7489a;
        if (!hashMap.containsKey(obj)) {
            HashMap hashMap2 = new HashMap();
            float[] fArr = new float[(i2 + 1)];
            fArr[i2] = f2;
            hashMap2.put(str, fArr);
            hashMap.put(obj, hashMap2);
            return;
        }
        HashMap hashMap3 = (HashMap) hashMap.get(obj);
        if (hashMap3 == null) {
            hashMap3 = new HashMap();
        }
        if (!hashMap3.containsKey(str)) {
            float[] fArr2 = new float[(i2 + 1)];
            fArr2[i2] = f2;
            hashMap3.put(str, fArr2);
            hashMap.put(obj, hashMap3);
            return;
        }
        float[] fArr3 = (float[]) hashMap3.get(str);
        if (fArr3 == null) {
            fArr3 = new float[0];
        }
        if (fArr3.length <= i2) {
            fArr3 = Arrays.copyOf(fArr3, i2 + 1);
        }
        fArr3[i2] = f2;
        hashMap3.put(str, fArr3);
    }
}
