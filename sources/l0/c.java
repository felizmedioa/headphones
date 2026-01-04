package L0;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import n1.d;

public final class c extends Drawable.ConstantState {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1257a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1258b;

    public c(d dVar) {
        this.f1258b = dVar;
    }

    public final int getChangingConfigurations() {
        switch (this.f1257a) {
            case 0:
                return 0;
            default:
                return 0;
        }
    }

    public final Drawable newDrawable() {
        switch (this.f1257a) {
            case 0:
                return new d(this);
            default:
                return (d) this.f1258b;
        }
    }

    public c(k kVar) {
        this.f1258b = kVar;
    }

    public Drawable newDrawable(Resources resources) {
        switch (this.f1257a) {
            case 0:
                return new d(this);
            default:
                return super.newDrawable(resources);
        }
    }
}
