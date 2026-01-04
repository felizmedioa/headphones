package m;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ExpandedMenuView;
import java.util.ArrayList;

/* renamed from: m.h  reason: case insensitive filesystem */
public class C0516h implements z, AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public Context f5782a;

    /* renamed from: b  reason: collision with root package name */
    public LayoutInflater f5783b;

    /* renamed from: c  reason: collision with root package name */
    public l f5784c;

    /* renamed from: d  reason: collision with root package name */
    public ExpandedMenuView f5785d;

    /* renamed from: e  reason: collision with root package name */
    public int f5786e;

    /* renamed from: f  reason: collision with root package name */
    public final int f5787f;

    /* renamed from: g  reason: collision with root package name */
    public final int f5788g;
    public y h;

    /* renamed from: i  reason: collision with root package name */
    public a f5789i;

    /* renamed from: j  reason: collision with root package name */
    public int f5790j;

    /* renamed from: m.h$a */
    public class a extends BaseAdapter {

        /* renamed from: a  reason: collision with root package name */
        public int f5791a = -1;

        public a() {
            a();
        }

        public final void a() {
            l lVar = C0516h.this.f5784c;
            p pVar = lVar.f5822x;
            if (pVar != null) {
                lVar.flagActionItems();
                ArrayList arrayList = lVar.f5808j;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    if (((p) arrayList.get(i2)) == pVar) {
                        this.f5791a = i2;
                        return;
                    }
                }
            }
            this.f5791a = -1;
        }

        /* renamed from: b */
        public final p getItem(int i2) {
            C0516h hVar = C0516h.this;
            l lVar = hVar.f5784c;
            lVar.flagActionItems();
            ArrayList arrayList = lVar.f5808j;
            int i3 = i2 + hVar.f5786e;
            int i4 = this.f5791a;
            if (i4 >= 0 && i3 >= i4) {
                i3++;
            }
            return (p) arrayList.get(i3);
        }

        public final int getCount() {
            C0516h hVar = C0516h.this;
            l lVar = hVar.f5784c;
            lVar.flagActionItems();
            int size = lVar.f5808j.size() - hVar.f5786e;
            if (this.f5791a < 0) {
                return size;
            }
            return size - 1;
        }

        public final long getItemId(int i2) {
            return (long) i2;
        }

        public final View getView(int i2, View view, ViewGroup viewGroup) {
            if (view == null) {
                C0516h hVar = C0516h.this;
                view = hVar.f5783b.inflate(hVar.f5788g, viewGroup, false);
            }
            ((C0507A) view).initialize(getItem(i2), 0);
            return view;
        }

        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public C0516h(Context context, int i2) {
        this(i2, 0);
        this.f5782a = context;
        this.f5783b = LayoutInflater.from(context);
    }

    public final boolean b(p pVar) {
        return false;
    }

    public final boolean c() {
        return false;
    }

    public final Parcelable d() {
        if (this.f5785d == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        saveHierarchyState(bundle);
        return bundle;
    }

    public final boolean e(H h2) {
        if (!h2.hasVisibleItems()) {
            return false;
        }
        new m(h2).show((IBinder) null);
        y yVar = this.h;
        if (yVar == null) {
            return true;
        }
        yVar.a(h2);
        return true;
    }

    public final boolean g(p pVar) {
        return false;
    }

    public final int getId() {
        return this.f5790j;
    }

    public void initForMenu(Context context, l lVar) {
        int i2 = this.f5787f;
        if (i2 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i2);
            this.f5782a = contextThemeWrapper;
            this.f5783b = LayoutInflater.from(contextThemeWrapper);
        } else if (this.f5782a != null) {
            this.f5782a = context;
            if (this.f5783b == null) {
                this.f5783b = LayoutInflater.from(context);
            }
        }
        this.f5784c = lVar;
        a aVar = this.f5789i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    public void onCloseMenu(l lVar, boolean z2) {
        y yVar = this.h;
        if (yVar != null) {
            yVar.onCloseMenu(lVar, z2);
        }
    }

    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        this.f5784c.m(this.f5789i.getItem(i2), this, 0);
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        restoreHierarchyState((Bundle) parcelable);
    }

    public void restoreHierarchyState(Bundle bundle) {
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f5785d.restoreHierarchyState(sparseParcelableArray);
        }
    }

    public void saveHierarchyState(Bundle bundle) {
        SparseArray sparseArray = new SparseArray();
        ExpandedMenuView expandedMenuView = this.f5785d;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
    }

    public void setCallback(y yVar) {
        this.h = yVar;
    }

    public void setId(int i2) {
        this.f5790j = i2;
    }

    public void setItemIndexOffset(int i2) {
        this.f5786e = i2;
        if (this.f5785d != null) {
            updateMenuView(false);
        }
    }

    public void updateMenuView(boolean z2) {
        a aVar = this.f5789i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    public C0516h(int i2, int i3) {
        this.f5788g = i2;
        this.f5787f = i3;
    }
}
