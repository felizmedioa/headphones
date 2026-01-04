package z0;

import B0.g;
import R.d;
import T0.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import x0.k;

/* renamed from: z0.G  reason: case insensitive filesystem */
public class C0829G {

    /* renamed from: a  reason: collision with root package name */
    public final d f7889a;

    /* renamed from: b  reason: collision with root package name */
    public final List f7890b;

    /* renamed from: c  reason: collision with root package name */
    public final String f7891c;

    public C0829G(Class<Object> cls, Class<Object> cls2, Class<Object> cls3, List<o> list, d dVar) {
        this.f7889a = dVar;
        if (!list.isEmpty()) {
            this.f7890b = list;
            this.f7891c = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
            return;
        }
        throw new IllegalArgumentException("Must not be empty.");
    }

    public final C0831I a(int i2, int i3, g gVar, com.bumptech.glide.load.data.g gVar2, k kVar) {
        C0831I i4;
        d dVar = this.f7889a;
        Object e2 = dVar.e();
        q.b(e2, "Argument must not be null");
        List list = (List) e2;
        try {
            List list2 = this.f7890b;
            int size = list2.size();
            i4 = null;
            for (int i5 = 0; i5 < size; i5++) {
                i4 = ((o) list2.get(i5)).a(i2, i3, gVar, gVar2, kVar);
                if (i4 != null) {
                    break;
                }
            }
        } catch (C0827E e3) {
            list.add(e3);
        } catch (Throwable th) {
            Throwable th2 = th;
            dVar.a(list);
            throw th2;
        }
        if (i4 != null) {
            dVar.a(list);
            return i4;
        }
        throw new C0827E(this.f7891c, (List<Throwable>) new ArrayList(list));
    }

    public final String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f7890b.toArray()) + '}';
    }
}
