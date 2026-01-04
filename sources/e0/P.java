package E0;

import T0.q;
import com.bumptech.glide.i;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import x0.C0783a;
import z0.C0827E;

public final class P implements e, d {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f830a;

    /* renamed from: b  reason: collision with root package name */
    public final R.d f831b;

    /* renamed from: c  reason: collision with root package name */
    public int f832c;

    /* renamed from: d  reason: collision with root package name */
    public i f833d;

    /* renamed from: e  reason: collision with root package name */
    public d f834e;

    /* renamed from: f  reason: collision with root package name */
    public List f835f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f836g;

    public P(ArrayList arrayList, R.d dVar) {
        this.f831b = dVar;
        if (!arrayList.isEmpty()) {
            this.f830a = arrayList;
            this.f832c = 0;
            return;
        }
        throw new IllegalArgumentException("Must not be empty.");
    }

    public final Class a() {
        return ((e) this.f830a.get(0)).a();
    }

    public final C0783a b() {
        return ((e) this.f830a.get(0)).b();
    }

    public final void c() {
        if (!this.f836g) {
            if (this.f832c < this.f830a.size() - 1) {
                this.f832c++;
                loadData(this.f833d, this.f834e);
                return;
            }
            q.a(this.f835f);
            this.f834e.onLoadFailed(new C0827E("Fetch failed", (List<Throwable>) new ArrayList(this.f835f)));
        }
    }

    public void cancel() {
        this.f836g = true;
        Iterator it = this.f830a.iterator();
        while (it.hasNext()) {
            ((e) it.next()).cancel();
        }
    }

    public void cleanup() {
        List list = this.f835f;
        if (list != null) {
            this.f831b.a(list);
        }
        this.f835f = null;
        Iterator it = this.f830a.iterator();
        while (it.hasNext()) {
            ((e) it.next()).cleanup();
        }
    }

    public void loadData(i iVar, d dVar) {
        this.f833d = iVar;
        this.f834e = dVar;
        this.f835f = (List) this.f831b.e();
        ((e) this.f830a.get(this.f832c)).loadData(iVar, this);
        if (this.f836g) {
            cancel();
        }
    }

    public void onDataReady(Object obj) {
        if (obj != null) {
            this.f834e.onDataReady(obj);
        } else {
            c();
        }
    }

    public void onLoadFailed(Exception exc) {
        List list = this.f835f;
        q.b(list, "Argument must not be null");
        list.add(exc);
        c();
    }
}
