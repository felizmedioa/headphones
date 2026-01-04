package C;

import B.q;
import android.content.Context;
import android.util.AttributeSet;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: C.d  reason: case insensitive filesystem */
public abstract class C0041d {

    /* renamed from: a  reason: collision with root package name */
    public int f532a = -1;

    /* renamed from: b  reason: collision with root package name */
    public int f533b = -1;

    /* renamed from: c  reason: collision with root package name */
    public String f534c = null;

    /* renamed from: d  reason: collision with root package name */
    public HashMap f535d;

    public static float c(Object obj) {
        if (obj instanceof Float) {
            return ((Float) obj).floatValue();
        }
        return Float.parseFloat(obj.toString());
    }

    public static int d(Object obj) {
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        return Integer.parseInt(obj.toString());
    }

    /* renamed from: a */
    public abstract C0041d clone();

    public abstract void addValues(HashMap<String, q> hashMap);

    public C0041d b(C0041d dVar) {
        this.f532a = dVar.f532a;
        this.f533b = dVar.f533b;
        this.f534c = dVar.f534c;
        this.f535d = dVar.f535d;
        return this;
    }

    public abstract void getAttributeNames(HashSet hashSet);

    public abstract void load(Context context, AttributeSet attributeSet);

    public void setFramePosition(int i2) {
        this.f532a = i2;
    }

    public abstract void setValue(String str, Object obj);

    public void setInterpolation(HashMap<String, Integer> hashMap) {
    }
}
