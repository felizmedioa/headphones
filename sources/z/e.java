package Z;

import android.database.Cursor;
import android.widget.Filter;

public final class e extends Filter {

    /* renamed from: a  reason: collision with root package name */
    public c f2036a;

    public final CharSequence convertResultToString(Object obj) {
        return this.f2036a.a((Cursor) obj);
    }

    public final Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor b3 = this.f2036a.b(charSequence);
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (b3 != null) {
            filterResults.count = b3.getCount();
            filterResults.values = b3;
            return filterResults;
        }
        filterResults.count = 0;
        filterResults.values = null;
        return filterResults;
    }

    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        c cVar = this.f2036a;
        Cursor cursor = cVar.f2030c;
        Object obj = filterResults.values;
        if (obj != null && obj != cursor) {
            cVar.changeCursor((Cursor) obj);
        }
    }
}
