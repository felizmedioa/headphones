package d;

import G1.m;
import G1.p;
import G1.t;
import G1.u;
import Q1.g;
import Q1.l;
import android.content.Context;
import android.content.Intent;
import d.C0383a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* renamed from: d.b  reason: case insensitive filesystem */
public final class C0384b extends C0383a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f4974a = new a((g) null);

    /* renamed from: d.b$a */
    public static final class a {
        public a(g gVar) {
        }
    }

    public final Intent a(Context context, Object obj) {
        String[] strArr = (String[]) obj;
        l.checkNotNullParameter(context, "context");
        l.checkNotNullParameter(strArr, "input");
        f4974a.getClass();
        l.checkNotNullParameter(strArr, "input");
        Intent putExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
        l.checkNotNullExpressionValue(putExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
        return putExtra;
    }

    public final C0383a.C0013a b(Context context, Object obj) {
        String[] strArr = (String[]) obj;
        l.checkNotNullParameter(context, "context");
        l.checkNotNullParameter(strArr, "input");
        if (strArr.length == 0) {
            u.b();
            return new C0383a.C0013a(p.f968a);
        }
        for (String a3 : strArr) {
            if (I.g.a(context, a3) != 0) {
                return null;
            }
        }
        int a4 = t.a(strArr.length);
        if (a4 < 16) {
            a4 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(a4);
        for (String gVar : strArr) {
            F1.g gVar2 = new F1.g(gVar, Boolean.TRUE);
            linkedHashMap.put(gVar2.f934a, gVar2.f935b);
        }
        return new C0383a.C0013a(linkedHashMap);
    }

    public final Object c(int i2, Intent intent) {
        boolean z2;
        p pVar = p.f968a;
        if (i2 != -1) {
            u.b();
            return pVar;
        } else if (intent == null) {
            u.b();
            return pVar;
        } else {
            String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
            if (intArrayExtra == null || stringArrayExtra == null) {
                u.b();
                return pVar;
            }
            ArrayList arrayList = new ArrayList(intArrayExtra.length);
            for (int i3 : intArrayExtra) {
                if (i3 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                arrayList.add(Boolean.valueOf(z2));
            }
            l.checkNotNullParameter(stringArrayExtra, "<this>");
            ArrayList arrayList2 = new ArrayList();
            l.checkNotNullParameter(stringArrayExtra, "<this>");
            l.checkNotNullParameter(arrayList2, "destination");
            for (String str : stringArrayExtra) {
                if (str != null) {
                    arrayList2.add(str);
                }
            }
            l.checkNotNullParameter(arrayList2, "<this>");
            l.checkNotNullParameter(arrayList, "other");
            Iterator it = arrayList2.iterator();
            Iterator it2 = arrayList.iterator();
            ArrayList arrayList3 = new ArrayList(Math.min(m.a(arrayList2), m.a(arrayList)));
            while (it.hasNext() && it2.hasNext()) {
                arrayList3.add(new F1.g(it.next(), it2.next()));
            }
            return u.c(arrayList3);
        }
    }
}
