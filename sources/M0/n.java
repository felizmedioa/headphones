package m0;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

public interface n {
    void onRequestDisallowInterceptTouchEvent(boolean z2);

    void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent);
}
