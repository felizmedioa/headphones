package n;

import android.view.View;
import android.widget.AdapterView;

public final class O0 implements AdapterView.OnItemSelectedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ W0 f6025a;

    public O0(W0 w02) {
        this.f6025a = w02;
    }

    public void onItemSelected(AdapterView<?> adapterView, View view, int i2, long j2) {
        G0 g02;
        if (i2 != -1 && (g02 = this.f6025a.f6070c) != null) {
            g02.setListSelectionHidden(false);
        }
    }

    public void onNothingSelected(AdapterView<?> adapterView) {
    }
}
