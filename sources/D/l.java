package D;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.Xml;
import org.xmlpull.v1.XmlPullParser;

public final class l {

    /* renamed from: a  reason: collision with root package name */
    public final float f757a = Float.NaN;

    /* renamed from: b  reason: collision with root package name */
    public final float f758b = Float.NaN;

    /* renamed from: c  reason: collision with root package name */
    public final float f759c = Float.NaN;

    /* renamed from: d  reason: collision with root package name */
    public final float f760d = Float.NaN;

    /* renamed from: e  reason: collision with root package name */
    public final int f761e = -1;

    public l(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), h.f749x);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == 0) {
                int resourceId = obtainStyledAttributes.getResourceId(index, this.f761e);
                this.f761e = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                "layout".equals(resourceTypeName);
            } else if (index == 1) {
                this.f760d = obtainStyledAttributes.getDimension(index, this.f760d);
            } else if (index == 2) {
                this.f758b = obtainStyledAttributes.getDimension(index, this.f758b);
            } else if (index == 3) {
                this.f759c = obtainStyledAttributes.getDimension(index, this.f759c);
            } else if (index == 4) {
                this.f757a = obtainStyledAttributes.getDimension(index, this.f757a);
            } else {
                Log.v("ConstraintLayoutStates", "Unknown tag");
            }
        }
        obtainStyledAttributes.recycle();
    }

    public final boolean a(float f2, float f3) {
        float f4 = this.f757a;
        if (!Float.isNaN(f4) && f2 < f4) {
            return false;
        }
        float f5 = this.f758b;
        if (!Float.isNaN(f5) && f3 < f5) {
            return false;
        }
        float f6 = this.f759c;
        if (!Float.isNaN(f6) && f2 > f6) {
            return false;
        }
        float f7 = this.f760d;
        if (Float.isNaN(f7) || f3 <= f7) {
            return true;
        }
        return false;
    }
}
