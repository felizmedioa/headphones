package T;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

public final class a extends ClickableSpan {

    /* renamed from: a  reason: collision with root package name */
    public final int f1693a;

    /* renamed from: b  reason: collision with root package name */
    public final h f1694b;

    /* renamed from: c  reason: collision with root package name */
    public final int f1695c;

    public a(int i2, h hVar, int i3) {
        this.f1693a = i2;
        this.f1694b = hVar;
        this.f1695c = i3;
    }

    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f1693a);
        this.f1694b.f1698a.performAction(this.f1695c, bundle);
    }
}
