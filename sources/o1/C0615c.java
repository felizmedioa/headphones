package o1;

import android.view.View;
import android.view.ViewGroup;
import f1.C0420g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: o1.c  reason: case insensitive filesystem */
public class C0615c {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f6401a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final HashSet f6402b = new HashSet();

    /* renamed from: c  reason: collision with root package name */
    public C0614b f6403c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f6404d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f6405e;

    public final boolean a(o oVar) {
        int id = oVar.getId();
        HashSet hashSet = this.f6402b;
        if (hashSet.contains(Integer.valueOf(id))) {
            return false;
        }
        o oVar2 = (o) this.f6401a.get(Integer.valueOf(c()));
        if (oVar2 != null) {
            e(oVar2, false);
        }
        boolean add = hashSet.add(Integer.valueOf(id));
        if (!oVar.isChecked()) {
            oVar.setChecked(true);
        }
        return add;
    }

    public void addCheckable(o oVar) {
        this.f6401a.put(Integer.valueOf(oVar.getId()), oVar);
        if (oVar.isChecked()) {
            a(oVar);
        }
        oVar.setInternalOnCheckedChangeListener(new C0613a(this));
    }

    public final ArrayList b(ViewGroup viewGroup) {
        HashSet hashSet = new HashSet(this.f6402b);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if ((childAt instanceof o) && hashSet.contains(Integer.valueOf(childAt.getId()))) {
                arrayList.add(Integer.valueOf(childAt.getId()));
            }
        }
        return arrayList;
    }

    public final int c() {
        if (!this.f6404d) {
            return -1;
        }
        HashSet hashSet = this.f6402b;
        if (!hashSet.isEmpty()) {
            return ((Integer) hashSet.iterator().next()).intValue();
        }
        return -1;
    }

    public void check(int i2) {
        o oVar = (o) this.f6401a.get(Integer.valueOf(i2));
        if (oVar != null && a(oVar)) {
            d();
        }
    }

    public void clearCheck() {
        boolean isEmpty = this.f6402b.isEmpty();
        for (o e2 : this.f6401a.values()) {
            e(e2, false);
        }
        if (!isEmpty) {
            d();
        }
    }

    public final void d() {
        C0614b bVar = this.f6403c;
        if (bVar != null) {
            ((C0420g) bVar).onCheckedStateChanged(new HashSet(this.f6402b));
        }
    }

    public final boolean e(o oVar, boolean z2) {
        int id = oVar.getId();
        HashSet hashSet = this.f6402b;
        if (!hashSet.contains(Integer.valueOf(id))) {
            return false;
        }
        if (!z2 || hashSet.size() != 1 || !hashSet.contains(Integer.valueOf(id))) {
            boolean remove = hashSet.remove(Integer.valueOf(id));
            if (oVar.isChecked()) {
                oVar.setChecked(false);
            }
            return remove;
        }
        oVar.setChecked(true);
        return false;
    }

    public void removeCheckable(o oVar) {
        oVar.setInternalOnCheckedChangeListener((C0626n) null);
        this.f6401a.remove(Integer.valueOf(oVar.getId()));
        this.f6402b.remove(Integer.valueOf(oVar.getId()));
    }

    public void setOnCheckedStateChangeListener(C0614b bVar) {
        this.f6403c = bVar;
    }

    public void setSelectionRequired(boolean z2) {
        this.f6405e = z2;
    }

    public void setSingleSelection(boolean z2) {
        if (this.f6404d != z2) {
            this.f6404d = z2;
            clearCheck();
        }
    }

    public void uncheck(int i2) {
        o oVar = (o) this.f6401a.get(Integer.valueOf(i2));
        if (oVar != null && e(oVar, this.f6405e)) {
            d();
        }
    }
}
