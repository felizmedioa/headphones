package androidx.appcompat.widget;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.widget.g;
import g.C0427a;

public final class e extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f2579a;

    public e(g gVar) {
        this.f2579a = gVar;
    }

    public final int getCount() {
        return this.f2579a.f2584c.getChildCount();
    }

    public final Object getItem(int i2) {
        return ((g.a) this.f2579a.f2584c.getChildAt(i2)).f2592a;
    }

    public final long getItemId(int i2) {
        return (long) i2;
    }

    public final View getView(int i2, View view, ViewGroup viewGroup) {
        if (view == null) {
            return this.f2579a.a((C0427a.b) getItem(i2), true);
        }
        ((g.a) view).bindTab((C0427a.b) getItem(i2));
        return view;
    }
}
