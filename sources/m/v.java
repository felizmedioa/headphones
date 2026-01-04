package m;

import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;

public abstract class v implements D, z, AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public Rect f5869a;

    public static int h(ListAdapter listAdapter, Context context, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        FrameLayout frameLayout = null;
        View view = null;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < count; i5++) {
            int itemViewType = listAdapter.getItemViewType(i5);
            if (itemViewType != i4) {
                view = null;
                i4 = itemViewType;
            }
            if (frameLayout == null) {
                frameLayout = new FrameLayout(context);
            }
            view = listAdapter.getView(i5, view, frameLayout);
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i2) {
                return i2;
            }
            if (measuredWidth > i3) {
                i3 = measuredWidth;
            }
        }
        return i3;
    }

    public static boolean i(l lVar) {
        int size = lVar.f5805f.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = lVar.getItem(i2);
            if (item.isVisible() && item.getIcon() != null) {
                return true;
            }
        }
        return false;
    }

    public abstract void addMenu(l lVar);

    public final boolean b(p pVar) {
        return false;
    }

    public abstract /* synthetic */ void dismiss();

    public final boolean g(p pVar) {
        return false;
    }

    public final int getId() {
        return 0;
    }

    public abstract /* synthetic */ void onCloseMenu(l lVar, boolean z2);

    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        i iVar;
        int i3;
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        if (listAdapter instanceof HeaderViewListAdapter) {
            iVar = (i) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter();
        } else {
            iVar = (i) listAdapter;
        }
        l lVar = iVar.f5793a;
        MenuItem menuItem = (MenuItem) listAdapter.getItem(i2);
        if (!(this instanceof C0515g)) {
            i3 = 0;
        } else {
            i3 = 4;
        }
        lVar.m(menuItem, this, i3);
    }

    public abstract /* synthetic */ void onRestoreInstanceState(Parcelable parcelable);

    public abstract void setAnchorView(View view);

    public abstract /* synthetic */ void setCallback(y yVar);

    public void setEpicenterBounds(Rect rect) {
        this.f5869a = rect;
    }

    public abstract void setForceShowIcon(boolean z2);

    public abstract void setGravity(int i2);

    public abstract void setHorizontalOffset(int i2);

    public abstract void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener);

    public abstract void setShowTitle(boolean z2);

    public abstract void setVerticalOffset(int i2);

    public abstract /* synthetic */ void show();

    public abstract /* synthetic */ void updateMenuView(boolean z2);

    public void initForMenu(Context context, l lVar) {
    }
}
