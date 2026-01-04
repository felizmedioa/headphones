package androidx.lifecycle;

import I.c;
import Q1.g;
import Q1.l;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import o.C0603a;
import p.C0627a;
import p.C0628b;
import p.C0629c;
import p.C0630d;

/* renamed from: androidx.lifecycle.y  reason: case insensitive filesystem */
public class C0309y extends C0302q {

    /* renamed from: i  reason: collision with root package name */
    public static final a f3493i = new a((g) null);

    /* renamed from: a  reason: collision with root package name */
    public final boolean f3494a;

    /* renamed from: b  reason: collision with root package name */
    public C0627a f3495b;

    /* renamed from: c  reason: collision with root package name */
    public C0301p f3496c;

    /* renamed from: d  reason: collision with root package name */
    public final WeakReference f3497d;

    /* renamed from: e  reason: collision with root package name */
    public int f3498e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f3499f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f3500g;
    public final ArrayList h;

    /* renamed from: androidx.lifecycle.y$a */
    public static final class a {
        public a(g gVar) {
        }
    }

    /* renamed from: androidx.lifecycle.y$b */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public C0301p f3501a;

        /* renamed from: b  reason: collision with root package name */
        public C0306v f3502b;

        public b(C0307w wVar, C0301p pVar) {
            C0306v vVar;
            l.checkNotNullParameter(pVar, "initialState");
            l.checkNotNull(wVar);
            HashMap hashMap = C0310z.f3503a;
            l.checkNotNullParameter(wVar, "object");
            boolean z2 = wVar instanceof C0306v;
            boolean z3 = wVar instanceof C0291f;
            if (z2 && z3) {
                vVar = new DefaultLifecycleObserverAdapter((C0291f) wVar, (C0306v) wVar);
            } else if (z3) {
                vVar = new DefaultLifecycleObserverAdapter((C0291f) wVar, (C0306v) null);
            } else if (z2) {
                vVar = (C0306v) wVar;
            } else {
                Class<?> cls = wVar.getClass();
                if (C0310z.c(cls) == 2) {
                    Object obj = C0310z.f3504b.get(cls);
                    l.checkNotNull(obj);
                    List list = (List) obj;
                    if (list.size() == 1) {
                        C0310z.a((Constructor) list.get(0), wVar);
                        vVar = new SingleGeneratedAdapterObserver((C0294i) null);
                    } else {
                        int size = list.size();
                        C0294i[] iVarArr = new C0294i[size];
                        for (int i2 = 0; i2 < size; i2++) {
                            C0310z.a((Constructor) list.get(i2), wVar);
                            iVarArr[i2] = null;
                        }
                        vVar = new CompositeGeneratedAdaptersObserver(iVarArr);
                    }
                } else {
                    vVar = new ReflectiveGenericLifecycleObserver(wVar);
                }
            }
            this.f3502b = vVar;
            this.f3501a = pVar;
        }

        public final void dispatchEvent(C0308x xVar, C0300o oVar) {
            l.checkNotNullParameter(oVar, "event");
            C0301p a3 = oVar.a();
            a aVar = C0309y.f3493i;
            C0301p pVar = this.f3501a;
            aVar.getClass();
            l.checkNotNullParameter(pVar, "state1");
            if (a3.compareTo(pVar) < 0) {
                pVar = a3;
            }
            this.f3501a = pVar;
            C0306v vVar = this.f3502b;
            l.checkNotNull(xVar);
            vVar.onStateChanged(xVar, oVar);
            this.f3501a = a3;
        }

        public final void setLifecycleObserver(C0306v vVar) {
            l.checkNotNullParameter(vVar, "<set-?>");
            this.f3502b = vVar;
        }

