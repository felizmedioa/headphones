package f1;

import android.widget.CompoundButton;
import com.google.android.material.chip.Chip;
import o1.C0613a;
import o1.C0626n;

/* renamed from: f1.a  reason: case insensitive filesystem */
public final /* synthetic */ class C0414a implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Chip f5182a;

    public /* synthetic */ C0414a(Chip chip) {
        this.f5182a = chip;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
        Chip chip = this.f5182a;
        C0626n nVar = chip.f4535j;
        if (nVar != null) {
            ((C0613a) nVar).onCheckedChanged((Object) chip, z2);
        }
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = chip.f4534i;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(compoundButton, z2);
        }
    }
}
