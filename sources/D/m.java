package D;

import android.util.SparseArray;
import java.util.ArrayList;

public class m {

    /* renamed from: a  reason: collision with root package name */
    public final int f762a = -1;

    /* renamed from: b  reason: collision with root package name */
    public final SparseArray f763b = new SparseArray();

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public m(android.content.Context r12, org.xmlpull.v1.XmlPullParser r13) {
        /*
            r11 = this;
            r11.<init>()
            r0 = -1
            r11.f762a = r0
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>()
            r11.f763b = r1
            java.lang.String r1 = "Error parsing XML resource"
            java.lang.String r2 = "ConstraintLayoutStates"
            android.util.AttributeSet r3 = android.util.Xml.asAttributeSet(r13)
            int[] r4 = D.h.f746u
            android.content.res.TypedArray r3 = r12.obtainStyledAttributes(r3, r4)
            int r4 = r3.getIndexCount()
            r5 = 0
            r6 = 0
        L_0x0021:
            if (r6 >= r4) goto L_0x0034
            int r7 = r3.getIndex(r6)
            if (r7 != 0) goto L_0x0031
            int r8 = r11.f762a
            int r7 = r3.getResourceId(r7, r8)
            r11.f762a = r7
        L_0x0031:
            int r6 = r6 + 1
            goto L_0x0021
        L_0x0034:
            r3.recycle()
            int r3 = r13.getEventType()     // Catch:{ XmlPullParserException -> 0x0056, IOException -> 0x0054 }
            r4 = 0
        L_0x003c:
            r6 = 1
            if (r3 == r6) goto L_0x00b4
            java.lang.String r7 = "StateSet"
            r8 = 3
            r9 = 2
            if (r3 == r9) goto L_0x0058
            if (r3 == r8) goto L_0x0048
            goto L_0x00a8
        L_0x0048:
            java.lang.String r3 = r13.getName()     // Catch:{ XmlPullParserException -> 0x0056, IOException -> 0x0054 }
            boolean r3 = r7.equals(r3)     // Catch:{ XmlPullParserException -> 0x0056, IOException -> 0x0054 }
            if (r3 == 0) goto L_0x00a8
            goto L_0x00b4
        L_0x0054:
            r12 = move-exception
            goto L_0x00ad
        L_0x0056:
            r12 = move-exception
            goto L_0x00b1
        L_0x0058:
            java.lang.String r3 = r13.getName()     // Catch:{ XmlPullParserException -> 0x0056, IOException -> 0x0054 }
            int r10 = r3.hashCode()     // Catch:{ XmlPullParserException -> 0x0056, IOException -> 0x0054 }
            switch(r10) {
                case 80204913: goto L_0x007f;
                case 1301459538: goto L_0x0075;
                case 1382829617: goto L_0x006e;
                case 1901439077: goto L_0x0064;
                default: goto L_0x0063;
            }     // Catch:{ XmlPullParserException -> 0x0056, IOException -> 0x0054 }
        L_0x0063:
            goto L_0x0089
        L_0x0064:
            java.lang.String r6 = "Variant"
            boolean r3 = r3.equals(r6)     // Catch:{ XmlPullParserException -> 0x0056, IOException -> 0x0054 }
            if (r3 == 0) goto L_0x0089
            r6 = 3
            goto L_0x008a
        L_0x006e:
            boolean r3 = r3.equals(r7)     // Catch:{ XmlPullParserException -> 0x0056, IOException -> 0x0054 }
            if (r3 == 0) goto L_0x0089
            goto L_0x008a
        L_0x0075:
            java.lang.String r6 = "LayoutDescription"
            boolean r3 = r3.equals(r6)     // Catch:{ XmlPullParserException -> 0x0056, IOException -> 0x0054 }
            if (r3 == 0) goto L_0x0089
            r6 = 0
            goto L_0x008a
        L_0x007f:
            java.lang.String r6 = "State"
            boolean r3 = r3.equals(r6)     // Catch:{ XmlPullParserException -> 0x0056, IOException -> 0x0054 }
            if (r3 == 0) goto L_0x0089
            r6 = 2
            goto L_0x008a
        L_0x0089:
            r6 = -1
        L_0x008a:
            if (r6 == r9) goto L_0x009c
            if (r6 == r8) goto L_0x008f
            goto L_0x00a8
        L_0x008f:
            D.l r3 = new D.l     // Catch:{ XmlPullParserException -> 0x0056, IOException -> 0x0054 }
            r3.<init>(r12, r13)     // Catch:{ XmlPullParserException -> 0x0056, IOException -> 0x0054 }
            if (r4 == 0) goto L_0x00a8
            java.util.ArrayList r6 = r4.f755b     // Catch:{ XmlPullParserException -> 0x0056, IOException -> 0x0054 }
            r6.add(r3)     // Catch:{ XmlPullParserException -> 0x0056, IOException -> 0x0054 }
            goto L_0x00a8
        L_0x009c:
            D.k r4 = new D.k     // Catch:{ XmlPullParserException -> 0x0056, IOException -> 0x0054 }
            r4.<init>(r12, r13)     // Catch:{ XmlPullParserException -> 0x0056, IOException -> 0x0054 }
            android.util.SparseArray r3 = r11.f763b     // Catch:{ XmlPullParserException -> 0x0056, IOException -> 0x0054 }
            int r6 = r4.f754a     // Catch:{ XmlPullParserException -> 0x0056, IOException -> 0x0054 }
            r3.put(r6, r4)     // Catch:{ XmlPullParserException -> 0x0056, IOException -> 0x0054 }
        L_0x00a8:
            int r3 = r13.next()     // Catch:{ XmlPullParserException -> 0x0056, IOException -> 0x0054 }
            goto L_0x003c
        L_0x00ad:
            android.util.Log.e(r2, r1, r12)
            goto L_0x00b4
        L_0x00b1:
            android.util.Log.e(r2, r1, r12)
        L_0x00b4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: D.m.<init>(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    public final int a(int i2) {
        k kVar;
        float f2 = (float) -1;
        SparseArray sparseArray = this.f763b;
        int i3 = 0;
        if (-1 == i2) {
            if (i2 == -1) {
                kVar = (k) sparseArray.valueAt(0);
            } else {
                kVar = (k) sparseArray.get(-1);
            }
            if (kVar != null) {
                ArrayList arrayList = kVar.f755b;
                while (true) {
                    ArrayList arrayList2 = kVar.f755b;
                    if (i3 >= arrayList2.size()) {
                        i3 = -1;
                        break;
                    } else if (((l) arrayList2.get(i3)).a(f2, f2)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (-1 != i3) {
                    if (i3 == -1) {
                        return kVar.f756c;
                    }
                    return ((l) arrayList.get(i3)).f761e;
                }
            }
        } else {
            k kVar2 = (k) sparseArray.get(i2);
            if (kVar2 != null) {
                while (true) {
                    ArrayList arrayList3 = kVar2.f755b;
                    if (i3 >= arrayList3.size()) {
                        i3 = -1;
                        break;
                    } else if (((l) arrayList3.get(i3)).a(f2, f2)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i3 == -1) {
                    return kVar2.f756c;
                }
                return ((l) kVar2.f755b.get(i3)).f761e;
            }
        }
        return -1;
    }

    public void setOnConstraintsChanged(f fVar) {
    }
}
