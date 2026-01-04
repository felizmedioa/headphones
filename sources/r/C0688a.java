package r;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.cardview.widget.CardView;

/* renamed from: r.a  reason: case insensitive filesystem */
public final class C0688a implements C0690c {

    /* renamed from: a  reason: collision with root package name */
    public Drawable f6715a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CardView f6716b;

    public C0688a(CardView cardView) {
        this.f6716b = cardView;
    }

    public void setCardBackground(Drawable drawable) {
        this.f6715a = drawable;
        this.f6716b.setBackgroundDrawable(drawable);
    }

    public void setMinWidthHeightInternal(int i2, int i3) {
        CardView cardView = this.f6716b;
        if (i2 > cardView.f2622c) {
            C0688a.super.setMinimumWidth(i2);
        }
        if (i3 > cardView.f2623d) {
            C0688a.super.setMinimumHeight(i3);
        }
    }

    public void setShadowPadding(int i2, int i3, int i4, int i5) {
        CardView cardView = this.f6716b;
        cardView.f2625f.set(i2, i3, i4, i5);
        Rect rect = cardView.f2624e;
        C0688a.super.setPadding(i2 + rect.left, i3 + rect.top, i4 + rect.right, i5 + rect.bottom);
    }
}
