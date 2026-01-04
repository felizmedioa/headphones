package Q0;

import T0.q;
import android.content.Context;
import android.graphics.Point;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import java.util.ArrayList;

public final class l {

    /* renamed from: e  reason: collision with root package name */
    public static Integer f1484e;

    /* renamed from: a  reason: collision with root package name */
    public final View f1485a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f1486b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public boolean f1487c;

    /* renamed from: d  reason: collision with root package name */
    public d f1488d;

    public l(View view) {
        this.f1485a = view;
    }

    public final int a(int i2, int i3, int i4) {
        int i5 = i3 - i4;
        if (i5 > 0) {
            return i5;
        }
        boolean z2 = this.f1487c;
        View view = this.f1485a;
        if (z2 && view.isLayoutRequested()) {
            return 0;
        }
        int i6 = i2 - i4;
        if (i6 > 0) {
            return i6;
        }
        if (view.isLayoutRequested() || i3 != -2) {
            return 0;
        }
        if (Log.isLoggable("ViewTarget", 4)) {
            Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
        }
        Context context = view.getContext();
        if (f1484e == null) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            q.b(windowManager, "Argument must not be null");
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getSize(point);
            f1484e = Integer.valueOf(Math.max(point.x, point.y));
        }
        return f1484e.intValue();
    }
}
