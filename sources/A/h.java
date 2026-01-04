package A;

import java.util.ArrayList;
import java.util.Iterator;

public class h implements e {

    /* renamed from: a  reason: collision with root package name */
    public s f21a = null;

    /* renamed from: b  reason: collision with root package name */
    public boolean f22b = false;

    /* renamed from: c  reason: collision with root package name */
    public boolean f23c = false;

    /* renamed from: d  reason: collision with root package name */
    public final s f24d;

    /* renamed from: e  reason: collision with root package name */
    public int f25e = 1;

    /* renamed from: f  reason: collision with root package name */
    public int f26f;

    /* renamed from: g  reason: collision with root package name */
    public int f27g;
    public int h = 1;

    /* renamed from: i  reason: collision with root package name */
    public i f28i = null;

    /* renamed from: j  reason: collision with root package name */
    public boolean f29j = false;

    /* renamed from: k  reason: collision with root package name */
    public final ArrayList f30k = new ArrayList();

    /* renamed from: l  reason: collision with root package name */
    public final ArrayList f31l = new ArrayList();

    public h(s sVar) {
        this.f24d = sVar;
    }

    public void addDependency(e eVar) {
        this.f30k.add(eVar);
        if (this.f29j) {
            eVar.update(eVar);
        }
    }

    public void clear() {
        this.f31l.clear();
        this.f30k.clear();
        this.f29j = false;
        this.f27g = 0;
        this.f23c = false;
        this.f22b = false;
    }

    public void resolve(int i2) {
        if (!this.f29j) {
            this.f29j = true;
            this.f27g = i2;
            Iterator it = this.f30k.iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                eVar.update(eVar);
            }
        }
    }

    public final String toString() {
        String str;
        Object obj;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f24d.f54b.f7760o0);
        sb.append(":");
        switch (this.f25e) {
            case 1:
                str = "UNKNOWN";
                break;
            case 2:
                str = "HORIZONTAL_DIMENSION";
                break;
            case 3:
                str = "VERTICAL_DIMENSION";
                break;
            case 4:
                str = "LEFT";
                break;
            case 5:
                str = "RIGHT";
                break;
            case 6:
                str = "TOP";
                break;
            case 7:
                str = "BOTTOM";
                break;
            case 8:
                str = "BASELINE";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append("(");
        if (this.f29j) {
            obj = Integer.valueOf(this.f27g);
        } else {
            obj = "unresolved";
        }
        sb.append(obj);
        sb.append(") <t=");
        sb.append(this.f31l.size());
        sb.append(":d=");
        sb.append(this.f30k.size());
        sb.append(">");
        return sb.toString();
    }

    public void update(e eVar) {
        ArrayList arrayList = this.f31l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((h) it.next()).f29j) {
                return;
            }
        }
        this.f23c = true;
        s sVar = this.f21a;
        if (sVar != null) {
            sVar.update(this);
        }
        if (this.f22b) {
            this.f24d.update(this);
            return;
        }
        Iterator it2 = arrayList.iterator();
        h hVar = null;
        int i2 = 0;
        while (it2.hasNext()) {
            h hVar2 = (h) it2.next();
            if (!(hVar2 instanceof i)) {
                i2++;
                hVar = hVar2;
            }
        }
        if (hVar != null && i2 == 1 && hVar.f29j) {
            i iVar = this.f28i;
            if (iVar != null) {
                if (iVar.f29j) {
                    this.f26f = this.h * iVar.f27g;
                } else {
                    return;
                }
            }
            resolve(hVar.f27g + this.f26f);
        }
        s sVar2 = this.f21a;
        if (sVar2 != null) {
            sVar2.update(this);
        }
    }
}
