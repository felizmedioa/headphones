package com.bumptech.glide;

import A0.d;
import B0.g;
import E0.C0058b;
import E0.C0060d;
import E0.C0064h;
import E0.C0066j;
import E0.C0070n;
import E0.C0071o;
import E0.C0072p;
import E0.C0073q;
import E0.C0076u;
import E0.C0081z;
import E0.E;
import E0.O;
import E0.T;
import E0.U;
import E0.V;
import E0.W;
import E0.X;
import E0.Y;
import E0.a0;
import E0.c0;
import F0.a;
import F0.b;
import F0.c;
import F0.j;
import H0.B;
import H0.C0098a;
import H0.C0099b;
import H0.C0100c;
import H0.C0104g;
import H0.C0105h;
import H0.C0109l;
import H0.C0114q;
import H0.C0117u;
import H0.D;
import H0.G;
import H0.I;
import H0.M;
import H0.X;
import I0.a;
import J0.b;
import J0.e;
import L0.n;
import N0.a;
import O0.c;
import O0.f;
import O0.h;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.data.j;
import com.bumptech.glide.load.data.o;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import w0.C0749b;
import x0.m;

public abstract class l {
    /* JADX WARNING: type inference failed for: r12v0, types: [java.lang.Object, H0.U] */
    /* JADX WARNING: type inference failed for: r13v4, types: [java.lang.Object, H0.U] */
    /* JADX WARNING: type inference failed for: r3v27, types: [java.lang.Object, H0.U] */
    public static j a(c cVar, ArrayList arrayList, a aVar) {
        m mVar;
        m mVar2;
        Resources resources;
        int i2;
        String str;
        c cVar2 = cVar;
        d dVar = cVar2.f4149b;
        f fVar = cVar2.f4151d;
        Context applicationContext = fVar.getApplicationContext();
        j jVar = new j();
        C0109l lVar = new C0109l();
        c cVar3 = jVar.f4195g;
        cVar3.add(lVar);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 27) {
            cVar3.add(new C0117u());
        }
        Resources resources2 = applicationContext.getResources();
        ArrayList c3 = jVar.c();
        A0.l lVar2 = cVar2.f4152e;
        L0.a aVar2 = new L0.a(applicationContext, c3, dVar, lVar2);
        X x2 = new X(dVar, new Object());
        C0114q qVar = new C0114q(jVar.c(), resources2.getDisplayMetrics(), dVar, lVar2);
        if (i3 < 28 || !fVar.h.f4183a.containsKey(d.class)) {
            mVar = new C0104g(qVar);
            mVar2 = new I(qVar, lVar2);
        } else {
            mVar2 = new B();
            mVar = new C0105h();
        }
        Class<ByteBuffer> cls = ByteBuffer.class;
        Class<Drawable> cls2 = Drawable.class;
        Class<InputStream> cls3 = InputStream.class;
        L0.a aVar3 = aVar2;
        if (i3 >= 28) {
            i2 = i3;
            resources = resources2;
            jVar.a("Animation", new b(new g(5, (Object) c3, (Object) lVar2), 1), cls3, cls2);
            jVar.a("Animation", new b(new g(5, (Object) c3, (Object) lVar2), 0), cls, cls2);
        } else {
            i2 = i3;
            resources = resources2;
        }
        e eVar = new e(applicationContext);
        C0100c cVar4 = new C0100c(lVar2);
        M0.a aVar4 = new M0.a();
        M0.d dVar2 = new M0.d();
        ContentResolver contentResolver = applicationContext.getContentResolver();
        C0064h hVar = new C0064h();
        Context context = applicationContext;
        O0.b bVar = jVar.f4190b;
        bVar.append(cls, hVar);
        bVar.append(cls3, new W(lVar2));
        f fVar2 = jVar.f4191c;
        Class<Drawable> cls4 = cls2;
        Class<Bitmap> cls5 = Bitmap.class;
        fVar2.append("Bitmap", mVar, cls, cls5);
        jVar.a("Bitmap", mVar2, cls3, cls5);
        e eVar2 = eVar;
        String str2 = Build.FINGERPRINT;
        String str3 = "Animation";
        boolean equals = "robolectric".equals(str2);
        String str4 = str2;
        Class<ParcelFileDescriptor> cls6 = ParcelFileDescriptor.class;
        if (!equals) {
            str = "robolectric";
            jVar.a("Bitmap", new D(qVar), cls6, cls5);
        } else {
            str = "robolectric";
        }
        Class<AssetFileDescriptor> cls7 = AssetFileDescriptor.class;
        jVar.a("Bitmap", new X(dVar, new Object()), cls7, cls5);
        fVar2.append("Bitmap", x2, cls6, cls5);
        Y.a aVar5 = Y.a.f856a;
        Class<AssetFileDescriptor> cls8 = cls7;
        O o2 = jVar.f4189a;
        o2.append(cls5, cls5, aVar5);
        Y.a aVar6 = aVar5;
        fVar2.append("Bitmap", new M(), cls5, cls5);
        h hVar2 = jVar.f4192d;
        hVar2.append(cls5, cVar4);
        j jVar2 = jVar;
        Class<Bitmap> cls9 = cls5;
        Resources resources3 = resources;
        Class<BitmapDrawable> cls10 = BitmapDrawable.class;
        fVar2.append("BitmapDrawable", new C0098a(resources3, mVar), cls, cls10);
        fVar2.append("BitmapDrawable", new C0098a(resources3, mVar2), cls3, cls10);
        fVar2.append("BitmapDrawable", new C0098a(resources3, (m) x2), cls6, cls10);
        hVar2.append(cls10, new C0099b(dVar, cVar4));
        L0.a aVar7 = aVar3;
        n nVar = new n(c3, aVar7, lVar2);
        Class<L0.d> cls11 = L0.d.class;
        String str5 = str3;
        fVar2.append(str5, nVar, cls3, cls11);
        fVar2.append(str5, aVar7, cls, cls11);
        hVar2.append(cls11, new L0.e());
        Class<C0749b> cls12 = C0749b.class;
        Y.a aVar8 = aVar6;
        o2.append(cls12, cls12, aVar8);
        Class<Bitmap> cls13 = cls9;
        fVar2.append("Bitmap", new L0.l(dVar), cls12, cls13);
        Class<Uri> cls14 = Uri.class;
        Class<Drawable> cls15 = cls4;
        e eVar3 = eVar2;
        j jVar3 = jVar2;
        jVar3.a("legacy_append", eVar3, cls14, cls15);
        Class<L0.d> cls16 = cls11;
        jVar3.a("legacy_append", new G(eVar3, dVar), cls14, cls13);
        a.C0003a aVar9 = new a.C0003a();
        j jVar4 = jVar3.f4193e;
        jVar4.register(aVar9);
        d dVar3 = dVar;
        Class<File> cls17 = File.class;
        o2.append(cls17, cls, new C0066j.a());
        o2.append(cls17, cls3, new C0076u.c());
        jVar3.a("legacy_append", new K0.a(), cls17, cls17);
        o2.append(cls17, cls6, new C0076u.b());
        o2.append(cls17, cls17, aVar8);
        jVar4.register(new o.a(lVar2));
        if (!str.equals(str4)) {
            jVar4.register(new ParcelFileDescriptorRewinder.a());
        }
        Context context2 = context;
        C0073q qVar2 = new C0073q(context2);
        C0071o oVar = new C0071o(context2);
        Class<BitmapDrawable> cls18 = cls10;
        C0072p pVar = new C0072p(context2);
        Class<Bitmap> cls19 = cls13;
        Class cls20 = Integer.TYPE;
        o2.append(cls20, cls3, qVar2);
        String str6 = "legacy_append";
        Class<Integer> cls21 = Integer.class;
        o2.append(cls21, cls3, qVar2);
        Class<AssetFileDescriptor> cls22 = cls8;
        o2.append(cls20, cls22, oVar);
        o2.append(cls21, cls22, oVar);
        o2.append(cls20, cls15, pVar);
        o2.append(cls21, cls15, pVar);
        o2.append(cls14, cls3, new V(context2));
        o2.append(cls14, cls22, new U(context2));
        T.c cVar5 = new T.c(resources3);
        T.a aVar10 = new T.a(resources3);
        j jVar5 = jVar3;
        T.b bVar2 = new T.b(resources3);
        o2.append(cls21, cls14, cVar5);
        o2.append(cls20, cls14, cVar5);
        o2.append(cls21, cls22, aVar10);
        o2.append(cls20, cls22, aVar10);
        o2.append(cls21, cls3, bVar2);
        o2.append(cls20, cls3, bVar2);
        Class<String> cls23 = String.class;
        o2.append(cls23, cls3, new C0070n.a());
        o2.append(cls14, cls3, new C0070n.a());
        o2.append(cls23, cls3, new X.c());
        o2.append(cls23, cls6, new X.b());
        o2.append(cls23, cls22, new X.a());
        o2.append(cls14, cls3, new C0058b.C0001b(context2.getAssets()));
        o2.append(cls14, cls22, new C0058b.a(context2.getAssets()));
        o2.append(cls14, cls3, new b.a(context2));
        o2.append(cls14, cls3, new c.a(context2));
        int i4 = i2;
        if (i4 >= 29) {
            o2.append(cls14, cls3, new F0.f(context2));
            o2.append(cls14, cls6, new F0.e(context2));
        }
        ContentResolver contentResolver2 = contentResolver;
        o2.append(cls14, cls3, new a0.c(contentResolver2));
        o2.append(cls14, cls6, new a0.b(contentResolver2));
        o2.append(cls14, cls22, new a0.a(contentResolver2));
        o2.append(cls14, cls3, new c0.a());
        o2.append(URL.class, cls3, new j.a());
        o2.append(cls14, cls17, new E.a(context2));
        o2.append(C0081z.class, cls3, new a.C0002a());
        Class<byte[]> cls24 = byte[].class;
        o2.append(cls24, cls, new C0060d.a());
        o2.append(cls24, cls3, new C0060d.b());
        o2.append(cls14, cls14, aVar8);
        o2.append(cls15, cls15, aVar8);
        String str7 = str6;
        j jVar6 = jVar5;
        jVar6.a(str7, new J0.f(), cls15, cls15);
        M0.b bVar3 = new M0.b(resources3);
        M0.g gVar = jVar6.f4194f;
        Class<BitmapDrawable> cls25 = cls18;
        Class<Bitmap> cls26 = cls19;
        gVar.register(cls26, cls25, bVar3);
        M0.a aVar11 = aVar4;
        gVar.register(cls26, cls24, aVar11);
        d dVar4 = dVar3;
        M0.d dVar5 = dVar2;
        gVar.register(cls15, cls24, new M0.c(dVar4, aVar11, dVar5));
        gVar.register(cls16, cls24, dVar5);
        if (i4 >= 23) {
            H0.X x3 = new H0.X(dVar4, new Object());
            jVar6.a(str7, x3, cls, cls26);
            jVar6.a(str7, new C0098a(resources3, (m) x3), cls, cls25);
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            if (aVar != null) {
                aVar.registerComponents(context2, cVar, jVar6);
            }
            return jVar6;
        }
        it.next().getClass();
        throw new ClassCastException();
    }
}
