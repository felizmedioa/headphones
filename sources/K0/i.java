package k0;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.profileinstaller.ProfileInstallerInitializer;
import g.C0440n;
import java.util.Random;

public final /* synthetic */ class i implements Choreographer.FrameCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ProfileInstallerInitializer f5602a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f5603b;

    public /* synthetic */ i(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
        this.f5602a = profileInstallerInitializer;
        this.f5603b = context;
    }

    public final void doFrame(long j2) {
        Handler handler;
        this.f5602a.getClass();
        if (Build.VERSION.SDK_INT >= 28) {
            handler = Handler.createAsync(Looper.getMainLooper());
        } else {
            handler = new Handler(Looper.getMainLooper());
        }
        handler.postDelayed(new C0440n(this.f5603b, 2), (long) (new Random().nextInt(Math.max(1000, 1)) + 5000));
    }
}
