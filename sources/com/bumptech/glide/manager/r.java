package com.bumptech.glide.manager;

import P0.d;
import T0.s;
import android.util.Log;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

public class r {

    /* renamed from: a  reason: collision with root package name */
    public final Set f4265a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b  reason: collision with root package name */
    public final HashSet f4266b = new HashSet();

    /* renamed from: c  reason: collision with root package name */
    public boolean f4267c;

    public final boolean a(d dVar) {
        boolean z2 = true;
        if (dVar == null) {
            return true;
        }
        boolean remove = this.f4265a.remove(dVar);
        if (!this.f4266b.remove(dVar) && !remove) {
            z2 = false;
        }
        if (z2) {
            dVar.clear();
        }
        return z2;
    }

    public void clearRequests() {
        Iterator it = s.d(this.f4265a).iterator();
        while (it.hasNext()) {
            a((d) it.next());
        }
        this.f4266b.clear();
    }

    public void pauseAllRequests() {
        this.f4267c = true;
        Iterator it = s.d(this.f4265a).iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            if (dVar.isRunning() || dVar.f()) {
                dVar.clear();
                this.f4266b.add(dVar);
            }
        }
    }

    public void pauseRequests() {
        this.f4267c = true;
        Iterator it = s.d(this.f4265a).iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            if (dVar.isRunning()) {
                dVar.pause();
                this.f4266b.add(dVar);
            }
        }
    }

    public void restartRequests() {
        Iterator it = s.d(this.f4265a).iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            if (!dVar.f() && !dVar.h()) {
                dVar.clear();
                if (!this.f4267c) {
                    dVar.begin();
                } else {
                    this.f4266b.add(dVar);
                }
            }
        }
    }

    public void resumeRequests() {
        this.f4267c = false;
        Iterator it = s.d(this.f4265a).iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            if (!dVar.f() && !dVar.isRunning()) {
                dVar.begin();
            }
        }
        this.f4266b.clear();
    }

    public void runRequest(d dVar) {
        this.f4265a.add(dVar);
        if (!this.f4267c) {
            dVar.begin();
            return;
        }
        dVar.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.f4266b.add(dVar);
    }

    public final String toString() {
        return super.toString() + "{numRequests=" + this.f4265a.size() + ", isPaused=" + this.f4267c + "}";
    }
}
