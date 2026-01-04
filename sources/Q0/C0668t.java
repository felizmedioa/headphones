package q0;

import O.e;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.D;
import androidx.fragment.app.E0;
import java.util.ArrayList;
import q0.C0640D;

/* renamed from: q0.t  reason: case insensitive filesystem */
public class C0668t extends E0 {
    public void addTarget(Object obj, View view) {
        if (obj != null) {
            ((C0640D) obj).b(view);
        }
    }

    public void addTargets(Object obj, ArrayList<View> arrayList) {
        C0640D d3;
        C0640D d4 = (C0640D) obj;
        if (d4 != null) {
            int i2 = 0;
            if (d4 instanceof O) {
                O o2 = (O) d4;
                int size = o2.f6595D.size();
                while (i2 < size) {
                    if (i2 < 0 || i2 >= o2.f6595D.size()) {
                        d3 = null;
                    } else {
                        d3 = (C0640D) o2.f6595D.get(i2);
                    }
                    addTargets(d3, arrayList);
                    i2++;
                }
            } else if (E0.e(d4.f6559e) && E0.e(d4.f6560f)) {
                int size2 = arrayList.size();
                while (i2 < size2) {
                    d4.b(arrayList.get(i2));
                    i2++;
                }
            }
        }
    }

    public void animateToEnd(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    public void animateToStart(Object obj, Runnable runnable) {
        obj.getClass();
        throw new ClassCastException();
    }

    public final boolean b(Object obj) {
        return obj instanceof C0640D;
    }

    public void beginDelayedTransition(ViewGroup viewGroup, Object obj) {
        C0647K.beginDelayedTransition(viewGroup, (C0640D) obj);
    }

    public final Object c(Object obj) {
        if (obj != null) {
            return ((C0640D) obj).clone();
        }
        return null;
    }

    public final Object f(Object obj, Object obj2, Object obj3) {
        C0640D d3 = (C0640D) obj;
        C0640D d4 = (C0640D) obj2;
        C0640D d5 = (C0640D) obj3;
        if (d3 != null && d4 != null) {
            O o2 = new O();
            o2.D(d3);
            o2.D(d4);
            o2.E(1);
            d3 = o2;
        } else if (d3 == null) {
            if (d4 != null) {
                d3 = d4;
            } else {
                d3 = null;
            }
        }
        if (d5 == null) {
            return d3;
        }
        O o3 = new O();
        if (d3 != null) {
            o3.D(d3);
        }
        o3.D(d5);
        return o3;
    }

    public final Object g(Object obj, Object obj2) {
        O o2 = new O();
        if (obj != null) {
            o2.D((C0640D) obj);
        }
        o2.D((C0640D) obj2);
        return o2;
    }

    public final Object h(Object obj) {
        if (obj == null) {
            return null;
        }
        O o2 = new O();
        o2.D((C0640D) obj);
        return o2;
    }

    public void removeTarget(Object obj, View view) {
        if (obj != null) {
            ((C0640D) obj).w(view);
        }
    }

    public void replaceTargets(Object obj, @SuppressLint({"UnknownNullness"}) ArrayList<View> arrayList, @SuppressLint({"UnknownNullness"}) ArrayList<View> arrayList2) {
        int i2;
        C0640D d3;
        C0640D d4 = (C0640D) obj;
        int i3 = 0;
        if (d4 instanceof O) {
            O o2 = (O) d4;
            int size = o2.f6595D.size();
            while (i3 < size) {
                if (i3 < 0 || i3 >= o2.f6595D.size()) {
                    d3 = null;
                } else {
                    d3 = (C0640D) o2.f6595D.get(i3);
                }
                replaceTargets(d3, arrayList, arrayList2);
                i3++;
            }
        } else if (E0.e(d4.f6559e)) {
            ArrayList arrayList3 = d4.f6560f;
            if (arrayList3.size() == arrayList.size() && arrayList3.containsAll(arrayList)) {
                if (arrayList2 == null) {
                    i2 = 0;
                } else {
                    i2 = arrayList2.size();
                }
                while (i3 < i2) {
                    d4.b(arrayList2.get(i3));
                    i3++;
                }
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    d4.w(arrayList.get(size2));
                }
            }
        }
    }

    public void scheduleHideFragmentView(Object obj, View view, ArrayList<View> arrayList) {
        ((C0640D) obj).a(new C0665p(view, arrayList));
    }

    public void scheduleRemoveTargets(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((C0640D) obj).a(new C0666q(this, obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    public void setCurrentPlayTime(Object obj, float f2) {
        obj.getClass();
        throw new ClassCastException();
    }

    public void setEpicenter(Object obj, View view) {
        if (view != null) {
            E0.d(view, new Rect());
            ((C0640D) obj).setEpicenterCallback(new C0640D.a());
        }
    }

    public void setListenerForTransitionEnd(D d3, Object obj, e eVar, Runnable runnable) {
        setListenerForTransitionEnd(d3, obj, eVar, (Runnable) null, runnable);
    }

    public void setSharedElementTargets(Object obj, View view, ArrayList<View> arrayList) {
        O o2 = (O) obj;
        ArrayList arrayList2 = o2.f6560f;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            E0.a(arrayList.get(i2), arrayList2);
        }
        arrayList2.add(view);
        arrayList.add(view);
        addTargets(o2, arrayList);
    }

    public void swapSharedElementTargets(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        O o2 = (O) obj;
        if (o2 != null) {
            ArrayList arrayList3 = o2.f6560f;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            replaceTargets(o2, arrayList, arrayList2);
        }
    }

    public void setListenerForTransitionEnd(D d3, Object obj, e eVar, Runnable runnable, Runnable runnable2) {
        C0640D d4 = (C0640D) obj;
        eVar.setOnCancelListener(new C0663n(runnable, d4, runnable2));
        d4.a(new r(runnable2));
    }

    public void setEpicenter(Object obj, Rect rect) {
        if (obj != null) {
            ((C0640D) obj).setEpicenterCallback(new C0640D.a());
        }
    }
}
