package S;

import android.content.ClipData;
import android.view.ContentInfo;

/* renamed from: S.f  reason: case insensitive filesystem */
public abstract /* synthetic */ class C0131f {
    public static /* synthetic */ ContentInfo.Builder g(ClipData clipData, int i2) {
        return new ContentInfo.Builder(clipData, i2);
    }

    public static /* synthetic */ ContentInfo.Builder h(ContentInfo contentInfo) {
        return new ContentInfo.Builder(contentInfo);
    }

    public static /* bridge */ /* synthetic */ ContentInfo j(Object obj) {
        return (ContentInfo) obj;
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: MethodInlineVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.visitors.MethodInlineVisitor.inlineMth(MethodInlineVisitor.java:57)
        	at jadx.core.dex.visitors.MethodInlineVisitor.visit(MethodInlineVisitor.java:47)
        */
    public static /* synthetic */ void m() {
        /*
            android.view.ContentInfo$Builder r0 = new android.view.ContentInfo$Builder
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: S.C0131f.m():void");
    }
}
