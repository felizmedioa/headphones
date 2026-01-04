package n;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

public class z1 extends C0541e1 {

    /* renamed from: b  reason: collision with root package name */
    public final WeakReference f6272b;

    public z1(Context context, Resources resources) {
        super(resources);
        this.f6272b = new WeakReference(context);
    }

    public final Drawable getDrawable(int i2) {
        Drawable a3 = a(i2);
        Context context = (Context) this.f6272b.get();
        if (!(a3 == null || context == null)) {
            C0532b1.d().m(context, i2, a3);
        }
        return a3;
    }
}
