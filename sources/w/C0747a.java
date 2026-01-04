package w;

import java.util.HashMap;
import java.util.HashSet;
import v.c;
import x.C0769B;
import x.u;

/* renamed from: w.a  reason: case insensitive filesystem */
public abstract class C0747a implements C0769B {

    /* renamed from: a  reason: collision with root package name */
    public int f7214a = -1;

    /* renamed from: b  reason: collision with root package name */
    public HashMap f7215b;

    public boolean a(int i2, int i3) {
        if (i2 != 100) {
            return false;
        }
        this.f7214a = i3;
        return true;
    }

    public abstract void addValues(HashMap<String, u> hashMap);

    public boolean b(int i2, float f2) {
        return false;
    }

    public boolean d(int i2, String str) {
        if (i2 != 101) {
            return false;
        }
        return true;
    }

    public boolean e(int i2, boolean z2) {
        return false;
    }

    /* renamed from: f */
    public abstract C0747a clone();

    public abstract void getAttributeNames(HashSet<String> hashSet);

    public void setCustomAttribute(String str, int i2, float f2) {
        this.f7215b.put(str, new c(str, i2, f2));
    }

    public void setFramePosition(int i2) {
        this.f7214a = i2;
    }

    public void setCustomAttribute(String str, int i2, int i3) {
        this.f7215b.put(str, new c(str, i2, i3));
    }

    public void setCustomAttribute(String str, int i2, boolean z2) {
        this.f7215b.put(str, new c(str, i2, z2));
    }

    public void setCustomAttribute(String str, int i2, String str2) {
        this.f7215b.put(str, new c(str, i2, str2));
    }

    public void setInterpolation(HashMap<String, Integer> hashMap) {
    }
}
