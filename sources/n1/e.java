package n1;

import android.view.ViewGroup;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

public final class e implements j {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6300a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ExtendedFloatingActionButton f6301b;

    public /* synthetic */ e(ExtendedFloatingActionButton extendedFloatingActionButton, int i2) {
        this.f6300a = i2;
        this.f6301b = extendedFloatingActionButton;
    }

    public final int b() {
        switch (this.f6300a) {
            case 0:
                return this.f6301b.getCollapsedSize();
            default:
                ExtendedFloatingActionButton extendedFloatingActionButton = this.f6301b;
                return (extendedFloatingActionButton.getMeasuredWidth() - (extendedFloatingActionButton.getCollapsedPadding() * 2)) + extendedFloatingActionButton.f4663z + extendedFloatingActionButton.f4649A;
        }
    }

    public final int c() {
        switch (this.f6300a) {
            case 0:
                return this.f6301b.getCollapsedSize();
            default:
                return this.f6301b.getMeasuredHeight();
        }
    }

    public final int d() {
        switch (this.f6300a) {
            case 0:
                return this.f6301b.getCollapsedPadding();
            default:
                return this.f6301b.f4649A;
        }
    }

    public final int f() {
        switch (this.f6300a) {
            case 0:
                return this.f6301b.getCollapsedPadding();
            default:
                return this.f6301b.f4663z;
        }
    }

    public final ViewGroup.LayoutParams g() {
        switch (this.f6300a) {
            case 0:
                ExtendedFloatingActionButton extendedFloatingActionButton = this.f6301b;
                return new ViewGroup.LayoutParams(extendedFloatingActionButton.getCollapsedSize(), extendedFloatingActionButton.getCollapsedSize());
            default:
                return new ViewGroup.LayoutParams(-2, -2);
        }
    }
}
