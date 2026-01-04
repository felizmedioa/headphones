package n;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AbsSeekBar;
import android.widget.RatingBar;
import com.syrstore.buds3prosamsung.R;

public class K extends RatingBar {

    /* renamed from: a  reason: collision with root package name */
    public final I f5985a;

    public K(Context context) {
        this(context, (AttributeSet) null);
    }

    public final synchronized void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        Bitmap bitmap = (Bitmap) this.f5985a.f5977c;
        if (bitmap != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmap.getWidth() * getNumStars(), i2, 0), getMeasuredHeight());
        }
    }

    public K(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.ratingBarStyle);
    }

    public K(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        w1.checkAppCompatTheme(this, getContext());
        I i3 = new I((AbsSeekBar) this);
        this.f5985a = i3;
        i3.b(attributeSet, i2);
    }
}
