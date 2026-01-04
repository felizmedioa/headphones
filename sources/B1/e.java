package b1;

import S.C0123b;
import T.h;
import T.m;
import android.view.View;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;

public final class e extends C0123b {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ MaterialButtonToggleGroup f4018d;

    public e(MaterialButtonToggleGroup materialButtonToggleGroup) {
        this.f4018d = materialButtonToggleGroup;
    }

    public void onInitializeAccessibilityNodeInfo(View view, h hVar) {
        int i2;
        super.onInitializeAccessibilityNodeInfo(view, hVar);
        int i3 = MaterialButtonToggleGroup.f4503k;
        MaterialButtonToggleGroup materialButtonToggleGroup = this.f4018d;
        if (view instanceof MaterialButton) {
            int i4 = 0;
            i2 = 0;
            while (true) {
                if (i4 >= materialButtonToggleGroup.getChildCount()) {
                    break;
                } else if (materialButtonToggleGroup.getChildAt(i4) == view) {
                    break;
                } else {
                    if ((materialButtonToggleGroup.getChildAt(i4) instanceof MaterialButton) && materialButtonToggleGroup.c(i4)) {
                        i2++;
                    }
                    i4++;
                }
            }
            hVar.setCollectionItemInfo(m.a(((MaterialButton) view).f4499o, 0, 1, i2, 1));
        }
        i2 = -1;
        hVar.setCollectionItemInfo(m.a(((MaterialButton) view).f4499o, 0, 1, i2, 1));
    }
}
