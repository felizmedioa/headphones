package A1;

import android.widget.AutoCompleteTextView;

/* renamed from: A1.n  reason: case insensitive filesystem */
public final /* synthetic */ class C0029n implements AutoCompleteTextView.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q f157a;

    public /* synthetic */ C0029n(q qVar) {
        this.f157a = qVar;
    }

    public final void onDismiss() {
        q qVar = this.f157a;
        qVar.f168m = true;
        qVar.f170o = System.currentTimeMillis();
        qVar.p(false);
    }
}
