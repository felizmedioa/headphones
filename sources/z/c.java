package Z;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.FilterQueryProvider;
import android.widget.Filterable;
import n.t1;

public abstract class c extends BaseAdapter implements Filterable, d {

    /* renamed from: a  reason: collision with root package name */
    public boolean f2028a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f2029b;

    /* renamed from: c  reason: collision with root package name */
    public Cursor f2030c;

    /* renamed from: d  reason: collision with root package name */
    public Context f2031d;

    /* renamed from: e  reason: collision with root package name */
    public int f2032e;

    /* renamed from: f  reason: collision with root package name */
    public a f2033f;

    /* renamed from: g  reason: collision with root package name */
    public b f2034g;
    public e h;

    /* renamed from: i  reason: collision with root package name */
    public FilterQueryProvider f2035i;

    @Deprecated
    public c(Context context, Cursor cursor) {
        c(context, cursor, 1);
    }

    public String a(Cursor cursor) {
        if (cursor == null) {
            return "";
        }
        return cursor.toString();
    }

    public Cursor b(CharSequence charSequence) {
        FilterQueryProvider filterQueryProvider = this.f2035i;
        if (filterQueryProvider != null) {
            return filterQueryProvider.runQuery(charSequence);
        }
        return this.f2030c;
    }

    public abstract void bindView(View view, Context context, Cursor cursor);

    public final void c(Context context, Cursor cursor, int i2) {
        int i3;
        boolean z2 = true;
        if ((i2 & 1) == 1) {
            i2 |= 2;
            this.f2029b = true;
        } else {
            this.f2029b = false;
        }
        if (cursor == null) {
            z2 = false;
        }
        this.f2030c = cursor;
        this.f2028a = z2;
        this.f2031d = context;
        if (z2) {
            i3 = cursor.getColumnIndexOrThrow("_id");
        } else {
            i3 = -1;
        }
        this.f2032e = i3;
        if ((i2 & 2) == 2) {
            this.f2033f = new a(this);
            this.f2034g = new b(this);
        } else {
            this.f2033f = null;
            this.f2034g = null;
        }
        if (z2) {
            a aVar = this.f2033f;
            if (aVar != null) {
                cursor.registerContentObserver(aVar);
            }
            b bVar = this.f2034g;
            if (bVar != null) {
                cursor.registerDataSetObserver(bVar);
            }
        }
    }

    public void changeCursor(Cursor cursor) {
        Cursor cursor2 = this.f2030c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                a aVar = this.f2033f;
                if (aVar != null) {
                    cursor2.unregisterContentObserver(aVar);
                }
                b bVar = this.f2034g;
                if (bVar != null) {
                    cursor2.unregisterDataSetObserver(bVar);
                }
            }
            this.f2030c = cursor;
            if (cursor != null) {
                a aVar2 = this.f2033f;
                if (aVar2 != null) {
                    cursor.registerContentObserver(aVar2);
                }
                b bVar2 = this.f2034g;
                if (bVar2 != null) {
                    cursor.registerDataSetObserver(bVar2);
                }
                this.f2032e = cursor.getColumnIndexOrThrow("_id");
                this.f2028a = true;
                notifyDataSetChanged();
            } else {
                this.f2032e = -1;
                this.f2028a = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public View d(Context context, Cursor cursor, ViewGroup viewGroup) {
        return e(context, cursor, viewGroup);
    }

    public abstract View e(Context context, Cursor cursor, ViewGroup viewGroup);

    public final int getCount() {
        Cursor cursor;
        if (!this.f2028a || (cursor = this.f2030c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    public View getDropDownView(int i2, View view, ViewGroup viewGroup) {
        if (!this.f2028a) {
            return null;
        }
        this.f2030c.moveToPosition(i2);
        if (view == null) {
            view = d(this.f2031d, this.f2030c, viewGroup);
        }
        bindView(view, this.f2031d, this.f2030c);
        return view;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [Z.e, android.widget.Filter] */
    public final Filter getFilter() {
        if (this.h == null) {
            ? filter = new Filter();
            filter.f2036a = this;
            this.h = filter;
        }
        return this.h;
    }

    public final Object getItem(int i2) {
        Cursor cursor;
        if (!this.f2028a || (cursor = this.f2030c) == null) {
            return null;
        }
        cursor.moveToPosition(i2);
        return this.f2030c;
    }

    public final long getItemId(int i2) {
        Cursor cursor;
        if (!this.f2028a || (cursor = this.f2030c) == null || !cursor.moveToPosition(i2)) {
            return 0;
        }
        return this.f2030c.getLong(this.f2032e);
    }

    public View getView(int i2, View view, ViewGroup viewGroup) {
        if (!this.f2028a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        } else if (this.f2030c.moveToPosition(i2)) {
            if (view == null) {
                view = e(this.f2031d, this.f2030c, viewGroup);
            }
            bindView(view, this.f2031d, this.f2030c);
            return view;
        } else {
            throw new IllegalStateException(I.c.h(i2, "couldn't move cursor to position "));
        }
    }

    public boolean hasStableIds() {
        return !(this instanceof t1);
    }

    public void setFilterQueryProvider(FilterQueryProvider filterQueryProvider) {
        this.f2035i = filterQueryProvider;
    }

    public c(Context context, Cursor cursor, boolean z2) {
        c(context, cursor, z2 ? 1 : 2);
    }

    public c(Context context, Cursor cursor, int i2) {
        c(context, cursor, i2);
    }
}
