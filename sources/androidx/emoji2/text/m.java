package androidx.emoji2.text;

import R.g;
import java.util.ArrayList;
import java.util.List;

public final class m implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f3014a;

    /* renamed from: b  reason: collision with root package name */
    public final Throwable f3015b;

    /* renamed from: c  reason: collision with root package name */
    public final int f3016c;

    public m(List list, int i2, Throwable th) {
        g.b(list, "initCallbacks cannot be null");
        this.f3014a = new ArrayList(list);
        this.f3016c = i2;
        this.f3015b = th;
    }

    public void run() {
        ArrayList arrayList = this.f3014a;
        int size = arrayList.size();
        int i2 = 0;
        if (this.f3016c != 1) {
            while (i2 < size) {
                ((C0247l) arrayList.get(i2)).onFailed(this.f3015b);
                i2++;
            }
            return;
        }
        while (i2 < size) {
            ((C0247l) arrayList.get(i2)).onInitialized();
            i2++;
        }
    }
}
