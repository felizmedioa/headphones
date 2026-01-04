package B;

import android.view.View;

public class D {

    /* renamed from: a  reason: collision with root package name */
    public float f239a;

    /* renamed from: b  reason: collision with root package name */
    public int f240b;

    /* renamed from: c  reason: collision with root package name */
    public int f241c;

    /* renamed from: d  reason: collision with root package name */
    public int f242d;

    /* renamed from: e  reason: collision with root package name */
    public int f243e;

    public void getState(View view) {
        this.f240b = view.getLeft();
        this.f241c = view.getTop();
        this.f242d = view.getRight();
        this.f243e = view.getBottom();
        this.f239a = view.getRotation();
    }
}
