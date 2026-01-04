package S;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.syrstore.buds3prosamsung.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* renamed from: S.w0  reason: case insensitive filesystem */
public final class C0165w0 {

    /* renamed from: d  reason: collision with root package name */
    public static final ArrayList f1671d = new ArrayList();

    /* renamed from: a  reason: collision with root package name */
    public WeakHashMap f1672a;

    /* renamed from: b  reason: collision with root package name */
    public SparseArray f1673b;

    /* renamed from: c  reason: collision with root package name */
    public WeakReference f1674c;

    public final View a(View view) {
        int size;
        WeakHashMap weakHashMap = this.f1672a;
        if (weakHashMap == null || !weakHashMap.containsKey(view)) {
            return null;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View a3 = a(viewGroup.getChildAt(childCount));
                if (a3 != null) {
                    return a3;
                }
            }
        }
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
        if (arrayList == null || arrayList.size() - 1 < 0) {
            return null;
        }
        arrayList.get(size).getClass();
        throw new ClassCastException();
    }
}
