package D;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.g;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final ConstraintLayout f721a;

    /* renamed from: b  reason: collision with root package name */
    public int f722b = -1;

    /* renamed from: c  reason: collision with root package name */
    public int f723c = -1;

    /* renamed from: d  reason: collision with root package name */
    public final SparseArray f724d = new SparseArray();

    /* renamed from: e  reason: collision with root package name */
    public final SparseArray f725e = new SparseArray();

    /* renamed from: f  reason: collision with root package name */
    public f f726f;

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public e(android.content.Context r11, androidx.constraintlayout.widget.ConstraintLayout r12, int r13) {
        /*
            r10 = this;
            r10.<init>()
            r0 = -1
            r10.f722b = r0
            r10.f723c = r0
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>()
            r10.f724d = r1
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>()
            r10.f725e = r1
            r1 = 0
            r10.f726f = r1
            r10.f721a = r12
            java.lang.String r12 = "Error parsing resource: "
            java.lang.String r2 = "ConstraintLayoutStates"
            android.content.res.Resources r3 = r11.getResources()
            android.content.res.XmlResourceParser r3 = r3.getXml(r13)
            int r4 = r3.getEventType()     // Catch:{ XmlPullParserException -> 0x004d, IOException -> 0x004b }
        L_0x002b:
            r5 = 1
            if (r4 == r5) goto L_0x00bf
            r6 = 2
            if (r4 == r6) goto L_0x0033
            goto L_0x009b
        L_0x0033:
            java.lang.String r4 = r3.getName()     // Catch:{ XmlPullParserException -> 0x004d, IOException -> 0x004b }
            int r7 = r4.hashCode()     // Catch:{ XmlPullParserException -> 0x004d, IOException -> 0x004b }
            r8 = 4
            r9 = 3
            switch(r7) {
                case -1349929691: goto L_0x006c;
                case 80204913: goto L_0x0062;
                case 1382829617: goto L_0x0059;
                case 1657696882: goto L_0x004f;
                case 1901439077: goto L_0x0041;
                default: goto L_0x0040;
            }     // Catch:{ XmlPullParserException -> 0x004d, IOException -> 0x004b }
        L_0x0040:
            goto L_0x0076
        L_0x0041:
            java.lang.String r5 = "Variant"
            boolean r4 = r4.equals(r5)     // Catch:{ XmlPullParserException -> 0x004d, IOException -> 0x004b }
            if (r4 == 0) goto L_0x0076
            r5 = 3
            goto L_0x0077
        L_0x004b:
            r11 = move-exception
            goto L_0x00a0
        L_0x004d:
            r11 = move-exception
            goto L_0x00b0
        L_0x004f:
            java.lang.String r5 = "layoutDescription"
            boolean r4 = r4.equals(r5)     // Catch:{ XmlPullParserException -> 0x004d, IOException -> 0x004b }
            if (r4 == 0) goto L_0x0076
            r5 = 0
            goto L_0x0077
        L_0x0059:
            java.lang.String r7 = "StateSet"
            boolean r4 = r4.equals(r7)     // Catch:{ XmlPullParserException -> 0x004d, IOException -> 0x004b }
            if (r4 == 0) goto L_0x0076
            goto L_0x0077
        L_0x0062:
            java.lang.String r5 = "State"
            boolean r4 = r4.equals(r5)     // Catch:{ XmlPullParserException -> 0x004d, IOException -> 0x004b }
            if (r4 == 0) goto L_0x0076
            r5 = 2
            goto L_0x0077
        L_0x006c:
            java.lang.String r5 = "ConstraintSet"
            boolean r4 = r4.equals(r5)     // Catch:{ XmlPullParserException -> 0x004d, IOException -> 0x004b }
            if (r4 == 0) goto L_0x0076
            r5 = 4
            goto L_0x0077
        L_0x0076:
            r5 = -1
        L_0x0077:
            if (r5 == r6) goto L_0x008f
            if (r5 == r9) goto L_0x0082
            if (r5 == r8) goto L_0x007e
            goto L_0x009b
        L_0x007e:
            r10.a(r11, r3)     // Catch:{ XmlPullParserException -> 0x004d, IOException -> 0x004b }
            goto L_0x009b
        L_0x0082:
            D.d r4 = new D.d     // Catch:{ XmlPullParserException -> 0x004d, IOException -> 0x004b }
            r4.<init>(r11, r3)     // Catch:{ XmlPullParserException -> 0x004d, IOException -> 0x004b }
            if (r1 == 0) goto L_0x009b
            java.util.ArrayList r5 = r1.f712b     // Catch:{ XmlPullParserException -> 0x004d, IOException -> 0x004b }
            r5.add(r4)     // Catch:{ XmlPullParserException -> 0x004d, IOException -> 0x004b }
            goto L_0x009b
        L_0x008f:
            D.c r1 = new D.c     // Catch:{ XmlPullParserException -> 0x004d, IOException -> 0x004b }
            r1.<init>(r11, r3)     // Catch:{ XmlPullParserException -> 0x004d, IOException -> 0x004b }
            android.util.SparseArray r4 = r10.f724d     // Catch:{ XmlPullParserException -> 0x004d, IOException -> 0x004b }
            int r5 = r1.f711a     // Catch:{ XmlPullParserException -> 0x004d, IOException -> 0x004b }
            r4.put(r5, r1)     // Catch:{ XmlPullParserException -> 0x004d, IOException -> 0x004b }
        L_0x009b:
            int r4 = r3.next()     // Catch:{ XmlPullParserException -> 0x004d, IOException -> 0x004b }
            goto L_0x002b
        L_0x00a0:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r12)
            r0.append(r13)
            java.lang.String r12 = r0.toString()
            android.util.Log.e(r2, r12, r11)
            goto L_0x00bf
        L_0x00b0:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r12)
            r0.append(r13)
            java.lang.String r12 = r0.toString()
            android.util.Log.e(r2, r12, r11)
        L_0x00bf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: D.e.<init>(android.content.Context, androidx.constraintlayout.widget.ConstraintLayout, int):void");
    }

    public final void a(Context context, XmlResourceParser xmlResourceParser) {
        int i2;
        g gVar = new g();
        int attributeCount = xmlResourceParser.getAttributeCount();
        int i3 = 0;
        while (i3 < attributeCount) {
            String attributeName = xmlResourceParser.getAttributeName(i3);
            String attributeValue = xmlResourceParser.getAttributeValue(i3);
            if (attributeName == null || attributeValue == null || !"id".equals(attributeName)) {
                i3++;
            } else {
                if (attributeValue.contains("/")) {
                    i2 = context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName());
                } else {
                    i2 = -1;
                }
                if (i2 == -1) {
                    if (attributeValue.length() > 1) {
                        i2 = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                gVar.load(context, (XmlPullParser) xmlResourceParser);
                this.f725e.put(i2, gVar);
                return;
            }
        }
    }

    public void setOnConstraintsChanged(f fVar) {
        this.f726f = fVar;
    }

    public void updateConstraints(int i2, float f2, float f3) {
        g gVar;
        int i3;
        c cVar;
        g gVar2;
        int i4;
        int i5 = this.f722b;
        SparseArray sparseArray = this.f724d;
        int i6 = 0;
        ConstraintLayout constraintLayout = this.f721a;
        if (i5 == i2) {
            if (i2 == -1) {
                cVar = (c) sparseArray.valueAt(0);
            } else {
                cVar = (c) sparseArray.get(i5);
            }
            int i7 = this.f723c;
            if (i7 == -1 || !((d) cVar.f712b.get(i7)).a(f2, f3)) {
                while (true) {
                    ArrayList arrayList = cVar.f712b;
                    if (i6 >= arrayList.size()) {
                        i6 = -1;
                        break;
                    } else if (((d) arrayList.get(i6)).a(f2, f3)) {
                        break;
                    } else {
                        i6++;
                    }
                }
                if (this.f723c != i6) {
                    ArrayList arrayList2 = cVar.f712b;
                    if (i6 == -1) {
                        gVar2 = null;
                    } else {
                        gVar2 = ((d) arrayList2.get(i6)).f720f;
                    }
                    if (i6 == -1) {
                        i4 = cVar.f713c;
                    } else {
                        i4 = ((d) arrayList2.get(i6)).f719e;
                    }
                    if (gVar2 != null) {
                        this.f723c = i6;
                        f fVar = this.f726f;
                        if (fVar != null) {
                            fVar.preLayoutChange(-1, i4);
                        }
                        gVar2.applyTo(constraintLayout);
                        f fVar2 = this.f726f;
                        if (fVar2 != null) {
                            fVar2.postLayoutChange(-1, i4);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        this.f722b = i2;
        c cVar2 = (c) sparseArray.get(i2);
        while (true) {
            ArrayList arrayList3 = cVar2.f712b;
            if (i6 >= arrayList3.size()) {
                i6 = -1;
                break;
            } else if (((d) arrayList3.get(i6)).a(f2, f3)) {
                break;
            } else {
                i6++;
            }
        }
        ArrayList arrayList4 = cVar2.f712b;
        if (i6 == -1) {
            gVar = cVar2.f714d;
        } else {
            gVar = ((d) arrayList4.get(i6)).f720f;
        }
        if (i6 == -1) {
            i3 = cVar2.f713c;
        } else {
            i3 = ((d) arrayList4.get(i6)).f719e;
        }
        if (gVar == null) {
            Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i2 + ", dim =" + f2 + ", " + f3);
            return;
        }
        this.f723c = i6;
        f fVar3 = this.f726f;
        if (fVar3 != null) {
            fVar3.preLayoutChange(i2, i3);
        }
        gVar.applyTo(constraintLayout);
        f fVar4 = this.f726f;
        if (fVar4 != null) {
            fVar4.postLayoutChange(i2, i3);
        }
    }
}
