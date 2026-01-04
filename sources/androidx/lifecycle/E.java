package androidx.lifecycle;

import o.C0603a;

public class E extends LiveData {
    public E(Object obj) {
        super(obj);
    }

    public void postValue(Object obj) {
        boolean z2;
        synchronized (this.f3417a) {
            if (this.f3422f == LiveData.f3416k) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.f3422f = obj;
        }
        if (z2) {
            C0603a.b().postToMainThread(this.f3425j);
        }
    }

    public void setValue(Object obj) {
        super.setValue(obj);
    }

    public E() {
    }
}
