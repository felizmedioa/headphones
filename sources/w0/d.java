package W0;

import android.util.Property;
import android.view.ViewGroup;
import com.syrstore.buds3prosamsung.R;

public final class d extends Property {

    /* renamed from: a  reason: collision with root package name */
    public static final d f1809a = new Property(Float.class, "childrenAlpha");

    public final Object get(Object obj) {
        Float f2 = (Float) ((ViewGroup) obj).getTag(R.id.mtrl_internal_children_alpha_tag);
        if (f2 != null) {
            return f2;
        }
        return Float.valueOf(1.0f);
    }

    public void set(ViewGroup viewGroup, Float f2) {
        float floatValue = f2.floatValue();
        viewGroup.setTag(R.id.mtrl_internal_children_alpha_tag, f2);
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            viewGroup.getChildAt(i2).setAlpha(floatValue);
        }
    }
}
