package o1;

import android.animation.ValueAnimator;
import android.util.StateSet;
import java.util.ArrayList;

public final class w {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f6502a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public v f6503b = null;

    /* renamed from: c  reason: collision with root package name */
    public ValueAnimator f6504c = null;

    /* renamed from: d  reason: collision with root package name */
    public final u f6505d = new u(this);

    public void addState(int[] iArr, ValueAnimator valueAnimator) {
        v vVar = new v(iArr, valueAnimator);
        valueAnimator.addListener(this.f6505d);
        this.f6502a.add(vVar);
    }

    public void jumpToCurrentState() {
        ValueAnimator valueAnimator = this.f6504c;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.f6504c = null;
        }
    }

    public void setState(int[] iArr) {
        v vVar;
        ValueAnimator valueAnimator;
        ArrayList arrayList = this.f6502a;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                vVar = null;
                break;
            }
            vVar = (v) arrayList.get(i2);
            if (StateSet.stateSetMatches(vVar.f6500a, iArr)) {
                break;
            }
            i2++;
        }
        v vVar2 = this.f6503b;
        if (vVar != vVar2) {
            if (!(vVar2 == null || (valueAnimator = this.f6504c) == null)) {
                valueAnimator.cancel();
                this.f6504c = null;
            }
            this.f6503b = vVar;
            if (vVar != null) {
                ValueAnimator valueAnimator2 = vVar.f6501b;
                this.f6504c = valueAnimator2;
                valueAnimator2.start();
            }
        }
    }
}
