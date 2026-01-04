package androidx.lifecycle;

import Q1.l;
import android.view.View;
import com.syrstore.buds3prosamsung.R;

public abstract class d0 {
    public static final void set(View view, b0 b0Var) {
        l.checkNotNullParameter(view, "<this>");
        view.setTag(R.id.view_tree_view_model_store_owner, b0Var);
    }
}
