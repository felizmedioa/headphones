package z;

import A.k;
import A.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class m extends g implements l {

    /* renamed from: A0  reason: collision with root package name */
    public int f7851A0 = 0;

    /* renamed from: z0  reason: collision with root package name */
    public g[] f7852z0 = new g[4];

    public void add(g gVar) {
        if (gVar != this && gVar != null) {
            int i2 = this.f7851A0 + 1;
            g[] gVarArr = this.f7852z0;
            if (i2 > gVarArr.length) {
                this.f7852z0 = (g[]) Arrays.copyOf(gVarArr, gVarArr.length * 2);
            }
            g[] gVarArr2 = this.f7852z0;
            int i3 = this.f7851A0;
            gVarArr2[i3] = gVar;
            this.f7851A0 = i3 + 1;
        }
    }

    public void addDependents(ArrayList<r> arrayList, int i2, r rVar) {
        for (int i3 = 0; i3 < this.f7851A0; i3++) {
            g gVar = this.f7852z0[i3];
            ArrayList arrayList2 = rVar.f47a;
            if (!arrayList2.contains(gVar)) {
                arrayList2.add(gVar);
            }
        }
        for (int i4 = 0; i4 < this.f7851A0; i4++) {
            k.a(this.f7852z0[i4], i2, arrayList, rVar);
        }
    }

    public void copy(g gVar, HashMap<g, g> hashMap) {
        super.copy(gVar, hashMap);
        m mVar = (m) gVar;
        this.f7851A0 = 0;
        int i2 = mVar.f7851A0;
        for (int i3 = 0; i3 < i2; i3++) {
            add(hashMap.get(mVar.f7852z0[i3]));
        }
    }

    public void removeAllIds() {
        this.f7851A0 = 0;
        Arrays.fill(this.f7852z0, (Object) null);
    }

    public void updateConstraints(h hVar) {
    }
}
