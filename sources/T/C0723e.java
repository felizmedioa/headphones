package t;

import com.bumptech.glide.d;

/* renamed from: t.e  reason: case insensitive filesystem */
public final class C0723e extends d {
    public final void R(C0724f fVar, C0724f fVar2) {
        fVar.f6914b = fVar2;
    }

    public final void S(C0724f fVar, Thread thread) {
        fVar.f6913a = thread;
    }

    public final boolean h(C0725g gVar, C0721c cVar, C0721c cVar2) {
        synchronized (gVar) {
            try {
                if (gVar.f6920b != cVar) {
                    return false;
                }
                gVar.f6920b = cVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean i(C0725g gVar, Object obj, Object obj2) {
        synchronized (gVar) {
            try {
                if (gVar.f6919a != obj) {
                    return false;
                }
                gVar.f6919a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean j(C0725g gVar, C0724f fVar, C0724f fVar2) {
        synchronized (gVar) {
            try {
                if (gVar.f6921c != fVar) {
                    return false;
                }
                gVar.f6921c = fVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
