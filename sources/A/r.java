package A;

import I.c;
import java.io.PrintStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import u.f;
import z.C0818b;
import z.g;
import z.h;

public class r {

    /* renamed from: g  reason: collision with root package name */
    public static int f46g;

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f47a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public final int f48b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f49c = false;

    /* renamed from: d  reason: collision with root package name */
    public int f50d;

    /* renamed from: e  reason: collision with root package name */
    public ArrayList f51e = null;

    /* renamed from: f  reason: collision with root package name */
    public int f52f = -1;

    public r(int i2) {
        int i3 = f46g;
        f46g = i3 + 1;
        this.f48b = i3;
        this.f50d = i2;
    }

    /* JADX WARNING: type inference failed for: r4v1, types: [A.q, java.lang.Object] */
    public final int a(f fVar, int i2) {
        int j2;
        int j3;
        ArrayList arrayList = this.f47a;
        if (arrayList.size() == 0) {
            return 0;
        }
        h hVar = (h) ((g) arrayList.get(0)).f7729X;
        fVar.reset();
        hVar.addToSolver(fVar, false);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((g) arrayList.get(i3)).addToSolver(fVar, false);
        }
        if (i2 == 0 && hVar.f7791J0 > 0) {
            C0818b.applyChainConstraints(hVar, fVar, arrayList, 0);
        }
        if (i2 == 1 && hVar.f7792K0 > 0) {
            C0818b.applyChainConstraints(hVar, fVar, arrayList, 1);
        }
        try {
            fVar.minimize();
        } catch (Exception e2) {
            PrintStream printStream = System.err;
            printStream.println(e2.toString() + "\n" + Arrays.toString(e2.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.f51e = new ArrayList();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            g gVar = (g) arrayList.get(i4);
            ? obj = new Object();
            obj.f39a = new WeakReference(gVar);
            obj.f40b = f.j(gVar.f7718L);
            obj.f41c = f.j(gVar.f7719M);
            obj.f42d = f.j(gVar.N);
            obj.f43e = f.j(gVar.f7720O);
            obj.f44f = f.j(gVar.f7721P);
            obj.f45g = i2;
            this.f51e.add(obj);
        }
        if (i2 == 0) {
            j2 = f.j(hVar.f7718L);
            j3 = f.j(hVar.N);
            fVar.reset();
        } else {
            j2 = f.j(hVar.f7719M);
            j3 = f.j(hVar.f7720O);
            fVar.reset();
        }
        return j3 - j2;
    }

    public void apply() {
        if (this.f51e != null && this.f49c) {
            for (int i2 = 0; i2 < this.f51e.size(); i2++) {
                ((q) this.f51e.get(i2)).apply();
            }
        }
    }

    public void cleanup(ArrayList<r> arrayList) {
        int size = this.f47a.size();
        if (this.f52f != -1 && size > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                r rVar = arrayList.get(i2);
                if (this.f52f == rVar.f48b) {
                    moveTo(this.f50d, rVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public void clear() {
        this.f47a.clear();
    }

    public void moveTo(int i2, r rVar) {
        Iterator it = this.f47a.iterator();
        while (it.hasNext()) {
            g gVar = (g) it.next();
            ArrayList arrayList = rVar.f47a;
            if (!arrayList.contains(gVar)) {
                arrayList.add(gVar);
            }
            int i3 = rVar.f48b;
            if (i2 == 0) {
                gVar.f7778x0 = i3;
            } else {
                gVar.f7780y0 = i3;
            }
        }
        this.f52f = rVar.f48b;
    }

    public void setAuthoritative(boolean z2) {
        this.f49c = z2;
    }

    public void setOrientation(int i2) {
        this.f50d = i2;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        int i2 = this.f50d;
        if (i2 == 0) {
            str = "Horizontal";
        } else if (i2 == 1) {
            str = "Vertical";
        } else if (i2 == 2) {
            str = "Both";
        } else {
            str = "Unknown";
        }
        sb.append(str);
        sb.append(" [");
        sb.append(this.f48b);
        sb.append("] <");
        String sb2 = sb.toString();
        Iterator it = this.f47a.iterator();
        while (it.hasNext()) {
            sb2 = sb2 + " " + ((g) it.next()).f7760o0;
        }
        return c.k(sb2, " >");
    }
}
