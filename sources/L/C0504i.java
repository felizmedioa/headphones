package l;

import S.H0;
import S.J0;
import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: l.i  reason: case insensitive filesystem */
public class C0504i {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f5683a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public long f5684b = -1;

    /* renamed from: c  reason: collision with root package name */
    public Interpolator f5685c;

    /* renamed from: d  reason: collision with root package name */
    public J0 f5686d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f5687e;

    /* renamed from: f  reason: collision with root package name */
    public final C0503h f5688f = new C0503h(this);

    public void cancel() {
        if (this.f5687e) {
            Iterator it = this.f5683a.iterator();
            while (it.hasNext()) {
                ((H0) it.next()).cancel();
            }
            this.f5687e = false;
        }
    }

    public void start() {
        View view;
        if (!this.f5687e) {
            Iterator it = this.f5683a.iterator();
            while (it.hasNext()) {
                H0 h02 = (H0) it.next();
                long j2 = this.f5684b;
                if (j2 >= 0) {
                    h02.b(j2);
                }
                Interpolator interpolator = this.f5685c;
                if (!(interpolator == null || (view = (View) h02.f1541a.get()) == null)) {
                    view.animate().setInterpolator(interpolator);
                }
                if (this.f5686d != null) {
                    h02.c(this.f5688f);
                }
                h02.start();
            }
            this.f5687e = true;
        }
    }
}