        public final void setState(C0301p pVar) {
            l.checkNotNullParameter(pVar, "<set-?>");
            this.f3501a = pVar;
        }
    }

    public /* synthetic */ C0309y(C0308x xVar, boolean z2, g gVar) {
        this(xVar, z2);
    }

    public final C0301p a() {
        return this.f3496c;
    }

    public void addObserver(C0307w wVar) {
        Object obj;
        C0308x xVar;
        boolean z2;
        C0300o oVar;
        l.checkNotNullParameter(wVar, "observer");
        c("addObserver");
        C0301p pVar = this.f3496c;
        C0301p pVar2 = C0301p.f3484a;
        if (pVar != pVar2) {
            pVar2 = C0301p.f3485b;
        }
        b bVar = new b(wVar, pVar2);
        C0627a aVar = this.f3495b;
        C0629c a3 = aVar.a(wVar);
        if (a3 != null) {
            obj = a3.f6524b;
        } else {
            HashMap hashMap = aVar.f6521e;
            C0629c cVar = new C0629c(wVar, bVar);
            aVar.f6535d++;
            C0629c cVar2 = aVar.f6533b;
            if (cVar2 == null) {
                aVar.f6532a = cVar;
                aVar.f6533b = cVar;
            } else {
                cVar2.f6525c = cVar;
                cVar.f6526d = cVar2;
                aVar.f6533b = cVar;
            }
            hashMap.put(wVar, cVar);
            obj = null;
        }
        if (((b) obj) == null && (xVar = (C0308x) this.f3497d.get()) != null) {
            if (this.f3498e != 0 || this.f3499f) {
                z2 = true;
            } else {
                z2 = false;
            }
            C0301p b3 = b(wVar);
            this.f3498e++;
            while (bVar.f3501a.compareTo(b3) < 0 && this.f3495b.f6521e.containsKey(wVar)) {
                this.h.add(bVar.f3501a);
                C0298m mVar = C0300o.Companion;
                C0301p pVar3 = bVar.f3501a;
                mVar.getClass();
                l.checkNotNullParameter(pVar3, "state");
                int ordinal = pVar3.ordinal();
                if (ordinal == 1) {
                    oVar = C0300o.ON_CREATE;
                } else if (ordinal == 2) {
                    oVar = C0300o.ON_START;
                } else if (ordinal != 3) {
                    oVar = null;
                } else {
                    oVar = C0300o.ON_RESUME;
                }
                if (oVar != null) {
                    bVar.dispatchEvent(xVar, oVar);
                    ArrayList arrayList = this.h;
                    arrayList.remove(arrayList.size() - 1);
                    b3 = b(wVar);
                } else {
                    throw new IllegalStateException("no event up from " + bVar.f3501a);
                }
            }
            if (!z2) {
                e();
            }
            this.f3498e--;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: androidx.lifecycle.p} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final androidx.lifecycle.C0301p b(androidx.lifecycle.C0307w r5) {
        /*
            r4 = this;
            p.a r0 = r4.f3495b
            java.util.HashMap r0 = r0.f6521e
            boolean r1 = r0.containsKey(r5)
            r2 = 0
            if (r1 == 0) goto L_0x0014
            java.lang.Object r5 = r0.get(r5)
            p.c r5 = (p.C0629c) r5
            p.c r5 = r5.f6526d
            goto L_0x0015
        L_0x0014:
            r5 = r2
        L_0x0015:
            if (r5 == 0) goto L_0x0020
            java.lang.Object r5 = r5.f6524b
            androidx.lifecycle.y$b r5 = (androidx.lifecycle.C0309y.b) r5
            if (r5 == 0) goto L_0x0020
            androidx.lifecycle.p r5 = r5.f3501a
            goto L_0x0021
        L_0x0020:
            r5 = r2
        L_0x0021:
            java.util.ArrayList r0 = r4.h
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L_0x0036
            int r1 = r0.size()
            int r1 = r1 + -1
            java.lang.Object r0 = r0.get(r1)
            r2 = r0
            androidx.lifecycle.p r2 = (androidx.lifecycle.C0301p) r2
        L_0x0036:
            androidx.lifecycle.p r0 = r4.f3496c
            androidx.lifecycle.y$a r1 = f3493i
            r1.getClass()
            java.lang.String r1 = "state1"
            Q1.l.checkNotNullParameter(r0, r1)
            if (r5 == 0) goto L_0x004b
            int r3 = r5.compareTo(r0)
            if (r3 >= 0) goto L_0x004b
            goto L_0x004c
        L_0x004b:
            r5 = r0
        L_0x004c:
            Q1.l.checkNotNullParameter(r5, r1)
            if (r2 == 0) goto L_0x0058
            int r0 = r2.compareTo(r5)
            if (r0 >= 0) goto L_0x0058
            return r2
        L_0x0058:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.C0309y.b(androidx.lifecycle.w):androidx.lifecycle.p");
    }

    public final void c(String str) {
        if (this.f3494a && !C0603a.b().f6368a.a()) {
            throw new IllegalStateException(c.l("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void d(C0301p pVar) {
        C0301p pVar2 = this.f3496c;
        if (pVar2 != pVar) {
            C0301p pVar3 = C0301p.f3485b;
            C0301p pVar4 = C0301p.f3484a;
            if (pVar2 == pVar3 && pVar == pVar4) {
                throw new IllegalStateException(("no event down from " + this.f3496c + " in component " + this.f3497d.get()).toString());
            }
            this.f3496c = pVar;
            if (this.f3499f || this.f3498e != 0) {
                this.f3500g = true;
                return;
            }
            this.f3499f = true;
            e();
            this.f3499f = false;
            if (this.f3496c == pVar4) {
                this.f3495b = new C0627a();
            }
        }
    }

    public final void e() {
        C0300o oVar;
        C0300o oVar2;
        C0308x xVar = (C0308x) this.f3497d.get();
        if (xVar != null) {
            while (true) {
                C0627a aVar = this.f3495b;
                if (aVar.f6535d != 0) {
                    C0629c cVar = aVar.f6532a;
                    l.checkNotNull(cVar);
                    C0301p pVar = ((b) cVar.f6524b).f3501a;
                    C0629c cVar2 = this.f3495b.f6533b;
                    l.checkNotNull(cVar2);
                    C0301p pVar2 = ((b) cVar2.f6524b).f3501a;
                    if (pVar == pVar2 && this.f3496c == pVar2) {
                        break;
                    }
                    this.f3500g = false;
                    C0301p pVar3 = this.f3496c;
                    C0629c cVar3 = this.f3495b.f6532a;
                    l.checkNotNull(cVar3);
                    if (pVar3.compareTo(((b) cVar3.f6524b).f3501a) < 0) {
                        C0627a aVar2 = this.f3495b;
                        C0628b bVar = new C0628b(aVar2.f6533b, aVar2.f6532a, 1);
                        aVar2.f6534c.put(bVar, Boolean.FALSE);
                        l.checkNotNullExpressionValue(bVar, "observerMap.descendingIterator()");
                        while (bVar.hasNext() && !this.f3500g) {
                            Map.Entry entry = (Map.Entry) bVar.next();
                            l.checkNotNullExpressionValue(entry, "next()");
                            C0307w wVar = (C0307w) entry.getKey();
                            b bVar2 = (b) entry.getValue();
                            while (bVar2.f3501a.compareTo(this.f3496c) > 0 && !this.f3500g && this.f3495b.f6521e.containsKey(wVar)) {
                                C0298m mVar = C0300o.Companion;
                                C0301p pVar4 = bVar2.f3501a;
                                mVar.getClass();
                                l.checkNotNullParameter(pVar4, "state");
                                int ordinal = pVar4.ordinal();
                                if (ordinal == 2) {
                                    oVar2 = C0300o.ON_DESTROY;
                                } else if (ordinal == 3) {
                                    oVar2 = C0300o.ON_STOP;
                                } else if (ordinal != 4) {
                                    oVar2 = null;
                                } else {
                                    oVar2 = C0300o.ON_PAUSE;
                                }
                                if (oVar2 != null) {
                                    this.h.add(oVar2.a());
                                    bVar2.dispatchEvent(xVar, oVar2);
                                    ArrayList arrayList = this.h;
                                    arrayList.remove(arrayList.size() - 1);
                                } else {
                                    throw new IllegalStateException("no event down from " + bVar2.f3501a);
                                }
                            }
                        }
                    }
                    C0629c cVar4 = this.f3495b.f6533b;
                    if (!this.f3500g && cVar4 != null && this.f3496c.compareTo(((b) cVar4.f6524b).f3501a) > 0) {
                        C0627a aVar3 = this.f3495b;
                        aVar3.getClass();
                        C0630d dVar = new C0630d(aVar3);
                        aVar3.f6534c.put(dVar, Boolean.FALSE);
                        l.checkNotNullExpressionValue(dVar, "observerMap.iteratorWithAdditions()");
                        while (dVar.hasNext() && !this.f3500g) {
                            Map.Entry entry2 = (Map.Entry) dVar.next();
                            C0307w wVar2 = (C0307w) entry2.getKey();
                            b bVar3 = (b) entry2.getValue();
                            while (bVar3.f3501a.compareTo(this.f3496c) < 0 && !this.f3500g && this.f3495b.f6521e.containsKey(wVar2)) {
                                this.h.add(bVar3.f3501a);
                                C0298m mVar2 = C0300o.Companion;
                                C0301p pVar5 = bVar3.f3501a;
                                mVar2.getClass();
                                l.checkNotNullParameter(pVar5, "state");
                                int ordinal2 = pVar5.ordinal();
                                if (ordinal2 == 1) {
                                    oVar = C0300o.ON_CREATE;
                                } else if (ordinal2 == 2) {
                                    oVar = C0300o.ON_START;
                                } else if (ordinal2 != 3) {
                                    oVar = null;
                                } else {
                                    oVar = C0300o.ON_RESUME;
                                }
                                if (oVar != null) {
                                    bVar3.dispatchEvent(xVar, oVar);
                                    ArrayList arrayList2 = this.h;
                                    arrayList2.remove(arrayList2.size() - 1);
                                } else {
                                    throw new IllegalStateException("no event up from " + bVar3.f3501a);
                                }
                            }
                        }
                    }
                } else {
                    break;
                }
            }
            this.f3500g = false;
            return;
        }
        throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
    }

    public void handleLifecycleEvent(C0300o oVar) {
        l.checkNotNullParameter(oVar, "event");
        c("handleLifecycleEvent");
        d(oVar.a());
    }

    public void markState(C0301p pVar) {
        l.checkNotNullParameter(pVar, "state");
        c("markState");
        setCurrentState(pVar);
    }

    public void removeObserver(C0307w wVar) {
        l.checkNotNullParameter(wVar, "observer");
        c("removeObserver");
        this.f3495b.b(wVar);
    }

    public void setCurrentState(C0301p pVar) {
        l.checkNotNullParameter(pVar, "state");
        c("setCurrentState");
        d(pVar);
    }

    public C0309y(C0308x xVar, boolean z2) {
        this.f3494a = z2;
        this.f3495b = new C0627a();
        this.f3496c = C0301p.f3485b;
        this.h = new ArrayList();
        this.f3497d = new WeakReference(xVar);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C0309y(C0308x xVar) {
        this(xVar, true);
        l.checkNotNullParameter(xVar, "provider");
    }
}
