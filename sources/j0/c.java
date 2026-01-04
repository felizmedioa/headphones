package J0;

import L0.d;
import L0.k;
import T0.q;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import z0.C0828F;
import z0.C0831I;

public abstract class c implements C0831I, C0828F {

    /* renamed from: a  reason: collision with root package name */
    public final Drawable f1179a;

    public c(Drawable drawable) {
        q.b(drawable, "Argument must not be null");
        this.f1179a = drawable;
    }

    public final Object get() {
        Drawable drawable = this.f1179a;
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState == null) {
            return drawable;
        }
        return constantState.newDrawable();
    }

    public void initialize() {
        Drawable drawable = this.f1179a;
        if (drawable instanceof BitmapDrawable) {
            ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
        } else if (drawable instanceof d) {
            ((k) ((d) drawable).f1259a.f1258b).f1287m.prepareToDraw();
        }
    }

    public abstract /* synthetic */ void recycle();
}
