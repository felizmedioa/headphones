package C;

import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: C.i  reason: case insensitive filesystem */
public class C0046i {

    /* renamed from: b  reason: collision with root package name */
    public static final HashMap f570b;

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f571a = new HashMap();

    static {
        HashMap hashMap = new HashMap();
        f570b = hashMap;
        try {
            hashMap.put("KeyAttribute", C0043f.class.getConstructor(new Class[0]));
            hashMap.put("KeyPosition", C0048k.class.getConstructor(new Class[0]));
            hashMap.put("KeyCycle", C0045h.class.getConstructor(new Class[0]));
            hashMap.put("KeyTimeCycle", C0050m.class.getConstructor(new Class[0]));
            hashMap.put("KeyTrigger", C0052o.class.getConstructor(new Class[0]));
        } catch (NoSuchMethodException e2) {
            Log.e("KeyFrames", "unable to load", e2);
        }
    }

    public C0046i() {
    }

    public void addAllFrames(r rVar) {
        ArrayList arrayList = (ArrayList) this.f571a.get(-1);
        if (arrayList != null) {
            rVar.f666w.addAll(arrayList);
        }
    }

    public void addFrames(r rVar) {
        boolean z2;
        HashMap hashMap = this.f571a;
        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(rVar.f647c));
        if (arrayList != null) {
            rVar.f666w.addAll(arrayList);
        }
        ArrayList arrayList2 = (ArrayList) hashMap.get(-1);
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                C0041d dVar = (C0041d) it.next();
                String str = ((ConstraintLayout.a) rVar.f646b.getLayoutParams()).f2668Y;
                String str2 = dVar.f534c;
                if (str2 == null || str == null) {
                    z2 = false;
                } else {
                    z2 = str.matches(str2);
                }
                if (z2) {
                    rVar.addKey(dVar);
                }
            }
        }
    }

    public void addKey(C0041d dVar) {
        Integer valueOf = Integer.valueOf(dVar.f533b);
        HashMap hashMap = this.f571a;
        if (!hashMap.containsKey(valueOf)) {
            hashMap.put(Integer.valueOf(dVar.f533b), new ArrayList());
        }
        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(dVar.f533b));
        if (arrayList != null) {
            arrayList.add(dVar);
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0046i(android.content.Context r9, org.xmlpull.v1.XmlPullParser r10) {
        /*
            r8 = this;
            java.lang.String r0 = "Error parsing XML resource"
            java.lang.String r1 = "KeyFrames"
            r8.<init>()
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r8.f571a = r2
            int r2 = r10.getEventType()     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            r3 = 0
        L_0x0013:
            r4 = 1
            if (r2 == r4) goto L_0x00f9
            r5 = 3
            r6 = 2
            if (r2 == r6) goto L_0x0032
            if (r2 == r5) goto L_0x001e
            goto L_0x00ec
        L_0x001e:
            java.lang.String r2 = "KeyFrameSet"
            java.lang.String r4 = r10.getName()     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            boolean r2 = r2.equals(r4)     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            if (r2 == 0) goto L_0x00ec
            goto L_0x00f9
        L_0x002c:
            r9 = move-exception
            goto L_0x00f2
        L_0x002f:
            r9 = move-exception
            goto L_0x00f6
        L_0x0032:
            java.lang.String r2 = r10.getName()     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            java.util.HashMap r7 = f570b     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            boolean r7 = r7.containsKey(r2)     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            if (r7 == 0) goto L_0x00c9
            int r3 = r2.hashCode()     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            r7 = 4
            switch(r3) {
                case -300573030: goto L_0x006f;
                case -298435811: goto L_0x0065;
                case 540053991: goto L_0x005b;
                case 1153397896: goto L_0x0051;
                case 1308496505: goto L_0x0047;
                default: goto L_0x0046;
            }     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
        L_0x0046:
            goto L_0x0079
        L_0x0047:
            java.lang.String r3 = "KeyTrigger"
            boolean r3 = r2.equals(r3)     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            if (r3 == 0) goto L_0x0079
            r3 = 4
            goto L_0x007a
        L_0x0051:
            java.lang.String r3 = "KeyPosition"
            boolean r3 = r2.equals(r3)     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            if (r3 == 0) goto L_0x0079
            r3 = 1
            goto L_0x007a
        L_0x005b:
            java.lang.String r3 = "KeyCycle"
            boolean r3 = r2.equals(r3)     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            if (r3 == 0) goto L_0x0079
            r3 = 2
            goto L_0x007a
        L_0x0065:
            java.lang.String r3 = "KeyAttribute"
            boolean r3 = r2.equals(r3)     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            if (r3 == 0) goto L_0x0079
            r3 = 0
            goto L_0x007a
        L_0x006f:
            java.lang.String r3 = "KeyTimeCycle"
            boolean r3 = r2.equals(r3)     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            if (r3 == 0) goto L_0x0079
            r3 = 3
            goto L_0x007a
        L_0x0079:
            r3 = -1
        L_0x007a:
            if (r3 == 0) goto L_0x00b8
            if (r3 == r4) goto L_0x00b2
            if (r3 == r6) goto L_0x00ac
            if (r3 == r5) goto L_0x00a6
            if (r3 != r7) goto L_0x008a
            C.o r2 = new C.o     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            r2.<init>()     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            goto L_0x00bd
        L_0x008a:
            java.lang.NullPointerException r9 = new java.lang.NullPointerException     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            r10.<init>()     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            java.lang.String r3 = "Key "
            r10.append(r3)     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            r10.append(r2)     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            java.lang.String r2 = " not found"
            r10.append(r2)     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            java.lang.String r10 = r10.toString()     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            r9.<init>(r10)     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            throw r9     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
        L_0x00a6:
            C.m r2 = new C.m     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            r2.<init>()     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            goto L_0x00bd
        L_0x00ac:
            C.h r2 = new C.h     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            r2.<init>()     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            goto L_0x00bd
        L_0x00b2:
            C.k r2 = new C.k     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            r2.<init>()     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            goto L_0x00bd
        L_0x00b8:
            C.f r2 = new C.f     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            r2.<init>()     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
        L_0x00bd:
            android.util.AttributeSet r3 = android.util.Xml.asAttributeSet(r10)     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            r2.load(r9, r3)     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            r8.addKey(r2)     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            r3 = r2
            goto L_0x00ec
        L_0x00c9:
            java.lang.String r4 = "CustomAttribute"
            boolean r4 = r2.equalsIgnoreCase(r4)     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            if (r4 == 0) goto L_0x00db
            if (r3 == 0) goto L_0x00ec
            java.util.HashMap r2 = r3.f535d     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            if (r2 == 0) goto L_0x00ec
            D.b.parse(r9, r10, r2)     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            goto L_0x00ec
        L_0x00db:
            java.lang.String r4 = "CustomMethod"
            boolean r2 = r2.equalsIgnoreCase(r4)     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            if (r2 == 0) goto L_0x00ec
            if (r3 == 0) goto L_0x00ec
            java.util.HashMap r2 = r3.f535d     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            if (r2 == 0) goto L_0x00ec
            D.b.parse(r9, r10, r2)     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
        L_0x00ec:
            int r2 = r10.next()     // Catch:{ XmlPullParserException -> 0x002f, IOException -> 0x002c }
            goto L_0x0013
        L_0x00f2:
            android.util.Log.e(r1, r0, r9)
            goto L_0x00f9
        L_0x00f6:
            android.util.Log.e(r1, r0, r9)
        L_0x00f9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: C.C0046i.<init>(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }
}
