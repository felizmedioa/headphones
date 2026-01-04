package Z;

import android.database.DataSetObserver;

public final class b extends DataSetObserver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f2027a;

    public b(c cVar) {
        this.f2027a = cVar;
    }

    public void onChanged() {
        c cVar = this.f2027a;
        cVar.f2028a = true;
        cVar.notifyDataSetChanged();
    }

    public void onInvalidated() {
        c cVar = this.f2027a;
        cVar.f2028a = false;
        cVar.notifyDataSetInvalidated();
    }
}
