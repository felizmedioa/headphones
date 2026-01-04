package androidx.activity;

import Q1.l;
import android.view.View;
import com.syrstore.buds3prosamsung.R;

public abstract class F {
    public static final void set(View view, D d3) {
        l.checkNotNullParameter(view, "<this>");
        l.checkNotNullParameter(d3, "onBackPressedDispatcherOwner");
        view.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, d3);
    }
}
