package z;

import u.f;

public class n {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean[] f7853a = new boolean[3];

    public static void a(h hVar, f fVar, g gVar) {
        gVar.f7763q = -1;
        gVar.f7765r = -1;
        C0822f fVar2 = hVar.f7728W[0];
        C0822f fVar3 = C0822f.f7703b;
        C0822f fVar4 = C0822f.f7705d;
        if (fVar2 != fVar3 && gVar.f7728W[0] == fVar4) {
            C0821e eVar = gVar.f7718L;
            int i2 = eVar.f7700g;
            int k2 = hVar.k();
            C0821e eVar2 = gVar.N;
            int i3 = k2 - eVar2.f7700g;
            eVar.f7701i = fVar.f(eVar);
            eVar2.f7701i = fVar.f(eVar2);
            fVar.addEquality(eVar.f7701i, i2);
            fVar.addEquality(eVar2.f7701i, i3);
            gVar.f7763q = 2;
            gVar.setHorizontalDimension(i2, i3);
        }
        if (hVar.f7728W[1] != fVar3 && gVar.f7728W[1] == fVar4) {
            C0821e eVar3 = gVar.f7719M;
            int i4 = eVar3.f7700g;
            int f2 = hVar.f();
            C0821e eVar4 = gVar.f7720O;
            int i5 = f2 - eVar4.f7700g;
            eVar3.f7701i = fVar.f(eVar3);
            eVar4.f7701i = fVar.f(eVar4);
            fVar.addEquality(eVar3.f7701i, i4);
            fVar.addEquality(eVar4.f7701i, i5);
            if (gVar.f7745g0 > 0 || gVar.f7756m0 == 8) {
                C0821e eVar5 = gVar.f7721P;
                eVar5.f7701i = fVar.f(eVar5);
                fVar.addEquality(eVar5.f7701i, gVar.f7745g0 + i4);
            }
            gVar.f7765r = 2;
            gVar.setVerticalDimension(i4, i5);
        }
    }

    public static final boolean b(int i2, int i3) {
        if ((i2 & i3) == i3) {
            return true;
        }
        return false;
    }
}
