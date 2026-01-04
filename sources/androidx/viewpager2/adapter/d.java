package androidx.viewpager2.adapter;

import androidx.recyclerview.widget.RecyclerView;

public abstract class d extends RecyclerView.b {
    public abstract void onChanged();

    public final void onItemRangeChanged(int i2, int i3) {
        onChanged();
    }

    public final void onItemRangeInserted(int i2, int i3) {
        onChanged();
    }

    public final void onItemRangeMoved(int i2, int i3, int i4) {
        onChanged();
    }

    public final void onItemRangeRemoved(int i2, int i3) {
        onChanged();
    }

    public final void onItemRangeChanged(int i2, int i3, Object obj) {
        onChanged();
    }
}
