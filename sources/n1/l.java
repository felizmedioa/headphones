package n1;

import W0.k;
import Z0.b;
import android.view.View;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public final class l implements t {

    /* renamed from: a  reason: collision with root package name */
    public final k f6303a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FloatingActionButton f6304b;

    public l(FloatingActionButton floatingActionButton, k kVar) {
        this.f6304b = floatingActionButton;
        this.f6303a = kVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l) || !((l) obj).f6303a.equals(this.f6303a)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f6303a.hashCode();
    }

    public void onScaleChanged() {
        ((b) this.f6303a).onScaleChanged((View) this.f6304b);
    }

    public void onTranslationChanged() {
        ((b) this.f6303a).onTranslationChanged((View) this.f6304b);
    }
}
