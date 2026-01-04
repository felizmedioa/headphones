package L0;

import A0.d;
import T0.q;
import T0.s;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.bumptech.glide.c;
import com.bumptech.glide.f;
import com.bumptech.glide.n;
import com.bumptech.glide.r;
import java.util.ArrayList;
import w0.C0749b;
import w0.C0750c;
import w0.C0751d;
import w0.C0753f;
import x0.o;

public final class k {

    /* renamed from: a  reason: collision with root package name */
    public final C0749b f1276a;

    /* renamed from: b  reason: collision with root package name */
    public final Handler f1277b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f1278c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public final r f1279d;

    /* renamed from: e  reason: collision with root package name */
    public final d f1280e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f1281f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f1282g;
    public boolean h;

    /* renamed from: i  reason: collision with root package name */
    public n f1283i;

    /* renamed from: j  reason: collision with root package name */
    public h f1284j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f1285k;

    /* renamed from: l  reason: collision with root package name */
    public h f1286l;

    /* renamed from: m  reason: collision with root package name */
    public Bitmap f1287m;

    /* renamed from: n  reason: collision with root package name */
    public h f1288n;

    /* renamed from: o  reason: collision with root package name */
    public int f1289o;

    /* renamed from: p  reason: collision with root package name */
    public int f1290p;

    /* renamed from: q  reason: collision with root package name */
    public int f1291q;

    public k(c cVar, C0749b bVar, int i2, int i3, o oVar, Bitmap bitmap) {
        d dVar = cVar.f4149b;
        f fVar = cVar.f4151d;
        Context baseContext = fVar.getBaseContext();
        q.b(baseContext, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        r b3 = c.a(baseContext).f4153f.b(baseContext);
        Context baseContext2 = fVar.getBaseContext();
        q.b(baseContext2, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        r b4 = c.a(baseContext2).f4153f.b(baseContext2);
        b4.getClass();
        n t2 = new n(b4.f4296a, b4, Bitmap.class, b4.f4297b).a(r.f4294l).a(((P0.f) ((P0.f) ((P0.f) new P0.f().d(z0.q.f8004a)).r()).n()).h(i2, i3));
        this.f1279d = b3;
        Handler handler = new Handler(Looper.getMainLooper(), new j(0, this));
        this.f1280e = dVar;
        this.f1277b = handler;
        this.f1283i = t2;
        this.f1276a = bVar;
        c(oVar, bitmap);
    }

    public final void a() {
        int i2;
        boolean z2;
        if (this.f1281f && !this.f1282g) {
            boolean z3 = this.h;
            int i3 = 0;
            C0749b bVar = this.f1276a;
            if (z3) {
                if (this.f1288n == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                q.checkArgument(z2, "Pending target must be null when starting from the first frame");
                bVar.resetFrameIndex();
                this.h = false;
            }
            h hVar = this.f1288n;
            if (hVar != null) {
                this.f1288n = null;
                b(hVar);
                return;
            }
            this.f1282g = true;
            C0753f fVar = (C0753f) bVar;
            C0751d dVar = fVar.f7304l;
            int i4 = dVar.f7281c;
            if (i4 > 0 && (i2 = fVar.f7303k) >= 0) {
                i3 = (i2 < 0 || i2 >= i4) ? -1 : ((C0750c) dVar.f7283e.get(i2)).f7276i;
            }
            long uptimeMillis = SystemClock.uptimeMillis() + ((long) i3);
            bVar.advance();
            this.f1286l = new h(this.f1277b, ((C0753f) bVar).f7303k, uptimeMillis);
            n z4 = this.f1283i.a((P0.f) new P0.f().m(new S0.d(Double.valueOf(Math.random())))).z(bVar);
            z4.w(this.f1286l, z4);
        }
    }

    public final void b(h hVar) {
        this.f1282g = false;
        boolean z2 = this.f1285k;
        Handler handler = this.f1277b;
        if (z2) {
            handler.obtainMessage(2, hVar).sendToTarget();
        } else if (this.f1281f) {
            if (hVar.f1273g != null) {
                Bitmap bitmap = this.f1287m;
                if (bitmap != null) {
                    this.f1280e.put(bitmap);
                    this.f1287m = null;
                }
                h hVar2 = this.f1284j;
                this.f1284j = hVar;
                ArrayList arrayList = this.f1278c;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((i) arrayList.get(size)).onFrameReady();
                }
                if (hVar2 != null) {
                    handler.obtainMessage(2, hVar2).sendToTarget();
                }
            }
            a();
        } else if (this.h) {
            handler.obtainMessage(2, hVar).sendToTarget();
        } else {
            this.f1288n = hVar;
        }
    }

    public final void c(o oVar, Bitmap bitmap) {
        q.b(oVar, "Argument must not be null");
        q.b(bitmap, "Argument must not be null");
        this.f1287m = bitmap;
        this.f1283i = this.f1283i.a(new P0.f().q(oVar, true));
        this.f1289o = s.b(bitmap);
        this.f1290p = bitmap.getWidth();
        this.f1291q = bitmap.getHeight();
    }
}
