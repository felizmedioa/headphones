package androidx.fragment.app;

import A.g;
import I.c;
import O.e;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public abstract class L0 {

    /* renamed from: a  reason: collision with root package name */
    public int f3204a;

    /* renamed from: b  reason: collision with root package name */
    public int f3205b;

    /* renamed from: c  reason: collision with root package name */
    public final D f3206c;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f3207d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public final HashSet f3208e = new HashSet();

    /* renamed from: f  reason: collision with root package name */
    public boolean f3209f = false;

    /* renamed from: g  reason: collision with root package name */
    public boolean f3210g = false;

    public L0(int i2, int i3, D d3, e eVar) {
        this.f3204a = i2;
        this.f3205b = i3;
        this.f3206c = d3;
        eVar.setOnCancelListener(new K0(this));
    }

    public final void a() {
        if (!this.f3209f) {
            this.f3209f = true;
            HashSet hashSet = this.f3208e;
            if (hashSet.isEmpty()) {
                complete();
                return;
            }
            Iterator it = new ArrayList(hashSet).iterator();
            while (it.hasNext()) {
                ((e) it.next()).cancel();
            }
        }
    }

    public final void b(int i2, int i3) {
        int a3 = g.a(i3);
        D d3 = this.f3206c;
        if (a3 != 0) {
            if (a3 != 1) {
                if (a3 == 2) {
                    if (FragmentManager.F(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + d3 + " mFinalState = " + c.p(this.f3204a) + " -> REMOVED. mLifecycleImpact  = " + c.o(this.f3205b) + " to REMOVING.");
                    }
                    this.f3204a = 1;
                    this.f3205b = 3;
                }
            } else if (this.f3204a == 1) {
                if (FragmentManager.F(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + d3 + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + c.o(this.f3205b) + " to ADDING.");
                }
                this.f3204a = 2;
                this.f3205b = 2;
            }
        } else if (this.f3204a != 1) {
            if (FragmentManager.F(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: For fragment " + d3 + " mFinalState = " + c.p(this.f3204a) + " -> " + c.p(i2) + ". ");
            }
            this.f3204a = i2;
        }
    }

    public abstract void c();

    public void complete() {
        if (!this.f3210g) {
            if (FragmentManager.F(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f3210g = true;
            Iterator it = this.f3207d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
    }

    public final void completeSpecialEffect(e eVar) {
        HashSet hashSet = this.f3208e;
        if (hashSet.remove(eVar) && hashSet.isEmpty()) {
            complete();
        }
    }

    public final void markStartedSpecialEffect(e eVar) {
        c();
        this.f3208e.add(eVar);
    }

    public final String toString() {
        return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + c.p(this.f3204a) + "} {mLifecycleImpact = " + c.o(this.f3205b) + "} {mFragment = " + this.f3206c + "}";
    }
}
