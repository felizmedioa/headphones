package u0;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import m0.m;

/* renamed from: u0.i  reason: case insensitive filesystem */
public final class C0738i implements m {
    public void onChildViewAttachedToWindow(View view) {
        RecyclerView.g gVar = (RecyclerView.g) view.getLayoutParams();
        if (gVar.width != -1 || gVar.height != -1) {
            throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
        }
    }

    public void onChildViewDetachedFromWindow(View view) {
    }
}
