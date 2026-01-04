package androidx.lifecycle;

import Q1.l;
import android.view.View;
import com.syrstore.buds3prosamsung.R;

public abstract class c0 {
    public static final void set(View view, C0308x xVar) {
        l.checkNotNullParameter(view, "<this>");
        view.setTag(R.id.view_tree_lifecycle_owner, xVar);
    }
}
