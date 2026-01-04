package f1;

import S.C0167x0;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.chip.Chip;
import java.lang.reflect.Method;

/* renamed from: f1.l  reason: case insensitive filesystem */
public final class C0425l implements ViewGroup.OnHierarchyChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public ViewGroup.OnHierarchyChangeListener f5255a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0422i f5256b;

    public C0425l(C0422i iVar) {
        this.f5256b = iVar;
    }

    public void onChildViewAdded(View view, View view2) {
        C0422i iVar = this.f5256b;
        if (view == iVar && (view2 instanceof Chip)) {
            if (view2.getId() == -1) {
                Method method = C0167x0.f1675a;
                view2.setId(View.generateViewId());
            }
            iVar.h.addCheckable((Chip) view2);
        }
        ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f5255a;
        if (onHierarchyChangeListener != null) {
            onHierarchyChangeListener.onChildViewAdded(view, view2);
        }
    }

    public void onChildViewRemoved(View view, View view2) {
        C0422i iVar = this.f5256b;
        if (view == iVar && (view2 instanceof Chip)) {
            iVar.h.removeCheckable((Chip) view2);
        }
        ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f5255a;
        if (onHierarchyChangeListener != null) {
            onHierarchyChangeListener.onChildViewRemoved(view, view2);
        }
    }
}
