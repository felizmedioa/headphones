package u0;

import S.C0167x0;
import T.h;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;

public final class p extends C0739j {

    /* renamed from: a  reason: collision with root package name */
    public final n f7039a = new n(this, 0);

    /* renamed from: b  reason: collision with root package name */
    public final n f7040b = new n(this, 1);

    /* renamed from: c  reason: collision with root package name */
    public o f7041c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ m f7042d;

    public p(m mVar) {
        this.f7042d = mVar;
    }

    public final void a() {
        int a3;
        boolean z2;
        int i2;
        m mVar = this.f7042d;
        int i3 = 16908360;
        C0167x0.removeAccessibilityAction(mVar, 16908360);
        C0167x0.removeAccessibilityAction(mVar, 16908361);
        C0167x0.removeAccessibilityAction(mVar, 16908358);
        C0167x0.removeAccessibilityAction(mVar, 16908359);
        if (mVar.getAdapter() != null && (a3 = mVar.getAdapter().a()) != 0 && mVar.f7033r) {
            int orientation = mVar.getOrientation();
            n nVar = this.f7040b;
            n nVar2 = this.f7039a;
            if (orientation == 0) {
                if (mVar.f7023g.x() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    i2 = 16908360;
                } else {
                    i2 = 16908361;
                }
                if (z2) {
                    i3 = 16908361;
                }
                if (mVar.f7020d < a3 - 1) {
                    C0167x0.replaceAccessibilityAction(mVar, new h.a(i2, (CharSequence) null), (CharSequence) null, nVar2);
                }
                if (mVar.f7020d > 0) {
                    C0167x0.replaceAccessibilityAction(mVar, new h.a(i3, (CharSequence) null), (CharSequence) null, nVar);
                    return;
                }
                return;
            }
            if (mVar.f7020d < a3 - 1) {
                C0167x0.replaceAccessibilityAction(mVar, new h.a(16908359, (CharSequence) null), (CharSequence) null, nVar2);
            }
            if (mVar.f7020d > 0) {
                C0167x0.replaceAccessibilityAction(mVar, new h.a(16908358, (CharSequence) null), (CharSequence) null, nVar);
            }
        }
    }

    public void onAttachAdapter(RecyclerView.a aVar) {
        a();
        if (aVar != null) {
            aVar.registerAdapterDataObserver(this.f7041c);
        }
    }

    public void onDetachAdapter(RecyclerView.a aVar) {
        if (aVar != null) {
            aVar.unregisterAdapterDataObserver(this.f7041c);
        }
    }

    public void onInitialize(C0731b bVar, RecyclerView recyclerView) {
        C0167x0.setImportantForAccessibility(recyclerView, 2);
        this.f7041c = new o(this);
        m mVar = this.f7042d;
        if (mVar.getImportantForAccessibility() == 0) {
            C0167x0.setImportantForAccessibility(mVar, 1);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r8) {
        /*
            r7 = this;
            u0.m r0 = r7.f7042d
            androidx.recyclerview.widget.RecyclerView$a r1 = r0.getAdapter()
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x0025
            int r1 = r0.getOrientation()
            if (r1 != r3) goto L_0x001a
            androidx.recyclerview.widget.RecyclerView$a r1 = r0.getAdapter()
            int r1 = r1.a()
        L_0x0018:
            r4 = 0
            goto L_0x0027
        L_0x001a:
            androidx.recyclerview.widget.RecyclerView$a r1 = r0.getAdapter()
            int r1 = r1.a()
            r4 = r1
            r1 = 0
            goto L_0x0027
        L_0x0025:
            r1 = 0
            goto L_0x0018
        L_0x0027:
            T.h r5 = new T.h
            r5.<init>((android.view.accessibility.AccessibilityNodeInfo) r8)
            T.l r6 = new T.l
            android.view.accessibility.AccessibilityNodeInfo$CollectionInfo r1 = android.view.accessibility.AccessibilityNodeInfo.CollectionInfo.obtain(r1, r4, r2, r2)
            r6.<init>(r1)
            r5.setCollectionInfo(r6)
            androidx.recyclerview.widget.RecyclerView$a r1 = r0.getAdapter()
            if (r1 != 0) goto L_0x003f
            goto L_0x0060
        L_0x003f:
            int r1 = r1.a()
            if (r1 == 0) goto L_0x0060
            boolean r2 = r0.f7033r
            if (r2 != 0) goto L_0x004a
            goto L_0x0060
        L_0x004a:
            int r2 = r0.f7020d
            if (r2 <= 0) goto L_0x0053
            r2 = 8192(0x2000, float:1.14794E-41)
            r8.addAction(r2)
        L_0x0053:
            int r0 = r0.f7020d
            int r1 = r1 - r3
            if (r0 >= r1) goto L_0x005d
            r0 = 4096(0x1000, float:5.74E-42)
            r8.addAction(r0)
        L_0x005d:
            r8.setScrollable(r3)
        L_0x0060:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.p.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
    }

    public void onRestorePendingState() {
        a();
    }

    public void onRvInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        accessibilityEvent.setSource(this.f7042d);
        accessibilityEvent.setClassName("androidx.viewpager.widget.ViewPager");
    }

    public void onSetLayoutDirection() {
        a();
    }

    public void onSetNewCurrentItem() {
        a();
    }

    public void onSetOrientation() {
        a();
    }

    public void onSetUserInputEnabled() {
        a();
    }
}
