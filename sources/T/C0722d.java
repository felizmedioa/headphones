package t;

import com.bumptech.glide.d;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: t.d  reason: case insensitive filesystem */
public final class C0722d extends d {

    /* renamed from: b  reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f6907b;

    /* renamed from: c  reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f6908c;

    /* renamed from: d  reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f6909d;

    /* renamed from: e  reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f6910e;

    /* renamed from: f  reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f6911f;

    public C0722d(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f6907b = atomicReferenceFieldUpdater;
        this.f6908c = atomicReferenceFieldUpdater2;
        this.f6909d = atomicReferenceFieldUpdater3;
        this.f6910e = atomicReferenceFieldUpdater4;
        this.f6911f = atomicReferenceFieldUpdater5;
    }

    public final void R(C0724f fVar, C0724f fVar2) {
        this.f6908c.lazySet(fVar, fVar2);
    }

    public final void S(C0724f fVar, Thread thread) {
        this.f6907b.lazySet(fVar, thread);
    }

    public final boolean h(C0725g gVar, C0721c cVar, C0721c cVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f6910e;
            if (atomicReferenceFieldUpdater.compareAndSet(gVar, cVar, cVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(gVar) == cVar);
        return false;
    }

    public final boolean i(C0725g gVar, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f6911f;
            if (atomicReferenceFieldUpdater.compareAndSet(gVar, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(gVar) == obj);
        return false;
    }

    public final boolean j(C0725g gVar, C0724f fVar, C0724f fVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f6909d;
            if (atomicReferenceFieldUpdater.compareAndSet(gVar, fVar, fVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(gVar) == fVar);
        return false;
    }
}
