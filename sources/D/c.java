package D;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import androidx.constraintlayout.widget.g;
import java.util.ArrayList;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final int f711a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f712b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final int f713c = -1;

    /* renamed from: d  reason: collision with root package name */
    public final g f714d;

    public c(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), h.f745t);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == 0) {
                this.f711a = obtainStyledAttributes.getResourceId(index, this.f711a);
            } else if (index == 1) {
                int resourceId = obtainStyledAttributes.getResourceId(index, this.f713c);
                this.f713c = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    g gVar = new g();
                    this.f714d = gVar;
                    gVar.clone(context, resourceId);
                }
            }
        }
        obtainStyledAttributes.recycle();
    }
}
