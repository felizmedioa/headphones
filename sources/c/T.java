package C;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashSet;

public class T {

    /* renamed from: a  reason: collision with root package name */
    public final H f522a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f523b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public HashSet f524c;

    /* renamed from: d  reason: collision with root package name */
    public final String f525d = "ViewTransitionController";

    /* renamed from: e  reason: collision with root package name */
    public ArrayList f526e;

    /* renamed from: f  reason: collision with root package name */
    public final ArrayList f527f = new ArrayList();

    public T(H h) {
        this.f522a = h;
    }

    public void add(Q q2) {
        this.f523b.add(q2);
        this.f524c = null;
        int i2 = q2.f497b;
        if (i2 == 4) {
            ConstraintLayout.getSharedValues().addListener(q2.f515u, new S(this, q2, q2.f515u, true, q2.f514t));
            return;
        }
        Q q3 = q2;
        if (i2 == 5) {
            ConstraintLayout.getSharedValues().addListener(q3.f515u, new S(this, q3, q3.f515u, false, q3.f514t));
        }
    }
}
