package l;

import S.J0;
import android.view.View;

/* renamed from: l.h  reason: case insensitive filesystem */
public final class C0503h extends J0 {

    /* renamed from: a  reason: collision with root package name */
    public boolean f5680a = false;

    /* renamed from: b  reason: collision with root package name */
    public int f5681b = 0;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0504i f5682c;

    public C0503h(C0504i iVar) {
        this.f5682c = iVar;
    }

    public void onAnimationEnd(View view) {
        int i2 = this.f5681b + 1;
        this.f5681b = i2;
        C0504i iVar = this.f5682c;
        if (i2 == iVar.f5683a.size()) {
            J0 j02 = iVar.f5686d;
            if (j02 != null) {
                j02.onAnimationEnd((View) null);
            }
            this.f5681b = 0;
            this.f5680a = false;
            iVar.f5687e = false;
        }
    }

    public void onAnimationStart(View view) {
        if (!this.f5680a) {
            this.f5680a = true;
            J0 j02 = this.f5682c.f5686d;
            if (j02 != null) {
                j02.onAnimationStart((View) null);
            }
        }
    }
}
