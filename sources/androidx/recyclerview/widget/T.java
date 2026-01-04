package androidx.recyclerview.widget;

import S.C0123b;
import T.h;
import T.p;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

public class T extends C0123b {

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f3758d;

    /* renamed from: e  reason: collision with root package name */
    public final a f3759e;

    public static class a extends C0123b {

        /* renamed from: d  reason: collision with root package name */
        public final T f3760d;

        /* renamed from: e  reason: collision with root package name */
        public final WeakHashMap f3761e = new WeakHashMap();

        public a(T t2) {
            this.f3760d = t2;
        }

        public final boolean a(View view, AccessibilityEvent accessibilityEvent) {
            C0123b bVar = (C0123b) this.f3761e.get(view);
            if (bVar != null) {
                return bVar.a(view, accessibilityEvent);
            }
            return this.f1603a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        public final p b(View view) {
            C0123b bVar = (C0123b) this.f3761e.get(view);
            if (bVar != null) {
                return bVar.b(view);
            }
            return super.b(view);
        }

        public final boolean c(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            C0123b bVar = (C0123b) this.f3761e.get(viewGroup);
            if (bVar != null) {
                return bVar.c(viewGroup, view, accessibilityEvent);
            }
            return this.f1603a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }

        public final boolean d(View view, int i2, Bundle bundle) {
            T t2 = this.f3760d;
            if (!t2.f3758d.J()) {
                RecyclerView recyclerView = t2.f3758d;
                if (recyclerView.getLayoutManager() != null) {
                    C0123b bVar = (C0123b) this.f3761e.get(view);
                    if (bVar != null) {
                        if (bVar.d(view, i2, bundle)) {
                            return true;
                        }
                    } else if (super.d(view, i2, bundle)) {
                        return true;
                    }
                    RecyclerView.k kVar = recyclerView.getLayoutManager().f3639b.f3584b;
                    return false;
                }
            }
            return super.d(view, i2, bundle);
        }

        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            C0123b bVar = (C0123b) this.f3761e.get(view);
            if (bVar != null) {
                bVar.onInitializeAccessibilityEvent(view, accessibilityEvent);
            } else {
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            }
        }

        public void onInitializeAccessibilityNodeInfo(View view, h hVar) {
            T t2 = this.f3760d;
            if (!t2.f3758d.J()) {
                RecyclerView recyclerView = t2.f3758d;
                if (recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().I(view, hVar);
                    C0123b bVar = (C0123b) this.f3761e.get(view);
                    if (bVar != null) {
                        bVar.onInitializeAccessibilityNodeInfo(view, hVar);
                        return;
                    } else {
                        super.onInitializeAccessibilityNodeInfo(view, hVar);
                        return;
                    }
                }
            }
            super.onInitializeAccessibilityNodeInfo(view, hVar);
        }

        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            C0123b bVar = (C0123b) this.f3761e.get(view);
            if (bVar != null) {
                bVar.onPopulateAccessibilityEvent(view, accessibilityEvent);
            } else {
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            }
        }

        public void sendAccessibilityEvent(View view, int i2) {
            C0123b bVar = (C0123b) this.f3761e.get(view);
            if (bVar != null) {
                bVar.sendAccessibilityEvent(view, i2);
            } else {
                super.sendAccessibilityEvent(view, i2);
            }
        }

        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            C0123b bVar = (C0123b) this.f3761e.get(view);
            if (bVar != null) {
                bVar.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            } else {
                super.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            }
        }
    }

    public T(RecyclerView recyclerView) {
        this.f3758d = recyclerView;
        a aVar = this.f3759e;
        if (aVar != null) {
            this.f3759e = aVar;
        } else {
            this.f3759e = new a(this);
        }
    }

    public final boolean d(View view, int i2, Bundle bundle) {
        if (super.d(view, i2, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.f3758d;
        if (recyclerView.J() || recyclerView.getLayoutManager() == null) {
            return false;
        }
        RecyclerView.f layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.f3639b;
        return layoutManager.K(recyclerView2.f3584b, recyclerView2.f3593f0, i2, bundle);
    }

    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        if ((view instanceof RecyclerView) && !this.f3758d.J()) {
            RecyclerView recyclerView = (RecyclerView) view;
            if (recyclerView.getLayoutManager() != null) {
                recyclerView.getLayoutManager().onInitializeAccessibilityEvent(accessibilityEvent);
            }
        }
    }

    public void onInitializeAccessibilityNodeInfo(View view, h hVar) {
        super.onInitializeAccessibilityNodeInfo(view, hVar);
        RecyclerView recyclerView = this.f3758d;
        if (!recyclerView.J() && recyclerView.getLayoutManager() != null) {
            RecyclerView.f layoutManager = recyclerView.getLayoutManager();
            RecyclerView recyclerView2 = layoutManager.f3639b;
            layoutManager.onInitializeAccessibilityNodeInfo(recyclerView2.f3584b, recyclerView2.f3593f0, hVar);
        }
    }
}
