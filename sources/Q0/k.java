package Q0;

import P0.d;
import R0.c;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.manager.l;

public interface k extends l {
    d a();

    void getSize(j jVar);

    /* synthetic */ void onDestroy();

    void onLoadCleared(Drawable drawable);

    void onLoadFailed(Drawable drawable);

    void onLoadStarted(Drawable drawable);

    void onResourceReady(Object obj, c cVar);

    /* synthetic */ void onStart();

    /* synthetic */ void onStop();

    void removeCallback(j jVar);

    void setRequest(d dVar);
}
