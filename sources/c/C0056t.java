package C;

import android.graphics.Canvas;
import android.view.View;
import java.util.HashMap;

/* renamed from: C.t  reason: case insensitive filesystem */
public interface C0056t extends C0038a, F {
    void onFinishedMotionScene(H h);

    void onPostDraw(Canvas canvas);

    void onPreDraw(Canvas canvas);

    void onPreSetup(H h, HashMap<View, r> hashMap);

    /* synthetic */ void onTransitionChange(H h, int i2, int i3, float f2);

    /* synthetic */ void onTransitionCompleted(H h, int i2);

    /* synthetic */ void onTransitionStarted(H h, int i2, int i3);

    /* synthetic */ void onTransitionTrigger(H h, int i2, boolean z2, float f2);

    /* synthetic */ void setProgress(float f2);
}
