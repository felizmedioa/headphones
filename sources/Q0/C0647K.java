package q0;

import android.view.ViewGroup;
import com.syrstore.buds3prosamsung.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import s.C0699b;

/* renamed from: q0.K  reason: case insensitive filesystem */
public class C0647K {

    /* renamed from: c  reason: collision with root package name */
    public static final C0650a f6588c = new C0650a();

    /* renamed from: d  reason: collision with root package name */
    public static final ThreadLocal f6589d = new ThreadLocal();

    /* renamed from: e  reason: collision with root package name */
    public static final ArrayList f6590e = new ArrayList();

    /* renamed from: a  reason: collision with root package name */
    public final C0699b f6591a = new C0699b();

    /* renamed from: b  reason: collision with root package name */
    public final C0699b f6592b = new C0699b();

    /* JADX WARNING: type inference failed for: r3v1, types: [android.view.ViewTreeObserver$OnPreDrawListener, java.lang.Object, android.view.View$OnAttachStateChangeListener, q0.J] */
    public static void a(C0672x xVar, C0640D d3) {
        ViewGroup viewGroup = xVar.f6680a;
        ArrayList arrayList = f6590e;
        if (!arrayList.contains(viewGroup)) {
            C0672x xVar2 = (C0672x) viewGroup.getTag(R.id.transition_current_scene);
            if (d3 == null) {
                if (xVar2 != null) {
                    xVar2.exit();
                }
                xVar.enter();
                return;
            }
            arrayList.add(viewGroup);
            C0640D i2 = d3.clone();
            c(viewGroup, i2);
            xVar.enter();
            ? obj = new Object();
            obj.f6586a = i2;
            obj.f6587b = viewGroup;
            viewGroup.addOnAttachStateChangeListener(obj);
            viewGroup.getViewTreeObserver().addOnPreDrawListener(obj);
        }
    }

    public static C0699b b() {
        C0699b bVar;
        ThreadLocal threadLocal = f6589d;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (bVar = (C0699b) weakReference.get()) != null) {
            return bVar;
        }
        C0699b bVar2 = new C0699b();
        threadLocal.set(new WeakReference(bVar2));
        return bVar2;
    }

    public static void beginDelayedTransition(ViewGroup viewGroup) {
        beginDelayedTransition(viewGroup, (C0640D) null);
    }

    public static void c(ViewGroup viewGroup, C0640D d3) {
        ArrayList arrayList = (ArrayList) b().getOrDefault(viewGroup, (Object) null);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((C0640D) it.next()).pause(viewGroup);
            }
        }
        if (d3 != null) {
            d3.g(viewGroup, true);
        }
        C0672x xVar = (C0672x) viewGroup.getTag(R.id.transition_current_scene);
        if (xVar != null) {
            xVar.exit();
        }
    }

    public static void endTransitions(ViewGroup viewGroup) {
        f6590e.remove(viewGroup);
        ArrayList arrayList = (ArrayList) b().getOrDefault(viewGroup, (Object) null);
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                ((C0640D) arrayList2.get(size)).m(viewGroup);
            }
        }
    }

    public static void go(C0672x xVar) {
        a(xVar, f6588c);
    }

    public void setTransition(C0672x xVar, C0640D d3) {
        this.f6591a.put(xVar, d3);
    }

    public void transitionTo(C0672x xVar) {
        C0640D d3;
        C0699b bVar;
        C0672x xVar2 = (C0672x) xVar.f6680a.getTag(R.id.transition_current_scene);
        if ((xVar2 == null || (bVar = (C0699b) this.f6592b.getOrDefault(xVar, (Object) null)) == null || (d3 = (C0640D) bVar.getOrDefault(xVar2, (Object) null)) == null) && (d3 = (C0640D) this.f6591a.getOrDefault(xVar, (Object) null)) == null) {
            d3 = f6588c;
        }
        a(xVar, d3);
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [android.view.ViewTreeObserver$OnPreDrawListener, java.lang.Object, android.view.View$OnAttachStateChangeListener, q0.J] */
    public static void beginDelayedTransition(ViewGroup viewGroup, C0640D d3) {
        ArrayList arrayList = f6590e;
        if (!arrayList.contains(viewGroup) && viewGroup.isLaidOut()) {
            arrayList.add(viewGroup);
            if (d3 == null) {
                d3 = f6588c;
            }
            C0640D i2 = d3.clone();
            c(viewGroup, i2);
            viewGroup.setTag(R.id.transition_current_scene, (Object) null);
            ? obj = new Object();
            obj.f6586a = i2;
            obj.f6587b = viewGroup;
            viewGroup.addOnAttachStateChangeListener(obj);
            viewGroup.getViewTreeObserver().addOnPreDrawListener(obj);
        }
    }

    public static void go(C0672x xVar, C0640D d3) {
        a(xVar, d3);
    }

    public void setTransition(C0672x xVar, C0672x xVar2, C0640D d3) {
        C0699b bVar = this.f6592b;
        C0699b bVar2 = (C0699b) bVar.getOrDefault(xVar2, (Object) null);
        if (bVar2 == null) {
            bVar2 = new C0699b();
            bVar.put(xVar2, bVar2);
        }
        bVar2.put(xVar, d3);
    }
}
