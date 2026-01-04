package d1;

import K.a;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.syrstore.buds3prosamsung.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: d1.e  reason: case insensitive filesystem */
public final class C0396e extends RecyclerView.e {

    /* renamed from: a  reason: collision with root package name */
    public final Paint f5012a;

    /* renamed from: b  reason: collision with root package name */
    public List f5013b = Collections.unmodifiableList(new ArrayList());

    public C0396e() {
        Paint paint = new Paint();
        this.f5012a = paint;
        paint.setStrokeWidth(5.0f);
        paint.setColor(-65281);
    }

    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.m mVar) {
        Canvas canvas2;
        super.onDrawOver(canvas, recyclerView, mVar);
        Paint paint = this.f5012a;
        paint.setStrokeWidth(recyclerView.getResources().getDimension(R.dimen.m3_carousel_debug_keyline_width));
        for (k kVar : this.f5013b) {
            float f2 = kVar.f5029c;
            ThreadLocal threadLocal = a.f1194a;
            float f3 = 1.0f - f2;
            paint.setColor(Color.argb((int) ((((float) Color.alpha(-16776961)) * f2) + (((float) Color.alpha(-65281)) * f3)), (int) ((((float) Color.red(-16776961)) * f2) + (((float) Color.red(-65281)) * f3)), (int) ((((float) Color.green(-16776961)) * f2) + (((float) Color.green(-65281)) * f3)), (int) ((((float) Color.blue(-16776961)) * f2) + (((float) Color.blue(-65281)) * f3))));
            if (((CarouselLayoutManager) recyclerView.getLayoutManager()).l0()) {
                float g2 = (float) ((CarouselLayoutManager) recyclerView.getLayoutManager()).f4513A.g();
                float b3 = (float) ((CarouselLayoutManager) recyclerView.getLayoutManager()).f4513A.b();
                float f4 = kVar.f5028b;
                canvas2 = canvas;
                canvas2.drawLine(f4, g2, f4, b3, paint);
            } else {
                float e2 = (float) ((CarouselLayoutManager) recyclerView.getLayoutManager()).f4513A.e();
                float f5 = kVar.f5028b;
                canvas2 = canvas;
                canvas2.drawLine((float) ((CarouselLayoutManager) recyclerView.getLayoutManager()).f4513A.d(), f5, e2, f5, paint);
            }
            canvas = canvas2;
        }
    }
}
