package androidx.appcompat.widget;

import android.view.View;
import androidx.appcompat.widget.g;

public final class f implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f2580a;

    public f(g gVar) {
        this.f2580a = gVar;
    }

    public void onClick(View view) {
        boolean z2;
        ((g.a) view).f2592a.select();
        g gVar = this.f2580a;
        int childCount = gVar.f2584c.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = gVar.f2584c.getChildAt(i2);
            if (childAt == view) {
                z2 = true;
            } else {
                z2 = false;
            }
            childAt.setSelected(z2);
        }
    }
}
