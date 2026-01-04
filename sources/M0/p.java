package m0;

import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.Arrays;

public final class p {

    /* renamed from: a  reason: collision with root package name */
    public int f5905a;

    /* renamed from: b  reason: collision with root package name */
    public int f5906b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f5907c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f5908d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f5909e;

    /* renamed from: f  reason: collision with root package name */
    public int[] f5910f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ StaggeredGridLayoutManager f5911g;

    public p(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.f5911g = staggeredGridLayoutManager;
        a();
    }

    public final void a() {
        this.f5905a = -1;
        this.f5906b = Integer.MIN_VALUE;
        this.f5907c = false;
        this.f5908d = false;
        this.f5909e = false;
        int[] iArr = this.f5910f;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
    }
}
