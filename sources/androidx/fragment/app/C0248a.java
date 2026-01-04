package androidx.fragment.app;

import android.util.Log;
import androidx.fragment.app.I;
import androidx.lifecycle.C0301p;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: androidx.fragment.app.a  reason: case insensitive filesystem */
public final class C0248a extends w0 implements C0263h0 {

    /* renamed from: p  reason: collision with root package name */
    public final FragmentManager f3231p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f3232q;

    /* renamed from: r  reason: collision with root package name */
    public int f3233r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f3234s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0248a(FragmentManager fragmentManager) {
        super(0);
        fragmentManager.C();
        I.a aVar = fragmentManager.f3178v;
        if (aVar != null) {
            aVar.f3213b.getClassLoader();
        }
        this.f3233r = -1;
        this.f3234s = false;
        this.f3231p = fragmentManager;
    }

    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (FragmentManager.F(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f3377g) {
            return true;
        }
        FragmentManager fragmentManager = this.f3231p;
        if (fragmentManager.f3161d == null) {
            fragmentManager.f3161d = new ArrayList();
        }
        fragmentManager.f3161d.add(this);
        return true;
    }

    public final void c(int i2, D d3, String str, int i3) {
        super.c(i2, d3, str, i3);
        d3.f3116t = this.f3231p;
    }

    public void commitNow() {
        if (!this.f3377g) {
            this.f3231p.x(this, false);
            return;
        }
        throw new IllegalStateException("This transaction is already being added to the back stack");
    }

    public void commitNowAllowingStateLoss() {
        if (!this.f3377g) {
            this.f3231p.x(this, true);
            return;
        }
        throw new IllegalStateException("This transaction is already being added to the back stack");
    }

