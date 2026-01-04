package E0;

import T0.q;
import com.bumptech.glide.load.data.e;
import java.util.Collections;
import java.util.List;
import x0.C0789g;

public class J {

    /* renamed from: a  reason: collision with root package name */
    public final C0789g f823a;

    /* renamed from: b  reason: collision with root package name */
    public final List f824b;

    /* renamed from: c  reason: collision with root package name */
    public final e f825c;

    public J(C0789g gVar, e eVar) {
        this(gVar, Collections.EMPTY_LIST, eVar);
    }

    public J(C0789g gVar, List<C0789g> list, e eVar) {
        q.b(gVar, "Argument must not be null");
        this.f823a = gVar;
        q.b(list, "Argument must not be null");
        this.f824b = list;
        q.b(eVar, "Argument must not be null");
        this.f825c = eVar;
    }
}
