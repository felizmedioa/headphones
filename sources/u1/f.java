package u1;

import S.S;
import S.Y0;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.search.SearchView;

public final /* synthetic */ class f implements S {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ViewGroup.MarginLayoutParams f7057a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f7058b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f7059c;

    public /* synthetic */ f(ViewGroup.MarginLayoutParams marginLayoutParams, int i2, int i3) {
        this.f7057a = marginLayoutParams;
        this.f7058b = i2;
        this.f7059c = i3;
    }

    public final Y0 i(View view, Y0 y02) {
        int i2 = SearchView.f4732D;
        int b3 = y02.b() + this.f7058b;
        ViewGroup.MarginLayoutParams marginLayoutParams = this.f7057a;
        marginLayoutParams.leftMargin = b3;
        marginLayoutParams.rightMargin = y02.c() + this.f7059c;
        return y02;
    }
}
