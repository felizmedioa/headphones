package m;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

public class i extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final l f5793a;

    /* renamed from: b  reason: collision with root package name */
    public int f5794b = -1;

    /* renamed from: c  reason: collision with root package name */
    public boolean f5795c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f5796d;

    /* renamed from: e  reason: collision with root package name */
    public final LayoutInflater f5797e;

    /* renamed from: f  reason: collision with root package name */
    public final int f5798f;

    public i(l lVar, LayoutInflater layoutInflater, boolean z2, int i2) {
        this.f5796d = z2;
        this.f5797e = layoutInflater;
        this.f5793a = lVar;
        this.f5798f = i2;
        a();
    }

    public final void a() {
        l lVar = this.f5793a;
        p pVar = lVar.f5822x;
        if (pVar != null) {
            lVar.flagActionItems();
            ArrayList arrayList = lVar.f5808j;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (((p) arrayList.get(i2)) == pVar) {
                    this.f5794b = i2;
                    return;
                }
            }
        }
        this.f5794b = -1;
    }

    /* renamed from: b */
    public final p getItem(int i2) {
        ArrayList arrayList;
        boolean z2 = this.f5796d;
        l lVar = this.f5793a;
        if (z2) {
            lVar.flagActionItems();
            arrayList = lVar.f5808j;
        } else {
            arrayList = lVar.i();
        }
        int i3 = this.f5794b;
        if (i3 >= 0 && i2 >= i3) {
            i2++;
        }
        return (p) arrayList.get(i2);
    }

    public final int getCount() {
        ArrayList arrayList;
        boolean z2 = this.f5796d;
        l lVar = this.f5793a;
        if (z2) {
            lVar.flagActionItems();
            arrayList = lVar.f5808j;
        } else {
            arrayList = lVar.i();
        }
        if (this.f5794b < 0) {
            return arrayList.size();
        }
        return arrayList.size() - 1;
    }

    public final long getItemId(int i2) {
        return (long) i2;
    }

    public final View getView(int i2, View view, ViewGroup viewGroup) {
        int i3;
        boolean z2;
        if (view == null) {
            view = this.f5797e.inflate(this.f5798f, viewGroup, false);
        }
        int i4 = getItem(i2).f5835b;
        int i5 = i2 - 1;
        if (i5 >= 0) {
            i3 = getItem(i5).f5835b;
        } else {
            i3 = i4;
        }
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (!this.f5793a.j() || i4 == i3) {
            z2 = false;
        } else {
            z2 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z2);
        C0507A a3 = (C0507A) view;
        if (this.f5795c) {
            listMenuItemView.setForceShowIcon(true);
        }
        a3.initialize(getItem(i2), 0);
        return view;
    }

    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }

    public void setForceShowIcon(boolean z2) {
        this.f5795c = z2;
    }
}
