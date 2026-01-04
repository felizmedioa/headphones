package D;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import androidx.constraintlayout.widget.g;

public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final float f715a = Float.NaN;

    /* renamed from: b  reason: collision with root package name */
    public final float f716b = Float.NaN;

    /* renamed from: c  reason: collision with root package name */
    public final float f717c = Float.NaN;

    /* renamed from: d  reason: collision with root package name */
    public final float f718d = Float.NaN;

    /* renamed from: e  reason: collision with root package name */
    public final int f719e = -1;

    /* renamed from: f  reason: collision with root package name */
    public final g f720f;

    public d(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), h.f749x);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == 0) {
                int resourceId = obtainStyledAttributes.getResourceId(index, this.f719e);
                this.f719e = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    g gVar = new g();
                    this.f720f = gVar;
                    gVar.clone(context, resourceId);
                }
            } else if (index == 1) {
                this.f718d = obtainStyledAttributes.getDimension(index, this.f718d);
            } else if (index == 2) {
                this.f716b = obtainStyledAttributes.getDimension(index, this.f716b);
            } else if (index == 3) {
                this.f717c = obtainStyledAttributes.getDimension(index, this.f717c);
            } else if (index == 4) {
                this.f715a = obtainStyledAttributes.getDimension(index, this.f715a);
            } else {
                Log.v("ConstraintLayoutStates", "Unknown tag");
            }
        }
        obtainStyledAttributes.recycle();
    }

    public final boolean a(float f2, float f3) {
        float f4 = this.f715a;
        if (!Float.isNaN(f4) && f2 < f4) {
            return false;
        }
        float f5 = this.f716b;
        if (!Float.isNaN(f5) && f3 < f5) {
            return false;
        }
        float f6 = this.f717c;
        if (!Float.isNaN(f6) && f2 > f6) {
            return false;
        }
        float f7 = this.f718d;
        if (Float.isNaN(f7) || f3 <= f7) {
            return true;
        }
        return false;
    }
}
