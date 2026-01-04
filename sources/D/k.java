package D;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Xml;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;

public final class k {

    /* renamed from: a  reason: collision with root package name */
    public final int f754a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f755b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final int f756c = -1;

    public k(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), h.f745t);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == 0) {
                this.f754a = obtainStyledAttributes.getResourceId(index, this.f754a);
            } else if (index == 1) {
                int resourceId = obtainStyledAttributes.getResourceId(index, this.f756c);
                this.f756c = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                "layout".equals(resourceTypeName);
            }
        }
        obtainStyledAttributes.recycle();
    }
}
