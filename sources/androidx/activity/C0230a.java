package androidx.activity;

import Q1.l;
import android.window.BackEvent;

/* renamed from: androidx.activity.a  reason: case insensitive filesystem */
public abstract class C0230a {
    public static float a(BackEvent backEvent) {
        l.checkNotNullParameter(backEvent, "backEvent");
        return backEvent.getProgress();
    }

    public static int b(BackEvent backEvent) {
        l.checkNotNullParameter(backEvent, "backEvent");
        return backEvent.getSwipeEdge();
    }

    public static float c(BackEvent backEvent) {
        l.checkNotNullParameter(backEvent, "backEvent");
        return backEvent.getTouchX();
    }

    public static float d(BackEvent backEvent) {
        l.checkNotNullParameter(backEvent, "backEvent");
        return backEvent.getTouchY();
    }
}