    public final void d(int i2) {
        if (this.f3377g) {
            if (FragmentManager.F(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i2);
            }
            ArrayList arrayList = this.f3371a;
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                v0 v0Var = (v0) arrayList.get(i3);
                D d3 = v0Var.f3348b;
                if (d3 != null) {
                    d3.f3115s += i2;
                    if (FragmentManager.F(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + v0Var.f3348b + " to " + v0Var.f3348b.f3115s);
                    }
                }
            }
        }
    }

    public void dump(String str, PrintWriter printWriter) {
        dump(str, printWriter, true);
    }

    public final int e(boolean z2) {
        if (!this.f3232q) {
            if (FragmentManager.F(2)) {
                Log.v("FragmentManager", "Commit: " + this);
                PrintWriter printWriter = new PrintWriter(new G0());
                dump("  ", printWriter);
                printWriter.close();
            }
            this.f3232q = true;
            boolean z3 = this.f3377g;
            FragmentManager fragmentManager = this.f3231p;
            if (z3) {
                this.f3233r = fragmentManager.f3165i.getAndIncrement();
            } else {
                this.f3233r = -1;
            }
            fragmentManager.u(this, z2);
            return this.f3233r;
        }
        throw new IllegalStateException("commit already called");
    }

    public final void f(D d3) {
        FragmentManager fragmentManager = d3.f3116t;
        if (fragmentManager == null || fragmentManager == this.f3231p) {
            b(new v0(d3, 3));
            return;
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + d3.toString() + " is already attached to a FragmentManager.");
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [java.lang.Object, androidx.fragment.app.v0] */
    public final void g(D d3, C0301p pVar) {
        FragmentManager fragmentManager = d3.f3116t;
        FragmentManager fragmentManager2 = this.f3231p;
        if (fragmentManager != fragmentManager2) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + fragmentManager2);
        } else if (pVar == C0301p.f3485b && d3.f3098a > -1) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + pVar + " after the Fragment has been created");
        } else if (pVar != C0301p.f3484a) {
            ? obj = new Object();
            obj.f3347a = 10;
            obj.f3348b = d3;
            obj.f3349c = false;
            obj.h = d3.f3089Q;
            obj.f3354i = pVar;
            b(obj);
        } else {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + pVar + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
        }
    }

    public void runOnCommitRunnables() {
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f3233r >= 0) {
            sb.append(" #");
            sb.append(this.f3233r);
        }
        if (this.h != null) {
            sb.append(" ");
            sb.append(this.h);
        }
        sb.append("}");
        return sb.toString();
    }

    public void dump(String str, PrintWriter printWriter, boolean z2) {
        String str2;
        if (z2) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.h);
            printWriter.print(" mIndex=");
            printWriter.print(this.f3233r);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f3232q);
            if (this.f3376f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f3376f));
            }
            if (!(this.f3372b == 0 && this.f3373c == 0)) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f3372b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f3373c));
            }
            if (!(this.f3374d == 0 && this.f3375e == 0)) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f3374d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f3375e));
            }
            if (!(this.f3378i == 0 && this.f3379j == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f3378i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f3379j);
            }
            if (!(this.f3380k == 0 && this.f3381l == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f3380k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f3381l);
            }
        }
        ArrayList arrayList = this.f3371a;
        if (!arrayList.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                v0 v0Var = (v0) arrayList.get(i2);
                switch (v0Var.f3347a) {
                    case 0:
                        str2 = "NULL";
                        break;
                    case 1:
                        str2 = "ADD";
                        break;
                    case 2:
                        str2 = "REPLACE";
                        break;
                    case 3:
                        str2 = "REMOVE";
                        break;
                    case 4:
                        str2 = "HIDE";
                        break;
                    case 5:
                        str2 = "SHOW";
                        break;
                    case 6:
                        str2 = "DETACH";
                        break;
                    case 7:
                        str2 = "ATTACH";
                        break;
                    case 8:
                        str2 = "SET_PRIMARY_NAV";
                        break;
                    case 9:
                        str2 = "UNSET_PRIMARY_NAV";
                        break;
                    case 10:
                        str2 = "OP_SET_MAX_LIFECYCLE";
                        break;
                    default:
                        str2 = "cmd=" + v0Var.f3347a;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(" ");
                printWriter.println(v0Var.f3348b);
                if (z2) {
                    if (!(v0Var.f3350d == 0 && v0Var.f3351e == 0)) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(v0Var.f3350d));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(v0Var.f3351e));
                    }
                    if (v0Var.f3352f != 0 || v0Var.f3353g != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(v0Var.f3352f));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(v0Var.f3353g));
                    }
                }
            }
        }
    }

    /* JADX WARNING: type inference failed for: r4v0, types: [java.lang.Object, androidx.fragment.app.v0] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0248a(C0248a aVar) {
        super(0);
        aVar.f3231p.C();
        I.a aVar2 = aVar.f3231p.f3178v;
        if (aVar2 != null) {
            aVar2.f3213b.getClassLoader();
        }
        Iterator it = aVar.f3371a.iterator();
        while (it.hasNext()) {
            v0 v0Var = (v0) it.next();
            ArrayList arrayList = this.f3371a;
            ? obj = new Object();
            obj.f3347a = v0Var.f3347a;
            obj.f3348b = v0Var.f3348b;
            obj.f3349c = v0Var.f3349c;
            obj.f3350d = v0Var.f3350d;
            obj.f3351e = v0Var.f3351e;
            obj.f3352f = v0Var.f3352f;
            obj.f3353g = v0Var.f3353g;
            obj.h = v0Var.h;
            obj.f3354i = v0Var.f3354i;
            arrayList.add(obj);
        }
        this.f3372b = aVar.f3372b;
        this.f3373c = aVar.f3373c;
        this.f3374d = aVar.f3374d;
        this.f3375e = aVar.f3375e;
        this.f3376f = aVar.f3376f;
        this.f3377g = aVar.f3377g;
        this.h = aVar.h;
        this.f3380k = aVar.f3380k;
        this.f3381l = aVar.f3381l;
        this.f3378i = aVar.f3378i;
        this.f3379j = aVar.f3379j;
        if (aVar.f3382m != null) {
            ArrayList arrayList2 = new ArrayList();
            this.f3382m = arrayList2;
            arrayList2.addAll(aVar.f3382m);
        }
        if (aVar.f3383n != null) {
            ArrayList arrayList3 = new ArrayList();
            this.f3383n = arrayList3;
            arrayList3.addAll(aVar.f3383n);
        }
        this.f3384o = aVar.f3384o;
        this.f3233r = -1;
        this.f3234s = false;
        this.f3231p = aVar.f3231p;
        this.f3232q = aVar.f3232q;
        this.f3233r = aVar.f3233r;
        this.f3234s = aVar.f3234s;
    }
}
