package g0;

import Q1.l;
import android.view.ViewGroup;
import androidx.fragment.app.D;

public final class p extends o {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public p(D d3, ViewGroup viewGroup) {
        super(d3, "Attempting to add fragment " + d3 + " to container " + viewGroup + " which is not a FragmentContainerView");
        l.checkNotNullParameter(d3, "fragment");
        l.checkNotNullParameter(viewGroup, "container");
    }
}
