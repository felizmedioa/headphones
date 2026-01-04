package androidx.recyclerview.widget;

import android.database.Observable;
import androidx.recyclerview.widget.RecyclerView;

public final class G extends Observable {
    public final boolean a() {
        return !this.mObservers.isEmpty();
    }

    public void notifyChanged() {
        for (int size = this.mObservers.size() - 1; size >= 0; size--) {
            ((RecyclerView.b) this.mObservers.get(size)).onChanged();
        }
    }

    public void notifyItemMoved(int i2, int i3) {
        for (int size = this.mObservers.size() - 1; size >= 0; size--) {
            ((RecyclerView.b) this.mObservers.get(size)).onItemRangeMoved(i2, i3, 1);
        }
    }

    public void notifyItemRangeChanged(int i2, int i3) {
        notifyItemRangeChanged(i2, i3, (Object) null);
    }

    public void notifyItemRangeInserted(int i2, int i3) {
        for (int size = this.mObservers.size() - 1; size >= 0; size--) {
            ((RecyclerView.b) this.mObservers.get(size)).onItemRangeInserted(i2, i3);
        }
    }

    public void notifyItemRangeRemoved(int i2, int i3) {
        for (int size = this.mObservers.size() - 1; size >= 0; size--) {
            ((RecyclerView.b) this.mObservers.get(size)).onItemRangeRemoved(i2, i3);
        }
    }

    public void notifyItemRangeChanged(int i2, int i3, Object obj) {
        for (int size = this.mObservers.size() - 1; size >= 0; size--) {
            ((RecyclerView.b) this.mObservers.get(size)).onItemRangeChanged(i2, i3, obj);
        }
    }
}
