package D;

import C.S;
import android.util.SparseIntArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

public class j {

    /* renamed from: a  reason: collision with root package name */
    public final SparseIntArray f752a = new SparseIntArray();

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f753b = new HashMap();

    public void addListener(int i2, i iVar) {
        HashMap hashMap = this.f753b;
        HashSet hashSet = (HashSet) hashMap.get(Integer.valueOf(i2));
        if (hashSet == null) {
            hashSet = new HashSet();
            hashMap.put(Integer.valueOf(i2), hashSet);
        }
        hashSet.add(new WeakReference(iVar));
    }

    public void clearListeners() {
        this.f753b.clear();
    }

    public void fireNewValue(int i2, int i3) {
        SparseIntArray sparseIntArray = this.f752a;
        int i4 = sparseIntArray.get(i2, -1);
        if (i4 != i3) {
            sparseIntArray.put(i2, i3);
            HashSet hashSet = (HashSet) this.f753b.get(Integer.valueOf(i2));
            if (hashSet != null) {
                Iterator it = hashSet.iterator();
                boolean z2 = false;
                while (it.hasNext()) {
                    i iVar = (i) ((WeakReference) it.next()).get();
                    if (iVar != null) {
                        ((S) iVar).onNewValue(i2, i3, i4);
                    } else {
                        z2 = true;
                    }
                }
                if (z2) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = hashSet.iterator();
                    while (it2.hasNext()) {
                        WeakReference weakReference = (WeakReference) it2.next();
                        if (((i) weakReference.get()) == null) {
                            arrayList.add(weakReference);
                        }
                    }
                    hashSet.removeAll(arrayList);
                }
            }
        }
    }

    public void removeListener(int i2, i iVar) {
        HashSet hashSet = (HashSet) this.f753b.get(Integer.valueOf(i2));
        if (hashSet != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                i iVar2 = (i) weakReference.get();
                if (iVar2 == null || iVar2 == iVar) {
                    arrayList.add(weakReference);
                }
            }
            hashSet.removeAll(arrayList);
        }
    }

    public void removeListener(i iVar) {
        for (Integer intValue : this.f753b.keySet()) {
            removeListener(intValue.intValue(), iVar);
        }
    }
}
