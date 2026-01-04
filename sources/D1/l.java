package d1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class l {

    /* renamed from: a  reason: collision with root package name */
    public final float f5034a;

    /* renamed from: b  reason: collision with root package name */
    public final List f5035b;

    /* renamed from: c  reason: collision with root package name */
    public final int f5036c;

    /* renamed from: d  reason: collision with root package name */
    public final int f5037d;

    public l(float f2, ArrayList arrayList, int i2, int i3) {
        this.f5034a = f2;
        this.f5035b = Collections.unmodifiableList(arrayList);
        this.f5036c = i2;
        this.f5037d = i3;
    }

    public final k a() {
        return (k) this.f5035b.get(this.f5036c);
    }

    public final k b() {
        return (k) this.f5035b.get(0);
    }

    public final k c() {
        return (k) this.f5035b.get(this.f5037d);
    }

    public final k d() {
        List list = this.f5035b;
        return (k) list.get(list.size() - 1);
    }
}
