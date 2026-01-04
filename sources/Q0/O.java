package q0;

import I.c;
import J.b;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.u0;
import java.util.ArrayList;
import java.util.Iterator;
import q0.C0640D;

public class O extends C0640D {

    /* renamed from: D  reason: collision with root package name */
    public ArrayList f6595D = new ArrayList();

    /* renamed from: E  reason: collision with root package name */
    public boolean f6596E = true;

    /* renamed from: F  reason: collision with root package name */
    public int f6597F;

    /* renamed from: G  reason: collision with root package name */
    public boolean f6598G = false;

    /* renamed from: H  reason: collision with root package name */
    public int f6599H = 0;

    public O() {
    }

    public final void A(long j2) {
        this.f6556b = j2;
    }

    public final String C(String str) {
        String C2 = super.C(str);
        for (int i2 = 0; i2 < this.f6595D.size(); i2++) {
            StringBuilder sb = new StringBuilder();
            sb.append(C2);
            sb.append("\n");
            sb.append(((C0640D) this.f6595D.get(i2)).C(str + "  "));
            C2 = sb.toString();
        }
        return C2;
    }

    public final void D(C0640D d3) {
        this.f6595D.add(d3);
        d3.f6562i = this;
        long j2 = this.f6557c;
        if (j2 >= 0) {
            d3.y(j2);
        }
        if ((this.f6599H & 1) != 0) {
            d3.z(this.f6558d);
        }
        if ((this.f6599H & 2) != 0) {
            d3.setPropagation(this.f6576w);
        }
        if ((this.f6599H & 4) != 0) {
            d3.setPathMotion(this.f6578y);
        }
        if ((this.f6599H & 8) != 0) {
            d3.setEpicenterCallback(this.f6577x);
        }
    }

    public final void E(int i2) {
        if (i2 == 0) {
            this.f6596E = true;
        } else if (i2 == 1) {
            this.f6596E = false;
        } else {
            throw new AndroidRuntimeException(c.h(i2, "Invalid parameter for TransitionSet ordering: "));
        }
    }

    public final void b(View view) {
        for (int i2 = 0; i2 < this.f6595D.size(); i2++) {
            ((C0640D) this.f6595D.get(i2)).b(view);
        }
        this.f6560f.add(view);
    }

    public void captureEndValues(S s2) {
        if (t(s2.f6602b)) {
            Iterator it = this.f6595D.iterator();
            while (it.hasNext()) {
                C0640D d3 = (C0640D) it.next();
                if (d3.t(s2.f6602b)) {
                    d3.captureEndValues(s2);
                    s2.f6603c.add(d3);
                }
            }
        }
    }

    public void captureStartValues(S s2) {
        if (t(s2.f6602b)) {
            Iterator it = this.f6595D.iterator();
            while (it.hasNext()) {
                C0640D d3 = (C0640D) it.next();
                if (d3.t(s2.f6602b)) {
                    d3.captureStartValues(s2);
                    s2.f6603c.add(d3);
                }
            }
        }
    }

    public final void d() {
        super.d();
        int size = this.f6595D.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((C0640D) this.f6595D.get(i2)).d();
        }
    }

    public final void f(S s2) {
        super.f(s2);
        int size = this.f6595D.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((C0640D) this.f6595D.get(i2)).f(s2);
        }
    }

    /* renamed from: i */
    public final C0640D clone() {
        O o2 = (O) super.clone();
        o2.f6595D = new ArrayList();
        int size = this.f6595D.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0640D i3 = ((C0640D) this.f6595D.get(i2)).clone();
            o2.f6595D.add(i3);
            i3.f6562i = o2;
        }
        return o2;
    }

    public final void k(ViewGroup viewGroup, u0 u0Var, u0 u0Var2, ArrayList arrayList, ArrayList arrayList2) {
        long j2 = this.f6556b;
        int size = this.f6595D.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0640D d3 = (C0640D) this.f6595D.get(i2);
            if (j2 > 0 && (this.f6596E || i2 == 0)) {
                long j3 = d3.f6556b;
                if (j3 > 0) {
                    d3.A(j3 + j2);
                } else {
                    d3.A(j2);
                }
            }
            d3.k(viewGroup, u0Var, u0Var2, arrayList, arrayList2);
        }
    }

    public final void m(ViewGroup viewGroup) {
        super.m(viewGroup);
        int size = this.f6595D.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((C0640D) this.f6595D.get(i2)).m(viewGroup);
        }
    }

    public void pause(View view) {
        super.pause(view);
        int size = this.f6595D.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((C0640D) this.f6595D.get(i2)).pause(view);
        }
    }

    public void resume(View view) {
        super.resume(view);
        int size = this.f6595D.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((C0640D) this.f6595D.get(i2)).resume(view);
        }
    }

    public void setEpicenterCallback(C0640D.a aVar) {
        super.setEpicenterCallback(aVar);
        this.f6599H |= 8;
        int size = this.f6595D.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((C0640D) this.f6595D.get(i2)).setEpicenterCallback(aVar);
        }
    }

    public void setPathMotion(C0670v vVar) {
        super.setPathMotion(vVar);
        this.f6599H |= 4;
        if (this.f6595D != null) {
            for (int i2 = 0; i2 < this.f6595D.size(); i2++) {
                ((C0640D) this.f6595D.get(i2)).setPathMotion(vVar);
            }
        }
    }

    public void setPropagation(C0648L l2) {
        super.setPropagation(l2);
        this.f6599H |= 2;
        int size = this.f6595D.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((C0640D) this.f6595D.get(i2)).setPropagation(l2);
        }
    }

    public final C0640D v(C0642F f2) {
        super.v(f2);
        return this;
    }

    public final void w(View view) {
        for (int i2 = 0; i2 < this.f6595D.size(); i2++) {
            ((C0640D) this.f6595D.get(i2)).w(view);
        }
        this.f6560f.remove(view);
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [q0.F, q0.N, q0.H] */
    public final void x() {
        if (this.f6595D.isEmpty()) {
            B();
            l();
            return;
        }
        ? h = new C0644H();
        h.f6594a = this;
        Iterator it = this.f6595D.iterator();
        while (it.hasNext()) {
            ((C0640D) it.next()).a(h);
        }
        this.f6597F = this.f6595D.size();
        if (!this.f6596E) {
            for (int i2 = 1; i2 < this.f6595D.size(); i2++) {
                ((C0640D) this.f6595D.get(i2 - 1)).a(new C0649M((C0640D) this.f6595D.get(i2)));
            }
            C0640D d3 = (C0640D) this.f6595D.get(0);
            if (d3 != null) {
                d3.x();
                return;
            }
            return;
        }
        Iterator it2 = this.f6595D.iterator();
        while (it2.hasNext()) {
            ((C0640D) it2.next()).x();
        }
    }

    public final void y(long j2) {
        ArrayList arrayList;
        this.f6557c = j2;
        if (j2 >= 0 && (arrayList = this.f6595D) != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((C0640D) this.f6595D.get(i2)).y(j2);
            }
        }
    }

    public final void z(TimeInterpolator timeInterpolator) {
        this.f6599H |= 1;
        ArrayList arrayList = this.f6595D;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((C0640D) this.f6595D.get(i2)).z(timeInterpolator);
            }
        }
        this.f6558d = timeInterpolator;
    }

    public O(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0673y.f6688e);
        E(b.b(obtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionOrdering", 0, 0));
        obtainStyledAttributes.recycle();
    }
}
