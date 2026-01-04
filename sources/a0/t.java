package A0;

import I.c;
import T0.s;
import android.graphics.Bitmap;
import android.os.Build;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

public class t implements q {

    /* renamed from: d  reason: collision with root package name */
    public static final Bitmap.Config[] f89d;

    /* renamed from: e  reason: collision with root package name */
    public static final Bitmap.Config[] f90e;

    /* renamed from: f  reason: collision with root package name */
    public static final Bitmap.Config[] f91f = {Bitmap.Config.RGB_565};

    /* renamed from: g  reason: collision with root package name */
    public static final Bitmap.Config[] f92g = {Bitmap.Config.ARGB_4444};
    public static final Bitmap.Config[] h = {Bitmap.Config.ALPHA_8};

    /* renamed from: a  reason: collision with root package name */
    public final u f93a = new c();

    /* renamed from: b  reason: collision with root package name */
    public final h f94b = new h();

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f95c = new HashMap();

    public static final class a implements r {

        /* renamed from: a  reason: collision with root package name */
        public final u f96a;

        /* renamed from: b  reason: collision with root package name */
        public int f97b;

        /* renamed from: c  reason: collision with root package name */
        public Bitmap.Config f98c;

        public a(u uVar) {
            this.f96a = uVar;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f97b != aVar.f97b || !s.a(this.f98c, aVar.f98c)) {
                    return false;
                }
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i2;
            int i3 = this.f97b * 31;
            Bitmap.Config config = this.f98c;
            if (config != null) {
                i2 = config.hashCode();
            } else {
                i2 = 0;
            }
            return i3 + i2;
        }

        public void init(int i2, Bitmap.Config config) {
            this.f97b = i2;
            this.f98c = config;
        }

        public void offer() {
            this.f96a.offer(this);
        }

        public final String toString() {
            return t.c(this.f97b, this.f98c);
        }
    }

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        f89d = configArr;
        f90e = configArr;
    }

    public static String c(int i2, Bitmap.Config config) {
        return "[" + i2 + "](" + config + ")";
    }

    public final void a(Integer num, Bitmap bitmap) {
        NavigableMap d3 = d(bitmap.getConfig());
        Integer num2 = (Integer) d3.get(num);
        if (num2 == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + c(s.b(bitmap), bitmap.getConfig()) + ", this: " + this);
        } else if (num2.intValue() == 1) {
            d3.remove(num);
        } else {
            d3.put(num, Integer.valueOf(num2.intValue() - 1));
        }
    }

    public final Bitmap b(int i2, int i3, Bitmap.Config config) {
        Bitmap.Config[] configArr;
        int i4 = 0;
        int c3 = s.c(config) * i2 * i3;
        u uVar = this.f93a;
        r rVar = (r) uVar.f62a.poll();
        if (rVar == null) {
            rVar = uVar.a();
        }
        a aVar = (a) rVar;
        aVar.init(c3, config);
        if (Build.VERSION.SDK_INT < 26 || !Bitmap.Config.RGBA_F16.equals(config)) {
            int i5 = s.f88a[config.ordinal()];
            if (i5 == 1) {
                configArr = f89d;
            } else if (i5 == 2) {
                configArr = f91f;
            } else if (i5 != 3) {
                configArr = i5 != 4 ? new Bitmap.Config[]{config} : h;
            } else {
                configArr = f92g;
            }
        } else {
            configArr = f90e;
        }
        int length = configArr.length;
        while (true) {
            if (i4 >= length) {
                break;
            }
            Bitmap.Config config2 = configArr[i4];
            Integer num = (Integer) d(config2).ceilingKey(Integer.valueOf(c3));
            if (num == null || num.intValue() > c3 * 8) {
                i4++;
            } else if (num.intValue() != c3 || (config2 != null ? !config2.equals(config) : config != null)) {
                uVar.offer(aVar);
                int intValue = num.intValue();
                Object obj = (r) uVar.f62a.poll();
                if (obj == null) {
                    obj = uVar.a();
                }
                aVar = (a) obj;
                aVar.init(intValue, config2);
            }
        }
        Bitmap bitmap = (Bitmap) this.f94b.a(aVar);
        if (bitmap != null) {
            a(Integer.valueOf(aVar.f97b), bitmap);
            bitmap.reconfigure(i2, i3, config);
        }
        return bitmap;
    }

    public final NavigableMap d(Bitmap.Config config) {
        HashMap hashMap = this.f95c;
        NavigableMap navigableMap = (NavigableMap) hashMap.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        hashMap.put(config, treeMap);
        return treeMap;
    }

    public void put(Bitmap bitmap) {
        int b3 = s.b(bitmap);
        Bitmap.Config config = bitmap.getConfig();
        u uVar = this.f93a;
        r rVar = (r) uVar.f62a.poll();
        if (rVar == null) {
            rVar = uVar.a();
        }
        a aVar = (a) rVar;
        aVar.init(b3, config);
        this.f94b.put(aVar, bitmap);
        NavigableMap d3 = d(bitmap.getConfig());
        Integer num = (Integer) d3.get(Integer.valueOf(aVar.f97b));
        Integer valueOf = Integer.valueOf(aVar.f97b);
        int i2 = 1;
        if (num != null) {
            i2 = 1 + num.intValue();
        }
        d3.put(valueOf, Integer.valueOf(i2));
    }

    public final String toString() {
        StringBuilder n2 = c.n("SizeConfigStrategy{groupedMap=");
        n2.append(this.f94b);
        n2.append(", sortedSizes=(");
        HashMap hashMap = this.f95c;
        for (Map.Entry entry : hashMap.entrySet()) {
            n2.append(entry.getKey());
            n2.append('[');
            n2.append(entry.getValue());
            n2.append("], ");
        }
        if (!hashMap.isEmpty()) {
            n2.replace(n2.length() - 2, n2.length(), "");
        }
        n2.append(")}");
        return n2.toString();
    }
}
