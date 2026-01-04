package q1;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import androidx.activity.C0231b;

/* renamed from: q1.d  reason: case insensitive filesystem */
public final class C0678d implements OnBackAnimationCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0676b f6697a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0679e f6698b;

    public C0678d(C0679e eVar, C0676b bVar) {
        this.f6698b = eVar;
        this.f6697a = bVar;
    }

    public void onBackCancelled() {
        if (this.f6698b.f6696a != null) {
            this.f6697a.cancelBackProgress();
        }
    }

    public void onBackInvoked() {
        this.f6697a.handleBackInvoked();
    }

    public void onBackProgressed(BackEvent backEvent) {
        if (this.f6698b.f6696a != null) {
            this.f6697a.updateBackProgress(new C0231b(backEvent));
        }
    }

    public void onBackStarted(BackEvent backEvent) {
        if (this.f6698b.f6696a != null) {
            this.f6697a.startBackProgress(new C0231b(backEvent));
        }
    }
}
