package A0;

import java.util.ArrayList;

public final class g {

    /* renamed from: a  reason: collision with root package name */
    public final r f63a;

    /* renamed from: b  reason: collision with root package name */
    public ArrayList f64b;

    /* renamed from: c  reason: collision with root package name */
    public g f65c = this;

    /* renamed from: d  reason: collision with root package name */
    public g f66d = this;

    public g(r rVar) {
        this.f63a = rVar;
    }

    public void add(Object obj) {
        if (this.f64b == null) {
            this.f64b = new ArrayList();
        }
        this.f64b.add(obj);
    }
}
