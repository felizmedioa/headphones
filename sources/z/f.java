package Z;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

public abstract class f extends c {

    /* renamed from: j  reason: collision with root package name */
    public int f2037j;

    /* renamed from: k  reason: collision with root package name */
    public int f2038k;

    /* renamed from: l  reason: collision with root package name */
    public final LayoutInflater f2039l;

    @Deprecated
    public f(Context context, int i2, Cursor cursor) {
        super(context, cursor);
        this.f2038k = i2;
        this.f2037j = i2;
        this.f2039l = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    public final View d(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f2039l.inflate(this.f2038k, viewGroup, false);
    }

    public View e(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f2039l.inflate(this.f2037j, viewGroup, false);
    }

    public void setDropDownViewResource(int i2) {
        this.f2038k = i2;
    }

    public void setViewResource(int i2) {
        this.f2037j = i2;
    }

    @Deprecated
    public f(Context context, int i2, Cursor cursor, boolean z2) {
        super(context, cursor, z2);
        this.f2038k = i2;
        this.f2037j = i2;
        this.f2039l = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    public f(Context context, int i2, Cursor cursor, int i3) {
        super(context, cursor, i3);
        this.f2038k = i2;
        this.f2037j = i2;
        this.f2039l = (LayoutInflater) context.getSystemService("layout_inflater");
    }
}
