package n;

import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.Menu;
import android.view.View;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.SpinnerAdapter;
import androidx.appcompat.widget.g;
import m.j;
import m.y;

/* renamed from: n.w0  reason: case insensitive filesystem */
public interface C0589w0 {
    void animateToVisibility(int i2);

    void collapseActionView();

    void dismissPopupMenus();

    void initIndeterminateProgress();

    void initProgress();

    void restoreHierarchyState(SparseArray<Parcelable> sparseArray);

    void saveHierarchyState(SparseArray<Parcelable> sparseArray);

    void setBackgroundDrawable(Drawable drawable);

    void setCollapsible(boolean z2);

    void setCustomView(View view);

    void setDefaultNavigationContentDescription(int i2);

    void setDefaultNavigationIcon(Drawable drawable);

    void setDisplayOptions(int i2);

    void setDropdownParams(SpinnerAdapter spinnerAdapter, AdapterView.OnItemSelectedListener onItemSelectedListener);

    void setDropdownSelectedPosition(int i2);

    void setEmbeddedTabView(g gVar);

    void setHomeButtonEnabled(boolean z2);

    void setIcon(int i2);

    void setIcon(Drawable drawable);

    void setLogo(int i2);

    void setLogo(Drawable drawable);

    void setMenu(Menu menu, y yVar);

    void setMenuCallbacks(y yVar, j jVar);

    void setMenuPrepared();

    void setNavigationContentDescription(int i2);

    void setNavigationContentDescription(CharSequence charSequence);

    void setNavigationIcon(int i2);

    void setNavigationIcon(Drawable drawable);

    void setNavigationMode(int i2);

    void setSubtitle(CharSequence charSequence);

    void setTitle(CharSequence charSequence);

    void setVisibility(int i2);

    void setWindowCallback(Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);
}
