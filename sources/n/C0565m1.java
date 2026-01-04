package n;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import com.syrstore.buds3prosamsung.R;

/* renamed from: n.m1  reason: case insensitive filesystem */
public final class C0565m1 implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchView f6175a;

    public C0565m1(SearchView searchView) {
        this.f6175a = searchView;
    }

    public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10;
        SearchView searchView = this.f6175a;
        View view2 = searchView.f2431x;
        boolean z2 = true;
        if (view2.getWidth() > 1) {
            Resources resources = searchView.getContext().getResources();
            int paddingLeft = searchView.f2425r.getPaddingLeft();
            Rect rect = new Rect();
            boolean z3 = R1.f6030a;
            int i11 = 0;
            if (searchView.getLayoutDirection() != 1) {
                z2 = false;
            }
            if (searchView.f2407M) {
                i11 = resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width);
            }
            SearchView.SearchAutoComplete searchAutoComplete = searchView.f2423p;
            searchAutoComplete.getDropDownBackground().getPadding(rect);
            if (z2) {
                i10 = -rect.left;
            } else {
                i10 = paddingLeft - (rect.left + i11);
            }
            searchAutoComplete.setDropDownHorizontalOffset(i10);
            searchAutoComplete.setDropDownWidth((((view2.getWidth() + rect.left) + rect.right) + i11) - paddingLeft);
        }
    }
}
