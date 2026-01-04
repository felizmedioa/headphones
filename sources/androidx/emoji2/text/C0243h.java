package androidx.emoji2.text;

import B0.h;
import Y1.H;
import android.os.Build;
import java.util.ArrayList;
import java.util.Set;

/* renamed from: androidx.emoji2.text.h  reason: case insensitive filesystem */
public final class C0243h extends o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0244i f3007a;

    public C0243h(C0244i iVar) {
        this.f3007a = iVar;
    }

    public void onFailed(Throwable th) {
        this.f3007a.f3008a.c(th);
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: type inference failed for: r2v0, types: [U0.d, java.lang.Object] */
    public void onLoaded(F f2) {
        Set<int[]> set;
        C0244i iVar = this.f3007a;
        if (f2 == null) {
            iVar.f3008a.c(new IllegalArgumentException("metadataRepo cannot be null"));
            return;
        }
        iVar.f3010c = f2;
        F f3 = iVar.f3010c;
        p pVar = iVar.f3008a;
        C0246k kVar = pVar.f3026g;
        C0242g gVar = pVar.f3027i;
        if (Build.VERSION.SDK_INT >= 34) {
            set = v.a();
        } else {
            set = H.r();
        }
        ? obj = new Object();
        obj.f1752a = kVar;
        obj.f1753b = f3;
        obj.f1754c = gVar;
        if (!set.isEmpty()) {
            for (int[] next : set) {
                String str = new String(next, 0, next.length);
                obj.l(str, 0, str.length(), 1, true, new h(str));
            }
        }
        iVar.f3009b = obj;
        p pVar2 = iVar.f3008a;
        pVar2.getClass();
        ArrayList arrayList = new ArrayList();
        pVar2.f3020a.writeLock().lock();
        try {
            pVar2.f3022c = 1;
            arrayList.addAll(pVar2.f3021b);
            pVar2.f3021b.clear();
            pVar2.f3020a.writeLock().unlock();
            pVar2.f3023d.post(new m(arrayList, pVar2.f3022c, (Throwable) null));
        } catch (Throwable th) {
            pVar2.f3020a.writeLock().unlock();
            throw th;
        }
    }
}
