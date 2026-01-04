package F;

import R.e;
import java.util.ArrayList;
import java.util.HashSet;
import s.C0709l;

public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final e f904a = new e(10);

    /* renamed from: b  reason: collision with root package name */
    public final C0709l f905b = new C0709l();

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f906c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public final HashSet f907d = new HashSet();

    public final void a(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (!arrayList.contains(obj)) {
            if (!hashSet.contains(obj)) {
                hashSet.add(obj);
                ArrayList arrayList2 = (ArrayList) this.f905b.getOrDefault(obj, (Object) null);
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        a(arrayList2.get(i2), arrayList, hashSet);
                    }
                }
                hashSet.remove(obj);
                arrayList.add(obj);
                return;
            }
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
    }

    public void addEdge(Object obj, Object obj2) {
        C0709l lVar = this.f905b;
        if (!lVar.containsKey(obj) || !lVar.containsKey(obj2)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList arrayList = (ArrayList) lVar.getOrDefault(obj, (Object) null);
        if (arrayList == null) {
            arrayList = (ArrayList) this.f904a.e();
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            lVar.put(obj, arrayList);
        }
        arrayList.add(obj2);
    }

    public void addNode(Object obj) {
        C0709l lVar = this.f905b;
        if (!lVar.containsKey(obj)) {
            lVar.put(obj, (Object) null);
        }
    }

    public void clear() {
        C0709l lVar = this.f905b;
        int i2 = lVar.f6861c;
        for (int i3 = 0; i3 < i2; i3++) {
            ArrayList arrayList = (ArrayList) lVar.j(i3);
            if (arrayList != null) {
                arrayList.clear();
                this.f904a.a(arrayList);
            }
        }
        lVar.clear();
    }
}
