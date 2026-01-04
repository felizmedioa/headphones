package m;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;
import l.C0498c;

public final class r extends FrameLayout implements C0498c {

    /* renamed from: a  reason: collision with root package name */
    public final CollapsibleActionView f5862a;

    public r(View view) {
        super(view.getContext());
        this.f5862a = (CollapsibleActionView) view;
        addView(view);
    }

    public void onActionViewCollapsed() {
        this.f5862a.onActionViewCollapsed();
    }

    public void onActionViewExpanded() {
        this.f5862a.onActionViewExpanded();
    }
}
