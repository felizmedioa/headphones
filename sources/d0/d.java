package D0;

import java.util.ArrayList;
import java.util.Map;

public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final Map f779a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f780b;

    /* renamed from: c  reason: collision with root package name */
    public int f781c;

    /* renamed from: d  reason: collision with root package name */
    public int f782d;

    public d(Map<f, Integer> map) {
        this.f779a = map;
        this.f780b = new ArrayList(map.keySet());
        for (Integer intValue : map.values()) {
            this.f781c = intValue.intValue() + this.f781c;
        }
    }
}
