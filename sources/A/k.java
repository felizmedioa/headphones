package A;

import java.util.ArrayList;
import z.C0821e;
import z.C0822f;
import z.g;
import z.m;

public class k {
    public static r a(g gVar, int i2, ArrayList arrayList, r rVar) {
        int i3;
        int i4;
        if (i2 == 0) {
            i3 = gVar.f7778x0;
        } else {
            i3 = gVar.f7780y0;
        }
        int i5 = 0;
        if (i3 != -1 && (rVar == null || i3 != rVar.f48b)) {
            int i6 = 0;
            while (true) {
                if (i6 >= arrayList.size()) {
                    break;
                }
                r rVar2 = (r) arrayList.get(i6);
                if (rVar2.f48b == i3) {
                    if (rVar != null) {
                        rVar.moveTo(i2, rVar2);
                        arrayList.remove(rVar);
                    }
                    rVar = rVar2;
                } else {
                    i6++;
                }
            }
        } else if (i3 != -1) {
            return rVar;
        }
        if (rVar == null) {
            if (gVar instanceof m) {
                m mVar = (m) gVar;
                int i7 = 0;
                while (true) {
                    if (i7 >= mVar.f7851A0) {
                        i4 = -1;
                        break;
                    }
                    g gVar2 = mVar.f7852z0[i7];
                    if ((i2 == 0 && (i4 = gVar2.f7778x0) != -1) || (i2 == 1 && (i4 = gVar2.f7780y0) != -1)) {
                        break;
                    }
                    i7++;
                }
                if (i4 != -1) {
                    int i8 = 0;
                    while (true) {
                        if (i8 >= arrayList.size()) {
                            break;
                        }
                        r rVar3 = (r) arrayList.get(i8);
                        if (rVar3.f48b == i4) {
                            rVar = rVar3;
                            break;
                        }
                        i8++;
                    }
                }
            }
            if (rVar == null) {
                rVar = new r(i2);
            }
            arrayList.add(rVar);
        }
        ArrayList arrayList2 = rVar.f47a;
        if (arrayList2.contains(gVar)) {
            return rVar;
        }
        arrayList2.add(gVar);
        if (gVar instanceof z.k) {
            z.k kVar = (z.k) gVar;
            C0821e eVar = kVar.f7847C0;
            if (kVar.f7848D0 == 0) {
                i5 = 1;
            }
            eVar.findDependents(i5, arrayList, rVar);
        }
        int i9 = rVar.f48b;
        if (i2 == 0) {
            gVar.f7778x0 = i9;
            gVar.f7718L.findDependents(i2, arrayList, rVar);
            gVar.N.findDependents(i2, arrayList, rVar);
        } else {
            gVar.f7780y0 = i9;
            gVar.f7719M.findDependents(i2, arrayList, rVar);
            gVar.f7721P.findDependents(i2, arrayList, rVar);
            gVar.f7720O.findDependents(i2, arrayList, rVar);
        }
        gVar.f7724S.findDependents(i2, arrayList, rVar);
        return rVar;
    }

    public static boolean b(C0822f fVar, C0822f fVar2, C0822f fVar3, C0822f fVar4) {
        boolean z2;
        boolean z3;
        C0822f fVar5 = C0822f.f7702a;
        C0822f fVar6 = C0822f.f7705d;
        C0822f fVar7 = C0822f.f7703b;
        if (fVar3 == fVar5 || fVar3 == fVar7 || (fVar3 == fVar6 && fVar != fVar7)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (fVar4 == fVar5 || fVar4 == fVar7 || (fVar4 == fVar6 && fVar2 != fVar7)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 || z3) {
            return true;
        }
        return false;
    }
}
