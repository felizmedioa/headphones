package u0;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import u0.m;

/* renamed from: u0.b  reason: case insensitive filesystem */
public final class C0731b extends m.a {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f6998a = new ArrayList(3);

    public void onPageScrollStateChanged(int i2) {
        try {
            Iterator it = this.f6998a.iterator();
            while (it.hasNext()) {
                ((m.a) it.next()).onPageScrollStateChanged(i2);
            }
        } catch (ConcurrentModificationException e2) {
            throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e2);
        }
    }

    public void onPageScrolled(int i2, float f2, int i3) {
        try {
            Iterator it = this.f6998a.iterator();
            while (it.hasNext()) {
                ((m.a) it.next()).onPageScrolled(i2, f2, i3);
            }
        } catch (ConcurrentModificationException e2) {
            throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e2);
        }
    }

    public void onPageSelected(int i2) {
        try {
            Iterator it = this.f6998a.iterator();
            while (it.hasNext()) {
                ((m.a) it.next()).onPageSelected(i2);
            }
        } catch (ConcurrentModificationException e2) {
            throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e2);
        }
    }
}
