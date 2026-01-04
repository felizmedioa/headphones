package b1;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;

public final class h implements b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MaterialButtonToggleGroup f4024a;

    public h(MaterialButtonToggleGroup materialButtonToggleGroup) {
        this.f4024a = materialButtonToggleGroup;
    }

    public void onPressedChanged(MaterialButton materialButton, boolean z2) {
        this.f4024a.invalidate();
    }
}
