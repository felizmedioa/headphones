package r0;

import J.b;
import K.g;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import org.xmlpull.v1.XmlPullParser;

public final class l extends p {
    public void inflate(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
        if (b.d(xmlPullParser, "pathData")) {
            TypedArray h = b.h(resources, theme, attributeSet, C0694a.f6731d);
            String string = h.getString(0);
            if (string != null) {
                this.f6776b = string;
            }
            String string2 = h.getString(1);
            if (string2 != null) {
                this.f6775a = g.c(string2);
            }
            this.f6777c = b.b(h, xmlPullParser, "fillType", 2, 0);
            h.recycle();
        }
    }
}
