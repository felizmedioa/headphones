package androidx.activity;

import Q1.l;
import android.view.View;
import com.syrstore.buds3prosamsung.R;

public abstract class E {
    public static final void set(View view, p pVar) {
        l.checkNotNullParameter(view, "<this>");
        l.checkNotNullParameter(pVar, "fullyDrawnReporterOwner");
        view.setTag(R.id.report_drawn, pVar);
    }
}
