package a1;

import android.content.res.TypedArray;
import android.view.View;
import com.google.android.material.bottomsheet.e;

/* renamed from: a1.h  reason: case insensitive filesystem */
public final class C0221h implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f2090a;

    public C0221h(e eVar) {
        this.f2090a = eVar;
    }

    public void onClick(View view) {
        e eVar = this.f2090a;
        if (eVar.f4480k && eVar.isShowing()) {
            if (!eVar.f4482m) {
                TypedArray obtainStyledAttributes = eVar.getContext().obtainStyledAttributes(new int[]{16843611});
                eVar.f4481l = obtainStyledAttributes.getBoolean(0, true);
                obtainStyledAttributes.recycle();
                eVar.f4482m = true;
            }
            if (eVar.f4481l) {
                eVar.cancel();
            }
        }
    }
}
