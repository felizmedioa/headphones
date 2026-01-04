package androidx.recyclerview.widget;

import S.C0121a;
import S.C0123b;
import S.C0167x0;
import S.J;
import S.K;
import S.M;
import a0.C0213b;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.recyclerview.widget.T;
import b0.C0344f;
import com.syrstore.buds3prosamsung.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import l0.C0505a;
import m0.C0517a;
import m0.s;
import s.C0709l;
import u0.C0738i;

public class RecyclerView extends ViewGroup implements J, K {

    /* renamed from: A0  reason: collision with root package name */
    public static final C0344f f3554A0 = new C0344f(1);

    /* renamed from: v0  reason: collision with root package name */
    public static final int[] f3555v0 = {16843830};

    /* renamed from: w0  reason: collision with root package name */
    public static final boolean f3556w0;

    /* renamed from: x0  reason: collision with root package name */
    public static final boolean f3557x0 = true;

    /* renamed from: y0  reason: collision with root package name */
    public static final boolean f3558y0 = true;

    /* renamed from: z0  reason: collision with root package name */
    public static final Class[] f3559z0;

    /* renamed from: A  reason: collision with root package name */
    public ArrayList f3560A;

    /* renamed from: B  reason: collision with root package name */
    public boolean f3561B;

    /* renamed from: C  reason: collision with root package name */
    public boolean f3562C;

    /* renamed from: D  reason: collision with root package name */
    public int f3563D;

    /* renamed from: E  reason: collision with root package name */
    public int f3564E;

    /* renamed from: F  reason: collision with root package name */
    public c f3565F;

    /* renamed from: G  reason: collision with root package name */
    public EdgeEffect f3566G;

    /* renamed from: H  reason: collision with root package name */
    public EdgeEffect f3567H;

    /* renamed from: I  reason: collision with root package name */
    public EdgeEffect f3568I;

    /* renamed from: J  reason: collision with root package name */
    public EdgeEffect f3569J;

    /* renamed from: K  reason: collision with root package name */
    public d f3570K;

    /* renamed from: L  reason: collision with root package name */
    public int f3571L;

    /* renamed from: M  reason: collision with root package name */
    public int f3572M;
    public VelocityTracker N;

    /* renamed from: O  reason: collision with root package name */
    public int f3573O;

    /* renamed from: P  reason: collision with root package name */
    public int f3574P;

    /* renamed from: Q  reason: collision with root package name */
    public int f3575Q;

    /* renamed from: R  reason: collision with root package name */
    public int f3576R;

    /* renamed from: S  reason: collision with root package name */
    public int f3577S;

    /* renamed from: T  reason: collision with root package name */
    public h f3578T;

    /* renamed from: U  reason: collision with root package name */
    public final int f3579U;

    /* renamed from: V  reason: collision with root package name */
    public final int f3580V;

    /* renamed from: W  reason: collision with root package name */
    public final float f3581W;

    /* renamed from: a  reason: collision with root package name */
    public final O f3582a;

    /* renamed from: a0  reason: collision with root package name */
    public final float f3583a0;

    /* renamed from: b  reason: collision with root package name */
    public final k f3584b;

    /* renamed from: b0  reason: collision with root package name */
    public boolean f3585b0;

    /* renamed from: c  reason: collision with root package name */
    public P f3586c;

    /* renamed from: c0  reason: collision with root package name */
    public final S f3587c0;

    /* renamed from: d  reason: collision with root package name */
    public final C0312b f3588d;

    /* renamed from: d0  reason: collision with root package name */
    public r f3589d0;

    /* renamed from: e  reason: collision with root package name */
    public final C0314d f3590e;

    /* renamed from: e0  reason: collision with root package name */
    public final C0327q f3591e0;

    /* renamed from: f  reason: collision with root package name */
    public final e0 f3592f;

    /* renamed from: f0  reason: collision with root package name */
    public final m f3593f0;

    /* renamed from: g  reason: collision with root package name */
    public boolean f3594g;

    /* renamed from: g0  reason: collision with root package name */
    public i f3595g0;
    public final m0.k h;

    /* renamed from: h0  reason: collision with root package name */
    public ArrayList f3596h0;

    /* renamed from: i  reason: collision with root package name */
    public final Rect f3597i;

    /* renamed from: i0  reason: collision with root package name */
    public boolean f3598i0;

    /* renamed from: j  reason: collision with root package name */
    public final Rect f3599j;

    /* renamed from: j0  reason: collision with root package name */
    public boolean f3600j0;

    /* renamed from: k  reason: collision with root package name */
    public final RectF f3601k;

    /* renamed from: k0  reason: collision with root package name */
    public final I f3602k0;

    /* renamed from: l  reason: collision with root package name */
    public a f3603l;

    /* renamed from: l0  reason: collision with root package name */
    public boolean f3604l0;

    /* renamed from: m  reason: collision with root package name */
    public f f3605m;

    /* renamed from: m0  reason: collision with root package name */
    public T f3606m0;

    /* renamed from: n  reason: collision with root package name */
    public final ArrayList f3607n;

    /* renamed from: n0  reason: collision with root package name */
    public final int[] f3608n0;

    /* renamed from: o  reason: collision with root package name */
    public final ArrayList f3609o;

    /* renamed from: o0  reason: collision with root package name */
    public M f3610o0;

    /* renamed from: p  reason: collision with root package name */
    public m0.n f3611p;

    /* renamed from: p0  reason: collision with root package name */
    public final int[] f3612p0;

    /* renamed from: q  reason: collision with root package name */
    public boolean f3613q;

    /* renamed from: q0  reason: collision with root package name */
    public final int[] f3614q0;

    /* renamed from: r  reason: collision with root package name */
    public boolean f3615r;

    /* renamed from: r0  reason: collision with root package name */
    public final int[] f3616r0;

    /* renamed from: s  reason: collision with root package name */
    public boolean f3617s;

    /* renamed from: s0  reason: collision with root package name */
    public final ArrayList f3618s0;

    /* renamed from: t  reason: collision with root package name */
    public int f3619t;

    /* renamed from: t0  reason: collision with root package name */
    public final C f3620t0;

    /* renamed from: u  reason: collision with root package name */
    public boolean f3621u;

    /* renamed from: u0  reason: collision with root package name */
    public final D f3622u0;

    /* renamed from: v  reason: collision with root package name */
    public boolean f3623v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f3624w;

    /* renamed from: x  reason: collision with root package name */
    public int f3625x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f3626y;

    /* renamed from: z  reason: collision with root package name */
    public final AccessibilityManager f3627z;

    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        public final G f3628a = new Observable();

        /* renamed from: b  reason: collision with root package name */
        public boolean f3629b = false;

        public abstract int a();

        public long b(int i2) {
            return -1;
        }

        public final void bindViewHolder(o oVar, int i2) {
            oVar.f3702c = i2;
            if (this.f3629b) {
                oVar.f3704e = b(i2);
            }
            oVar.f3708j = (oVar.f3708j & -520) | 1;
            O.o.beginSection("RV OnBindView");
            onBindViewHolder(oVar, i2, oVar.c());
            ArrayList arrayList = oVar.f3709k;
            if (arrayList != null) {
                arrayList.clear();
            }
            oVar.f3708j &= -1025;
            ViewGroup.LayoutParams layoutParams = oVar.f3700a.getLayoutParams();
            if (layoutParams instanceof g) {
                ((g) layoutParams).f3659c = true;
            }
            O.o.endSection();
        }

        public abstract o c(ViewGroup viewGroup);

        public boolean d(o oVar) {
            return false;
        }

        public final void notifyDataSetChanged() {
            this.f3628a.notifyChanged();
        }

        public final void notifyItemChanged(int i2) {
            this.f3628a.notifyItemRangeChanged(i2, 1);
        }

        public final void notifyItemInserted(int i2) {
            this.f3628a.notifyItemRangeInserted(i2, 1);
        }

        public final void notifyItemMoved(int i2, int i3) {
            this.f3628a.notifyItemMoved(i2, i3);
        }

        public final void notifyItemRangeChanged(int i2, int i3) {
            this.f3628a.notifyItemRangeChanged(i2, i3);
        }

        public final void notifyItemRangeInserted(int i2, int i3) {
            this.f3628a.notifyItemRangeInserted(i2, i3);
        }

        public final void notifyItemRangeRemoved(int i2, int i3) {
            this.f3628a.notifyItemRangeRemoved(i2, i3);
        }

        public final void notifyItemRemoved(int i2) {
            this.f3628a.notifyItemRangeRemoved(i2, 1);
        }

        public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        }

        public abstract void onBindViewHolder(o oVar, int i2);

        public void onBindViewHolder(o oVar, int i2, List<Object> list) {
            onBindViewHolder(oVar, i2);
        }

        public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        }

        public void onViewAttachedToWindow(o oVar) {
        }

        public void onViewDetachedFromWindow(o oVar) {
        }

        public void onViewRecycled(o oVar) {
        }

        public void registerAdapterDataObserver(b bVar) {
            this.f3628a.registerObserver(bVar);
        }

        public void setHasStableIds(boolean z2) {
            if (!this.f3628a.a()) {
                this.f3629b = z2;
                return;
            }
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }

        public void unregisterAdapterDataObserver(b bVar) {
            this.f3628a.unregisterObserver(bVar);
        }

        public final void notifyItemChanged(int i2, Object obj) {
            this.f3628a.notifyItemRangeChanged(i2, 1, obj);
        }

        public final void notifyItemRangeChanged(int i2, int i3, Object obj) {
            this.f3628a.notifyItemRangeChanged(i2, i3, obj);
        }
    }

    public static abstract class b {
        public void onChanged() {
        }

        public void onItemRangeChanged(int i2, int i3) {
        }

        public void onItemRangeInserted(int i2, int i3) {
        }

        public void onItemRangeMoved(int i2, int i3, int i4) {
        }

        public void onItemRangeRemoved(int i2, int i3) {
        }

        public void onItemRangeChanged(int i2, int i3, Object obj) {
            onItemRangeChanged(i2, i3);
        }
    }

    public static class c {
    }

    public static abstract class d {

        /* renamed from: a  reason: collision with root package name */
        public I f3630a = null;

        /* renamed from: b  reason: collision with root package name */
        public final ArrayList f3631b = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        public long f3632c = 120;

        /* renamed from: d  reason: collision with root package name */
        public long f3633d = 120;

        /* renamed from: e  reason: collision with root package name */
        public long f3634e = 250;

        /* renamed from: f  reason: collision with root package name */
        public long f3635f = 250;

        public static class a {

            /* renamed from: a  reason: collision with root package name */
            public int f3636a;

            /* renamed from: b  reason: collision with root package name */
            public int f3637b;
        }

        public static int e(o oVar) {
            int i2;
            int i3 = oVar.f3708j;
            int i4 = i3 & 14;
            if (oVar.f()) {
                return 4;
            }
            if ((i3 & 4) == 0) {
                int i5 = oVar.f3703d;
                RecyclerView recyclerView = oVar.f3716r;
                if (recyclerView == null) {
                    i2 = -1;
                } else {
                    i2 = recyclerView.D(oVar);
                }
                if (!(i5 == -1 || i2 == -1 || i5 == i2)) {
                    return i4 | 2048;
                }
            }
            return i4;
        }

        public abstract boolean a(o oVar, a aVar, a aVar2);

        public abstract boolean b(o oVar, o oVar2, a aVar, a aVar2);

        public abstract boolean c(o oVar, a aVar, a aVar2);

        public abstract boolean d(o oVar, a aVar, a aVar2);

        public final void dispatchAnimationFinished(o oVar) {
            onAnimationFinished(oVar);
            I i2 = this.f3630a;
            if (i2 != null) {
                i2.onAnimationFinished(oVar);
            }
        }

        public final void dispatchAnimationStarted(o oVar) {
            onAnimationStarted(oVar);
        }

        public final void dispatchAnimationsFinished() {
            ArrayList arrayList = this.f3631b;
            if (arrayList.size() <= 0) {
                arrayList.clear();
            } else {
                arrayList.get(0).getClass();
                throw new ClassCastException();
            }
        }

        public abstract void endAnimation(o oVar);

        public abstract void endAnimations();

        public boolean f(o oVar) {
            return true;
        }

        public boolean g(o oVar, List list) {
            return f(oVar);
        }

        public abstract boolean h();

        public void onAnimationFinished(o oVar) {
        }

        public void onAnimationStarted(o oVar) {
        }

        public abstract void runPendingAnimations();

        public void setAddDuration(long j2) {
            this.f3632c = j2;
        }

        public void setChangeDuration(long j2) {
            this.f3635f = j2;
        }

        public void setMoveDuration(long j2) {
            this.f3634e = j2;
        }

        public void setRemoveDuration(long j2) {
            this.f3633d = j2;
        }
    }

    public static abstract class e {
        @Deprecated
        public void getItemOffsets(Rect rect, int i2, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        @Deprecated
        public void onDraw(Canvas canvas, RecyclerView recyclerView) {
        }

        @Deprecated
        public void onDrawOver(Canvas canvas, RecyclerView recyclerView) {
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, m mVar) {
            getItemOffsets(rect, ((g) view.getLayoutParams()).f3657a.b(), recyclerView);
        }

        public void onDraw(Canvas canvas, RecyclerView recyclerView, m mVar) {
            onDraw(canvas, recyclerView);
        }

        public void onDrawOver(Canvas canvas, RecyclerView recyclerView, m mVar) {
            onDrawOver(canvas, recyclerView);
        }
    }

    public static abstract class f {

        /* renamed from: a  reason: collision with root package name */
        public C0314d f3638a;

        /* renamed from: b  reason: collision with root package name */
        public RecyclerView f3639b;

        /* renamed from: c  reason: collision with root package name */
        public final B0.g f3640c;

        /* renamed from: d  reason: collision with root package name */
        public final B0.g f3641d;

        /* renamed from: e  reason: collision with root package name */
        public l f3642e;

        /* renamed from: f  reason: collision with root package name */
        public boolean f3643f = false;

        /* renamed from: g  reason: collision with root package name */
        public boolean f3644g = false;
        public boolean h = false;

        /* renamed from: i  reason: collision with root package name */
        public boolean f3645i = true;

        /* renamed from: j  reason: collision with root package name */
        public boolean f3646j = true;

        /* renamed from: k  reason: collision with root package name */
        public int f3647k;

        /* renamed from: l  reason: collision with root package name */
        public boolean f3648l;

        /* renamed from: m  reason: collision with root package name */
        public int f3649m;

        /* renamed from: n  reason: collision with root package name */
        public int f3650n;

        /* renamed from: o  reason: collision with root package name */
        public int f3651o;

        /* renamed from: p  reason: collision with root package name */
        public int f3652p;

        public static class a {

            /* renamed from: a  reason: collision with root package name */
            public int f3653a;

            /* renamed from: b  reason: collision with root package name */
            public int f3654b;

            /* renamed from: c  reason: collision with root package name */
            public boolean f3655c;

            /* renamed from: d  reason: collision with root package name */
            public boolean f3656d;
        }

        public f() {
            J j2 = new J(this);
            K k2 = new K(this);
            this.f3640c = new B0.g((s) j2);
            this.f3641d = new B0.g((s) k2);
        }

        public static int C(View view) {
            return ((g) view.getLayoutParams()).f3657a.b();
        }

        public static a D(Context context, AttributeSet attributeSet, int i2, int i3) {
            a aVar = new a();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0505a.f5690a, i2, i3);
            aVar.f3653a = obtainStyledAttributes.getInt(0, 1);
            aVar.f3654b = obtainStyledAttributes.getInt(10, 1);
            aVar.f3655c = obtainStyledAttributes.getBoolean(9, false);
            aVar.f3656d = obtainStyledAttributes.getBoolean(11, false);
            obtainStyledAttributes.recycle();
            return aVar;
        }

        public static boolean G(int i2, int i3, int i4) {
            int mode = View.MeasureSpec.getMode(i3);
            int size = View.MeasureSpec.getSize(i3);
            if (i4 > 0 && i2 != i4) {
                return false;
            }
            if (mode != Integer.MIN_VALUE) {
                if (mode == 0) {
                    return true;
                }
                if (mode == 1073741824 && size == i2) {
                    return true;
                }
                return false;
            } else if (size >= i2) {
                return true;
            } else {
                return false;
            }
        }

        public static int f(int i2, int i3, int i4) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (mode == Integer.MIN_VALUE) {
                return Math.min(size, Math.max(i3, i4));
            }
            if (mode != 1073741824) {
                return Math.max(i3, i4);
            }
            return size;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:7:0x0019, code lost:
            if (r6 == 1073741824) goto L_0x0023;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static int s(boolean r4, int r5, int r6, int r7, int r8) {
            /*
                int r5 = r5 - r7
                r7 = 0
                int r5 = java.lang.Math.max(r7, r5)
                r0 = -2
                r1 = -1
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = 1073741824(0x40000000, float:2.0)
                if (r4 == 0) goto L_0x001e
                if (r8 < 0) goto L_0x0013
            L_0x0010:
                r6 = 1073741824(0x40000000, float:2.0)
                goto L_0x0032
            L_0x0013:
                if (r8 != r1) goto L_0x001b
                if (r6 == r2) goto L_0x0023
                if (r6 == 0) goto L_0x001b
                if (r6 == r3) goto L_0x0023
            L_0x001b:
                r6 = 0
                r8 = 0
                goto L_0x0032
            L_0x001e:
                if (r8 < 0) goto L_0x0021
                goto L_0x0010
            L_0x0021:
                if (r8 != r1) goto L_0x0025
            L_0x0023:
                r8 = r5
                goto L_0x0032
            L_0x0025:
                if (r8 != r0) goto L_0x001b
                if (r6 == r2) goto L_0x002f
                if (r6 != r3) goto L_0x002c
                goto L_0x002f
            L_0x002c:
                r8 = r5
                r6 = 0
                goto L_0x0032
            L_0x002f:
                r8 = r5
                r6 = -2147483648(0xffffffff80000000, float:-0.0)
            L_0x0032:
                int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r6)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.f.s(boolean, int, int, int, int):int");
        }

        public static int u(View view) {
            Rect rect = ((g) view.getLayoutParams()).f3658b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public static int v(View view) {
            Rect rect = ((g) view.getLayoutParams()).f3658b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public final int A() {
            RecyclerView recyclerView = this.f3639b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public final int B() {
            RecyclerView recyclerView = this.f3639b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        public int E(k kVar, m mVar) {
            RecyclerView recyclerView = this.f3639b;
            if (recyclerView == null || recyclerView.f3603l == null || !d()) {
                return 1;
            }
            return this.f3639b.f3603l.a();
        }

        public boolean F() {
            return this.h;
        }

        public View H(View view, int i2, k kVar, m mVar) {
            return null;
        }

        public final void I(View view, T.h hVar) {
            o G2 = RecyclerView.G(view);
            if (G2 != null && !G2.h()) {
                C0314d dVar = this.f3638a;
                if (!dVar.f3788c.contains(G2.f3700a)) {
                    RecyclerView recyclerView = this.f3639b;
                    onInitializeAccessibilityNodeInfoForItem(recyclerView.f3584b, recyclerView.f3593f0, view, hVar);
                }
            }
        }

        public Parcelable J() {
            return null;
        }

        /* JADX WARNING: Removed duplicated region for block: B:25:0x006e A[ADDED_TO_REGION] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean K(androidx.recyclerview.widget.RecyclerView.k r8, androidx.recyclerview.widget.RecyclerView.m r9, int r10, android.os.Bundle r11) {
            /*
                r7 = this;
                androidx.recyclerview.widget.RecyclerView r8 = r7.f3639b
                r9 = 0
                if (r8 != 0) goto L_0x0006
                return r9
            L_0x0006:
                r11 = 4096(0x1000, float:5.74E-42)
                r0 = 1
                if (r10 == r11) goto L_0x0043
                r11 = 8192(0x2000, float:1.14794E-41)
                if (r10 == r11) goto L_0x0012
                r2 = 0
                r3 = 0
                goto L_0x006c
            L_0x0012:
                r10 = -1
                boolean r8 = r8.canScrollVertically(r10)
                if (r8 == 0) goto L_0x0027
                int r8 = r7.f3652p
                int r11 = r7.B()
                int r8 = r8 - r11
                int r11 = r7.y()
                int r8 = r8 - r11
                int r8 = -r8
                goto L_0x0028
            L_0x0027:
                r8 = 0
            L_0x0028:
                androidx.recyclerview.widget.RecyclerView r11 = r7.f3639b
                boolean r10 = r11.canScrollHorizontally(r10)
                if (r10 == 0) goto L_0x0040
                int r10 = r7.f3651o
                int r11 = r7.z()
                int r10 = r10 - r11
                int r11 = r7.A()
                int r10 = r10 - r11
                int r10 = -r10
            L_0x003d:
                r3 = r8
                r2 = r10
                goto L_0x006c
            L_0x0040:
                r3 = r8
                r2 = 0
                goto L_0x006c
            L_0x0043:
                boolean r8 = r8.canScrollVertically(r0)
                if (r8 == 0) goto L_0x0056
                int r8 = r7.f3652p
                int r10 = r7.B()
                int r8 = r8 - r10
                int r10 = r7.y()
                int r8 = r8 - r10
                goto L_0x0057
            L_0x0056:
                r8 = 0
            L_0x0057:
                androidx.recyclerview.widget.RecyclerView r10 = r7.f3639b
                boolean r10 = r10.canScrollHorizontally(r0)
                if (r10 == 0) goto L_0x0040
                int r10 = r7.f3651o
                int r11 = r7.z()
                int r10 = r10 - r11
                int r11 = r7.A()
                int r10 = r10 - r11
                goto L_0x003d
            L_0x006c:
                if (r3 != 0) goto L_0x0071
                if (r2 != 0) goto L_0x0071
                return r9
            L_0x0071:
                androidx.recyclerview.widget.RecyclerView r1 = r7.f3639b
                r5 = -2147483648(0xffffffff80000000, float:-0.0)
                r6 = 1
                r4 = 0
                r1.a0(r2, r3, r4, r5, r6)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.f.K(androidx.recyclerview.widget.RecyclerView$k, androidx.recyclerview.widget.RecyclerView$m, int, android.os.Bundle):boolean");
        }

        public final void L(k kVar) {
            ArrayList arrayList;
            int size = kVar.f3663a.size();
            int i2 = size - 1;
            while (true) {
                arrayList = kVar.f3663a;
                if (i2 < 0) {
                    break;
                }
                View view = ((o) arrayList.get(i2)).f3700a;
                o G2 = RecyclerView.G(view);
                if (!G2.n()) {
                    G2.setIsRecyclable(false);
                    if (G2.j()) {
                        this.f3639b.removeDetachedView(view, false);
                    }
                    d dVar = this.f3639b.f3570K;
                    if (dVar != null) {
                        dVar.endAnimation(G2);
                    }
                    G2.setIsRecyclable(true);
                    o G3 = RecyclerView.G(view);
                    G3.f3712n = null;
                    G3.f3713o = false;
                    G3.f3708j &= -33;
                    kVar.f(G3);
                }
                i2--;
            }
            arrayList.clear();
            ArrayList arrayList2 = kVar.f3664b;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
            if (size > 0) {
                this.f3639b.invalidate();
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:20:0x00ab, code lost:
            if ((r5.bottom - r10) > r2) goto L_0x00ae;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean M(androidx.recyclerview.widget.RecyclerView r9, android.view.View r10, android.graphics.Rect r11, boolean r12, boolean r13) {
            /*
                r8 = this;
                int r0 = r8.z()
                int r1 = r8.B()
                int r2 = r8.f3651o
                int r3 = r8.A()
                int r2 = r2 - r3
                int r3 = r8.f3652p
                int r4 = r8.y()
                int r3 = r3 - r4
                int r4 = r10.getLeft()
                int r5 = r11.left
                int r4 = r4 + r5
                int r5 = r10.getScrollX()
                int r4 = r4 - r5
                int r5 = r10.getTop()
                int r6 = r11.top
                int r5 = r5 + r6
                int r10 = r10.getScrollY()
                int r5 = r5 - r10
                int r10 = r11.width()
                int r10 = r10 + r4
                int r11 = r11.height()
                int r11 = r11 + r5
                int r4 = r4 - r0
                r0 = 0
                int r6 = java.lang.Math.min(r0, r4)
                int r5 = r5 - r1
                int r1 = java.lang.Math.min(r0, r5)
                int r10 = r10 - r2
                int r2 = java.lang.Math.max(r0, r10)
                int r11 = r11 - r3
                int r11 = java.lang.Math.max(r0, r11)
                int r3 = r8.x()
                r7 = 1
                if (r3 != r7) goto L_0x005c
                if (r2 == 0) goto L_0x0057
                goto L_0x0064
            L_0x0057:
                int r2 = java.lang.Math.max(r6, r10)
                goto L_0x0064
            L_0x005c:
                if (r6 == 0) goto L_0x005f
                goto L_0x0063
            L_0x005f:
                int r6 = java.lang.Math.min(r4, r2)
            L_0x0063:
                r2 = r6
            L_0x0064:
                if (r1 == 0) goto L_0x0067
                goto L_0x006b
            L_0x0067:
                int r1 = java.lang.Math.min(r5, r11)
            L_0x006b:
                int[] r10 = new int[]{r2, r1}
                r11 = r10[r0]
                r10 = r10[r7]
                if (r13 == 0) goto L_0x00ae
                android.view.View r13 = r9.getFocusedChild()
                if (r13 != 0) goto L_0x007c
                goto L_0x00b3
            L_0x007c:
                int r1 = r8.z()
                int r2 = r8.B()
                int r3 = r8.f3651o
                int r4 = r8.A()
                int r3 = r3 - r4
                int r4 = r8.f3652p
                int r5 = r8.y()
                int r4 = r4 - r5
                androidx.recyclerview.widget.RecyclerView r5 = r8.f3639b
                android.graphics.Rect r5 = r5.f3597i
                r8.getDecoratedBoundsWithMargins(r13, r5)
                int r13 = r5.left
                int r13 = r13 - r11
                if (r13 >= r3) goto L_0x00b3
                int r13 = r5.right
                int r13 = r13 - r11
                if (r13 <= r1) goto L_0x00b3
                int r13 = r5.top
                int r13 = r13 - r10
                if (r13 >= r4) goto L_0x00b3
                int r13 = r5.bottom
                int r13 = r13 - r10
                if (r13 > r2) goto L_0x00ae
                goto L_0x00b3
            L_0x00ae:
                if (r11 != 0) goto L_0x00b4
                if (r10 == 0) goto L_0x00b3
                goto L_0x00b4
            L_0x00b3:
                return r0
            L_0x00b4:
                if (r12 == 0) goto L_0x00ba
                r9.scrollBy(r11, r10)
                goto L_0x00bd
            L_0x00ba:
                r9.smoothScrollBy(r11, r10)
            L_0x00bd:
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.f.M(androidx.recyclerview.widget.RecyclerView, android.view.View, android.graphics.Rect, boolean, boolean):boolean");
        }

        public final void N(k kVar, int i2, View view) {
            o G2 = RecyclerView.G(view);
            if (!G2.n()) {
                if (!G2.f() || G2.h() || this.f3639b.f3603l.f3629b) {
                    detachViewAt(i2);
                    kVar.g(view);
                    this.f3639b.f3592f.onViewDetached(G2);
                    return;
                }
                removeViewAt(i2);
                kVar.f(G2);
            }
        }

        public int O(int i2, k kVar, m mVar) {
            return 0;
        }

        public int P(int i2, k kVar, m mVar) {
            return 0;
        }

        public final void Q(RecyclerView recyclerView) {
            R(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        public final void R(int i2, int i3) {
            this.f3651o = View.MeasureSpec.getSize(i2);
            int mode = View.MeasureSpec.getMode(i2);
            this.f3649m = mode;
            if (mode == 0 && !RecyclerView.f3556w0) {
                this.f3651o = 0;
            }
            this.f3652p = View.MeasureSpec.getSize(i3);
            int mode2 = View.MeasureSpec.getMode(i3);
            this.f3650n = mode2;
            if (mode2 == 0 && !RecyclerView.f3556w0) {
                this.f3652p = 0;
            }
        }

        public final void S(int i2, int i3) {
            int r2 = r();
            if (r2 == 0) {
                this.f3639b.l(i2, i3);
                return;
            }
            int i4 = Integer.MIN_VALUE;
            int i5 = Integer.MIN_VALUE;
            int i6 = Integer.MAX_VALUE;
            int i7 = Integer.MAX_VALUE;
            for (int i8 = 0; i8 < r2; i8++) {
                View q2 = q(i8);
                Rect rect = this.f3639b.f3597i;
                getDecoratedBoundsWithMargins(q2, rect);
                int i9 = rect.left;
                if (i9 < i6) {
                    i6 = i9;
                }
                int i10 = rect.right;
                if (i10 > i4) {
                    i4 = i10;
                }
                int i11 = rect.top;
                if (i11 < i7) {
                    i7 = i11;
                }
                int i12 = rect.bottom;
                if (i12 > i5) {
                    i5 = i12;
                }
            }
            this.f3639b.f3597i.set(i6, i7, i4, i5);
            setMeasuredDimension(this.f3639b.f3597i, i2, i3);
        }

        public final void T(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.f3639b = null;
                this.f3638a = null;
                this.f3651o = 0;
                this.f3652p = 0;
            } else {
                this.f3639b = recyclerView;
                this.f3638a = recyclerView.f3590e;
                this.f3651o = recyclerView.getWidth();
                this.f3652p = recyclerView.getHeight();
            }
            this.f3649m = 1073741824;
            this.f3650n = 1073741824;
        }

        public final boolean U(View view, int i2, int i3, g gVar) {
            if (view.isLayoutRequested() || !this.f3645i || !G(view.getWidth(), i2, gVar.width) || !G(view.getHeight(), i3, gVar.height)) {
                return true;
            }
            return false;
        }

        public boolean V() {
            return false;
        }

        public final boolean W(View view, int i2, int i3, g gVar) {
            if (!this.f3645i || !G(view.getMeasuredWidth(), i2, gVar.width) || !G(view.getMeasuredHeight(), i3, gVar.height)) {
                return true;
            }
            return false;
        }

        public boolean X() {
            return false;
        }

        public void addDisappearingView(View view) {
            addDisappearingView(view, -1);
        }

        public void addView(View view) {
            addView(view, -1);
        }

        public void assertInLayoutOrScroll(String str) {
            RecyclerView recyclerView = this.f3639b;
            if (recyclerView != null && !recyclerView.K()) {
                if (str == null) {
                    throw new IllegalStateException(I.c.i(recyclerView, new StringBuilder("Cannot call this method unless RecyclerView is computing a layout or scrolling")));
                }
                throw new IllegalStateException(I.c.i(recyclerView, I.c.n(str)));
            }
        }

        public void assertNotInLayoutOrScroll(String str) {
            RecyclerView recyclerView = this.f3639b;
            if (recyclerView != null) {
                recyclerView.g(str);
            }
        }

        public void attachView(View view, int i2, g gVar) {
            o G2 = RecyclerView.G(view);
            if (G2.h()) {
                C0709l lVar = this.f3639b.f3592f.f3791a;
                c0 c0Var = (c0) lVar.getOrDefault(G2, (Object) null);
                if (c0Var == null) {
                    c0Var = c0.a();
                    lVar.put(G2, c0Var);
                }
                c0Var.f3783a |= 1;
            } else {
                this.f3639b.f3592f.c(G2);
            }
            this.f3638a.b(view, i2, gVar, G2.h());
        }

        public final void b(View view, int i2, boolean z2) {
            o G2 = RecyclerView.G(view);
            if (z2 || G2.h()) {
                C0709l lVar = this.f3639b.f3592f.f3791a;
                c0 c0Var = (c0) lVar.getOrDefault(G2, (Object) null);
                if (c0Var == null) {
                    c0Var = c0.a();
                    lVar.put(G2, c0Var);
                }
                c0Var.f3783a |= 1;
            } else {
                this.f3639b.f3592f.c(G2);
            }
            g gVar = (g) view.getLayoutParams();
            if (G2.o() || G2.i()) {
                if (G2.i()) {
                    G2.f3712n.j(G2);
                } else {
                    G2.f3708j &= -33;
                }
                this.f3638a.b(view, i2, view.getLayoutParams(), false);
            } else {
                int i3 = -1;
                if (view.getParent() == this.f3639b) {
                    int h2 = this.f3638a.h(view);
                    if (i2 == -1) {
                        i2 = this.f3638a.d();
                    }
                    if (h2 == -1) {
                        StringBuilder sb = new StringBuilder("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:");
                        sb.append(this.f3639b.indexOfChild(view));
                        throw new IllegalStateException(I.c.i(this.f3639b, sb));
                    } else if (h2 != i2) {
                        this.f3639b.f3605m.moveView(h2, i2);
                    }
                } else {
                    this.f3638a.a(view, i2, false);
                    gVar.f3659c = true;
                    l lVar2 = this.f3642e;
                    if (lVar2 != null && lVar2.f3675e) {
                        lVar2.f3672b.getClass();
                        o G3 = RecyclerView.G(view);
                        if (G3 != null) {
                            i3 = G3.b();
                        }
                        if (i3 == lVar2.f3671a) {
                            lVar2.f3676f = view;
                        }
                    }
                }
            }
            if (gVar.f3660d) {
                G2.f3700a.invalidate();
                gVar.f3660d = false;
            }
        }

        public boolean c() {
            return false;
        }

        public void calculateItemDecorationsForChild(View view, Rect rect) {
            RecyclerView recyclerView = this.f3639b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.I(view));
            }
        }

        public void collectAdjacentPrefetchPositions(int i2, int i3, m mVar, L l2) {
        }

        public void collectInitialPrefetchPositions(int i2, L l2) {
        }

        public boolean d() {
            return false;
        }

        public void detachAndScrapAttachedViews(k kVar) {
            for (int r2 = r() - 1; r2 >= 0; r2--) {
                N(kVar, r2, q(r2));
            }
        }

        public void detachAndScrapView(View view, k kVar) {
            N(kVar, this.f3638a.h(view), view);
        }

        public void detachAndScrapViewAt(int i2, k kVar) {
            N(kVar, i2, q(i2));
        }

        public void detachView(View view) {
            int h2 = this.f3638a.h(view);
            if (h2 >= 0) {
                C0314d dVar = this.f3638a;
                int e2 = dVar.e(h2);
                dVar.f3787b.f(e2);
                dVar.f3786a.detachViewFromParent(e2);
            }
        }

        public void detachViewAt(int i2) {
            q(i2);
            C0314d dVar = this.f3638a;
            int e2 = dVar.e(i2);
            dVar.f3787b.f(e2);
            dVar.f3786a.detachViewFromParent(e2);
        }

        public boolean e(g gVar) {
            return gVar != null;
        }

        public void endAnimation(View view) {
            d dVar = this.f3639b.f3570K;
            if (dVar != null) {
                dVar.endAnimation(RecyclerView.G(view));
            }
        }

        public int g(m mVar) {
            return 0;
        }

        public void getDecoratedBoundsWithMargins(View view, Rect rect) {
            RecyclerView.H(view, rect);
        }

        public void getTransformedBoundingBox(View view, boolean z2, Rect rect) {
            Matrix matrix;
            if (z2) {
                Rect rect2 = ((g) view.getLayoutParams()).f3658b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (!(this.f3639b == null || (matrix = view.getMatrix()) == null || matrix.isIdentity())) {
                RectF rectF = this.f3639b.f3601k;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor((double) rectF.left), (int) Math.floor((double) rectF.top), (int) Math.ceil((double) rectF.right), (int) Math.ceil((double) rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public int h(m mVar) {
            return 0;
        }

        public int i(m mVar) {
            return 0;
        }

        public void ignoreView(View view) {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.f3639b;
            if (parent != recyclerView || recyclerView.indexOfChild(view) == -1) {
                throw new IllegalArgumentException(I.c.i(this.f3639b, new StringBuilder("View should be fully attached to be ignored")));
            }
            o G2 = RecyclerView.G(view);
            G2.a(128);
            this.f3639b.f3592f.d(G2);
        }

        public int j(m mVar) {
            return 0;
        }

        public int k(m mVar) {
            return 0;
        }

        public int l(m mVar) {
            return 0;
        }

        public void layoutDecorated(View view, int i2, int i3, int i4, int i5) {
            Rect rect = ((g) view.getLayoutParams()).f3658b;
            view.layout(i2 + rect.left, i3 + rect.top, i4 - rect.right, i5 - rect.bottom);
        }

        public void layoutDecoratedWithMargins(View view, int i2, int i3, int i4, int i5) {
            g gVar = (g) view.getLayoutParams();
            Rect rect = gVar.f3658b;
            view.layout(i2 + rect.left + gVar.leftMargin, i3 + rect.top + gVar.topMargin, (i4 - rect.right) - gVar.rightMargin, (i5 - rect.bottom) - gVar.bottomMargin);
        }

        public View m(int i2) {
            int r2 = r();
            for (int i3 = 0; i3 < r2; i3++) {
                View q2 = q(i3);
                o G2 = RecyclerView.G(q2);
                if (G2 != null && G2.b() == i2 && !G2.n() && (this.f3639b.f3593f0.h || !G2.h())) {
                    return q2;
                }
            }
            return null;
        }

        public void measureChild(View view, int i2, int i3) {
            g gVar = (g) view.getLayoutParams();
            Rect I2 = this.f3639b.I(view);
            int i4 = I2.left + I2.right + i2;
            int i5 = I2.top + I2.bottom + i3;
            int s2 = s(c(), this.f3651o, this.f3649m, A() + z() + i4, gVar.width);
            int s3 = s(d(), this.f3652p, this.f3650n, y() + B() + i5, gVar.height);
            if (U(view, s2, s3, gVar)) {
                view.measure(s2, s3);
            }
        }

        public void measureChildWithMargins(View view, int i2, int i3) {
            g gVar = (g) view.getLayoutParams();
            Rect I2 = this.f3639b.I(view);
            int i4 = I2.left + I2.right + i2;
            int i5 = I2.top + I2.bottom + i3;
            int s2 = s(c(), this.f3651o, this.f3649m, A() + z() + gVar.leftMargin + gVar.rightMargin + i4, gVar.width);
            int s3 = s(d(), this.f3652p, this.f3650n, y() + B() + gVar.topMargin + gVar.bottomMargin + i5, gVar.height);
            if (U(view, s2, s3, gVar)) {
                view.measure(s2, s3);
            }
        }

        public void moveView(int i2, int i3) {
            View q2 = q(i2);
            if (q2 != null) {
                detachViewAt(i2);
                attachView(q2, i3);
                return;
            }
            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i2 + this.f3639b.toString());
        }

        public abstract g n();

        public g o(Context context, AttributeSet attributeSet) {
            return new g(context, attributeSet);
        }

        public void offsetChildrenHorizontal(int i2) {
            RecyclerView recyclerView = this.f3639b;
            if (recyclerView != null) {
                recyclerView.offsetChildrenHorizontal(i2);
            }
        }

        public void offsetChildrenVertical(int i2) {
            RecyclerView recyclerView = this.f3639b;
            if (recyclerView != null) {
                recyclerView.offsetChildrenVertical(i2);
            }
        }

        public void onAdapterChanged(a aVar, a aVar2) {
        }

        public void onAttachedToWindow(RecyclerView recyclerView) {
        }

        @Deprecated
        public void onDetachedFromWindow(RecyclerView recyclerView) {
        }

        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f3639b;
            onInitializeAccessibilityEvent(recyclerView.f3584b, recyclerView.f3593f0, accessibilityEvent);
        }

        public void onInitializeAccessibilityNodeInfo(k kVar, m mVar, T.h hVar) {
            if (this.f3639b.canScrollVertically(-1) || this.f3639b.canScrollHorizontally(-1)) {
                hVar.addAction(8192);
                hVar.setScrollable(true);
            }
            if (this.f3639b.canScrollVertically(1) || this.f3639b.canScrollHorizontally(1)) {
                hVar.addAction(4096);
                hVar.setScrollable(true);
            }
            hVar.setCollectionInfo(new T.l(AccessibilityNodeInfo.CollectionInfo.obtain(E(kVar, mVar), t(kVar, mVar), false, 0)));
        }

        public void onInitializeAccessibilityNodeInfoForItem(k kVar, m mVar, View view, T.h hVar) {
            int i2;
            int i3;
            if (d()) {
                i2 = C(view);
            } else {
                i2 = 0;
            }
            if (c()) {
                i3 = C(view);
            } else {
                i3 = 0;
            }
            hVar.setCollectionItemInfo(T.m.a(false, i2, 1, i3, 1));
        }

        public void onItemsAdded(RecyclerView recyclerView, int i2, int i3) {
        }

        public void onItemsChanged(RecyclerView recyclerView) {
        }

        public void onItemsMoved(RecyclerView recyclerView, int i2, int i3, int i4) {
        }

        public void onItemsRemoved(RecyclerView recyclerView, int i2, int i3) {
        }

        public void onItemsUpdated(RecyclerView recyclerView, int i2, int i3) {
        }

        public void onLayoutChildren(k kVar, m mVar) {
            Log.e("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public void onLayoutCompleted(m mVar) {
        }

        public void onMeasure(k kVar, m mVar, int i2, int i3) {
            this.f3639b.l(i2, i3);
        }

        public void onRestoreInstanceState(Parcelable parcelable) {
        }

        public void onScrollStateChanged(int i2) {
        }

        public g p(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof g) {
                return new g((g) layoutParams);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                return new g((ViewGroup.MarginLayoutParams) layoutParams);
            }
            return new g(layoutParams);
        }

        public void postOnAnimation(Runnable runnable) {
            RecyclerView recyclerView = this.f3639b;
            if (recyclerView != null) {
                C0167x0.postOnAnimation(recyclerView, runnable);
            }
        }

        public final View q(int i2) {
            C0314d dVar = this.f3638a;
            if (dVar != null) {
                return dVar.c(i2);
            }
            return null;
        }

        public final int r() {
            C0314d dVar = this.f3638a;
            if (dVar != null) {
                return dVar.d();
            }
            return 0;
        }

        public void removeAllViews() {
            for (int r2 = r() - 1; r2 >= 0; r2--) {
                this.f3638a.i(r2);
            }
        }

        public void removeAndRecycleAllViews(k kVar) {
            for (int r2 = r() - 1; r2 >= 0; r2--) {
                if (!RecyclerView.G(q(r2)).n()) {
                    removeAndRecycleViewAt(r2, kVar);
                }
            }
        }

        public void removeAndRecycleView(View view, k kVar) {
            removeView(view);
            kVar.recycleView(view);
        }

        public void removeAndRecycleViewAt(int i2, k kVar) {
            View q2 = q(i2);
            removeViewAt(i2);
            kVar.recycleView(q2);
        }

        public void removeDetachedView(View view) {
            this.f3639b.removeDetachedView(view, false);
        }

        public void removeView(View view) {
            C0314d dVar = this.f3638a;
            E e2 = dVar.f3786a;
            int indexOfChild = e2.f3510a.indexOfChild(view);
            if (indexOfChild >= 0) {
                if (dVar.f3787b.f(indexOfChild)) {
                    dVar.j(view);
                }
                e2.removeViewAt(indexOfChild);
            }
        }

        public void removeViewAt(int i2) {
            if (q(i2) != null) {
                this.f3638a.i(i2);
            }
        }

        public void requestLayout() {
            RecyclerView recyclerView = this.f3639b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public void requestSimpleAnimationsInNextLayout() {
            this.f3643f = true;
        }

        public void scrollToPosition(int i2) {
        }

        @Deprecated
        public void setAutoMeasureEnabled(boolean z2) {
            this.h = z2;
        }

        public final void setItemPrefetchEnabled(boolean z2) {
            if (z2 != this.f3646j) {
                this.f3646j = z2;
                this.f3647k = 0;
                RecyclerView recyclerView = this.f3639b;
                if (recyclerView != null) {
                    recyclerView.f3584b.k();
                }
            }
        }

        public void setMeasuredDimension(Rect rect, int i2, int i3) {
            int A2 = A() + z() + rect.width();
            int y2 = y() + B() + rect.height();
            RecyclerView recyclerView = this.f3639b;
            Method method = C0167x0.f1675a;
            setMeasuredDimension(f(i2, A2, recyclerView.getMinimumWidth()), f(i3, y2, this.f3639b.getMinimumHeight()));
        }

        public void setMeasurementCacheEnabled(boolean z2) {
            this.f3645i = z2;
        }

        public void smoothScrollToPosition(RecyclerView recyclerView, m mVar, int i2) {
            Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        public void startSmoothScroll(l lVar) {
            l lVar2 = this.f3642e;
            if (!(lVar2 == null || lVar == lVar2 || !lVar2.f3675e)) {
                lVar2.f();
            }
            this.f3642e = lVar;
            RecyclerView recyclerView = this.f3639b;
            lVar.getClass();
            recyclerView.f3587c0.stop();
            if (lVar.h) {
                Log.w("RecyclerView", "An instance of " + lVar.getClass().getSimpleName() + " was started more than once. Each instance of" + lVar.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            lVar.f3672b = recyclerView;
            lVar.f3673c = this;
            int i2 = lVar.f3671a;
            if (i2 != -1) {
                recyclerView.f3593f0.f3685a = i2;
                lVar.f3675e = true;
                lVar.f3674d = true;
                lVar.f3676f = recyclerView.f3605m.m(i2);
                lVar.f3672b.f3587c0.a();
                lVar.h = true;
                return;
            }
            throw new IllegalArgumentException("Invalid target position");
        }

        public void stopIgnoringView(View view) {
            o G2 = RecyclerView.G(view);
            G2.f3708j &= -129;
            G2.m();
            G2.a(4);
        }

        public int t(k kVar, m mVar) {
            RecyclerView recyclerView = this.f3639b;
            if (recyclerView == null || recyclerView.f3603l == null || !c()) {
                return 1;
            }
            return this.f3639b.f3603l.a();
        }

        public final int w() {
            a aVar;
            RecyclerView recyclerView = this.f3639b;
            if (recyclerView != null) {
                aVar = recyclerView.getAdapter();
            } else {
                aVar = null;
            }
            if (aVar != null) {
                return aVar.a();
            }
            return 0;
        }

        public final int x() {
            RecyclerView recyclerView = this.f3639b;
            Method method = C0167x0.f1675a;
            return recyclerView.getLayoutDirection();
        }

        public final int y() {
            RecyclerView recyclerView = this.f3639b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public final int z() {
            RecyclerView recyclerView = this.f3639b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public void addDisappearingView(View view, int i2) {
            b(view, i2, true);
        }

        public void addView(View view, int i2) {
            b(view, i2, false);
        }

        public void onDetachedFromWindow(RecyclerView recyclerView, k kVar) {
            onDetachedFromWindow(recyclerView);
        }

        public void onInitializeAccessibilityEvent(k kVar, m mVar, AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f3639b;
            if (recyclerView != null && accessibilityEvent != null) {
                boolean z2 = true;
                if (!recyclerView.canScrollVertically(1) && !this.f3639b.canScrollVertically(-1) && !this.f3639b.canScrollHorizontally(-1) && !this.f3639b.canScrollHorizontally(1)) {
                    z2 = false;
                }
                accessibilityEvent.setScrollable(z2);
                a aVar = this.f3639b.f3603l;
                if (aVar != null) {
                    accessibilityEvent.setItemCount(aVar.a());
                }
            }
        }

        public void onItemsUpdated(RecyclerView recyclerView, int i2, int i3, Object obj) {
            onItemsUpdated(recyclerView, i2, i3);
        }

        public void setMeasuredDimension(int i2, int i3) {
            this.f3639b.setMeasuredDimension(i2, i3);
        }

        public void attachView(View view, int i2) {
            attachView(view, i2, (g) view.getLayoutParams());
        }

        public void attachView(View view) {
            attachView(view, -1);
        }
    }

    public static abstract class h {
        public abstract boolean a(int i2, int i3);
    }

    public static abstract class i {
        public void onScrollStateChanged(RecyclerView recyclerView, int i2) {
        }

        public void onScrolled(RecyclerView recyclerView, int i2, int i3) {
        }
    }

    public static class j {

        /* renamed from: a  reason: collision with root package name */
        public final SparseArray f3661a = new SparseArray();

        /* renamed from: b  reason: collision with root package name */
        public int f3662b = 0;

        public final M a(int i2) {
            SparseArray sparseArray = this.f3661a;
            M m2 = (M) sparseArray.get(i2);
            if (m2 != null) {
                return m2;
            }
            M m3 = new M();
            sparseArray.put(i2, m3);
            return m3;
        }

        public void clear() {
            int i2 = 0;
            while (true) {
                SparseArray sparseArray = this.f3661a;
                if (i2 < sparseArray.size()) {
                    ((M) sparseArray.valueAt(i2)).f3548a.clear();
                    i2++;
                } else {
                    return;
                }
            }
        }

        public void putRecycledView(o oVar) {
            int i2 = oVar.f3705f;
            ArrayList arrayList = a(i2).f3548a;
            if (((M) this.f3661a.get(i2)).f3549b > arrayList.size()) {
                oVar.m();
                arrayList.add(oVar);
            }
        }

        public void setMaxRecycledViews(int i2, int i3) {
            M a3 = a(i2);
            a3.f3549b = i3;
            ArrayList arrayList = a3.f3548a;
            while (arrayList.size() > i3) {
                arrayList.remove(arrayList.size() - 1);
            }
        }
    }

    public final class k {

        /* renamed from: a  reason: collision with root package name */
        public final ArrayList f3663a;

        /* renamed from: b  reason: collision with root package name */
        public ArrayList f3664b = null;

        /* renamed from: c  reason: collision with root package name */
        public final ArrayList f3665c = new ArrayList();

        /* renamed from: d  reason: collision with root package name */
        public final List f3666d;

        /* renamed from: e  reason: collision with root package name */
        public int f3667e;

        /* renamed from: f  reason: collision with root package name */
        public int f3668f;

        /* renamed from: g  reason: collision with root package name */
        public j f3669g;
        public n h;

        public k() {
            ArrayList arrayList = new ArrayList();
            this.f3663a = arrayList;
            this.f3666d = Collections.unmodifiableList(arrayList);
            this.f3667e = 2;
            this.f3668f = 2;
        }

        public final void a(o oVar, boolean z2) {
            C0123b bVar;
            RecyclerView.h(oVar);
            RecyclerView recyclerView = RecyclerView.this;
            T t2 = recyclerView.f3606m0;
            if (t2 != null) {
                T.a aVar = t2.f3759e;
                boolean z3 = aVar instanceof T.a;
                View view = oVar.f3700a;
                if (z3) {
                    bVar = (C0123b) aVar.f3761e.remove(view);
                } else {
                    bVar = null;
                }
                C0167x0.setAccessibilityDelegate(view, bVar);
            }
            if (z2) {
                a aVar2 = recyclerView.f3603l;
                if (aVar2 != null) {
                    aVar2.onViewRecycled(oVar);
                }
                if (recyclerView.f3593f0 != null) {
                    recyclerView.f3592f.d(oVar);
                }
            }
            oVar.f3716r = null;
            c().putRecycledView(oVar);
        }

        public final int b(int i2) {
            RecyclerView recyclerView = RecyclerView.this;
            if (i2 < 0 || i2 >= recyclerView.f3593f0.b()) {
                throw new IndexOutOfBoundsException("invalid position " + i2 + ". State item count is " + recyclerView.f3593f0.b() + recyclerView.w());
            } else if (!recyclerView.f3593f0.h) {
                return i2;
            } else {
                return recyclerView.f3588d.f(i2, 0);
            }
        }

        public void bindViewToPosition(View view, int i2) {
            g gVar;
            o G2 = RecyclerView.G(view);
            RecyclerView recyclerView = RecyclerView.this;
            if (G2 != null) {
                boolean z2 = false;
                int f2 = recyclerView.f3588d.f(i2, 0);
                if (f2 < 0 || f2 >= recyclerView.f3603l.a()) {
                    throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i2 + "(offset:" + f2 + ").state:" + recyclerView.f3593f0.b() + recyclerView.w());
                }
                h(G2, f2, i2, Long.MAX_VALUE);
                View view2 = G2.f3700a;
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams == null) {
                    gVar = (g) recyclerView.generateDefaultLayoutParams();
                    view2.setLayoutParams(gVar);
                } else if (!recyclerView.checkLayoutParams(layoutParams)) {
                    gVar = (g) recyclerView.generateLayoutParams(layoutParams);
                    view2.setLayoutParams(gVar);
                } else {
                    gVar = (g) layoutParams;
                }
                gVar.f3659c = true;
                gVar.f3657a = G2;
                if (view2.getParent() == null) {
                    z2 = true;
                }
                gVar.f3660d = z2;
                return;
            }
            throw new IllegalArgumentException(I.c.i(recyclerView, new StringBuilder("The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter")));
        }

        public final j c() {
            if (this.f3669g == null) {
                this.f3669g = new j();
            }
            return this.f3669g;
        }

        public void clear() {
            this.f3663a.clear();
            d();
        }

        public final void d() {
            ArrayList arrayList = this.f3665c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                e(size);
            }
            arrayList.clear();
            if (RecyclerView.f3558y0) {
                C0327q qVar = RecyclerView.this.f3591e0;
                int[] iArr = qVar.f3872c;
                if (iArr != null) {
                    Arrays.fill(iArr, -1);
                }
                qVar.f3873d = 0;
            }
        }

        public final void e(int i2) {
            ArrayList arrayList = this.f3665c;
            a((o) arrayList.get(i2), true);
            arrayList.remove(i2);
        }

        /* JADX WARNING: Removed duplicated region for block: B:25:0x004f  */
        /* JADX WARNING: Removed duplicated region for block: B:51:0x00a9  */
        /* JADX WARNING: Removed duplicated region for block: B:53:0x00ac  */
        /* JADX WARNING: Removed duplicated region for block: B:54:0x00b1  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void f(androidx.recyclerview.widget.RecyclerView.o r12) {
            /*
                r11 = this;
                boolean r0 = r12.i()
                android.view.View r1 = r12.f3700a
                r2 = 0
                androidx.recyclerview.widget.RecyclerView r3 = androidx.recyclerview.widget.RecyclerView.this
                r4 = 1
                if (r0 != 0) goto L_0x00e7
                android.view.ViewParent r0 = r1.getParent()
                if (r0 == 0) goto L_0x0014
                goto L_0x00e7
            L_0x0014:
                boolean r0 = r12.j()
                if (r0 != 0) goto L_0x00d3
                boolean r0 = r12.n()
                if (r0 != 0) goto L_0x00c2
                int r0 = r12.f3708j
                r0 = r0 & 16
                if (r0 != 0) goto L_0x0030
                java.lang.reflect.Method r0 = S.C0167x0.f1675a
                boolean r0 = r1.hasTransientState()
                if (r0 == 0) goto L_0x0030
                r0 = 1
                goto L_0x0031
            L_0x0030:
                r0 = 0
            L_0x0031:
                androidx.recyclerview.widget.RecyclerView$a r1 = r3.f3603l
                if (r1 == 0) goto L_0x003e
                if (r0 == 0) goto L_0x003e
                boolean r1 = r1.d(r12)
                if (r1 == 0) goto L_0x003e
                goto L_0x0044
            L_0x003e:
                boolean r1 = r12.g()
                if (r1 == 0) goto L_0x00b2
            L_0x0044:
                int r1 = r11.f3668f
                if (r1 <= 0) goto L_0x00a9
                int r1 = r12.f3708j
                r1 = r1 & 526(0x20e, float:7.37E-43)
                if (r1 == 0) goto L_0x004f
                goto L_0x00a9
            L_0x004f:
                java.util.ArrayList r1 = r11.f3665c
                int r5 = r1.size()
                int r6 = r11.f3668f
                if (r5 < r6) goto L_0x0060
                if (r5 <= 0) goto L_0x0060
                r11.e(r2)
                int r5 = r5 + -1
            L_0x0060:
                boolean r6 = androidx.recyclerview.widget.RecyclerView.f3558y0
                if (r6 == 0) goto L_0x00a4
                if (r5 <= 0) goto L_0x00a4
                androidx.recyclerview.widget.q r6 = r3.f3591e0
                int r7 = r12.f3702c
                int[] r8 = r6.f3872c
                if (r8 == 0) goto L_0x007f
                int r8 = r6.f3873d
                int r8 = r8 * 2
                r9 = 0
            L_0x0073:
                if (r9 >= r8) goto L_0x007f
                int[] r10 = r6.f3872c
                r10 = r10[r9]
                if (r10 != r7) goto L_0x007c
                goto L_0x00a4
            L_0x007c:
                int r9 = r9 + 2
                goto L_0x0073
            L_0x007f:
                int r5 = r5 - r4
            L_0x0080:
                if (r5 < 0) goto L_0x00a3
                java.lang.Object r6 = r1.get(r5)
                androidx.recyclerview.widget.RecyclerView$o r6 = (androidx.recyclerview.widget.RecyclerView.o) r6
                int r6 = r6.f3702c
                androidx.recyclerview.widget.q r7 = r3.f3591e0
                int[] r8 = r7.f3872c
                if (r8 == 0) goto L_0x00a3
                int r8 = r7.f3873d
                int r8 = r8 * 2
                r9 = 0
            L_0x0095:
                if (r9 >= r8) goto L_0x00a3
                int[] r10 = r7.f3872c
                r10 = r10[r9]
                if (r10 != r6) goto L_0x00a0
                int r5 = r5 + -1
                goto L_0x0080
            L_0x00a0:
                int r9 = r9 + 2
                goto L_0x0095
            L_0x00a3:
                int r5 = r5 + r4
            L_0x00a4:
                r1.add(r5, r12)
                r1 = 1
                goto L_0x00aa
            L_0x00a9:
                r1 = 0
            L_0x00aa:
                if (r1 != 0) goto L_0x00b1
                r11.a(r12, r4)
                r2 = r1
                goto L_0x00b3
            L_0x00b1:
                r2 = r1
            L_0x00b2:
                r4 = 0
            L_0x00b3:
                androidx.recyclerview.widget.e0 r1 = r3.f3592f
                r1.d(r12)
                if (r2 != 0) goto L_0x00c1
                if (r4 != 0) goto L_0x00c1
                if (r0 == 0) goto L_0x00c1
                r0 = 0
                r12.f3716r = r0
            L_0x00c1:
                return
            L_0x00c2:
                java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle."
                r0.<init>(r1)
                java.lang.String r0 = I.c.i(r3, r0)
                r12.<init>(r0)
                throw r12
            L_0x00d3:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Tmp detached view should be removed from RecyclerView before it can be recycled: "
                r1.<init>(r2)
                r1.append(r12)
                java.lang.String r12 = I.c.i(r3, r1)
                r0.<init>(r12)
                throw r0
            L_0x00e7:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r6 = "Scrapped or attached views may not be recycled. isScrap:"
                r5.<init>(r6)
                boolean r12 = r12.i()
                r5.append(r12)
                java.lang.String r12 = " isAttached:"
                r5.append(r12)
                android.view.ViewParent r12 = r1.getParent()
                if (r12 == 0) goto L_0x0103
                r2 = 1
            L_0x0103:
                r5.append(r2)
                java.lang.String r12 = r3.w()
                r5.append(r12)
                java.lang.String r12 = r5.toString()
                r0.<init>(r12)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.k.f(androidx.recyclerview.widget.RecyclerView$o):void");
        }

        public final void g(View view) {
            boolean z2;
            d dVar;
            o G2 = RecyclerView.G(view);
            if ((G2.f3708j & 12) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (!z2 && G2.k() && (dVar = recyclerView.f3570K) != null && !dVar.g(G2, G2.c())) {
                if (this.f3664b == null) {
                    this.f3664b = new ArrayList();
                }
                G2.f3712n = this;
                G2.f3713o = true;
                this.f3664b.add(G2);
            } else if (!G2.f() || G2.h() || recyclerView.f3603l.f3629b) {
                G2.f3712n = this;
                G2.f3713o = false;
                this.f3663a.add(G2);
            } else {
                throw new IllegalArgumentException(I.c.i(recyclerView, new StringBuilder("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.")));
            }
        }

        public final boolean h(o oVar, int i2, int i3, long j2) {
            C0123b bVar;
            RecyclerView recyclerView = RecyclerView.this;
            oVar.f3716r = recyclerView;
            int i4 = oVar.f3705f;
            long nanoTime = recyclerView.getNanoTime();
            boolean z2 = false;
            if (j2 != Long.MAX_VALUE) {
                long j3 = this.f3669g.a(i4).f3551d;
                if (j3 != 0 && j3 + nanoTime >= j2) {
                    return false;
                }
            }
            recyclerView.f3603l.bindViewHolder(oVar, i2);
            long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
            M a3 = this.f3669g.a(oVar.f3705f);
            long j4 = a3.f3551d;
            if (j4 != 0) {
                nanoTime2 = (nanoTime2 / 4) + ((j4 / 4) * 3);
            }
            a3.f3551d = nanoTime2;
            AccessibilityManager accessibilityManager = recyclerView.f3627z;
            if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                z2 = true;
            }
            if (z2) {
                Method method = C0167x0.f1675a;
                View view = oVar.f3700a;
                if (view.getImportantForAccessibility() == 0) {
                    C0167x0.setImportantForAccessibility(view, 1);
                }
                T t2 = recyclerView.f3606m0;
                if (t2 != null) {
                    T.a aVar = t2.f3759e;
                    if (aVar instanceof T.a) {
                        aVar.getClass();
                        View.AccessibilityDelegate d3 = C0167x0.d(view);
                        if (d3 == null) {
                            bVar = null;
                        } else if (d3 instanceof C0121a) {
                            bVar = ((C0121a) d3).f1598a;
                        } else {
                            bVar = new C0123b(d3);
                        }
                        if (!(bVar == null || bVar == aVar)) {
                            aVar.f3761e.put(view, bVar);
                        }
                    }
                    C0167x0.setAccessibilityDelegate(view, aVar);
                }
            }
            if (recyclerView.f3593f0.h) {
                oVar.f3706g = i3;
            }
            return true;
        }

        /* JADX INFO: finally extract failed */
        /* JADX WARNING: Code restructure failed: missing block: B:152:0x02b2, code lost:
            r11 = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:247:0x044c, code lost:
            if (r11.f() == false) goto L_0x044f;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:99:0x01b7, code lost:
            if (r11.f3705f != 0) goto L_0x01b9;
         */
        /* JADX WARNING: Removed duplicated region for block: B:117:0x020c  */
        /* JADX WARNING: Removed duplicated region for block: B:119:0x0210  */
        /* JADX WARNING: Removed duplicated region for block: B:228:0x03f8  */
        /* JADX WARNING: Removed duplicated region for block: B:229:0x03fa  */
        /* JADX WARNING: Removed duplicated region for block: B:231:0x03fd  */
        /* JADX WARNING: Removed duplicated region for block: B:238:0x0434  */
        /* JADX WARNING: Removed duplicated region for block: B:239:0x0437  */
        /* JADX WARNING: Removed duplicated region for block: B:252:0x0465  */
        /* JADX WARNING: Removed duplicated region for block: B:253:0x046f  */
        /* JADX WARNING: Removed duplicated region for block: B:259:0x0485 A[ADDED_TO_REGION] */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x0081  */
        /* JADX WARNING: Removed duplicated region for block: B:39:0x008b  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final androidx.recyclerview.widget.RecyclerView.o i(long r21, int r23) {
            /*
                r20 = this;
                r1 = r20
                r4 = r23
                r0 = -1
                r7 = 1
                androidx.recyclerview.widget.RecyclerView r8 = androidx.recyclerview.widget.RecyclerView.this
                if (r4 < 0) goto L_0x048d
                androidx.recyclerview.widget.RecyclerView$m r2 = r8.f3593f0
                int r2 = r2.b()
                if (r4 >= r2) goto L_0x048d
                androidx.recyclerview.widget.RecyclerView$m r2 = r8.f3593f0
                boolean r3 = r2.h
                r5 = 0
                r9 = 0
                r6 = 32
                if (r3 == 0) goto L_0x0083
                java.util.ArrayList r3 = r1.f3664b
                if (r3 == 0) goto L_0x007e
                int r3 = r3.size()
                if (r3 != 0) goto L_0x0027
                goto L_0x007e
            L_0x0027:
                r10 = 0
            L_0x0028:
                if (r10 >= r3) goto L_0x0044
                java.util.ArrayList r11 = r1.f3664b
                java.lang.Object r11 = r11.get(r10)
                androidx.recyclerview.widget.RecyclerView$o r11 = (androidx.recyclerview.widget.RecyclerView.o) r11
                boolean r12 = r11.o()
                if (r12 != 0) goto L_0x0042
                int r12 = r11.b()
                if (r12 != r4) goto L_0x0042
                r11.a(r6)
                goto L_0x007f
            L_0x0042:
                int r10 = r10 + r7
                goto L_0x0028
            L_0x0044:
                androidx.recyclerview.widget.RecyclerView$a r10 = r8.f3603l
                boolean r10 = r10.f3629b
                if (r10 == 0) goto L_0x007e
                androidx.recyclerview.widget.b r10 = r8.f3588d
                int r10 = r10.f(r4, r9)
                if (r10 <= 0) goto L_0x007e
                androidx.recyclerview.widget.RecyclerView$a r11 = r8.f3603l
                int r11 = r11.a()
                if (r10 >= r11) goto L_0x007e
                androidx.recyclerview.widget.RecyclerView$a r11 = r8.f3603l
                long r10 = r11.b(r10)
                r12 = 0
            L_0x0061:
                if (r12 >= r3) goto L_0x007e
                java.util.ArrayList r13 = r1.f3664b
                java.lang.Object r13 = r13.get(r12)
                androidx.recyclerview.widget.RecyclerView$o r13 = (androidx.recyclerview.widget.RecyclerView.o) r13
                boolean r14 = r13.o()
                if (r14 != 0) goto L_0x007c
                long r14 = r13.f3704e
                int r16 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
                if (r16 != 0) goto L_0x007c
                r13.a(r6)
                r11 = r13
                goto L_0x007f
            L_0x007c:
                int r12 = r12 + r7
                goto L_0x0061
            L_0x007e:
                r11 = r5
            L_0x007f:
                if (r11 == 0) goto L_0x0084
                r3 = 1
                goto L_0x0085
            L_0x0083:
                r11 = r5
            L_0x0084:
                r3 = 0
            L_0x0085:
                java.util.ArrayList r10 = r1.f3665c
                java.util.ArrayList r12 = r1.f3663a
                if (r11 != 0) goto L_0x020c
                int r11 = r12.size()
                r13 = 0
            L_0x0090:
                if (r13 >= r11) goto L_0x00be
                java.lang.Object r14 = r12.get(r13)
                androidx.recyclerview.widget.RecyclerView$o r14 = (androidx.recyclerview.widget.RecyclerView.o) r14
                boolean r15 = r14.o()
                if (r15 != 0) goto L_0x00bc
                int r15 = r14.b()
                if (r15 != r4) goto L_0x00bc
                boolean r15 = r14.f()
                if (r15 != 0) goto L_0x00bc
                boolean r15 = r2.h
                if (r15 != 0) goto L_0x00b4
                boolean r15 = r14.h()
                if (r15 != 0) goto L_0x00bc
            L_0x00b4:
                r14.a(r6)
                r11 = r14
                r17 = 1
                goto L_0x0195
            L_0x00bc:
                int r13 = r13 + r7
                goto L_0x0090
            L_0x00be:
                androidx.recyclerview.widget.d r11 = r8.f3590e
                java.util.ArrayList r11 = r11.f3788c
                int r13 = r11.size()
                r14 = 0
            L_0x00c7:
                if (r14 >= r13) goto L_0x00ec
                java.lang.Object r15 = r11.get(r14)
                android.view.View r15 = (android.view.View) r15
                androidx.recyclerview.widget.RecyclerView$o r16 = androidx.recyclerview.widget.RecyclerView.G(r15)
                r17 = 1
                int r7 = r16.b()
                if (r7 != r4) goto L_0x00e8
                boolean r7 = r16.f()
                if (r7 != 0) goto L_0x00e8
                boolean r7 = r16.h()
                if (r7 != 0) goto L_0x00e8
                goto L_0x00ef
            L_0x00e8:
                int r14 = r14 + 1
                r7 = 1
                goto L_0x00c7
            L_0x00ec:
                r17 = 1
                r15 = r5
            L_0x00ef:
                if (r15 == 0) goto L_0x016d
                androidx.recyclerview.widget.RecyclerView$o r7 = androidx.recyclerview.widget.RecyclerView.G(r15)
                androidx.recyclerview.widget.d r11 = r8.f3590e
                androidx.recyclerview.widget.E r13 = r11.f3786a
                androidx.recyclerview.widget.RecyclerView r13 = r13.f3510a
                int r13 = r13.indexOfChild(r15)
                if (r13 < 0) goto L_0x0159
                m0.b r14 = r11.f3787b
                boolean r16 = r14.d(r13)
                if (r16 == 0) goto L_0x0145
                r14.a(r13)
                r11.j(r15)
                androidx.recyclerview.widget.d r11 = r8.f3590e
                int r11 = r11.h(r15)
                if (r11 == r0) goto L_0x0131
                androidx.recyclerview.widget.d r13 = r8.f3590e
                int r11 = r13.e(r11)
                m0.b r14 = r13.f3787b
                r14.f(r11)
                androidx.recyclerview.widget.E r13 = r13.f3786a
                r13.detachViewFromParent(r11)
                r1.g(r15)
                r11 = 8224(0x2020, float:1.1524E-41)
                r7.a(r11)
                r11 = r7
                goto L_0x0195
            L_0x0131:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "layout index should not be -1 after unhiding a view:"
                r2.<init>(r3)
                r2.append(r7)
                java.lang.String r2 = I.c.i(r8, r2)
                r0.<init>(r2)
                throw r0
            L_0x0145:
                java.lang.RuntimeException r0 = new java.lang.RuntimeException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "trying to unhide a view that was not hidden"
                r2.<init>(r3)
                r2.append(r15)
                java.lang.String r2 = r2.toString()
                r0.<init>(r2)
                throw r0
            L_0x0159:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "view is not a child, cannot hide "
                r2.<init>(r3)
                r2.append(r15)
                java.lang.String r2 = r2.toString()
                r0.<init>(r2)
                throw r0
            L_0x016d:
                int r7 = r10.size()
                r11 = 0
            L_0x0172:
                if (r11 >= r7) goto L_0x0194
                java.lang.Object r13 = r10.get(r11)
                androidx.recyclerview.widget.RecyclerView$o r13 = (androidx.recyclerview.widget.RecyclerView.o) r13
                boolean r14 = r13.f()
                if (r14 != 0) goto L_0x0191
                int r14 = r13.b()
                if (r14 != r4) goto L_0x0191
                boolean r14 = r13.d()
                if (r14 != 0) goto L_0x0191
                r10.remove(r11)
                r11 = r13
                goto L_0x0195
            L_0x0191:
                int r11 = r11 + 1
                goto L_0x0172
            L_0x0194:
                r11 = r5
            L_0x0195:
                if (r11 == 0) goto L_0x020e
                boolean r7 = r11.h()
                if (r7 == 0) goto L_0x01a0
                boolean r7 = r2.h
                goto L_0x01ce
            L_0x01a0:
                int r7 = r11.f3702c
                if (r7 < 0) goto L_0x01f8
                androidx.recyclerview.widget.RecyclerView$a r13 = r8.f3603l
                int r13 = r13.a()
                if (r7 >= r13) goto L_0x01f8
                boolean r7 = r2.h
                if (r7 != 0) goto L_0x01bb
                androidx.recyclerview.widget.RecyclerView$a r7 = r8.f3603l
                r7.getClass()
                int r7 = r11.f3705f
                if (r7 == 0) goto L_0x01bb
            L_0x01b9:
                r7 = 0
                goto L_0x01ce
            L_0x01bb:
                androidx.recyclerview.widget.RecyclerView$a r7 = r8.f3603l
                boolean r13 = r7.f3629b
                if (r13 == 0) goto L_0x01cd
                long r13 = r11.f3704e
                int r15 = r11.f3702c
                long r15 = r7.b(r15)
                int r7 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
                if (r7 != 0) goto L_0x01b9
            L_0x01cd:
                r7 = 1
            L_0x01ce:
                if (r7 != 0) goto L_0x01f6
                r7 = 4
                r11.a(r7)
                boolean r7 = r11.i()
                if (r7 == 0) goto L_0x01e5
                android.view.View r7 = r11.f3700a
                r8.removeDetachedView(r7, r9)
                androidx.recyclerview.widget.RecyclerView$k r7 = r11.f3712n
                r7.j(r11)
                goto L_0x01f1
            L_0x01e5:
                boolean r7 = r11.o()
                if (r7 == 0) goto L_0x01f1
                int r7 = r11.f3708j
                r7 = r7 & -33
                r11.f3708j = r7
            L_0x01f1:
                r1.f(r11)
                r11 = r5
                goto L_0x020e
            L_0x01f6:
                r3 = 1
                goto L_0x020e
            L_0x01f8:
                java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "Inconsistency detected. Invalid view holder adapter position"
                r2.<init>(r3)
                r2.append(r11)
                java.lang.String r2 = I.c.i(r8, r2)
                r0.<init>(r2)
                throw r0
            L_0x020c:
                r17 = 1
            L_0x020e:
                if (r11 != 0) goto L_0x03ab
                androidx.recyclerview.widget.b r7 = r8.f3588d
                int r7 = r7.f(r4, r9)
                if (r7 < 0) goto L_0x03bb
                androidx.recyclerview.widget.RecyclerView$a r13 = r8.f3603l
                int r13 = r13.a()
                if (r7 >= r13) goto L_0x03bb
                androidx.recyclerview.widget.RecyclerView$a r13 = r8.f3603l
                r13.getClass()
                androidx.recyclerview.widget.RecyclerView$a r13 = r8.f3603l
                boolean r14 = r13.f3629b
                if (r14 == 0) goto L_0x02bd
                long r13 = r13.b(r7)
                int r11 = r12.size()
                int r11 = r11 + -1
            L_0x0235:
                if (r11 < 0) goto L_0x028a
                java.lang.Object r15 = r12.get(r11)
                androidx.recyclerview.widget.RecyclerView$o r15 = (androidx.recyclerview.widget.RecyclerView.o) r15
                r16 = -1
                long r0 = r15.f3704e
                int r18 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
                if (r18 != 0) goto L_0x0284
                boolean r0 = r15.o()
                if (r0 != 0) goto L_0x0284
                int r0 = r15.f3705f
                if (r0 != 0) goto L_0x0268
                r15.a(r6)
                boolean r0 = r15.h()
                if (r0 == 0) goto L_0x0264
                boolean r0 = r2.h
                if (r0 != 0) goto L_0x0264
                int r0 = r15.f3708j
                r0 = r0 & -15
                r0 = r0 | 2
                r15.f3708j = r0
            L_0x0264:
                r1 = r20
                r11 = r15
                goto L_0x02b7
            L_0x0268:
                r12.remove(r11)
                android.view.View r0 = r15.f3700a
                r8.removeDetachedView(r0, r9)
                androidx.recyclerview.widget.RecyclerView$o r0 = androidx.recyclerview.widget.RecyclerView.G(r0)
                r0.f3712n = r5
                r0.f3713o = r9
                int r1 = r0.f3708j
                r1 = r1 & -33
                r0.f3708j = r1
                r1 = r20
                r1.f(r0)
                goto L_0x0286
            L_0x0284:
                r1 = r20
            L_0x0286:
                int r11 = r11 + -1
                r0 = -1
                goto L_0x0235
            L_0x028a:
                r16 = -1
                int r0 = r10.size()
                int r0 = r0 + -1
            L_0x0292:
                if (r0 < 0) goto L_0x02b2
                java.lang.Object r6 = r10.get(r0)
                androidx.recyclerview.widget.RecyclerView$o r6 = (androidx.recyclerview.widget.RecyclerView.o) r6
                long r11 = r6.f3704e
                int r15 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
                if (r15 != 0) goto L_0x02b4
                boolean r11 = r6.d()
                if (r11 != 0) goto L_0x02b4
                int r11 = r6.f3705f
                if (r11 != 0) goto L_0x02af
                r10.remove(r0)
                r11 = r6
                goto L_0x02b7
            L_0x02af:
                r1.e(r0)
            L_0x02b2:
                r11 = r5
                goto L_0x02b7
            L_0x02b4:
                int r0 = r0 + -1
                goto L_0x0292
            L_0x02b7:
                if (r11 == 0) goto L_0x02bf
                r11.f3702c = r7
                r3 = 1
                goto L_0x02bf
            L_0x02bd:
                r16 = -1
            L_0x02bf:
                if (r11 != 0) goto L_0x02fa
                androidx.recyclerview.widget.RecyclerView$n r0 = r1.h
                if (r0 == 0) goto L_0x02fa
                android.view.View r0 = r0.a()
                if (r0 == 0) goto L_0x02fa
                androidx.recyclerview.widget.RecyclerView$o r11 = r8.F(r0)
                if (r11 == 0) goto L_0x02e9
                boolean r0 = r11.n()
                if (r0 != 0) goto L_0x02d8
                goto L_0x02fa
            L_0x02d8:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "getViewForPositionAndType returned a view that is ignored. You must call stopIgnoring before returning this view."
                r2.<init>(r3)
                java.lang.String r2 = I.c.i(r8, r2)
                r0.<init>(r2)
                throw r0
            L_0x02e9:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "getViewForPositionAndType returned a view which does not have a ViewHolder"
                r2.<init>(r3)
                java.lang.String r2 = I.c.i(r8, r2)
                r0.<init>(r2)
                throw r0
            L_0x02fa:
                if (r11 != 0) goto L_0x0339
                androidx.recyclerview.widget.RecyclerView$j r0 = r1.c()
                android.util.SparseArray r0 = r0.f3661a
                java.lang.Object r0 = r0.get(r9)
                androidx.recyclerview.widget.M r0 = (androidx.recyclerview.widget.M) r0
                if (r0 == 0) goto L_0x0330
                java.util.ArrayList r0 = r0.f3548a
                boolean r6 = r0.isEmpty()
                if (r6 != 0) goto L_0x0330
                int r6 = r0.size()
                int r6 = r6 + -1
            L_0x0318:
                if (r6 < 0) goto L_0x0330
                java.lang.Object r7 = r0.get(r6)
                androidx.recyclerview.widget.RecyclerView$o r7 = (androidx.recyclerview.widget.RecyclerView.o) r7
                boolean r7 = r7.d()
                if (r7 != 0) goto L_0x032d
                java.lang.Object r0 = r0.remove(r6)
                androidx.recyclerview.widget.RecyclerView$o r0 = (androidx.recyclerview.widget.RecyclerView.o) r0
                goto L_0x0331
            L_0x032d:
                int r6 = r6 + -1
                goto L_0x0318
            L_0x0330:
                r0 = r5
            L_0x0331:
                if (r0 == 0) goto L_0x0338
                r0.m()
                int[] r6 = androidx.recyclerview.widget.RecyclerView.f3555v0
            L_0x0338:
                r11 = r0
            L_0x0339:
                if (r11 != 0) goto L_0x03ab
                long r6 = r8.getNanoTime()
                r10 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r12 = 0
                int r0 = (r21 > r10 ? 1 : (r21 == r10 ? 0 : -1))
                if (r0 == 0) goto L_0x0362
                androidx.recyclerview.widget.RecyclerView$j r0 = r1.f3669g
                androidx.recyclerview.widget.M r0 = r0.a(r9)
                long r10 = r0.f3550c
                int r0 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
                if (r0 == 0) goto L_0x035e
                long r10 = r10 + r6
                int r0 = (r10 > r21 ? 1 : (r10 == r21 ? 0 : -1))
                if (r0 >= 0) goto L_0x035c
                goto L_0x035e
            L_0x035c:
                r0 = 0
                goto L_0x035f
            L_0x035e:
                r0 = 1
            L_0x035f:
                if (r0 != 0) goto L_0x0362
                return r5
            L_0x0362:
                androidx.recyclerview.widget.RecyclerView$a r0 = r8.f3603l
                r0.getClass()
                java.lang.String r5 = "RV CreateView"
                O.o.beginSection(r5)     // Catch:{ all -> 0x03ad }
                androidx.recyclerview.widget.RecyclerView$o r11 = r0.c(r8)     // Catch:{ all -> 0x03ad }
                android.view.View r0 = r11.f3700a
                android.view.ViewParent r5 = r0.getParent()     // Catch:{ all -> 0x03ad }
                if (r5 != 0) goto L_0x03af
                r11.f3705f = r9     // Catch:{ all -> 0x03ad }
                O.o.endSection()
                boolean r5 = androidx.recyclerview.widget.RecyclerView.f3558y0
                if (r5 == 0) goto L_0x038e
                androidx.recyclerview.widget.RecyclerView r0 = androidx.recyclerview.widget.RecyclerView.B(r0)
                if (r0 == 0) goto L_0x038e
                java.lang.ref.WeakReference r5 = new java.lang.ref.WeakReference
                r5.<init>(r0)
                r11.f3701b = r5
            L_0x038e:
                long r14 = r8.getNanoTime()
                androidx.recyclerview.widget.RecyclerView$j r0 = r1.f3669g
                long r14 = r14 - r6
                androidx.recyclerview.widget.M r0 = r0.a(r9)
                long r5 = r0.f3550c
                int r7 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
                if (r7 != 0) goto L_0x03a0
                goto L_0x03a9
            L_0x03a0:
                r12 = 4
                long r5 = r5 / r12
                r18 = 3
                long r5 = r5 * r18
                long r14 = r14 / r12
                long r14 = r14 + r5
            L_0x03a9:
                r0.f3550c = r14
            L_0x03ab:
                r0 = r3
                goto L_0x03ea
            L_0x03ad:
                r0 = move-exception
                goto L_0x03b7
            L_0x03af:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x03ad }
                java.lang.String r2 = "ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)"
                r0.<init>(r2)     // Catch:{ all -> 0x03ad }
                throw r0     // Catch:{ all -> 0x03ad }
            L_0x03b7:
                O.o.endSection()
                throw r0
            L_0x03bb:
                java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r5 = "Inconsistency detected. Invalid item position "
                r3.<init>(r5)
                r3.append(r4)
                java.lang.String r4 = "(offset:"
                r3.append(r4)
                r3.append(r7)
                java.lang.String r4 = ").state:"
                r3.append(r4)
                int r2 = r2.b()
                r3.append(r2)
                java.lang.String r2 = r8.w()
                r3.append(r2)
                java.lang.String r2 = r3.toString()
                r0.<init>(r2)
                throw r0
            L_0x03ea:
                android.view.View r7 = r11.f3700a
                if (r0 == 0) goto L_0x042a
                boolean r3 = r2.h
                if (r3 != 0) goto L_0x042a
                int r3 = r11.f3708j
                r5 = r3 & 8192(0x2000, float:1.14794E-41)
                if (r5 == 0) goto L_0x03fa
                r5 = 1
                goto L_0x03fb
            L_0x03fa:
                r5 = 0
            L_0x03fb:
                if (r5 == 0) goto L_0x042a
                r3 = r3 & -8193(0xffffffffffffdfff, float:NaN)
                r11.f3708j = r3
                boolean r3 = r2.f3694k
                if (r3 == 0) goto L_0x042a
                androidx.recyclerview.widget.RecyclerView.d.e(r11)
                androidx.recyclerview.widget.RecyclerView$d r3 = r8.f3570K
                r11.c()
                r3.getClass()
                androidx.recyclerview.widget.RecyclerView$d$a r3 = new androidx.recyclerview.widget.RecyclerView$d$a
                r3.<init>()
                int r5 = r7.getLeft()
                r3.f3636a = r5
                int r5 = r7.getTop()
                r3.f3637b = r5
                r7.getRight()
                r7.getBottom()
                r8.U(r11, r3)
            L_0x042a:
                boolean r2 = r2.h
                if (r2 == 0) goto L_0x0437
                boolean r2 = r11.e()
                if (r2 == 0) goto L_0x0437
                r11.f3706g = r4
                goto L_0x044f
            L_0x0437:
                boolean r2 = r11.e()
                if (r2 == 0) goto L_0x0452
                int r2 = r11.f3708j
                r2 = r2 & 2
                if (r2 == 0) goto L_0x0445
                r2 = 1
                goto L_0x0446
            L_0x0445:
                r2 = 0
            L_0x0446:
                if (r2 != 0) goto L_0x0452
                boolean r2 = r11.f()
                if (r2 == 0) goto L_0x044f
                goto L_0x0452
            L_0x044f:
                r2 = r11
                r3 = 0
                goto L_0x045f
            L_0x0452:
                androidx.recyclerview.widget.b r2 = r8.f3588d
                int r3 = r2.f(r4, r9)
                r5 = r21
                r2 = r11
                boolean r3 = r1.h(r2, r3, r4, r5)
            L_0x045f:
                android.view.ViewGroup$LayoutParams r1 = r7.getLayoutParams()
                if (r1 != 0) goto L_0x046f
                android.view.ViewGroup$LayoutParams r1 = r8.generateDefaultLayoutParams()
                androidx.recyclerview.widget.RecyclerView$g r1 = (androidx.recyclerview.widget.RecyclerView.g) r1
                r7.setLayoutParams(r1)
                goto L_0x0481
            L_0x046f:
                boolean r4 = r8.checkLayoutParams(r1)
                if (r4 != 0) goto L_0x047f
                android.view.ViewGroup$LayoutParams r1 = r8.generateLayoutParams((android.view.ViewGroup.LayoutParams) r1)
                androidx.recyclerview.widget.RecyclerView$g r1 = (androidx.recyclerview.widget.RecyclerView.g) r1
                r7.setLayoutParams(r1)
                goto L_0x0481
            L_0x047f:
                androidx.recyclerview.widget.RecyclerView$g r1 = (androidx.recyclerview.widget.RecyclerView.g) r1
            L_0x0481:
                r1.f3657a = r2
                if (r0 == 0) goto L_0x0489
                if (r3 == 0) goto L_0x0489
                r7 = 1
                goto L_0x048a
            L_0x0489:
                r7 = 0
            L_0x048a:
                r1.f3660d = r7
                return r2
            L_0x048d:
                java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Invalid item position "
                r1.<init>(r2)
                r1.append(r4)
                java.lang.String r2 = "("
                r1.append(r2)
                r1.append(r4)
                java.lang.String r2 = "). Item count:"
                r1.append(r2)
                androidx.recyclerview.widget.RecyclerView$m r2 = r8.f3593f0
                int r2 = r2.b()
                r1.append(r2)
                java.lang.String r2 = r8.w()
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.k.i(long, int):androidx.recyclerview.widget.RecyclerView$o");
        }

        public final void j(o oVar) {
            if (oVar.f3713o) {
                this.f3664b.remove(oVar);
            } else {
                this.f3663a.remove(oVar);
            }
            oVar.f3712n = null;
            oVar.f3713o = false;
            oVar.f3708j &= -33;
        }

        public final void k() {
            int i2;
            f fVar = RecyclerView.this.f3605m;
            if (fVar != null) {
                i2 = fVar.f3647k;
            } else {
                i2 = 0;
            }
            this.f3668f = this.f3667e + i2;
            ArrayList arrayList = this.f3665c;
            for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f3668f; size--) {
                e(size);
            }
        }

        public void recycleView(View view) {
            o G2 = RecyclerView.G(view);
            boolean j2 = G2.j();
            RecyclerView recyclerView = RecyclerView.this;
            if (j2) {
                recyclerView.removeDetachedView(view, false);
            }
            if (G2.i()) {
                G2.f3712n.j(G2);
            } else if (G2.o()) {
                G2.f3708j &= -33;
            }
            f(G2);
            if (recyclerView.f3570K != null && !G2.g()) {
                recyclerView.f3570K.endAnimation(G2);
            }
        }

        public void setViewCacheSize(int i2) {
            this.f3667e = i2;
            k();
        }
    }

    public static abstract class l {

        /* renamed from: a  reason: collision with root package name */
        public int f3671a = -1;

        /* renamed from: b  reason: collision with root package name */
        public RecyclerView f3672b;

        /* renamed from: c  reason: collision with root package name */
        public f f3673c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f3674d;

        /* renamed from: e  reason: collision with root package name */
        public boolean f3675e;

        /* renamed from: f  reason: collision with root package name */
        public View f3676f;

        /* renamed from: g  reason: collision with root package name */
        public final a f3677g = new a(0, 0);
        public boolean h;

        public static class a {

            /* renamed from: a  reason: collision with root package name */
            public int f3678a;

            /* renamed from: b  reason: collision with root package name */
            public int f3679b;

            /* renamed from: c  reason: collision with root package name */
            public int f3680c;

            /* renamed from: d  reason: collision with root package name */
            public int f3681d;

            /* renamed from: e  reason: collision with root package name */
            public Interpolator f3682e;

            /* renamed from: f  reason: collision with root package name */
            public boolean f3683f;

            /* renamed from: g  reason: collision with root package name */
            public int f3684g;

            public a(int i2, int i3) {
                this(i2, i3, Integer.MIN_VALUE, (Interpolator) null);
            }

            public final void a(RecyclerView recyclerView) {
                int i2 = this.f3681d;
                if (i2 >= 0) {
                    this.f3681d = -1;
                    recyclerView.L(i2);
                    this.f3683f = false;
                } else if (this.f3683f) {
                    Interpolator interpolator = this.f3682e;
                    if (interpolator == null || this.f3680c >= 1) {
                        int i3 = this.f3680c;
                        if (i3 >= 1) {
                            recyclerView.f3587c0.smoothScrollBy(this.f3678a, this.f3679b, i3, interpolator);
                            int i4 = this.f3684g + 1;
                            this.f3684g = i4;
                            if (i4 > 10) {
                                Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                            }
                            this.f3683f = false;
                            return;
                        }
                        throw new IllegalStateException("Scroll duration must be a positive number");
                    }
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                } else {
                    this.f3684g = 0;
                }
            }

            public void jumpTo(int i2) {
                this.f3681d = i2;
            }

            public void setDuration(int i2) {
                this.f3683f = true;
                this.f3680c = i2;
            }

            public void setDx(int i2) {
                this.f3683f = true;
                this.f3678a = i2;
            }

            public void setDy(int i2) {
                this.f3683f = true;
                this.f3679b = i2;
            }

            public void setInterpolator(Interpolator interpolator) {
                this.f3683f = true;
                this.f3682e = interpolator;
            }

            public void update(int i2, int i3, int i4, Interpolator interpolator) {
                this.f3678a = i2;
                this.f3679b = i3;
                this.f3680c = i4;
                this.f3682e = interpolator;
                this.f3683f = true;
            }

            public a(int i2, int i3, int i4) {
                this(i2, i3, i4, (Interpolator) null);
            }

            public a(int i2, int i3, int i4, Interpolator interpolator) {
                this.f3681d = -1;
                this.f3683f = false;
                this.f3684g = 0;
                this.f3678a = i2;
                this.f3679b = i3;
                this.f3680c = i4;
                this.f3682e = interpolator;
            }
        }

        public PointF a(int i2) {
            f fVar = this.f3673c;
            if (fVar instanceof Q) {
                return ((Q) fVar).a(i2);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + Q.class.getCanonicalName());
            return null;
        }

        public final void b(int i2, int i3) {
            PointF a3;
            RecyclerView recyclerView = this.f3672b;
            int i4 = -1;
            if (this.f3671a == -1 || recyclerView == null) {
                f();
            }
            if (this.f3674d && this.f3676f == null && this.f3673c != null && (a3 = a(this.f3671a)) != null) {
                float f2 = a3.x;
                if (!(f2 == 0.0f && a3.y == 0.0f)) {
                    recyclerView.Y((int[]) null, (int) Math.signum(f2), (int) Math.signum(a3.y));
                }
            }
            boolean z2 = false;
            this.f3674d = false;
            View view = this.f3676f;
            a aVar = this.f3677g;
            if (view != null) {
                this.f3672b.getClass();
                o G2 = RecyclerView.G(view);
                if (G2 != null) {
                    i4 = G2.b();
                }
                if (i4 == this.f3671a) {
                    View view2 = this.f3676f;
                    m mVar = recyclerView.f3593f0;
                    e(view2, aVar);
                    aVar.a(recyclerView);
                    f();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f3676f = null;
                }
            }
            if (this.f3675e) {
                m mVar2 = recyclerView.f3593f0;
                c(i2, i3, aVar);
                if (aVar.f3681d >= 0) {
                    z2 = true;
                }
                aVar.a(recyclerView);
                if (z2 && this.f3675e) {
                    this.f3674d = true;
                    recyclerView.f3587c0.a();
                }
            }
        }

        public abstract void c(int i2, int i3, a aVar);

        public abstract void d();

        public abstract void e(View view, a aVar);

        public final void f() {
            if (this.f3675e) {
                this.f3675e = false;
                d();
                this.f3672b.f3593f0.f3685a = -1;
                this.f3676f = null;
                this.f3671a = -1;
                this.f3674d = false;
                f fVar = this.f3673c;
                if (fVar.f3642e == this) {
                    fVar.f3642e = null;
                }
                this.f3673c = null;
                this.f3672b = null;
            }
        }

        @Deprecated
        public void instantScrollToPosition(int i2) {
            this.f3672b.scrollToPosition(i2);
        }

        public void setTargetPosition(int i2) {
            this.f3671a = i2;
        }
    }

    public static class m {

        /* renamed from: a  reason: collision with root package name */
        public int f3685a = -1;

        /* renamed from: b  reason: collision with root package name */
        public SparseArray f3686b;

        /* renamed from: c  reason: collision with root package name */
        public int f3687c = 0;

        /* renamed from: d  reason: collision with root package name */
        public int f3688d = 0;

        /* renamed from: e  reason: collision with root package name */
        public int f3689e = 1;

        /* renamed from: f  reason: collision with root package name */
        public int f3690f = 0;

        /* renamed from: g  reason: collision with root package name */
        public boolean f3691g = false;
        public boolean h = false;

        /* renamed from: i  reason: collision with root package name */
        public boolean f3692i = false;

        /* renamed from: j  reason: collision with root package name */
        public boolean f3693j = false;

        /* renamed from: k  reason: collision with root package name */
        public boolean f3694k = false;

        /* renamed from: l  reason: collision with root package name */
        public boolean f3695l = false;

        /* renamed from: m  reason: collision with root package name */
        public int f3696m;

        /* renamed from: n  reason: collision with root package name */
        public long f3697n;

        /* renamed from: o  reason: collision with root package name */
        public int f3698o;

        public final void a(int i2) {
            if ((this.f3689e & i2) == 0) {
                throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i2) + " but it is " + Integer.toBinaryString(this.f3689e));
            }
        }

        public final int b() {
            if (this.h) {
                return this.f3687c - this.f3688d;
            }
            return this.f3690f;
        }

        public void put(int i2, Object obj) {
            if (this.f3686b == null) {
                this.f3686b = new SparseArray();
            }
            this.f3686b.put(i2, obj);
        }

        public void remove(int i2) {
            SparseArray sparseArray = this.f3686b;
            if (sparseArray != null) {
                sparseArray.remove(i2);
            }
        }

        public final String toString() {
            return "State{mTargetPosition=" + this.f3685a + ", mData=" + this.f3686b + ", mItemCount=" + this.f3690f + ", mIsMeasuring=" + this.f3693j + ", mPreviousLayoutItemCount=" + this.f3687c + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f3688d + ", mStructureChanged=" + this.f3691g + ", mInPreLayout=" + this.h + ", mRunSimpleAnimations=" + this.f3694k + ", mRunPredictiveAnimations=" + this.f3695l + '}';
        }
    }

    public static abstract class n {
        public abstract View a();
    }

    public static abstract class o {

        /* renamed from: s  reason: collision with root package name */
        public static final List f3699s = Collections.EMPTY_LIST;

        /* renamed from: a  reason: collision with root package name */
        public final View f3700a;

        /* renamed from: b  reason: collision with root package name */
        public WeakReference f3701b;

        /* renamed from: c  reason: collision with root package name */
        public int f3702c = -1;

        /* renamed from: d  reason: collision with root package name */
        public int f3703d = -1;

        /* renamed from: e  reason: collision with root package name */
        public long f3704e = -1;

        /* renamed from: f  reason: collision with root package name */
        public int f3705f = -1;

        /* renamed from: g  reason: collision with root package name */
        public int f3706g = -1;
        public o h = null;

        /* renamed from: i  reason: collision with root package name */
        public o f3707i = null;

        /* renamed from: j  reason: collision with root package name */
        public int f3708j;

        /* renamed from: k  reason: collision with root package name */
        public ArrayList f3709k = null;

        /* renamed from: l  reason: collision with root package name */
        public List f3710l = null;

        /* renamed from: m  reason: collision with root package name */
        public int f3711m = 0;

        /* renamed from: n  reason: collision with root package name */
        public k f3712n = null;

        /* renamed from: o  reason: collision with root package name */
        public boolean f3713o = false;

        /* renamed from: p  reason: collision with root package name */
        public int f3714p = 0;

        /* renamed from: q  reason: collision with root package name */
        public int f3715q = -1;

        /* renamed from: r  reason: collision with root package name */
        public RecyclerView f3716r;

        public o(View view) {
            if (view != null) {
                this.f3700a = view;
                return;
            }
            throw new IllegalArgumentException("itemView may not be null");
        }

        public final void a(int i2) {
            this.f3708j = i2 | this.f3708j;
        }

        public final int b() {
            int i2 = this.f3706g;
            if (i2 == -1) {
                return this.f3702c;
            }
            return i2;
        }

        public final List c() {
            ArrayList arrayList;
            if ((this.f3708j & 1024) != 0 || (arrayList = this.f3709k) == null || arrayList.size() == 0) {
                return f3699s;
            }
            return this.f3710l;
        }

        public final boolean d() {
            View view = this.f3700a;
            if (view.getParent() == null || view.getParent() == this.f3716r) {
                return false;
            }
            return true;
        }

        public final boolean e() {
            if ((this.f3708j & 1) != 0) {
                return true;
            }
            return false;
        }

        public final boolean f() {
            if ((this.f3708j & 4) != 0) {
                return true;
            }
            return false;
        }

        public final boolean g() {
            if ((this.f3708j & 16) != 0) {
                return false;
            }
            Method method = C0167x0.f1675a;
            if (!this.f3700a.hasTransientState()) {
                return true;
            }
            return false;
        }

        public final boolean h() {
            if ((this.f3708j & 8) != 0) {
                return true;
            }
            return false;
        }

        public final boolean i() {
            if (this.f3712n != null) {
                return true;
            }
            return false;
        }

        public final boolean j() {
            if ((this.f3708j & 256) != 0) {
                return true;
            }
            return false;
        }

        public final boolean k() {
            if ((this.f3708j & 2) != 0) {
                return true;
            }
            return false;
        }

        public final void l(int i2, boolean z2) {
            if (this.f3703d == -1) {
                this.f3703d = this.f3702c;
            }
            if (this.f3706g == -1) {
                this.f3706g = this.f3702c;
            }
            if (z2) {
                this.f3706g += i2;
            }
            this.f3702c += i2;
            View view = this.f3700a;
            if (view.getLayoutParams() != null) {
                ((g) view.getLayoutParams()).f3659c = true;
            }
        }

        public final void m() {
            this.f3708j = 0;
            this.f3702c = -1;
            this.f3703d = -1;
            this.f3704e = -1;
            this.f3706g = -1;
            this.f3711m = 0;
            this.h = null;
            this.f3707i = null;
            ArrayList arrayList = this.f3709k;
            if (arrayList != null) {
                arrayList.clear();
            }
            this.f3708j &= -1025;
            this.f3714p = 0;
            this.f3715q = -1;
            RecyclerView.h(this);
        }

        public final boolean n() {
            if ((this.f3708j & 128) != 0) {
                return true;
            }
            return false;
        }

        public final boolean o() {
            if ((this.f3708j & 32) != 0) {
                return true;
            }
            return false;
        }

        public final void setIsRecyclable(boolean z2) {
            int i2;
            int i3 = this.f3711m;
            if (z2) {
                i2 = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
            this.f3711m = i2;
            if (i2 < 0) {
                this.f3711m = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
            } else if (!z2 && i2 == 1) {
                this.f3708j |= 16;
            } else if (z2 && i2 == 0) {
                this.f3708j &= -17;
            }
        }

        public final String toString() {
            String str;
            String str2;
            if (getClass().isAnonymousClass()) {
                str = "ViewHolder";
            } else {
                str = getClass().getSimpleName();
            }
            StringBuilder sb = new StringBuilder(str + "{" + Integer.toHexString(hashCode()) + " position=" + this.f3702c + " id=" + this.f3704e + ", oldPos=" + this.f3703d + ", pLpos:" + this.f3706g);
            if (i()) {
                sb.append(" scrap ");
                if (this.f3713o) {
                    str2 = "[changeScrap]";
                } else {
                    str2 = "[attachedScrap]";
                }
                sb.append(str2);
            }
            if (f()) {
                sb.append(" invalid");
            }
            if (!e()) {
                sb.append(" unbound");
            }
            if ((this.f3708j & 2) != 0) {
                sb.append(" update");
            }
            if (h()) {
                sb.append(" removed");
            }
            if (n()) {
                sb.append(" ignored");
            }
            if (j()) {
                sb.append(" tmpDetached");
            }
            if (!g()) {
                sb.append(" not recyclable(" + this.f3711m + ")");
            }
            if ((this.f3708j & 512) != 0 || f()) {
                sb.append(" undefined adapter position");
            }
            if (this.f3700a.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }
    }

    static {
        boolean z2;
        if (Build.VERSION.SDK_INT >= 23) {
            z2 = true;
        } else {
            z2 = false;
        }
        f3556w0 = z2;
        Class cls = Integer.TYPE;
        f3559z0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
    }

    public RecyclerView(Context context) {
        this(context, (AttributeSet) null);
    }

    public static RecyclerView B(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            RecyclerView B2 = B(viewGroup.getChildAt(i2));
            if (B2 != null) {
                return B2;
            }
        }
        return null;
    }

    public static o G(View view) {
        if (view == null) {
            return null;
        }
        return ((g) view.getLayoutParams()).f3657a;
    }

    public static void H(View view, Rect rect) {
        g gVar = (g) view.getLayoutParams();
        Rect rect2 = gVar.f3658b;
        rect.set((view.getLeft() - rect2.left) - gVar.leftMargin, (view.getTop() - rect2.top) - gVar.topMargin, view.getRight() + rect2.right + gVar.rightMargin, view.getBottom() + rect2.bottom + gVar.bottomMargin);
    }

    private M getScrollingChildHelper() {
        if (this.f3610o0 == null) {
            this.f3610o0 = new M(this);
        }
        return this.f3610o0;
    }

    public static void h(o oVar) {
        WeakReference weakReference = oVar.f3701b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view != oVar.f3700a) {
                    ViewParent parent = view.getParent();
                    if (parent instanceof View) {
                        view = (View) parent;
                    } else {
                        view = null;
                    }
                } else {
                    return;
                }
            }
            oVar.f3701b = null;
        }
    }

    public final void A(int[] iArr) {
        int d3 = this.f3590e.d();
        if (d3 == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i2 = Integer.MAX_VALUE;
        int i3 = Integer.MIN_VALUE;
        for (int i4 = 0; i4 < d3; i4++) {
            o G2 = G(this.f3590e.c(i4));
            if (!G2.n()) {
                int b3 = G2.b();
                if (b3 < i2) {
                    i2 = b3;
                }
                if (b3 > i3) {
                    i3 = b3;
                }
            }
        }
        iArr[0] = i2;
        iArr[1] = i3;
    }

    public final o C(int i2) {
        o oVar = null;
        if (this.f3561B) {
            return null;
        }
        int g2 = this.f3590e.g();
        for (int i3 = 0; i3 < g2; i3++) {
            o G2 = G(this.f3590e.f(i3));
            if (G2 != null && !G2.h() && D(G2) == i2) {
                C0314d dVar = this.f3590e;
                if (!dVar.f3788c.contains(G2.f3700a)) {
                    return G2;
                }
                oVar = G2;
            }
        }
        return oVar;
    }

    public final int D(o oVar) {
        boolean z2;
        if ((oVar.f3708j & 524) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 || !oVar.e()) {
            return -1;
        }
        C0312b bVar = this.f3588d;
        int i2 = oVar.f3702c;
        ArrayList arrayList = bVar.f3771b;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            C0517a aVar = (C0517a) arrayList.get(i3);
            int i4 = aVar.f5882a;
            if (i4 != 1) {
                if (i4 == 2) {
                    int i5 = aVar.f5883b;
                    if (i5 <= i2) {
                        int i6 = aVar.f5885d;
                        if (i5 + i6 > i2) {
                            return -1;
                        }
                        i2 -= i6;
                    } else {
                        continue;
                    }
                } else if (i4 == 8) {
                    int i7 = aVar.f5883b;
                    if (i7 == i2) {
                        i2 = aVar.f5885d;
                    } else {
                        if (i7 < i2) {
                            i2--;
                        }
                        if (aVar.f5885d <= i2) {
                            i2++;
                        }
                    }
                }
            } else if (aVar.f5883b <= i2) {
                i2 += aVar.f5885d;
            }
        }
        return i2;
    }

    public final long E(o oVar) {
        if (this.f3603l.f3629b) {
            return oVar.f3704e;
        }
        return (long) oVar.f3702c;
    }

    public final o F(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return G(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public final Rect I(View view) {
        g gVar = (g) view.getLayoutParams();
        boolean z2 = gVar.f3659c;
        Rect rect = gVar.f3658b;
        if (z2) {
            m mVar = this.f3593f0;
            if (!mVar.h || (!gVar.f3657a.k() && !gVar.f3657a.f())) {
                rect.set(0, 0, 0, 0);
                ArrayList arrayList = this.f3607n;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    Rect rect2 = this.f3597i;
                    rect2.set(0, 0, 0, 0);
                    ((e) arrayList.get(i2)).getItemOffsets(rect2, view, this, mVar);
                    rect.left += rect2.left;
                    rect.top += rect2.top;
                    rect.right += rect2.right;
                    rect.bottom += rect2.bottom;
                }
                gVar.f3659c = false;
                return rect;
            }
        }
        return rect;
    }

    public final boolean J() {
        if (!this.f3617s || this.f3561B || this.f3588d.g()) {
            return true;
        }
        return false;
    }

    public final boolean K() {
        if (this.f3563D > 0) {
            return true;
        }
        return false;
    }

    public final void L(int i2) {
        if (this.f3605m != null) {
            setScrollState(2);
            this.f3605m.scrollToPosition(i2);
            awakenScrollBars();
        }
    }

    public final void M() {
        int g2 = this.f3590e.g();
        for (int i2 = 0; i2 < g2; i2++) {
            ((g) this.f3590e.f(i2).getLayoutParams()).f3659c = true;
        }
        ArrayList arrayList = this.f3584b.f3665c;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            g gVar = (g) ((o) arrayList.get(i3)).f3700a.getLayoutParams();
            if (gVar != null) {
                gVar.f3659c = true;
            }
        }
    }

    public final void N(int i2, int i3, boolean z2) {
        int i4 = i2 + i3;
        int g2 = this.f3590e.g();
        for (int i5 = 0; i5 < g2; i5++) {
            o G2 = G(this.f3590e.f(i5));
            if (G2 != null && !G2.n()) {
                int i6 = G2.f3702c;
                m mVar = this.f3593f0;
                if (i6 >= i4) {
                    G2.l(-i3, z2);
                    mVar.f3691g = true;
                } else if (i6 >= i2) {
                    G2.a(8);
                    G2.l(-i3, z2);
                    G2.f3702c = i2 - 1;
                    mVar.f3691g = true;
                }
            }
        }
        k kVar = this.f3584b;
        ArrayList arrayList = kVar.f3665c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            o oVar = (o) arrayList.get(size);
            if (oVar != null) {
                int i7 = oVar.f3702c;
                if (i7 >= i4) {
                    oVar.l(-i3, z2);
                } else if (i7 >= i2) {
                    oVar.a(8);
                    kVar.e(size);
                }
            }
        }
        requestLayout();
    }

    public final void O() {
        this.f3563D++;
    }

    public final void P(boolean z2) {
        int i2;
        AccessibilityManager accessibilityManager;
        int i3 = this.f3563D - 1;
        this.f3563D = i3;
        if (i3 < 1) {
            this.f3563D = 0;
            if (z2) {
                int i4 = this.f3625x;
                this.f3625x = 0;
                if (!(i4 == 0 || (accessibilityManager = this.f3627z) == null || !accessibilityManager.isEnabled())) {
                    AccessibilityEvent obtain = AccessibilityEvent.obtain();
                    obtain.setEventType(2048);
                    T.c.setContentChangeTypes(obtain, i4);
                    sendAccessibilityEventUnchecked(obtain);
                }
                ArrayList arrayList = this.f3618s0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    o oVar = (o) arrayList.get(size);
                    if (oVar.f3700a.getParent() == this && !oVar.n() && (i2 = oVar.f3715q) != -1) {
                        C0167x0.setImportantForAccessibility(oVar.f3700a, i2);
                        oVar.f3715q = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    public final void Q(MotionEvent motionEvent) {
        int i2;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f3572M) {
            if (actionIndex == 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            this.f3572M = motionEvent.getPointerId(i2);
            int x2 = (int) (motionEvent.getX(i2) + 0.5f);
            this.f3575Q = x2;
            this.f3573O = x2;
            int y2 = (int) (motionEvent.getY(i2) + 0.5f);
            this.f3576R = y2;
            this.f3574P = y2;
        }
    }

    public final void R() {
        if (!this.f3604l0 && this.f3613q) {
            C0167x0.postOnAnimation(this, this.f3620t0);
            this.f3604l0 = true;
        }
    }

    public final void S() {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5 = false;
        if (this.f3561B) {
            C0312b bVar = this.f3588d;
            bVar.k(bVar.f3771b);
            bVar.k(bVar.f3772c);
            bVar.f3775f = 0;
            if (this.f3562C) {
                this.f3605m.onItemsChanged(this);
            }
        }
        if (this.f3570K == null || !this.f3605m.X()) {
            this.f3588d.c();
        } else {
            this.f3588d.j();
        }
        if (this.f3598i0 || this.f3600j0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!this.f3617s || this.f3570K == null || ((!(z4 = this.f3561B) && !z2 && !this.f3605m.f3643f) || (z4 && !this.f3603l.f3629b))) {
            z3 = false;
        } else {
            z3 = true;
        }
        m mVar = this.f3593f0;
        mVar.f3694k = z3;
        if (z3 && z2 && !this.f3561B && this.f3570K != null && this.f3605m.X()) {
            z5 = true;
        }
        mVar.f3695l = z5;
    }

    public final void T(boolean z2) {
        this.f3562C = z2 | this.f3562C;
        this.f3561B = true;
        int g2 = this.f3590e.g();
        for (int i2 = 0; i2 < g2; i2++) {
            o G2 = G(this.f3590e.f(i2));
            if (G2 != null && !G2.n()) {
                G2.a(6);
            }
        }
        M();
        k kVar = this.f3584b;
        ArrayList arrayList = kVar.f3665c;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            o oVar = (o) arrayList.get(i3);
            if (oVar != null) {
                oVar.a(6);
                oVar.a(1024);
            }
        }
        a aVar = RecyclerView.this.f3603l;
        if (aVar == null || !aVar.f3629b) {
            kVar.d();
        }
    }

    public final void U(o oVar, d.a aVar) {
        oVar.f3708j &= -8193;
        boolean z2 = this.f3593f0.f3692i;
        e0 e0Var = this.f3592f;
        if (z2 && oVar.k() && !oVar.h() && !oVar.n()) {
            e0Var.f3792b.put(E(oVar), oVar);
        }
        C0709l lVar = e0Var.f3791a;
        c0 c0Var = (c0) lVar.getOrDefault(oVar, (Object) null);
        if (c0Var == null) {
            c0Var = c0.a();
            lVar.put(oVar, c0Var);
        }
        c0Var.f3784b = aVar;
        c0Var.f3783a |= 4;
    }

    public final void V(View view, View view2) {
        View view3;
        boolean z2;
        if (view2 != null) {
            view3 = view2;
        } else {
            view3 = view;
        }
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.f3597i;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof g) {
            g gVar = (g) layoutParams;
            if (!gVar.f3659c) {
                int i2 = rect.left;
                Rect rect2 = gVar.f3658b;
                rect.left = i2 - rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        f fVar = this.f3605m;
        boolean z3 = !this.f3617s;
        if (view2 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        fVar.M(this, view, this.f3597i, z3, z2);
    }

    public final void W() {
        VelocityTracker velocityTracker = this.N;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean z2 = false;
        stopNestedScroll(0);
        EdgeEffect edgeEffect = this.f3566G;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z2 = this.f3566G.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f3567H;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z2 |= this.f3567H.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f3568I;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z2 |= this.f3568I.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f3569J;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z2 |= this.f3569J.isFinished();
        }
        if (z2) {
            C0167x0.postInvalidateOnAnimation(this);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x00c7  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00de  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean X(int r18, int r19, android.view.MotionEvent r20) {
        /*
            r17 = this;
            r0 = r17
            r8 = r18
            r9 = r19
            r0.k()
            androidx.recyclerview.widget.RecyclerView$a r1 = r0.f3603l
            int[] r7 = r0.f3616r0
            r10 = 1
            r11 = 0
            if (r1 == 0) goto L_0x0021
            r7[r11] = r11
            r7[r10] = r11
            r0.Y(r7, r8, r9)
            r1 = r7[r11]
            r2 = r7[r10]
            int r3 = r8 - r1
            int r4 = r9 - r2
            goto L_0x0025
        L_0x0021:
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
        L_0x0025:
            java.util.ArrayList r5 = r0.f3607n
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L_0x0030
            r0.invalidate()
        L_0x0030:
            r7[r11] = r11
            r7[r10] = r11
            int[] r5 = r0.f3612p0
            r6 = 0
            r0.dispatchNestedScroll(r1, r2, r3, r4, r5, r6, r7)
            r5 = r7[r11]
            int r3 = r3 - r5
            r6 = r7[r10]
            int r4 = r4 - r6
            if (r5 != 0) goto L_0x0047
            if (r6 == 0) goto L_0x0045
            goto L_0x0047
        L_0x0045:
            r5 = 0
            goto L_0x0048
        L_0x0047:
            r5 = 1
        L_0x0048:
            int r6 = r0.f3575Q
            int[] r7 = r0.f3612p0
            r12 = r7[r11]
            int r6 = r6 - r12
            r0.f3575Q = r6
            int r6 = r0.f3576R
            r7 = r7[r10]
            int r6 = r6 - r7
            r0.f3576R = r6
            int[] r6 = r0.f3614q0
            r13 = r6[r11]
            int r13 = r13 + r12
            r6[r11] = r13
            r12 = r6[r10]
            int r12 = r12 + r7
            r6[r10] = r12
            int r6 = r0.getOverScrollMode()
            r7 = 2
            if (r6 == r7) goto L_0x010a
            if (r20 == 0) goto L_0x0076
            int r6 = r20.getSource()
            r7 = 8194(0x2002, float:1.1482E-41)
            r6 = r6 & r7
            if (r6 != r7) goto L_0x007a
        L_0x0076:
            r16 = 1
            goto L_0x0106
        L_0x007a:
            float r6 = r20.getX()
            float r3 = (float) r3
            float r7 = r20.getY()
            float r4 = (float) r4
            r12 = 1065353216(0x3f800000, float:1.0)
            r13 = 0
            int r14 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r14 >= 0) goto L_0x00a6
            r0.t()
            android.widget.EdgeEffect r14 = r0.f3566G
            float r15 = -r3
            r16 = 1
            int r10 = r0.getWidth()
            float r10 = (float) r10
            float r15 = r15 / r10
            int r10 = r0.getHeight()
            float r10 = (float) r10
            float r7 = r7 / r10
            float r7 = r12 - r7
            Y.k.onPull(r14, r15, r7)
        L_0x00a4:
            r7 = 1
            goto L_0x00c3
        L_0x00a6:
            r16 = 1
            int r10 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r10 <= 0) goto L_0x00c2
            r0.u()
            android.widget.EdgeEffect r10 = r0.f3568I
            int r14 = r0.getWidth()
            float r14 = (float) r14
            float r14 = r3 / r14
            int r15 = r0.getHeight()
            float r15 = (float) r15
            float r7 = r7 / r15
            Y.k.onPull(r10, r14, r7)
            goto L_0x00a4
        L_0x00c2:
            r7 = 0
        L_0x00c3:
            int r10 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r10 >= 0) goto L_0x00de
            r0.v()
            android.widget.EdgeEffect r7 = r0.f3567H
            float r10 = -r4
            int r12 = r0.getHeight()
            float r12 = (float) r12
            float r10 = r10 / r12
            int r12 = r0.getWidth()
            float r12 = (float) r12
            float r6 = r6 / r12
            Y.k.onPull(r7, r10, r6)
        L_0x00dc:
            r7 = 1
            goto L_0x00f9
        L_0x00de:
            int r10 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r10 <= 0) goto L_0x00f9
            r0.s()
            android.widget.EdgeEffect r7 = r0.f3569J
            int r10 = r0.getHeight()
            float r10 = (float) r10
            float r10 = r4 / r10
            int r14 = r0.getWidth()
            float r14 = (float) r14
            float r6 = r6 / r14
            float r12 = r12 - r6
            Y.k.onPull(r7, r10, r12)
            goto L_0x00dc
        L_0x00f9:
            if (r7 != 0) goto L_0x0103
            int r3 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r3 != 0) goto L_0x0103
            int r3 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r3 == 0) goto L_0x0106
        L_0x0103:
            S.C0167x0.postInvalidateOnAnimation(r0)
        L_0x0106:
            r17.j(r18, r19)
            goto L_0x010c
        L_0x010a:
            r16 = 1
        L_0x010c:
            if (r1 != 0) goto L_0x0110
            if (r2 == 0) goto L_0x0113
        L_0x0110:
            r0.r(r1, r2)
        L_0x0113:
            boolean r3 = r0.awakenScrollBars()
            if (r3 != 0) goto L_0x011c
            r0.invalidate()
        L_0x011c:
            if (r5 != 0) goto L_0x0124
            if (r1 != 0) goto L_0x0124
            if (r2 == 0) goto L_0x0123
            goto L_0x0124
        L_0x0123:
            return r11
        L_0x0124:
            return r16
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.X(int, int, android.view.MotionEvent):boolean");
    }

    public final void Y(int[] iArr, int i2, int i3) {
        int i4;
        int i5;
        o oVar;
        b0();
        O();
        O.o.beginSection("RV Scroll");
        m mVar = this.f3593f0;
        x(mVar);
        k kVar = this.f3584b;
        if (i2 != 0) {
            i4 = this.f3605m.O(i2, kVar, mVar);
        } else {
            i4 = 0;
        }
        if (i3 != 0) {
            i5 = this.f3605m.P(i3, kVar, mVar);
        } else {
            i5 = 0;
        }
        O.o.endSection();
        int d3 = this.f3590e.d();
        for (int i6 = 0; i6 < d3; i6++) {
            View c3 = this.f3590e.c(i6);
            o F2 = F(c3);
            if (!(F2 == null || (oVar = F2.f3707i) == null)) {
                int left = c3.getLeft();
                int top = c3.getTop();
                View view = oVar.f3700a;
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        P(true);
        c0(false);
        if (iArr != null) {
            iArr[0] = i4;
            iArr[1] = i5;
        }
    }

    public final void Z(a aVar, boolean z2, boolean z3) {
        a aVar2 = this.f3603l;
        O o2 = this.f3582a;
        if (aVar2 != null) {
            aVar2.unregisterAdapterDataObserver(o2);
            this.f3603l.onDetachedFromRecyclerView(this);
        }
        k kVar = this.f3584b;
        if (!z2 || z3) {
            d dVar = this.f3570K;
            if (dVar != null) {
                dVar.endAnimations();
            }
            f fVar = this.f3605m;
            if (fVar != null) {
                fVar.removeAndRecycleAllViews(kVar);
                this.f3605m.L(kVar);
            }
            kVar.clear();
        }
        C0312b bVar = this.f3588d;
        bVar.k(bVar.f3771b);
        bVar.k(bVar.f3772c);
        bVar.f3775f = 0;
        a aVar3 = this.f3603l;
        this.f3603l = aVar;
        if (aVar != null) {
            aVar.registerAdapterDataObserver(o2);
            aVar.onAttachedToRecyclerView(this);
        }
        f fVar2 = this.f3605m;
        if (fVar2 != null) {
            fVar2.onAdapterChanged(aVar3, this.f3603l);
        }
        a aVar4 = this.f3603l;
        kVar.clear();
        j c3 = kVar.c();
        if (aVar3 != null) {
            c3.f3662b--;
        }
        if (!z2 && c3.f3662b == 0) {
            c3.clear();
        }
        if (aVar4 != null) {
            c3.f3662b++;
        } else {
            c3.getClass();
        }
        this.f3593f0.f3691g = true;
    }

    public final boolean a(int i2, int i3, int i4, int i5, int[] iArr, int i6) {
        return getScrollingChildHelper().d(i2, i3, i4, i5, iArr, i6, (int[]) null);
    }

    public final void a0(int i2, int i3, Interpolator interpolator, int i4, boolean z2) {
        f fVar = this.f3605m;
        if (fVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (!this.f3623v) {
            int i5 = 0;
            if (!fVar.c()) {
                i2 = 0;
            }
            if (!this.f3605m.d()) {
                i3 = 0;
            }
            if (i2 != 0 || i3 != 0) {
                if (i4 == Integer.MIN_VALUE || i4 > 0) {
                    if (z2) {
                        if (i2 != 0) {
                            i5 = 1;
                        }
                        if (i3 != 0) {
                            i5 |= 2;
                        }
                        getScrollingChildHelper().g(i5, 1);
                    }
                    this.f3587c0.smoothScrollBy(i2, i3, i4, interpolator);
                    return;
                }
                scrollBy(i2, i3);
            }
        }
    }

    public void addFocusables(ArrayList<View> arrayList, int i2, int i3) {
        f fVar = this.f3605m;
        if (fVar != null) {
            fVar.getClass();
        }
        super.addFocusables(arrayList, i2, i3);
    }

    public void addItemDecoration(e eVar, int i2) {
        f fVar = this.f3605m;
        if (fVar != null) {
            fVar.assertNotInLayoutOrScroll("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.f3607n;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i2 < 0) {
            arrayList.add(eVar);
        } else {
            arrayList.add(i2, eVar);
        }
        M();
        requestLayout();
    }

    public void addOnChildAttachStateChangeListener(m0.m mVar) {
        if (this.f3560A == null) {
            this.f3560A = new ArrayList();
        }
        this.f3560A.add(mVar);
    }

    public void addOnItemTouchListener(m0.n nVar) {
        this.f3609o.add(nVar);
    }

    public void addOnScrollListener(i iVar) {
        if (this.f3596h0 == null) {
            this.f3596h0 = new ArrayList();
        }
        this.f3596h0.add(iVar);
    }

    public final void b0() {
        int i2 = this.f3619t + 1;
        this.f3619t = i2;
        if (i2 == 1 && !this.f3623v) {
            this.f3621u = false;
        }
    }

    public final void c0(boolean z2) {
        if (this.f3619t < 1) {
            this.f3619t = 1;
        }
        if (!z2 && !this.f3623v) {
            this.f3621u = false;
        }
        if (this.f3619t == 1) {
            if (z2 && this.f3621u && !this.f3623v && this.f3605m != null && this.f3603l != null) {
                n();
            }
            if (!this.f3623v) {
                this.f3621u = false;
            }
        }
        this.f3619t--;
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (!(layoutParams instanceof g) || !this.f3605m.e((g) layoutParams)) {
            return false;
        }
        return true;
    }

    public void clearOnChildAttachStateChangeListeners() {
        ArrayList arrayList = this.f3560A;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    public void clearOnScrollListeners() {
        ArrayList arrayList = this.f3596h0;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    public final int computeHorizontalScrollExtent() {
        f fVar = this.f3605m;
        if (fVar != null && fVar.c()) {
            return this.f3605m.g(this.f3593f0);
        }
        return 0;
    }

    public final int computeHorizontalScrollOffset() {
        f fVar = this.f3605m;
        if (fVar != null && fVar.c()) {
            return this.f3605m.h(this.f3593f0);
        }
        return 0;
    }

    public final int computeHorizontalScrollRange() {
        f fVar = this.f3605m;
        if (fVar != null && fVar.c()) {
            return this.f3605m.i(this.f3593f0);
        }
        return 0;
    }

    public final int computeVerticalScrollExtent() {
        f fVar = this.f3605m;
        if (fVar != null && fVar.d()) {
            return this.f3605m.j(this.f3593f0);
        }
        return 0;
    }

    public final int computeVerticalScrollOffset() {
        f fVar = this.f3605m;
        if (fVar != null && fVar.d()) {
            return this.f3605m.k(this.f3593f0);
        }
        return 0;
    }

    public final int computeVerticalScrollRange() {
        f fVar = this.f3605m;
        if (fVar != null && fVar.d()) {
            return this.f3605m.l(this.f3593f0);
        }
        return 0;
    }

    public final boolean dispatchNestedFling(float f2, float f3, boolean z2) {
        return getScrollingChildHelper().a(f2, f3, z2);
    }

    public final boolean dispatchNestedPreFling(float f2, float f3) {
        return getScrollingChildHelper().b(f2, f3);
    }

    public final boolean dispatchNestedPreScroll(int i2, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i2, i3, iArr, iArr2, 0);
    }

    public final boolean dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr) {
        return getScrollingChildHelper().d(i2, i3, i4, i5, iArr, 0, (int[]) null);
    }

    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    public void draw(Canvas canvas) {
        boolean z2;
        int i2;
        boolean z3;
        boolean z4;
        int i3;
        super.draw(canvas);
        ArrayList arrayList = this.f3607n;
        int size = arrayList.size();
        boolean z5 = false;
        for (int i4 = 0; i4 < size; i4++) {
            ((e) arrayList.get(i4)).onDrawOver(canvas, this, this.f3593f0);
        }
        EdgeEffect edgeEffect = this.f3566G;
        boolean z6 = true;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z2 = false;
        } else {
            int save = canvas.save();
            if (this.f3594g) {
                i3 = getPaddingBottom();
            } else {
                i3 = 0;
            }
            canvas.rotate(270.0f);
            canvas.translate((float) ((-getHeight()) + i3), 0.0f);
            EdgeEffect edgeEffect2 = this.f3566G;
            if (edgeEffect2 == null || !edgeEffect2.draw(canvas)) {
                z2 = false;
            } else {
                z2 = true;
            }
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect3 = this.f3567H;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.f3594g) {
                canvas.translate((float) getPaddingLeft(), (float) getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f3567H;
            if (edgeEffect4 == null || !edgeEffect4.draw(canvas)) {
                z4 = false;
            } else {
                z4 = true;
            }
            z2 |= z4;
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.f3568I;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            if (this.f3594g) {
                i2 = getPaddingTop();
            } else {
                i2 = 0;
            }
            canvas.rotate(90.0f);
            canvas.translate((float) (-i2), (float) (-width));
            EdgeEffect edgeEffect6 = this.f3568I;
            if (edgeEffect6 == null || !edgeEffect6.draw(canvas)) {
                z3 = false;
            } else {
                z3 = true;
            }
            z2 |= z3;
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.f3569J;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f3594g) {
                canvas.translate((float) (getPaddingRight() + (-getWidth())), (float) (getPaddingBottom() + (-getHeight())));
            } else {
                canvas.translate((float) (-getWidth()), (float) (-getHeight()));
            }
            EdgeEffect edgeEffect8 = this.f3569J;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z5 = true;
            }
            z2 |= z5;
            canvas.restoreToCount(save4);
        }
        if (z2 || this.f3570K == null || arrayList.size() <= 0 || !this.f3570K.h()) {
            z6 = z2;
        }
        if (z6) {
            C0167x0.postInvalidateOnAnimation(this);
        }
    }

    public final boolean drawChild(Canvas canvas, View view, long j2) {
        return super.drawChild(canvas, view, j2);
    }

    public final void f(o oVar) {
        boolean z2;
        View view = oVar.f3700a;
        if (view.getParent() == this) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f3584b.j(F(view));
        if (oVar.j()) {
            this.f3590e.b(view, -1, view.getLayoutParams(), true);
        } else if (!z2) {
            this.f3590e.a(view, -1, true);
        } else {
            C0314d dVar = this.f3590e;
            int indexOfChild = dVar.f3786a.f3510a.indexOfChild(view);
            if (indexOfChild >= 0) {
                dVar.f3787b.h(indexOfChild);
                dVar.f3788c.add(view);
                dVar.f3786a.onEnteredHiddenState(view);
                return;
            }
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:109:0x015f, code lost:
        if (r7 > 0) goto L_0x0190;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x0176, code lost:
        if (r5 > 0) goto L_0x0190;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x0179, code lost:
        if (r7 < 0) goto L_0x0190;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x017c, code lost:
        if (r5 < 0) goto L_0x0190;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x0185, code lost:
        if ((r5 * r6) < 0) goto L_0x00d7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x018e, code lost:
        if ((r5 * r6) > 0) goto L_0x00d7;
     */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x0192 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0193  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00bd  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00cc A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View focusSearch(android.view.View r17, int r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            androidx.recyclerview.widget.RecyclerView$f r3 = r0.f3605m
            r3.getClass()
            androidx.recyclerview.widget.RecyclerView$a r3 = r0.f3603l
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L_0x0021
            androidx.recyclerview.widget.RecyclerView$f r3 = r0.f3605m
            if (r3 == 0) goto L_0x0021
            boolean r3 = r0.K()
            if (r3 != 0) goto L_0x0021
            boolean r3 = r0.f3623v
            if (r3 != 0) goto L_0x0021
            r3 = 1
            goto L_0x0022
        L_0x0021:
            r3 = 0
        L_0x0022:
            android.view.FocusFinder r6 = android.view.FocusFinder.getInstance()
            androidx.recyclerview.widget.RecyclerView$m r7 = r0.f3593f0
            androidx.recyclerview.widget.RecyclerView$k r8 = r0.f3584b
            r9 = 17
            r11 = 33
            r13 = 0
            r14 = 2
            if (r3 == 0) goto L_0x0095
            if (r2 == r14) goto L_0x0036
            if (r2 != r4) goto L_0x0095
        L_0x0036:
            androidx.recyclerview.widget.RecyclerView$f r3 = r0.f3605m
            boolean r3 = r3.d()
            if (r3 == 0) goto L_0x004d
            if (r2 != r14) goto L_0x0043
            r3 = 130(0x82, float:1.82E-43)
            goto L_0x0045
        L_0x0043:
            r3 = 33
        L_0x0045:
            android.view.View r3 = r6.findNextFocus(r0, r1, r3)
            if (r3 != 0) goto L_0x004d
            r3 = 1
            goto L_0x004e
        L_0x004d:
            r3 = 0
        L_0x004e:
            if (r3 != 0) goto L_0x0079
            androidx.recyclerview.widget.RecyclerView$f r15 = r0.f3605m
            boolean r15 = r15.c()
            if (r15 == 0) goto L_0x0079
            androidx.recyclerview.widget.RecyclerView$f r3 = r0.f3605m
            int r3 = r3.x()
            if (r3 != r4) goto L_0x0062
            r3 = 1
            goto L_0x0063
        L_0x0062:
            r3 = 0
        L_0x0063:
            if (r2 != r14) goto L_0x0067
            r15 = 1
            goto L_0x0068
        L_0x0067:
            r15 = 0
        L_0x0068:
            r3 = r3 ^ r15
            if (r3 == 0) goto L_0x006e
            r3 = 66
            goto L_0x0070
        L_0x006e:
            r3 = 17
        L_0x0070:
            android.view.View r3 = r6.findNextFocus(r0, r1, r3)
            if (r3 != 0) goto L_0x0078
            r3 = 1
            goto L_0x0079
        L_0x0078:
            r3 = 0
        L_0x0079:
            if (r3 == 0) goto L_0x0090
            r0.k()
            android.view.View r3 = r16.y(r17)
            if (r3 != 0) goto L_0x0085
            goto L_0x00a6
        L_0x0085:
            r0.b0()
            androidx.recyclerview.widget.RecyclerView$f r3 = r0.f3605m
            r3.H(r1, r2, r8, r7)
            r0.c0(r5)
        L_0x0090:
            android.view.View r3 = r6.findNextFocus(r0, r1, r2)
            goto L_0x00b5
        L_0x0095:
            android.view.View r6 = r6.findNextFocus(r0, r1, r2)
            if (r6 != 0) goto L_0x00b4
            if (r3 == 0) goto L_0x00b4
            r0.k()
            android.view.View r3 = r16.y(r17)
            if (r3 != 0) goto L_0x00a7
        L_0x00a6:
            return r13
        L_0x00a7:
            r0.b0()
            androidx.recyclerview.widget.RecyclerView$f r3 = r0.f3605m
            android.view.View r3 = r3.H(r1, r2, r8, r7)
            r0.c0(r5)
            goto L_0x00b5
        L_0x00b4:
            r3 = r6
        L_0x00b5:
            if (r3 == 0) goto L_0x00cc
            boolean r6 = r3.hasFocusable()
            if (r6 != 0) goto L_0x00cc
            android.view.View r4 = r0.getFocusedChild()
            if (r4 != 0) goto L_0x00c8
            android.view.View r1 = super.focusSearch(r17, r18)
            return r1
        L_0x00c8:
            r0.V(r3, r13)
            return r1
        L_0x00cc:
            if (r3 == 0) goto L_0x00d7
            if (r3 != r0) goto L_0x00d1
            goto L_0x00d7
        L_0x00d1:
            android.view.View r6 = r0.y(r3)
            if (r6 != 0) goto L_0x00da
        L_0x00d7:
            r4 = 0
            goto L_0x0190
        L_0x00da:
            if (r1 != 0) goto L_0x00de
            goto L_0x0190
        L_0x00de:
            android.view.View r6 = r16.y(r17)
            if (r6 != 0) goto L_0x00e6
            goto L_0x0190
        L_0x00e6:
            int r6 = r1.getWidth()
            int r7 = r1.getHeight()
            android.graphics.Rect r8 = r0.f3597i
            r8.set(r5, r5, r6, r7)
            int r6 = r3.getWidth()
            int r7 = r3.getHeight()
            android.graphics.Rect r13 = r0.f3599j
            r13.set(r5, r5, r6, r7)
            r0.offsetDescendantRectToMyCoords(r1, r8)
            r0.offsetDescendantRectToMyCoords(r3, r13)
            androidx.recyclerview.widget.RecyclerView$f r6 = r0.f3605m
            int r6 = r6.x()
            if (r6 != r4) goto L_0x0110
            r6 = -1
            goto L_0x0111
        L_0x0110:
            r6 = 1
        L_0x0111:
            int r15 = r8.left
            int r5 = r13.left
            if (r15 < r5) goto L_0x011b
            int r7 = r8.right
            if (r7 > r5) goto L_0x0123
        L_0x011b:
            int r7 = r8.right
            int r12 = r13.right
            if (r7 >= r12) goto L_0x0123
            r5 = 1
            goto L_0x0130
        L_0x0123:
            int r7 = r8.right
            int r12 = r13.right
            if (r7 > r12) goto L_0x012b
            if (r15 < r12) goto L_0x012f
        L_0x012b:
            if (r15 <= r5) goto L_0x012f
            r5 = -1
            goto L_0x0130
        L_0x012f:
            r5 = 0
        L_0x0130:
            int r7 = r8.top
            int r12 = r13.top
            if (r7 < r12) goto L_0x013a
            int r15 = r8.bottom
            if (r15 > r12) goto L_0x0142
        L_0x013a:
            int r15 = r8.bottom
            int r10 = r13.bottom
            if (r15 >= r10) goto L_0x0142
            r7 = 1
            goto L_0x014f
        L_0x0142:
            int r8 = r8.bottom
            int r10 = r13.bottom
            if (r8 > r10) goto L_0x014a
            if (r7 < r10) goto L_0x014e
        L_0x014a:
            if (r7 <= r12) goto L_0x014e
            r7 = -1
            goto L_0x014f
        L_0x014e:
            r7 = 0
        L_0x014f:
            if (r2 == r4) goto L_0x0188
            if (r2 == r14) goto L_0x017f
            if (r2 == r9) goto L_0x017c
            if (r2 == r11) goto L_0x0179
            r6 = 66
            if (r2 == r6) goto L_0x0176
            r6 = 130(0x82, float:1.82E-43)
            if (r2 != r6) goto L_0x0162
            if (r7 <= 0) goto L_0x00d7
            goto L_0x0190
        L_0x0162:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Invalid direction: "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = I.c.i(r0, r3)
            r1.<init>(r2)
            throw r1
        L_0x0176:
            if (r5 <= 0) goto L_0x00d7
            goto L_0x0190
        L_0x0179:
            if (r7 >= 0) goto L_0x00d7
            goto L_0x0190
        L_0x017c:
            if (r5 >= 0) goto L_0x00d7
            goto L_0x0190
        L_0x017f:
            if (r7 > 0) goto L_0x0190
            if (r7 != 0) goto L_0x00d7
            int r5 = r5 * r6
            if (r5 < 0) goto L_0x00d7
            goto L_0x0190
        L_0x0188:
            if (r7 < 0) goto L_0x0190
            if (r7 != 0) goto L_0x00d7
            int r5 = r5 * r6
            if (r5 > 0) goto L_0x00d7
        L_0x0190:
            if (r4 == 0) goto L_0x0193
            return r3
        L_0x0193:
            android.view.View r1 = super.focusSearch(r17, r18)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.focusSearch(android.view.View, int):android.view.View");
    }

    public final void g(String str) {
        if (K()) {
            if (str == null) {
                throw new IllegalStateException(I.c.i(this, new StringBuilder("Cannot call this method while RecyclerView is computing a layout or scrolling")));
            }
            throw new IllegalStateException(str);
        } else if (this.f3564E > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(I.c.i(this, new StringBuilder(""))));
        }
    }

    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        f fVar = this.f3605m;
        if (fVar != null) {
            return fVar.n();
        }
        throw new IllegalStateException(I.c.i(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        f fVar = this.f3605m;
        if (fVar != null) {
            return fVar.o(getContext(), attributeSet);
        }
        throw new IllegalStateException(I.c.i(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public a getAdapter() {
        return this.f3603l;
    }

    public int getBaseline() {
        f fVar = this.f3605m;
        if (fVar == null) {
            return super.getBaseline();
        }
        fVar.getClass();
        return -1;
    }

    public final int getChildDrawingOrder(int i2, int i3) {
        return super.getChildDrawingOrder(i2, i3);
    }

    public boolean getClipToPadding() {
        return this.f3594g;
    }

    public T getCompatAccessibilityDelegate() {
        return this.f3606m0;
    }

    public void getDecoratedBoundsWithMargins(View view, Rect rect) {
        H(view, rect);
    }

    public c getEdgeEffectFactory() {
        return this.f3565F;
    }

    public d getItemAnimator() {
        return this.f3570K;
    }

    public int getItemDecorationCount() {
        return this.f3607n.size();
    }

    public f getLayoutManager() {
        return this.f3605m;
    }

    public int getMaxFlingVelocity() {
        return this.f3580V;
    }

    public int getMinFlingVelocity() {
        return this.f3579U;
    }

    public long getNanoTime() {
        if (f3558y0) {
            return System.nanoTime();
        }
        return 0;
    }

    public h getOnFlingListener() {
        return this.f3578T;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f3585b0;
    }

    public j getRecycledViewPool() {
        return this.f3584b.c();
    }

    public int getScrollState() {
        return this.f3571L;
    }

    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().f(0);
    }

    public final void i() {
        int g2 = this.f3590e.g();
        for (int i2 = 0; i2 < g2; i2++) {
            o G2 = G(this.f3590e.f(i2));
            if (!G2.n()) {
                G2.f3703d = -1;
                G2.f3706g = -1;
            }
        }
        k kVar = this.f3584b;
        ArrayList arrayList = kVar.f3665c;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            o oVar = (o) arrayList.get(i3);
            oVar.f3703d = -1;
            oVar.f3706g = -1;
        }
        ArrayList arrayList2 = kVar.f3663a;
        int size2 = arrayList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            o oVar2 = (o) arrayList2.get(i4);
            oVar2.f3703d = -1;
            oVar2.f3706g = -1;
        }
        ArrayList arrayList3 = kVar.f3664b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i5 = 0; i5 < size3; i5++) {
                o oVar3 = (o) kVar.f3664b.get(i5);
                oVar3.f3703d = -1;
                oVar3.f3706g = -1;
            }
        }
    }

    public void invalidateItemDecorations() {
        if (this.f3607n.size() != 0) {
            f fVar = this.f3605m;
            if (fVar != null) {
                fVar.assertNotInLayoutOrScroll("Cannot invalidate item decorations during a scroll or layout");
            }
            M();
            requestLayout();
        }
    }

    public final boolean isAttachedToWindow() {
        return this.f3613q;
    }

    public final boolean isLayoutSuppressed() {
        return this.f3623v;
    }

    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f1545d;
    }

    public final void j(int i2, int i3) {
        boolean z2;
        EdgeEffect edgeEffect = this.f3566G;
        if (edgeEffect == null || edgeEffect.isFinished() || i2 <= 0) {
            z2 = false;
        } else {
            this.f3566G.onRelease();
            z2 = this.f3566G.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f3568I;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i2 < 0) {
            this.f3568I.onRelease();
            z2 |= this.f3568I.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f3567H;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i3 > 0) {
            this.f3567H.onRelease();
            z2 |= this.f3567H.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f3569J;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i3 < 0) {
            this.f3569J.onRelease();
            z2 |= this.f3569J.isFinished();
        }
        if (z2) {
            C0167x0.postInvalidateOnAnimation(this);
        }
    }

    public final void k() {
        if (!this.f3617s || this.f3561B) {
            O.o.beginSection("RV FullInvalidate");
            n();
            O.o.endSection();
        } else if (this.f3588d.g()) {
            C0312b bVar = this.f3588d;
            int i2 = bVar.f3775f;
            if ((i2 & 4) != 0 && (i2 & 11) == 0) {
                O.o.beginSection("RV PartialInvalidate");
                b0();
                O();
                this.f3588d.j();
                if (!this.f3621u) {
                    int d3 = this.f3590e.d();
                    int i3 = 0;
                    while (true) {
                        if (i3 < d3) {
                            o G2 = G(this.f3590e.c(i3));
                            if (G2 != null && !G2.n() && G2.k()) {
                                n();
                                break;
                            }
                            i3++;
                        } else {
                            this.f3588d.b();
                            break;
                        }
                    }
                }
                c0(true);
                P(true);
                O.o.endSection();
            } else if (bVar.g()) {
                O.o.beginSection("RV FullInvalidate");
                n();
                O.o.endSection();
            }
        }
    }

    public final void l(int i2, int i3) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        Method method = C0167x0.f1675a;
        setMeasuredDimension(f.f(i2, paddingRight, getMinimumWidth()), f.f(i3, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public final void m(View view) {
        o G2 = G(view);
        onChildDetachedFromWindow(view);
        a aVar = this.f3603l;
        if (!(aVar == null || G2 == null)) {
            aVar.onViewDetachedFromWindow(G2);
        }
        ArrayList arrayList = this.f3560A;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((C0738i) ((m0.m) this.f3560A.get(size))).onChildViewDetachedFromWindow(view);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:130:0x02c5, code lost:
        if (r0.f3590e.f3788c.contains(getFocusedChild()) == false) goto L_0x0382;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x0320, code lost:
        if (r7.hasFocusable() != false) goto L_0x0369;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void n() {
        /*
            r20 = this;
            r0 = r20
            androidx.recyclerview.widget.RecyclerView$a r1 = r0.f3603l
            java.lang.String r2 = "RecyclerView"
            if (r1 != 0) goto L_0x000e
            java.lang.String r1 = "No adapter attached; skipping layout"
            android.util.Log.e(r2, r1)
            return
        L_0x000e:
            androidx.recyclerview.widget.RecyclerView$f r1 = r0.f3605m
            if (r1 != 0) goto L_0x0018
            java.lang.String r1 = "No layout manager attached; skipping layout"
            android.util.Log.e(r2, r1)
            return
        L_0x0018:
            androidx.recyclerview.widget.RecyclerView$m r1 = r0.f3593f0
            r3 = 0
            r1.f3693j = r3
            int r4 = r1.f3689e
            r5 = 1
            if (r4 != r5) goto L_0x002e
            r0.o()
            androidx.recyclerview.widget.RecyclerView$f r4 = r0.f3605m
            r4.Q(r0)
            r0.p()
            goto L_0x0064
        L_0x002e:
            androidx.recyclerview.widget.b r4 = r0.f3588d
            java.util.ArrayList r6 = r4.f3772c
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L_0x0041
            java.util.ArrayList r4 = r4.f3771b
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L_0x0041
            goto L_0x005c
        L_0x0041:
            androidx.recyclerview.widget.RecyclerView$f r4 = r0.f3605m
            int r4 = r4.f3651o
            int r6 = r0.getWidth()
            if (r4 != r6) goto L_0x005c
            androidx.recyclerview.widget.RecyclerView$f r4 = r0.f3605m
            int r4 = r4.f3652p
            int r6 = r0.getHeight()
            if (r4 == r6) goto L_0x0056
            goto L_0x005c
        L_0x0056:
            androidx.recyclerview.widget.RecyclerView$f r4 = r0.f3605m
            r4.Q(r0)
            goto L_0x0064
        L_0x005c:
            androidx.recyclerview.widget.RecyclerView$f r4 = r0.f3605m
            r4.Q(r0)
            r0.p()
        L_0x0064:
            r4 = 4
            r1.a(r4)
            r0.b0()
            r0.O()
            r1.f3689e = r5
            boolean r6 = r1.f3694k
            r7 = 0
            androidx.recyclerview.widget.RecyclerView$k r8 = r0.f3584b
            androidx.recyclerview.widget.e0 r9 = r0.f3592f
            if (r6 == 0) goto L_0x0234
            androidx.recyclerview.widget.d r6 = r0.f3590e
            int r6 = r6.d()
            int r6 = r6 - r5
        L_0x0080:
            if (r6 < 0) goto L_0x01bb
            androidx.recyclerview.widget.d r10 = r0.f3590e
            android.view.View r10 = r10.c(r6)
            androidx.recyclerview.widget.RecyclerView$o r10 = G(r10)
            boolean r11 = r10.n()
            if (r11 == 0) goto L_0x0096
            r17 = 1
            goto L_0x01b5
        L_0x0096:
            long r11 = r0.E(r10)
            androidx.recyclerview.widget.RecyclerView$d r13 = r0.f3570K
            r13.getClass()
            androidx.recyclerview.widget.RecyclerView$d$a r13 = new androidx.recyclerview.widget.RecyclerView$d$a
            r13.<init>()
            android.view.View r14 = r10.f3700a
            int r15 = r14.getLeft()
            r13.f3636a = r15
            int r15 = r14.getTop()
            r13.f3637b = r15
            r14.getRight()
            r14.getBottom()
            s.e r14 = r9.f3792b
            java.lang.Object r14 = r14.c(r11, r7)
            androidx.recyclerview.widget.RecyclerView$o r14 = (androidx.recyclerview.widget.RecyclerView.o) r14
            if (r14 == 0) goto L_0x01b0
            boolean r15 = r14.n()
            if (r15 != 0) goto L_0x01b0
            s.l r15 = r9.f3791a
            java.lang.Object r16 = r15.getOrDefault(r14, r7)
            r17 = 1
            r5 = r16
            androidx.recyclerview.widget.c0 r5 = (androidx.recyclerview.widget.c0) r5
            if (r5 == 0) goto L_0x00de
            int r5 = r5.f3783a
            r5 = r5 & 1
            if (r5 == 0) goto L_0x00de
            r5 = 1
            goto L_0x00df
        L_0x00de:
            r5 = 0
        L_0x00df:
            java.lang.Object r15 = r15.getOrDefault(r10, r7)
            androidx.recyclerview.widget.c0 r15 = (androidx.recyclerview.widget.c0) r15
            if (r15 == 0) goto L_0x00ef
            int r15 = r15.f3783a
            r15 = r15 & 1
            if (r15 == 0) goto L_0x00ef
            r15 = 1
            goto L_0x00f0
        L_0x00ef:
            r15 = 0
        L_0x00f0:
            if (r5 == 0) goto L_0x00f9
            if (r14 != r10) goto L_0x00f9
            r9.a(r10, r13)
            goto L_0x01b5
        L_0x00f9:
            androidx.recyclerview.widget.RecyclerView$d$a r7 = r9.b(r14, r4)
            r9.a(r10, r13)
            r13 = 8
            androidx.recyclerview.widget.RecyclerView$d$a r13 = r9.b(r10, r13)
            if (r7 != 0) goto L_0x0188
            androidx.recyclerview.widget.d r5 = r0.f3590e
            int r5 = r5.d()
            r7 = 0
        L_0x010f:
            if (r7 >= r5) goto L_0x0167
            androidx.recyclerview.widget.d r13 = r0.f3590e
            android.view.View r13 = r13.c(r7)
            androidx.recyclerview.widget.RecyclerView$o r13 = G(r13)
            if (r13 != r10) goto L_0x011e
            goto L_0x0164
        L_0x011e:
            long r18 = r0.E(r13)
            int r15 = (r18 > r11 ? 1 : (r18 == r11 ? 0 : -1))
            if (r15 != 0) goto L_0x0164
            androidx.recyclerview.widget.RecyclerView$a r1 = r0.f3603l
            java.lang.String r2 = " \n View Holder 2:"
            if (r1 == 0) goto L_0x014a
            boolean r1 = r1.f3629b
            if (r1 == 0) goto L_0x014a
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:"
            r3.<init>(r4)
            r3.append(r13)
            r3.append(r2)
            r3.append(r10)
            java.lang.String r2 = I.c.i(r0, r3)
            r1.<init>(r2)
            throw r1
        L_0x014a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:"
            r3.<init>(r4)
            r3.append(r13)
            r3.append(r2)
            r3.append(r10)
            java.lang.String r2 = I.c.i(r0, r3)
            r1.<init>(r2)
            throw r1
        L_0x0164:
            int r7 = r7 + 1
            goto L_0x010f
        L_0x0167:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "Problem while matching changed view holders with the newones. The pre-layout information for the change holder "
            r5.<init>(r7)
            r5.append(r14)
            java.lang.String r7 = " cannot be found but it is necessary for "
            r5.append(r7)
            r5.append(r10)
            java.lang.String r7 = r0.w()
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            android.util.Log.e(r2, r5)
            goto L_0x01b5
        L_0x0188:
            r14.setIsRecyclable(r3)
            if (r5 == 0) goto L_0x0190
            r0.f(r14)
        L_0x0190:
            if (r14 == r10) goto L_0x01a4
            if (r15 == 0) goto L_0x0197
            r0.f(r10)
        L_0x0197:
            r14.h = r10
            r0.f(r14)
            r8.j(r14)
            r10.setIsRecyclable(r3)
            r10.f3707i = r14
        L_0x01a4:
            androidx.recyclerview.widget.RecyclerView$d r5 = r0.f3570K
            boolean r5 = r5.b(r14, r10, r7, r13)
            if (r5 == 0) goto L_0x01b5
            r0.R()
            goto L_0x01b5
        L_0x01b0:
            r17 = 1
            r9.a(r10, r13)
        L_0x01b5:
            int r6 = r6 + -1
            r5 = 1
            r7 = 0
            goto L_0x0080
        L_0x01bb:
            r17 = 1
            s.l r2 = r9.f3791a
            int r4 = r2.f6861c
            int r4 = r4 + -1
        L_0x01c3:
            if (r4 < 0) goto L_0x0232
            java.lang.Object r5 = r2.g(r4)
            androidx.recyclerview.widget.RecyclerView$o r5 = (androidx.recyclerview.widget.RecyclerView.o) r5
            java.lang.Object r6 = r2.h(r4)
            androidx.recyclerview.widget.c0 r6 = (androidx.recyclerview.widget.c0) r6
            int r7 = r6.f3783a
            r10 = r7 & 3
            r11 = 3
            androidx.recyclerview.widget.D r12 = r0.f3622u0
            if (r10 != r11) goto L_0x01df
            r12.unused(r5)
        L_0x01dd:
            r10 = 0
            goto L_0x0224
        L_0x01df:
            r10 = r7 & 1
            if (r10 == 0) goto L_0x01f1
            androidx.recyclerview.widget.RecyclerView$d$a r7 = r6.f3784b
            if (r7 != 0) goto L_0x01eb
            r12.unused(r5)
            goto L_0x01dd
        L_0x01eb:
            androidx.recyclerview.widget.RecyclerView$d$a r10 = r6.f3785c
            r12.processDisappeared(r5, r7, r10)
            goto L_0x01dd
        L_0x01f1:
            r10 = r7 & 14
            r11 = 14
            if (r10 != r11) goto L_0x01ff
            androidx.recyclerview.widget.RecyclerView$d$a r7 = r6.f3784b
            androidx.recyclerview.widget.RecyclerView$d$a r10 = r6.f3785c
            r12.processAppeared(r5, r7, r10)
            goto L_0x01dd
        L_0x01ff:
            r10 = r7 & 12
            r11 = 12
            if (r10 != r11) goto L_0x020d
            androidx.recyclerview.widget.RecyclerView$d$a r7 = r6.f3784b
            androidx.recyclerview.widget.RecyclerView$d$a r10 = r6.f3785c
            r12.processPersistent(r5, r7, r10)
            goto L_0x01dd
        L_0x020d:
            r10 = r7 & 4
            if (r10 == 0) goto L_0x0218
            androidx.recyclerview.widget.RecyclerView$d$a r7 = r6.f3784b
            r10 = 0
            r12.processDisappeared(r5, r7, r10)
            goto L_0x0224
        L_0x0218:
            r10 = 0
            r7 = r7 & 8
            if (r7 == 0) goto L_0x0224
            androidx.recyclerview.widget.RecyclerView$d$a r7 = r6.f3784b
            androidx.recyclerview.widget.RecyclerView$d$a r11 = r6.f3785c
            r12.processAppeared(r5, r7, r11)
        L_0x0224:
            r6.f3783a = r3
            r6.f3784b = r10
            r6.f3785c = r10
            R.e r5 = androidx.recyclerview.widget.c0.f3782d
            r5.a(r6)
            int r4 = r4 + -1
            goto L_0x01c3
        L_0x0232:
            r10 = 0
            goto L_0x0237
        L_0x0234:
            r10 = r7
            r17 = 1
        L_0x0237:
            androidx.recyclerview.widget.RecyclerView$f r2 = r0.f3605m
            r2.L(r8)
            int r2 = r1.f3690f
            r1.f3687c = r2
            r0.f3561B = r3
            r0.f3562C = r3
            r1.f3694k = r3
            r1.f3695l = r3
            androidx.recyclerview.widget.RecyclerView$f r2 = r0.f3605m
            r2.f3643f = r3
            java.util.ArrayList r2 = r8.f3664b
            if (r2 == 0) goto L_0x0253
            r2.clear()
        L_0x0253:
            androidx.recyclerview.widget.RecyclerView$f r2 = r0.f3605m
            boolean r4 = r2.f3648l
            if (r4 == 0) goto L_0x0260
            r2.f3647k = r3
            r2.f3648l = r3
            r8.k()
        L_0x0260:
            androidx.recyclerview.widget.RecyclerView$f r2 = r0.f3605m
            r2.onLayoutCompleted(r1)
            r2 = 1
            r0.P(r2)
            r0.c0(r3)
            s.l r4 = r9.f3791a
            r4.clear()
            s.e r4 = r9.f3792b
            r4.clear()
            int[] r4 = r0.f3608n0
            r5 = r4[r3]
            r6 = r4[r2]
            r0.A(r4)
            r7 = r4[r3]
            if (r7 != r5) goto L_0x0287
            r4 = r4[r2]
            if (r4 == r6) goto L_0x028a
        L_0x0287:
            r0.r(r3, r3)
        L_0x028a:
            boolean r2 = r0.f3585b0
            r4 = -1
            r6 = -1
            if (r2 == 0) goto L_0x0382
            androidx.recyclerview.widget.RecyclerView$a r2 = r0.f3603l
            if (r2 == 0) goto L_0x0382
            boolean r2 = r0.hasFocus()
            if (r2 == 0) goto L_0x0382
            int r2 = r0.getDescendantFocusability()
            r7 = 393216(0x60000, float:5.51013E-40)
            if (r2 == r7) goto L_0x0382
            int r2 = r0.getDescendantFocusability()
            r7 = 131072(0x20000, float:1.83671E-40)
            if (r2 != r7) goto L_0x02b3
            boolean r2 = r0.isFocused()
            if (r2 == 0) goto L_0x02b3
            goto L_0x0382
        L_0x02b3:
            boolean r2 = r0.isFocused()
            if (r2 != 0) goto L_0x02c9
            android.view.View r2 = r0.getFocusedChild()
            androidx.recyclerview.widget.d r7 = r0.f3590e
            java.util.ArrayList r7 = r7.f3788c
            boolean r2 = r7.contains(r2)
            if (r2 != 0) goto L_0x02c9
            goto L_0x0382
        L_0x02c9:
            long r7 = r1.f3697n
            int r2 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r2 == 0) goto L_0x030d
            androidx.recyclerview.widget.RecyclerView$a r2 = r0.f3603l
            boolean r2 = r2.f3629b
            if (r2 == 0) goto L_0x030d
            if (r2 != 0) goto L_0x02d8
            goto L_0x030d
        L_0x02d8:
            androidx.recyclerview.widget.d r2 = r0.f3590e
            int r2 = r2.g()
            r11 = r10
            r9 = 0
        L_0x02e0:
            if (r9 >= r2) goto L_0x030e
            androidx.recyclerview.widget.d r12 = r0.f3590e
            android.view.View r12 = r12.f(r9)
            androidx.recyclerview.widget.RecyclerView$o r12 = G(r12)
            if (r12 == 0) goto L_0x030a
            boolean r13 = r12.h()
            if (r13 != 0) goto L_0x030a
            long r13 = r12.f3704e
            int r15 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
            if (r15 != 0) goto L_0x030a
            androidx.recyclerview.widget.d r11 = r0.f3590e
            android.view.View r13 = r12.f3700a
            java.util.ArrayList r11 = r11.f3788c
            boolean r11 = r11.contains(r13)
            if (r11 == 0) goto L_0x0308
            r11 = r12
            goto L_0x030a
        L_0x0308:
            r11 = r12
            goto L_0x030e
        L_0x030a:
            int r9 = r9 + 1
            goto L_0x02e0
        L_0x030d:
            r11 = r10
        L_0x030e:
            if (r11 == 0) goto L_0x0322
            androidx.recyclerview.widget.d r2 = r0.f3590e
            android.view.View r7 = r11.f3700a
            java.util.ArrayList r2 = r2.f3788c
            boolean r2 = r2.contains(r7)
            if (r2 != 0) goto L_0x0322
            boolean r2 = r7.hasFocusable()
            if (r2 != 0) goto L_0x0369
        L_0x0322:
            androidx.recyclerview.widget.d r2 = r0.f3590e
            int r2 = r2.d()
            if (r2 <= 0) goto L_0x0368
            int r2 = r1.f3696m
            if (r2 == r6) goto L_0x032f
            r3 = r2
        L_0x032f:
            int r2 = r1.b()
            r7 = r3
        L_0x0334:
            if (r7 >= r2) goto L_0x034a
            androidx.recyclerview.widget.RecyclerView$o r8 = r0.C(r7)
            if (r8 != 0) goto L_0x033d
            goto L_0x034a
        L_0x033d:
            android.view.View r8 = r8.f3700a
            boolean r9 = r8.hasFocusable()
            if (r9 == 0) goto L_0x0347
            r7 = r8
            goto L_0x0369
        L_0x0347:
            int r7 = r7 + 1
            goto L_0x0334
        L_0x034a:
            int r2 = java.lang.Math.min(r2, r3)
            r17 = 1
            int r2 = r2 + -1
        L_0x0352:
            if (r2 < 0) goto L_0x0368
            androidx.recyclerview.widget.RecyclerView$o r3 = r0.C(r2)
            if (r3 != 0) goto L_0x035b
            goto L_0x0368
        L_0x035b:
            android.view.View r3 = r3.f3700a
            boolean r7 = r3.hasFocusable()
            if (r7 == 0) goto L_0x0365
            r7 = r3
            goto L_0x0369
        L_0x0365:
            int r2 = r2 + -1
            goto L_0x0352
        L_0x0368:
            r7 = r10
        L_0x0369:
            if (r7 == 0) goto L_0x0382
            int r2 = r1.f3698o
            long r8 = (long) r2
            int r3 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r3 == 0) goto L_0x037f
            android.view.View r2 = r7.findViewById(r2)
            if (r2 == 0) goto L_0x037f
            boolean r3 = r2.isFocusable()
            if (r3 == 0) goto L_0x037f
            r7 = r2
        L_0x037f:
            r7.requestFocus()
        L_0x0382:
            r1.f3697n = r4
            r1.f3696m = r6
            r1.f3698o = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.n():void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x008b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o() {
        /*
            r13 = this;
            androidx.recyclerview.widget.RecyclerView$m r0 = r13.f3593f0
            r1 = 1
            r0.a(r1)
            r13.x(r0)
            r2 = 0
            r0.f3693j = r2
            r13.b0()
            androidx.recyclerview.widget.e0 r3 = r13.f3592f
            s.l r4 = r3.f3791a
            r4.clear()
            s.e r4 = r3.f3792b
            r4.clear()
            r13.O()
            r13.S()
            boolean r5 = r13.f3585b0
            r6 = 0
            if (r5 == 0) goto L_0x0035
            boolean r5 = r13.hasFocus()
            if (r5 == 0) goto L_0x0035
            androidx.recyclerview.widget.RecyclerView$a r5 = r13.f3603l
            if (r5 == 0) goto L_0x0035
            android.view.View r5 = r13.getFocusedChild()
            goto L_0x0036
        L_0x0035:
            r5 = r6
        L_0x0036:
            if (r5 != 0) goto L_0x003a
        L_0x0038:
            r5 = r6
            goto L_0x0045
        L_0x003a:
            android.view.View r5 = r13.y(r5)
            if (r5 != 0) goto L_0x0041
            goto L_0x0038
        L_0x0041:
            androidx.recyclerview.widget.RecyclerView$o r5 = r13.F(r5)
        L_0x0045:
            r7 = -1
            r9 = -1
            if (r5 != 0) goto L_0x0051
            r0.f3697n = r7
            r0.f3696m = r9
            r0.f3698o = r9
            goto L_0x009e
        L_0x0051:
            androidx.recyclerview.widget.RecyclerView$a r10 = r13.f3603l
            boolean r10 = r10.f3629b
            if (r10 == 0) goto L_0x0059
            long r7 = r5.f3704e
        L_0x0059:
            r0.f3697n = r7
            boolean r7 = r13.f3561B
            if (r7 == 0) goto L_0x0061
        L_0x005f:
            r7 = -1
            goto L_0x0073
        L_0x0061:
            boolean r7 = r5.h()
            if (r7 == 0) goto L_0x006a
            int r7 = r5.f3703d
            goto L_0x0073
        L_0x006a:
            androidx.recyclerview.widget.RecyclerView r7 = r5.f3716r
            if (r7 != 0) goto L_0x006f
            goto L_0x005f
        L_0x006f:
            int r7 = r7.D(r5)
        L_0x0073:
            r0.f3696m = r7
            android.view.View r5 = r5.f3700a
            int r7 = r5.getId()
        L_0x007b:
            boolean r8 = r5.isFocused()
            if (r8 != 0) goto L_0x009c
            boolean r8 = r5 instanceof android.view.ViewGroup
            if (r8 == 0) goto L_0x009c
            boolean r8 = r5.hasFocus()
            if (r8 == 0) goto L_0x009c
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            android.view.View r5 = r5.getFocusedChild()
            int r8 = r5.getId()
            if (r8 == r9) goto L_0x007b
            int r7 = r5.getId()
            goto L_0x007b
        L_0x009c:
            r0.f3698o = r7
        L_0x009e:
            boolean r5 = r0.f3694k
            if (r5 == 0) goto L_0x00a8
            boolean r5 = r13.f3600j0
            if (r5 == 0) goto L_0x00a8
            r5 = 1
            goto L_0x00a9
        L_0x00a8:
            r5 = 0
        L_0x00a9:
            r0.f3692i = r5
            r13.f3600j0 = r2
            r13.f3598i0 = r2
            boolean r5 = r0.f3695l
            r0.h = r5
            androidx.recyclerview.widget.RecyclerView$a r5 = r13.f3603l
            int r5 = r5.a()
            r0.f3690f = r5
            int[] r5 = r13.f3608n0
            r13.A(r5)
            boolean r5 = r0.f3694k
            s.l r3 = r3.f3791a
            if (r5 == 0) goto L_0x014d
            androidx.recyclerview.widget.d r5 = r13.f3590e
            int r5 = r5.d()
            r7 = 0
        L_0x00cd:
            if (r7 >= r5) goto L_0x014d
            androidx.recyclerview.widget.d r8 = r13.f3590e
            android.view.View r8 = r8.c(r7)
            androidx.recyclerview.widget.RecyclerView$o r8 = G(r8)
            boolean r10 = r8.n()
            if (r10 != 0) goto L_0x014a
            boolean r10 = r8.f()
            if (r10 == 0) goto L_0x00ec
            androidx.recyclerview.widget.RecyclerView$a r10 = r13.f3603l
            boolean r10 = r10.f3629b
            if (r10 != 0) goto L_0x00ec
            goto L_0x014a
        L_0x00ec:
            androidx.recyclerview.widget.RecyclerView$d r10 = r13.f3570K
            androidx.recyclerview.widget.RecyclerView.d.e(r8)
            r8.c()
            r10.getClass()
            androidx.recyclerview.widget.RecyclerView$d$a r10 = new androidx.recyclerview.widget.RecyclerView$d$a
            r10.<init>()
            android.view.View r11 = r8.f3700a
            int r12 = r11.getLeft()
            r10.f3636a = r12
            int r12 = r11.getTop()
            r10.f3637b = r12
            r11.getRight()
            r11.getBottom()
            java.lang.Object r11 = r3.getOrDefault(r8, r6)
            androidx.recyclerview.widget.c0 r11 = (androidx.recyclerview.widget.c0) r11
            if (r11 != 0) goto L_0x011f
            androidx.recyclerview.widget.c0 r11 = androidx.recyclerview.widget.c0.a()
            r3.put(r8, r11)
        L_0x011f:
            r11.f3784b = r10
            int r10 = r11.f3783a
            r10 = r10 | 4
            r11.f3783a = r10
            boolean r10 = r0.f3692i
            if (r10 == 0) goto L_0x014a
            boolean r10 = r8.k()
            if (r10 == 0) goto L_0x014a
            boolean r10 = r8.h()
            if (r10 != 0) goto L_0x014a
            boolean r10 = r8.n()
            if (r10 != 0) goto L_0x014a
            boolean r10 = r8.f()
            if (r10 != 0) goto L_0x014a
            long r10 = r13.E(r8)
            r4.put(r10, r8)
        L_0x014a:
            int r7 = r7 + 1
            goto L_0x00cd
        L_0x014d:
            boolean r4 = r0.f3695l
            r5 = 2
            if (r4 == 0) goto L_0x01fc
            androidx.recyclerview.widget.d r4 = r13.f3590e
            int r4 = r4.g()
            r7 = 0
        L_0x0159:
            if (r7 >= r4) goto L_0x0176
            androidx.recyclerview.widget.d r8 = r13.f3590e
            android.view.View r8 = r8.f(r7)
            androidx.recyclerview.widget.RecyclerView$o r8 = G(r8)
            boolean r10 = r8.n()
            if (r10 != 0) goto L_0x0173
            int r10 = r8.f3703d
            if (r10 != r9) goto L_0x0173
            int r10 = r8.f3702c
            r8.f3703d = r10
        L_0x0173:
            int r7 = r7 + 1
            goto L_0x0159
        L_0x0176:
            boolean r4 = r0.f3691g
            r0.f3691g = r2
            androidx.recyclerview.widget.RecyclerView$f r7 = r13.f3605m
            androidx.recyclerview.widget.RecyclerView$k r8 = r13.f3584b
            r7.onLayoutChildren(r8, r0)
            r0.f3691g = r4
            r4 = 0
        L_0x0184:
            androidx.recyclerview.widget.d r7 = r13.f3590e
            int r7 = r7.d()
            if (r4 >= r7) goto L_0x01f8
            androidx.recyclerview.widget.d r7 = r13.f3590e
            android.view.View r7 = r7.c(r4)
            androidx.recyclerview.widget.RecyclerView$o r7 = G(r7)
            boolean r8 = r7.n()
            if (r8 == 0) goto L_0x019d
            goto L_0x01f5
        L_0x019d:
            java.lang.Object r8 = r3.getOrDefault(r7, r6)
            androidx.recyclerview.widget.c0 r8 = (androidx.recyclerview.widget.c0) r8
            if (r8 == 0) goto L_0x01ac
            int r8 = r8.f3783a
            r8 = r8 & 4
            if (r8 == 0) goto L_0x01ac
            goto L_0x01f5
        L_0x01ac:
            androidx.recyclerview.widget.RecyclerView.d.e(r7)
            int r8 = r7.f3708j
            r8 = r8 & 8192(0x2000, float:1.14794E-41)
            if (r8 == 0) goto L_0x01b7
            r8 = 1
            goto L_0x01b8
        L_0x01b7:
            r8 = 0
        L_0x01b8:
            androidx.recyclerview.widget.RecyclerView$d r9 = r13.f3570K
            r7.c()
            r9.getClass()
            androidx.recyclerview.widget.RecyclerView$d$a r9 = new androidx.recyclerview.widget.RecyclerView$d$a
            r9.<init>()
            android.view.View r10 = r7.f3700a
            int r11 = r10.getLeft()
            r9.f3636a = r11
            int r11 = r10.getTop()
            r9.f3637b = r11
            r10.getRight()
            r10.getBottom()
            if (r8 == 0) goto L_0x01df
            r13.U(r7, r9)
            goto L_0x01f5
        L_0x01df:
            java.lang.Object r8 = r3.getOrDefault(r7, r6)
            androidx.recyclerview.widget.c0 r8 = (androidx.recyclerview.widget.c0) r8
            if (r8 != 0) goto L_0x01ee
            androidx.recyclerview.widget.c0 r8 = androidx.recyclerview.widget.c0.a()
            r3.put(r7, r8)
        L_0x01ee:
            int r7 = r8.f3783a
            r7 = r7 | r5
            r8.f3783a = r7
            r8.f3784b = r9
        L_0x01f5:
            int r4 = r4 + 1
            goto L_0x0184
        L_0x01f8:
            r13.i()
            goto L_0x01ff
        L_0x01fc:
            r13.i()
        L_0x01ff:
            r13.P(r1)
            r13.c0(r2)
            r0.f3689e = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.o():void");
    }

    public void offsetChildrenHorizontal(int i2) {
        int d3 = this.f3590e.d();
        for (int i3 = 0; i3 < d3; i3++) {
            this.f3590e.c(i3).offsetLeftAndRight(i2);
        }
    }

    public void offsetChildrenVertical(int i2) {
        int d3 = this.f3590e.d();
        for (int i3 = 0; i3 < d3; i3++) {
            this.f3590e.c(i3).offsetTopAndBottom(i2);
        }
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [java.lang.Object, androidx.recyclerview.widget.r] */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x005e, code lost:
        if (r1 >= 30.0f) goto L_0x0063;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onAttachedToWindow() {
        /*
            r5 = this;
            super.onAttachedToWindow()
            r0 = 0
            r5.f3563D = r0
            r1 = 1
            r5.f3613q = r1
            boolean r2 = r5.f3617s
            if (r2 == 0) goto L_0x0015
            boolean r2 = r5.isLayoutRequested()
            if (r2 != 0) goto L_0x0015
            r2 = 1
            goto L_0x0016
        L_0x0015:
            r2 = 0
        L_0x0016:
            r5.f3617s = r2
            androidx.recyclerview.widget.RecyclerView$f r2 = r5.f3605m
            if (r2 == 0) goto L_0x0021
            r2.f3644g = r1
            r2.onAttachedToWindow(r5)
        L_0x0021:
            r5.f3604l0 = r0
            boolean r0 = f3558y0
            if (r0 == 0) goto L_0x0074
            java.lang.ThreadLocal r0 = androidx.recyclerview.widget.r.f3874e
            java.lang.Object r1 = r0.get()
            androidx.recyclerview.widget.r r1 = (androidx.recyclerview.widget.r) r1
            r5.f3589d0 = r1
            if (r1 != 0) goto L_0x006f
            androidx.recyclerview.widget.r r1 = new androidx.recyclerview.widget.r
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f3876a = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f3879d = r2
            r5.f3589d0 = r1
            java.lang.reflect.Method r1 = S.C0167x0.f1675a
            android.view.Display r1 = r5.getDisplay()
            boolean r2 = r5.isInEditMode()
            if (r2 != 0) goto L_0x0061
            if (r1 == 0) goto L_0x0061
            float r1 = r1.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L_0x0061
            goto L_0x0063
        L_0x0061:
            r1 = 1114636288(0x42700000, float:60.0)
        L_0x0063:
            androidx.recyclerview.widget.r r2 = r5.f3589d0
            r3 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r3 = r3 / r1
            long r3 = (long) r3
            r2.f3878c = r3
            r0.set(r2)
        L_0x006f:
            androidx.recyclerview.widget.r r0 = r5.f3589d0
            r0.add(r5)
        L_0x0074:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    public void onChildAttachedToWindow(View view) {
    }

    public void onChildDetachedFromWindow(View view) {
    }

    public final void onDetachedFromWindow() {
        r rVar;
        super.onDetachedFromWindow();
        d dVar = this.f3570K;
        if (dVar != null) {
            dVar.endAnimations();
        }
        stopScroll();
        this.f3613q = false;
        f fVar = this.f3605m;
        if (fVar != null) {
            fVar.f3644g = false;
            fVar.onDetachedFromWindow(this, this.f3584b);
        }
        this.f3618s0.clear();
        removeCallbacks(this.f3620t0);
        this.f3592f.getClass();
        do {
        } while (c0.f3782d.e() != null);
        if (f3558y0 && (rVar = this.f3589d0) != null) {
            rVar.remove(this);
            this.f3589d0 = null;
        }
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.f3607n;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((e) arrayList.get(i2)).onDraw(canvas, this, this.f3593f0);
        }
    }

    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f2;
        float f3;
        if (this.f3605m != null && !this.f3623v && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                if (this.f3605m.d()) {
                    f3 = -motionEvent.getAxisValue(9);
                } else {
                    f3 = 0.0f;
                }
                if (this.f3605m.c()) {
                    f2 = motionEvent.getAxisValue(10);
                    if (!(f3 == 0.0f && f2 == 0.0f)) {
                        X((int) (f2 * this.f3581W), (int) (f3 * this.f3583a0), motionEvent);
                    }
                }
            } else {
                if ((motionEvent.getSource() & 4194304) != 0) {
                    float axisValue = motionEvent.getAxisValue(26);
                    if (this.f3605m.d()) {
                        f3 = -axisValue;
                    } else if (this.f3605m.c()) {
                        f2 = axisValue;
                        f3 = 0.0f;
                        X((int) (f2 * this.f3581W), (int) (f3 * this.f3583a0), motionEvent);
                    }
                }
                f3 = 0.0f;
            }
            f2 = 0.0f;
            X((int) (f2 * this.f3581W), (int) (f3 * this.f3583a0), motionEvent);
        }
        return false;
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        if (!this.f3623v) {
            this.f3611p = null;
            if (z(motionEvent)) {
                W();
                setScrollState(0);
                return true;
            }
            f fVar = this.f3605m;
            if (fVar != null) {
                boolean c3 = fVar.c();
                boolean d3 = this.f3605m.d();
                if (this.N == null) {
                    this.N = VelocityTracker.obtain();
                }
                this.N.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked == 0) {
                    if (this.f3624w) {
                        this.f3624w = false;
                    }
                    this.f3572M = motionEvent.getPointerId(0);
                    int x2 = (int) (motionEvent.getX() + 0.5f);
                    this.f3575Q = x2;
                    this.f3573O = x2;
                    int y2 = (int) (motionEvent.getY() + 0.5f);
                    this.f3576R = y2;
                    this.f3574P = y2;
                    if (this.f3571L == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                        stopNestedScroll(1);
                    }
                    int[] iArr = this.f3614q0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    if (d3) {
                        c3 |= true;
                    }
                    getScrollingChildHelper().g(c3 ? 1 : 0, 0);
                } else if (actionMasked == 1) {
                    this.N.clear();
                    stopNestedScroll(0);
                } else if (actionMasked == 2) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f3572M);
                    if (findPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f3572M + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x3 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                    int y3 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                    if (this.f3571L != 1) {
                        int i2 = x3 - this.f3573O;
                        int i3 = y3 - this.f3574P;
                        if (!c3 || Math.abs(i2) <= this.f3577S) {
                            z2 = false;
                        } else {
                            this.f3575Q = x3;
                            z2 = true;
                        }
                        if (d3 && Math.abs(i3) > this.f3577S) {
                            this.f3576R = y3;
                            z2 = true;
                        }
                        if (z2) {
                            setScrollState(1);
                        }
                    }
                } else if (actionMasked == 3) {
                    W();
                    setScrollState(0);
                } else if (actionMasked == 5) {
                    this.f3572M = motionEvent.getPointerId(actionIndex);
                    int x4 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.f3575Q = x4;
                    this.f3573O = x4;
                    int y4 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.f3576R = y4;
                    this.f3574P = y4;
                } else if (actionMasked == 6) {
                    Q(motionEvent);
                }
                if (this.f3571L == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        O.o.beginSection("RV OnLayout");
        n();
        O.o.endSection();
        this.f3617s = true;
    }

    public final void onMeasure(int i2, int i3) {
        f fVar = this.f3605m;
        if (fVar == null) {
            l(i2, i3);
            return;
        }
        boolean F2 = fVar.F();
        k kVar = this.f3584b;
        m mVar = this.f3593f0;
        if (F2) {
            int mode = View.MeasureSpec.getMode(i2);
            int mode2 = View.MeasureSpec.getMode(i3);
            this.f3605m.onMeasure(kVar, mVar, i2, i3);
            if ((mode != 1073741824 || mode2 != 1073741824) && this.f3603l != null) {
                if (mVar.f3689e == 1) {
                    o();
                }
                this.f3605m.R(i2, i3);
                mVar.f3693j = true;
                p();
                this.f3605m.S(i2, i3);
                if (this.f3605m.V()) {
                    this.f3605m.R(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                    mVar.f3693j = true;
                    p();
                    this.f3605m.S(i2, i3);
                }
            }
        } else if (this.f3615r) {
            this.f3605m.onMeasure(kVar, mVar, i2, i3);
        } else {
            if (this.f3626y) {
                b0();
                O();
                S();
                P(true);
                if (mVar.f3695l) {
                    mVar.h = true;
                } else {
                    this.f3588d.c();
                    mVar.h = false;
                }
                this.f3626y = false;
                c0(false);
            } else if (mVar.f3695l) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            a aVar = this.f3603l;
            if (aVar != null) {
                mVar.f3690f = aVar.a();
            } else {
                mVar.f3690f = 0;
            }
            b0();
            this.f3605m.onMeasure(kVar, mVar, i2, i3);
            c0(false);
            mVar.h = false;
        }
    }

    public final boolean onRequestFocusInDescendants(int i2, Rect rect) {
        if (K()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i2, rect);
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof P)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        P p2 = (P) parcelable;
        this.f3586c = p2;
        super.onRestoreInstanceState(p2.f2075a);
        f fVar = this.f3605m;
        if (fVar != null && (parcelable2 = this.f3586c.f3553c) != null) {
            fVar.onRestoreInstanceState(parcelable2);
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.os.Parcelable, androidx.recyclerview.widget.P, a0.b] */
    public final Parcelable onSaveInstanceState() {
        ? bVar = new C0213b(super.onSaveInstanceState());
        P p2 = this.f3586c;
        if (p2 != null) {
            bVar.f3553c = p2.f3553c;
            return bVar;
        }
        f fVar = this.f3605m;
        if (fVar != null) {
            bVar.f3553c = fVar.J();
            return bVar;
        }
        bVar.f3553c = null;
        return bVar;
    }

    public void onScrollStateChanged(int i2) {
    }

    public void onScrolled(int i2, int i3) {
    }

    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 != i4 || i3 != i5) {
            this.f3569J = null;
            this.f3567H = null;
            this.f3568I = null;
            this.f3566G = null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:54:0x0102  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0118  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            r17 = this;
            r0 = r17
            r6 = r18
            boolean r1 = r0.f3623v
            r7 = 0
            if (r1 != 0) goto L_0x0266
            boolean r1 = r0.f3624w
            if (r1 == 0) goto L_0x000f
            goto L_0x0266
        L_0x000f:
            m0.n r1 = r0.f3611p
            r2 = 3
            r8 = 1
            if (r1 != 0) goto L_0x0022
            int r1 = r6.getAction()
            if (r1 != 0) goto L_0x001d
            r1 = 0
            goto L_0x0033
        L_0x001d:
            boolean r1 = r17.z(r18)
            goto L_0x0033
        L_0x0022:
            androidx.recyclerview.widget.p r1 = (androidx.recyclerview.widget.C0326p) r1
            r1.onTouchEvent(r0, r6)
            int r1 = r6.getAction()
            if (r1 == r2) goto L_0x002f
            if (r1 != r8) goto L_0x0032
        L_0x002f:
            r1 = 0
            r0.f3611p = r1
        L_0x0032:
            r1 = 1
        L_0x0033:
            if (r1 == 0) goto L_0x003c
            r0.W()
            r0.setScrollState(r7)
            return r8
        L_0x003c:
            androidx.recyclerview.widget.RecyclerView$f r1 = r0.f3605m
            if (r1 != 0) goto L_0x0042
            goto L_0x0266
        L_0x0042:
            boolean r9 = r1.c()
            androidx.recyclerview.widget.RecyclerView$f r1 = r0.f3605m
            boolean r10 = r1.d()
            android.view.VelocityTracker r1 = r0.N
            if (r1 != 0) goto L_0x0056
            android.view.VelocityTracker r1 = android.view.VelocityTracker.obtain()
            r0.N = r1
        L_0x0056:
            int r1 = r6.getActionMasked()
            int r3 = r6.getActionIndex()
            int[] r11 = r0.f3614q0
            if (r1 != 0) goto L_0x0066
            r11[r8] = r7
            r11[r7] = r7
        L_0x0066:
            android.view.MotionEvent r12 = android.view.MotionEvent.obtain(r6)
            r4 = r11[r7]
            float r4 = (float) r4
            r5 = r11[r8]
            float r5 = (float) r5
            r12.offsetLocation(r4, r5)
            r4 = 1056964608(0x3f000000, float:0.5)
            if (r1 == 0) goto L_0x0238
            java.lang.String r5 = "RecyclerView"
            if (r1 == r8) goto L_0x0188
            r13 = 2
            if (r1 == r13) goto L_0x00b1
            if (r1 == r2) goto L_0x00a9
            r2 = 5
            if (r1 == r2) goto L_0x008d
            r2 = 6
            if (r1 == r2) goto L_0x0088
            goto L_0x025d
        L_0x0088:
            r17.Q(r18)
            goto L_0x025d
        L_0x008d:
            int r1 = r6.getPointerId(r3)
            r0.f3572M = r1
            float r1 = r6.getX(r3)
            float r1 = r1 + r4
            int r1 = (int) r1
            r0.f3575Q = r1
            r0.f3573O = r1
            float r1 = r6.getY(r3)
            float r1 = r1 + r4
            int r1 = (int) r1
            r0.f3576R = r1
            r0.f3574P = r1
            goto L_0x025d
        L_0x00a9:
            r0.W()
            r0.setScrollState(r7)
            goto L_0x025d
        L_0x00b1:
            int r1 = r0.f3572M
            int r1 = r6.findPointerIndex(r1)
            if (r1 >= 0) goto L_0x00d2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Error processing scroll; pointer index for id "
            r1.<init>(r2)
            int r2 = r0.f3572M
            r1.append(r2)
            java.lang.String r2 = " not found. Did any MotionEvents get skipped?"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            android.util.Log.e(r5, r1)
            return r7
        L_0x00d2:
            float r2 = r6.getX(r1)
            float r2 = r2 + r4
            int r13 = (int) r2
            float r1 = r6.getY(r1)
            float r1 = r1 + r4
            int r14 = (int) r1
            int r1 = r0.f3575Q
            int r1 = r1 - r13
            int r2 = r0.f3576R
            int r2 = r2 - r14
            int r3 = r0.f3571L
            if (r3 == r8) goto L_0x011b
            if (r9 == 0) goto L_0x00ff
            if (r1 <= 0) goto L_0x00f4
            int r3 = r0.f3577S
            int r1 = r1 - r3
            int r1 = java.lang.Math.max(r7, r1)
            goto L_0x00fb
        L_0x00f4:
            int r3 = r0.f3577S
            int r1 = r1 + r3
            int r1 = java.lang.Math.min(r7, r1)
        L_0x00fb:
            if (r1 == 0) goto L_0x00ff
            r3 = 1
            goto L_0x0100
        L_0x00ff:
            r3 = 0
        L_0x0100:
            if (r10 == 0) goto L_0x0116
            if (r2 <= 0) goto L_0x010c
            int r4 = r0.f3577S
            int r2 = r2 - r4
            int r2 = java.lang.Math.max(r7, r2)
            goto L_0x0113
        L_0x010c:
            int r4 = r0.f3577S
            int r2 = r2 + r4
            int r2 = java.lang.Math.min(r7, r2)
        L_0x0113:
            if (r2 == 0) goto L_0x0116
            r3 = 1
        L_0x0116:
            if (r3 == 0) goto L_0x011b
            r0.setScrollState(r8)
        L_0x011b:
            r15 = r1
            r16 = r2
            int r1 = r0.f3571L
            if (r1 != r8) goto L_0x025d
            int[] r3 = r0.f3616r0
            r3[r7] = r7
            r3[r8] = r7
            if (r9 == 0) goto L_0x012c
            r1 = r15
            goto L_0x012d
        L_0x012c:
            r1 = 0
        L_0x012d:
            if (r10 == 0) goto L_0x0132
            r2 = r16
            goto L_0x0133
        L_0x0132:
            r2 = 0
        L_0x0133:
            int[] r4 = r0.f3612p0
            r5 = 0
            boolean r1 = r0.q(r1, r2, r3, r4, r5)
            int[] r2 = r0.f3612p0
            if (r1 == 0) goto L_0x015a
            r1 = r3[r7]
            int r15 = r15 - r1
            r1 = r3[r8]
            int r16 = r16 - r1
            r1 = r11[r7]
            r3 = r2[r7]
            int r1 = r1 + r3
            r11[r7] = r1
            r1 = r11[r8]
            r3 = r2[r8]
            int r1 = r1 + r3
            r11[r8] = r1
            android.view.ViewParent r1 = r0.getParent()
            r1.requestDisallowInterceptTouchEvent(r8)
        L_0x015a:
            r1 = r16
            r3 = r2[r7]
            int r13 = r13 - r3
            r0.f3575Q = r13
            r2 = r2[r8]
            int r14 = r14 - r2
            r0.f3576R = r14
            if (r9 == 0) goto L_0x016a
            r2 = r15
            goto L_0x016b
        L_0x016a:
            r2 = 0
        L_0x016b:
            if (r10 == 0) goto L_0x016e
            r7 = r1
        L_0x016e:
            boolean r2 = r0.X(r2, r7, r6)
            if (r2 == 0) goto L_0x017b
            android.view.ViewParent r2 = r0.getParent()
            r2.requestDisallowInterceptTouchEvent(r8)
        L_0x017b:
            androidx.recyclerview.widget.r r2 = r0.f3589d0
            if (r2 == 0) goto L_0x025d
            if (r15 != 0) goto L_0x0183
            if (r1 == 0) goto L_0x025d
        L_0x0183:
            r2.a(r0, r15, r1)
            goto L_0x025d
        L_0x0188:
            android.view.VelocityTracker r1 = r0.N
            r1.addMovement(r12)
            android.view.VelocityTracker r1 = r0.N
            int r2 = r0.f3580V
            float r3 = (float) r2
            r4 = 1000(0x3e8, float:1.401E-42)
            r1.computeCurrentVelocity(r4, r3)
            r1 = 0
            if (r9 == 0) goto L_0x01a4
            android.view.VelocityTracker r3 = r0.N
            int r4 = r0.f3572M
            float r3 = r3.getXVelocity(r4)
            float r3 = -r3
            goto L_0x01a5
        L_0x01a4:
            r3 = 0
        L_0x01a5:
            if (r10 == 0) goto L_0x01b1
            android.view.VelocityTracker r4 = r0.N
            int r6 = r0.f3572M
            float r4 = r4.getYVelocity(r6)
            float r4 = -r4
            goto L_0x01b2
        L_0x01b1:
            r4 = 0
        L_0x01b2:
            int r6 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r6 != 0) goto L_0x01ba
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 == 0) goto L_0x0231
        L_0x01ba:
            int r1 = (int) r3
            int r3 = (int) r4
            androidx.recyclerview.widget.RecyclerView$f r4 = r0.f3605m
            if (r4 != 0) goto L_0x01c7
            java.lang.String r1 = "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument."
            android.util.Log.e(r5, r1)
            goto L_0x0231
        L_0x01c7:
            boolean r5 = r0.f3623v
            if (r5 == 0) goto L_0x01cc
            goto L_0x0231
        L_0x01cc:
            boolean r4 = r4.c()
            androidx.recyclerview.widget.RecyclerView$f r5 = r0.f3605m
            boolean r5 = r5.d()
            int r6 = r0.f3579U
            if (r4 == 0) goto L_0x01e0
            int r9 = java.lang.Math.abs(r1)
            if (r9 >= r6) goto L_0x01e1
        L_0x01e0:
            r1 = 0
        L_0x01e1:
            if (r5 == 0) goto L_0x01e9
            int r9 = java.lang.Math.abs(r3)
            if (r9 >= r6) goto L_0x01ea
        L_0x01e9:
            r3 = 0
        L_0x01ea:
            if (r1 != 0) goto L_0x01ef
            if (r3 != 0) goto L_0x01ef
            goto L_0x0231
        L_0x01ef:
            float r6 = (float) r1
            float r9 = (float) r3
            boolean r10 = r0.dispatchNestedPreFling(r6, r9)
            if (r10 != 0) goto L_0x0231
            if (r4 != 0) goto L_0x01fe
            if (r5 == 0) goto L_0x01fc
            goto L_0x01fe
        L_0x01fc:
            r10 = 0
            goto L_0x01ff
        L_0x01fe:
            r10 = 1
        L_0x01ff:
            r0.dispatchNestedFling(r6, r9, r10)
            androidx.recyclerview.widget.RecyclerView$h r6 = r0.f3578T
            if (r6 == 0) goto L_0x020d
            boolean r6 = r6.a(r1, r3)
            if (r6 == 0) goto L_0x020d
            goto L_0x0234
        L_0x020d:
            if (r10 == 0) goto L_0x0231
            if (r5 == 0) goto L_0x0213
            r4 = r4 | 2
        L_0x0213:
            S.M r5 = r0.getScrollingChildHelper()
            r5.g(r4, r8)
            int r4 = -r2
            int r1 = java.lang.Math.min(r1, r2)
            int r1 = java.lang.Math.max(r4, r1)
            int r2 = java.lang.Math.min(r3, r2)
            int r2 = java.lang.Math.max(r4, r2)
            androidx.recyclerview.widget.S r3 = r0.f3587c0
            r3.fling(r1, r2)
            goto L_0x0234
        L_0x0231:
            r0.setScrollState(r7)
        L_0x0234:
            r0.W()
            goto L_0x0262
        L_0x0238:
            int r1 = r6.getPointerId(r7)
            r0.f3572M = r1
            float r1 = r6.getX()
            float r1 = r1 + r4
            int r1 = (int) r1
            r0.f3575Q = r1
            r0.f3573O = r1
            float r1 = r6.getY()
            float r1 = r1 + r4
            int r1 = (int) r1
            r0.f3576R = r1
            r0.f3574P = r1
            if (r10 == 0) goto L_0x0256
            r9 = r9 | 2
        L_0x0256:
            S.M r1 = r0.getScrollingChildHelper()
            r1.g(r9, r7)
        L_0x025d:
            android.view.VelocityTracker r1 = r0.N
            r1.addMovement(r12)
        L_0x0262:
            r12.recycle()
            return r8
        L_0x0266:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p() {
        boolean z2;
        b0();
        O();
        m mVar = this.f3593f0;
        mVar.a(6);
        this.f3588d.c();
        mVar.f3690f = this.f3603l.a();
        mVar.f3688d = 0;
        mVar.h = false;
        this.f3605m.onLayoutChildren(this.f3584b, mVar);
        mVar.f3691g = false;
        this.f3586c = null;
        if (!mVar.f3694k || this.f3570K == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        mVar.f3694k = z2;
        mVar.f3689e = 4;
        P(true);
        c0(false);
    }

    public final boolean q(int i2, int i3, int[] iArr, int[] iArr2, int i4) {
        return getScrollingChildHelper().c(i2, i3, iArr, iArr2, i4);
    }

    public final void r(int i2, int i3) {
        this.f3564E++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i2, scrollY - i3);
        onScrolled(i2, i3);
        i iVar = this.f3595g0;
        if (iVar != null) {
            iVar.onScrolled(this, i2, i3);
        }
        ArrayList arrayList = this.f3596h0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((i) this.f3596h0.get(size)).onScrolled(this, i2, i3);
            }
        }
        this.f3564E--;
    }

    public final void removeDetachedView(View view, boolean z2) {
        o G2 = G(view);
        if (G2 != null) {
            if (G2.j()) {
                G2.f3708j &= -257;
            } else if (!G2.n()) {
                StringBuilder sb = new StringBuilder("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb.append(G2);
                throw new IllegalArgumentException(I.c.i(this, sb));
            }
        }
        view.clearAnimation();
        m(view);
        super.removeDetachedView(view, z2);
    }

    public void removeItemDecoration(e eVar) {
        boolean z2;
        f fVar = this.f3605m;
        if (fVar != null) {
            fVar.assertNotInLayoutOrScroll("Cannot remove item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.f3607n;
        arrayList.remove(eVar);
        if (arrayList.isEmpty()) {
            if (getOverScrollMode() == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            setWillNotDraw(z2);
        }
        M();
        requestLayout();
    }

    public void removeItemDecorationAt(int i2) {
        int itemDecorationCount = getItemDecorationCount();
        if (i2 < 0 || i2 >= itemDecorationCount) {
            throw new IndexOutOfBoundsException(i2 + " is an invalid index for size " + itemDecorationCount);
        }
        int itemDecorationCount2 = getItemDecorationCount();
        if (i2 < 0 || i2 >= itemDecorationCount2) {
            throw new IndexOutOfBoundsException(i2 + " is an invalid index for size " + itemDecorationCount2);
        }
        removeItemDecoration((e) this.f3607n.get(i2));
    }

    public void removeOnChildAttachStateChangeListener(m0.m mVar) {
        ArrayList arrayList = this.f3560A;
        if (arrayList != null) {
            arrayList.remove(mVar);
        }
    }

    public void removeOnItemTouchListener(m0.n nVar) {
        this.f3609o.remove(nVar);
        if (this.f3611p == nVar) {
            this.f3611p = null;
        }
    }

    public void removeOnScrollListener(i iVar) {
        ArrayList arrayList = this.f3596h0;
        if (arrayList != null) {
            arrayList.remove(iVar);
        }
    }

    public void requestChildFocus(View view, View view2) {
        l lVar = this.f3605m.f3642e;
        if ((lVar == null || !lVar.f3675e) && !K() && view2 != null) {
            V(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z2) {
        return this.f3605m.M(this, view, rect, z2, false);
    }

    public void requestDisallowInterceptTouchEvent(boolean z2) {
        ArrayList arrayList = this.f3609o;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((C0326p) ((m0.n) arrayList.get(i2))).onRequestDisallowInterceptTouchEvent(z2);
        }
        super.requestDisallowInterceptTouchEvent(z2);
    }

    public void requestLayout() {
        if (this.f3619t != 0 || this.f3623v) {
            this.f3621u = true;
        } else {
            super.requestLayout();
        }
    }

    public final void s() {
        if (this.f3569J == null) {
            this.f3565F.getClass();
            EdgeEffect edgeEffect = new EdgeEffect(getContext());
            this.f3569J = edgeEffect;
            if (this.f3594g) {
                edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
            } else {
                edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
            }
        }
    }

    public void scrollBy(int i2, int i3) {
        f fVar = this.f3605m;
        if (fVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (!this.f3623v) {
            boolean c3 = fVar.c();
            boolean d3 = this.f3605m.d();
            if (c3 || d3) {
                if (!c3) {
                    i2 = 0;
                }
                if (!d3) {
                    i3 = 0;
                }
                X(i2, i3, (MotionEvent) null);
            }
        }
    }

    public void scrollTo(int i2, int i3) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    public void scrollToPosition(int i2) {
        if (!this.f3623v) {
            stopScroll();
            f fVar = this.f3605m;
            if (fVar == null) {
                Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
                return;
            }
            fVar.scrollToPosition(i2);
            awakenScrollBars();
        }
    }

    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        int i2;
        if (K()) {
            int i3 = 0;
            if (accessibilityEvent != null) {
                i2 = accessibilityEvent.getContentChangeTypes();
            } else {
                i2 = 0;
            }
            if (i2 != 0) {
                i3 = i2;
            }
            this.f3625x |= i3;
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(T t2) {
        this.f3606m0 = t2;
        C0167x0.setAccessibilityDelegate(this, t2);
    }

    public void setAdapter(a aVar) {
        setLayoutFrozen(false);
        Z(aVar, false, true);
        T(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(m0.l lVar) {
        if (lVar != null) {
            setChildrenDrawingOrderEnabled(false);
        }
    }

    public void setClipToPadding(boolean z2) {
        if (z2 != this.f3594g) {
            this.f3569J = null;
            this.f3567H = null;
            this.f3568I = null;
            this.f3566G = null;
        }
        this.f3594g = z2;
        super.setClipToPadding(z2);
        if (this.f3617s) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(c cVar) {
        cVar.getClass();
        this.f3565F = cVar;
        this.f3569J = null;
        this.f3567H = null;
        this.f3568I = null;
        this.f3566G = null;
    }

    public void setHasFixedSize(boolean z2) {
        this.f3615r = z2;
    }

    public void setItemAnimator(d dVar) {
        d dVar2 = this.f3570K;
        if (dVar2 != null) {
            dVar2.endAnimations();
            this.f3570K.f3630a = null;
        }
        this.f3570K = dVar;
        if (dVar != null) {
            dVar.f3630a = this.f3602k0;
        }
    }

    public void setItemViewCacheSize(int i2) {
        this.f3584b.setViewCacheSize(i2);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z2) {
        suppressLayout(z2);
    }

    public void setLayoutManager(f fVar) {
        E e2;
        if (fVar != this.f3605m) {
            stopScroll();
            f fVar2 = this.f3605m;
            k kVar = this.f3584b;
            if (fVar2 != null) {
                d dVar = this.f3570K;
                if (dVar != null) {
                    dVar.endAnimations();
                }
                this.f3605m.removeAndRecycleAllViews(kVar);
                this.f3605m.L(kVar);
                kVar.clear();
                if (this.f3613q) {
                    f fVar3 = this.f3605m;
                    fVar3.f3644g = false;
                    fVar3.onDetachedFromWindow(this, kVar);
                }
                this.f3605m.T((RecyclerView) null);
                this.f3605m = null;
            } else {
                kVar.clear();
            }
            C0314d dVar2 = this.f3590e;
            dVar2.f3787b.g();
            ArrayList arrayList = dVar2.f3788c;
            int size = arrayList.size() - 1;
            while (true) {
                e2 = dVar2.f3786a;
                if (size < 0) {
                    break;
                }
                e2.onLeftHiddenState((View) arrayList.get(size));
                arrayList.remove(size);
                size--;
            }
            e2.removeAllViews();
            this.f3605m = fVar;
            if (fVar != null) {
                if (fVar.f3639b == null) {
                    fVar.T(this);
                    if (this.f3613q) {
                        f fVar4 = this.f3605m;
                        fVar4.f3644g = true;
                        fVar4.onAttachedToWindow(this);
                    }
                } else {
                    StringBuilder sb = new StringBuilder("LayoutManager ");
                    sb.append(fVar);
                    sb.append(" is already attached to a RecyclerView:");
                    throw new IllegalArgumentException(I.c.i(fVar.f3639b, sb));
                }
            }
            kVar.k();
            requestLayout();
        }
    }

    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition == null) {
            super.setLayoutTransition((LayoutTransition) null);
            return;
        }
        throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
    }

    public void setNestedScrollingEnabled(boolean z2) {
        getScrollingChildHelper().setNestedScrollingEnabled(z2);
    }

    public void setOnFlingListener(h hVar) {
        this.f3578T = hVar;
    }

    @Deprecated
    public void setOnScrollListener(i iVar) {
        this.f3595g0 = iVar;
    }

    public void setPreserveFocusAfterLayout(boolean z2) {
        this.f3585b0 = z2;
    }

    public void setRecycledViewPool(j jVar) {
        k kVar = this.f3584b;
        j jVar2 = kVar.f3669g;
        if (jVar2 != null) {
            jVar2.f3662b--;
        }
        kVar.f3669g = jVar;
        if (jVar != null && RecyclerView.this.getAdapter() != null) {
            kVar.f3669g.f3662b++;
        }
    }

    public void setRecyclerListener(N n2) {
    }

    public void setScrollState(int i2) {
        l lVar;
        if (i2 != this.f3571L) {
            this.f3571L = i2;
            if (i2 != 2) {
                this.f3587c0.stop();
                f fVar = this.f3605m;
                if (!(fVar == null || (lVar = fVar.f3642e) == null)) {
                    lVar.f();
                }
            }
            f fVar2 = this.f3605m;
            if (fVar2 != null) {
                fVar2.onScrollStateChanged(i2);
            }
            onScrollStateChanged(i2);
            i iVar = this.f3595g0;
            if (iVar != null) {
                iVar.onScrollStateChanged(this, i2);
            }
            ArrayList arrayList = this.f3596h0;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((i) this.f3596h0.get(size)).onScrollStateChanged(this, i2);
                }
            }
        }
    }

    public void setScrollingTouchSlop(int i2) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i2 != 0) {
            if (i2 != 1) {
                Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i2 + "; using default value");
            } else {
                this.f3577S = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
        }
        this.f3577S = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(n nVar) {
        this.f3584b.h = nVar;
    }

    public void smoothScrollBy(int i2, int i3) {
        smoothScrollBy(i2, i3, (Interpolator) null);
    }

    public void smoothScrollToPosition(int i2) {
        if (!this.f3623v) {
            f fVar = this.f3605m;
            if (fVar == null) {
                Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            } else {
                fVar.smoothScrollToPosition(this, this.f3593f0, i2);
            }
        }
    }

    public final boolean startNestedScroll(int i2) {
        return getScrollingChildHelper().g(i2, 0);
    }

    public void stopNestedScroll() {
        getScrollingChildHelper().stopNestedScroll();
    }

    public void stopScroll() {
        l lVar;
        setScrollState(0);
        this.f3587c0.stop();
        f fVar = this.f3605m;
        if (fVar != null && (lVar = fVar.f3642e) != null) {
            lVar.f();
        }
    }

    public final void suppressLayout(boolean z2) {
        if (z2 != this.f3623v) {
            g("Do not suppressLayout in layout or scroll");
            if (!z2) {
                this.f3623v = false;
                if (!(!this.f3621u || this.f3605m == null || this.f3603l == null)) {
                    requestLayout();
                }
                this.f3621u = false;
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            this.f3623v = true;
            this.f3624w = true;
            stopScroll();
        }
    }

    public void swapAdapter(a aVar, boolean z2) {
        setLayoutFrozen(false);
        Z(aVar, true, z2);
        T(true);
        requestLayout();
    }

    public final void t() {
        if (this.f3566G == null) {
            this.f3565F.getClass();
            EdgeEffect edgeEffect = new EdgeEffect(getContext());
            this.f3566G = edgeEffect;
            if (this.f3594g) {
                edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
            } else {
                edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
            }
        }
    }

    public final void u() {
        if (this.f3568I == null) {
            this.f3565F.getClass();
            EdgeEffect edgeEffect = new EdgeEffect(getContext());
            this.f3568I = edgeEffect;
            if (this.f3594g) {
                edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
            } else {
                edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
            }
        }
    }

    public final void v() {
        if (this.f3567H == null) {
            this.f3565F.getClass();
            EdgeEffect edgeEffect = new EdgeEffect(getContext());
            this.f3567H = edgeEffect;
            if (this.f3594g) {
                edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
            } else {
                edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
            }
        }
    }

    public final String w() {
        return " " + super.toString() + ", adapter:" + this.f3603l + ", layout:" + this.f3605m + ", context:" + getContext();
    }

    public final void x(m mVar) {
        if (getScrollState() == 2) {
            OverScroller overScroller = this.f3587c0.f3719c;
            overScroller.getFinalX();
            overScroller.getCurrX();
            mVar.getClass();
            overScroller.getFinalY();
            overScroller.getCurrY();
            return;
        }
        mVar.getClass();
    }

    public final View y(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = (View) parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public final boolean z(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList arrayList = this.f3609o;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            m0.n nVar = (m0.n) arrayList.get(i2);
            C0326p pVar = (C0326p) nVar;
            int i3 = pVar.f3865v;
            if (i3 == 1) {
                boolean b3 = pVar.b(motionEvent.getX(), motionEvent.getY());
                boolean a3 = pVar.a(motionEvent.getX(), motionEvent.getY());
                if (motionEvent.getAction() == 0 && (b3 || a3)) {
                    if (a3) {
                        pVar.f3866w = 1;
                        pVar.f3859p = (float) ((int) motionEvent.getX());
                    } else if (b3) {
                        pVar.f3866w = 2;
                        pVar.f3856m = (float) ((int) motionEvent.getY());
                    }
                    pVar.d(2);
                }
            } else if (i3 != 2) {
                continue;
            }
            if (action != 3) {
                this.f3611p = nVar;
                return true;
            }
        }
        return false;
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.recyclerViewStyle);
    }

    public void smoothScrollBy(int i2, int i3, Interpolator interpolator) {
        smoothScrollBy(i2, i3, interpolator, Integer.MIN_VALUE);
    }

    public void stopNestedScroll(int i2) {
        getScrollingChildHelper().stopNestedScroll(i2);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: androidx.recyclerview.widget.q} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v36, resolved type: androidx.recyclerview.widget.q} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v37, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v38, resolved type: androidx.recyclerview.widget.q} */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public RecyclerView(android.content.Context r20, android.util.AttributeSet r21, int r22) {
        /*
            r19 = this;
            r1 = r19
            r2 = r20
            r4 = r21
            r6 = r22
            r19.<init>(r20, r21, r22)
            androidx.recyclerview.widget.O r0 = new androidx.recyclerview.widget.O
            r0.<init>(r1)
            r1.f3582a = r0
            androidx.recyclerview.widget.RecyclerView$k r0 = new androidx.recyclerview.widget.RecyclerView$k
            r0.<init>()
            r1.f3584b = r0
            androidx.recyclerview.widget.e0 r0 = new androidx.recyclerview.widget.e0
            r0.<init>()
            r1.f3592f = r0
            m0.k r0 = new m0.k
            r0.<init>(r1)
            r1.h = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r1.f3597i = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r1.f3599j = r0
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r1.f3601k = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f3607n = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f3609o = r0
            r9 = 0
            r1.f3619t = r9
            r1.f3561B = r9
            r1.f3562C = r9
            r1.f3563D = r9
            r1.f3564E = r9
            androidx.recyclerview.widget.RecyclerView$c r0 = new androidx.recyclerview.widget.RecyclerView$c
            r0.<init>()
            r1.f3565F = r0
            androidx.recyclerview.widget.n r0 = new androidx.recyclerview.widget.n
            r0.<init>()
            r1.f3570K = r0
            r1.f3571L = r9
            r0 = -1
            r1.f3572M = r0
            r3 = 1
            r1.f3581W = r3
            r1.f3583a0 = r3
            r10 = 1
            r1.f3585b0 = r10
            androidx.recyclerview.widget.S r3 = new androidx.recyclerview.widget.S
            r3.<init>(r1)
            r1.f3587c0 = r3
            boolean r3 = f3558y0
            if (r3 == 0) goto L_0x0081
            androidx.recyclerview.widget.q r3 = new androidx.recyclerview.widget.q
            r3.<init>()
            goto L_0x0082
        L_0x0081:
            r3 = 0
        L_0x0082:
            r1.f3591e0 = r3
            androidx.recyclerview.widget.RecyclerView$m r3 = new androidx.recyclerview.widget.RecyclerView$m
            r3.<init>()
            r1.f3593f0 = r3
            r1.f3598i0 = r9
            r1.f3600j0 = r9
            androidx.recyclerview.widget.I r3 = new androidx.recyclerview.widget.I
            r3.<init>(r1)
            r1.f3602k0 = r3
            r1.f3604l0 = r9
            r12 = 2
            int[] r5 = new int[r12]
            r1.f3608n0 = r5
            int[] r5 = new int[r12]
            r1.f3612p0 = r5
            int[] r5 = new int[r12]
            r1.f3614q0 = r5
            int[] r5 = new int[r12]
            r1.f3616r0 = r5
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r1.f3618s0 = r5
            androidx.recyclerview.widget.C r5 = new androidx.recyclerview.widget.C
            r5.<init>(r1)
            r1.f3620t0 = r5
            androidx.recyclerview.widget.D r5 = new androidx.recyclerview.widget.D
            r5.<init>(r1)
            r1.f3622u0 = r5
            r1.setScrollContainer(r10)
            r1.setFocusableInTouchMode(r10)
            android.view.ViewConfiguration r5 = android.view.ViewConfiguration.get(r2)
            int r7 = r5.getScaledTouchSlop()
            r1.f3577S = r7
            int r7 = android.os.Build.VERSION.SDK_INT
            r8 = 26
            if (r7 < r8) goto L_0x00db
            java.lang.reflect.Method r13 = S.B0.f1526a
            float r13 = S.C0169y0.a(r5)
            goto L_0x00df
        L_0x00db:
            float r13 = S.B0.a(r5, r2)
        L_0x00df:
            r1.f3581W = r13
            if (r7 < r8) goto L_0x00e8
            float r13 = S.C0169y0.b(r5)
            goto L_0x00ec
        L_0x00e8:
            float r13 = S.B0.a(r5, r2)
        L_0x00ec:
            r1.f3583a0 = r13
            int r13 = r5.getScaledMinimumFlingVelocity()
            r1.f3579U = r13
            int r5 = r5.getScaledMaximumFlingVelocity()
            r1.f3580V = r5
            int r5 = r1.getOverScrollMode()
            if (r5 != r12) goto L_0x0102
            r5 = 1
            goto L_0x0103
        L_0x0102:
            r5 = 0
        L_0x0103:
            r1.setWillNotDraw(r5)
            androidx.recyclerview.widget.RecyclerView$d r5 = r1.f3570K
            r5.f3630a = r3
            androidx.recyclerview.widget.b r3 = new androidx.recyclerview.widget.b
            androidx.recyclerview.widget.F r5 = new androidx.recyclerview.widget.F
            r5.<init>(r1)
            r3.<init>(r5)
            r1.f3588d = r3
            androidx.recyclerview.widget.d r3 = new androidx.recyclerview.widget.d
            androidx.recyclerview.widget.E r5 = new androidx.recyclerview.widget.E
            r5.<init>(r1)
            r3.<init>(r5)
            r1.f3590e = r3
            java.lang.reflect.Method r3 = S.C0167x0.f1675a
            if (r7 < r8) goto L_0x012b
            int r3 = S.C0150o0.c(r1)
            goto L_0x012c
        L_0x012b:
            r3 = 0
        L_0x012c:
            r8 = 8
            if (r3 != 0) goto L_0x0133
            S.C0167x0.setImportantForAutofill(r1, r8)
        L_0x0133:
            int r3 = r1.getImportantForAccessibility()
            if (r3 != 0) goto L_0x013c
            S.C0167x0.setImportantForAccessibility(r1, r10)
        L_0x013c:
            android.content.Context r3 = r1.getContext()
            java.lang.String r5 = "accessibility"
            java.lang.Object r3 = r3.getSystemService(r5)
            android.view.accessibility.AccessibilityManager r3 = (android.view.accessibility.AccessibilityManager) r3
            r1.f3627z = r3
            androidx.recyclerview.widget.T r3 = new androidx.recyclerview.widget.T
            r3.<init>(r1)
            r1.setAccessibilityDelegateCompat(r3)
            int[] r3 = l0.C0505a.f5690a
            android.content.res.TypedArray r5 = r2.obtainStyledAttributes(r4, r3, r6, r9)
            r13 = 29
            if (r7 < r13) goto L_0x015f
            r1.saveAttributeDataForStyleable(r2, r3, r4, r5, r6, 0)
        L_0x015f:
            r14 = r2
            r15 = r4
            r2 = r5
            java.lang.String r16 = r2.getString(r8)
            int r3 = r2.getInt(r12, r0)
            if (r3 != r0) goto L_0x0171
            r0 = 262144(0x40000, float:3.67342E-40)
            r1.setDescendantFocusability(r0)
        L_0x0171:
            boolean r0 = r2.getBoolean(r10, r10)
            r1.f3594g = r0
            r0 = 3
            boolean r3 = r2.getBoolean(r0, r9)
            r4 = 4
            if (r3 == 0) goto L_0x01e1
            r3 = 6
            android.graphics.drawable.Drawable r3 = r2.getDrawable(r3)
            android.graphics.drawable.StateListDrawable r3 = (android.graphics.drawable.StateListDrawable) r3
            r5 = 7
            android.graphics.drawable.Drawable r5 = r2.getDrawable(r5)
            android.graphics.drawable.Drawable r6 = r2.getDrawable(r4)
            android.graphics.drawable.StateListDrawable r6 = (android.graphics.drawable.StateListDrawable) r6
            r7 = 5
            android.graphics.drawable.Drawable r7 = r2.getDrawable(r7)
            if (r3 == 0) goto L_0x01d0
            if (r5 == 0) goto L_0x01d0
            if (r6 == 0) goto L_0x01d0
            if (r7 == 0) goto L_0x01d0
            android.content.Context r8 = r1.getContext()
            android.content.res.Resources r8 = r8.getResources()
            r17 = 3
            androidx.recyclerview.widget.p r0 = new androidx.recyclerview.widget.p
            r4 = 2131099792(0x7f060090, float:1.7811947E38)
            int r4 = r8.getDimensionPixelSize(r4)
            r11 = 2131099794(0x7f060092, float:1.7811951E38)
            int r11 = r8.getDimensionPixelSize(r11)
            r18 = 2
            r12 = 2131099793(0x7f060091, float:1.781195E38)
            int r8 = r8.getDimensionPixelOffset(r12)
            r12 = r6
            r6 = r4
            r4 = r12
            r12 = r2
            r2 = r3
            r3 = r5
            r5 = r7
            r7 = r11
            r13 = 4
            r11 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            goto L_0x01e9
        L_0x01d0:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Trying to set fast scroller without both required drawables."
            r2.<init>(r3)
            java.lang.String r2 = I.c.i(r1, r2)
            r0.<init>(r2)
            throw r0
        L_0x01e1:
            r11 = r22
            r12 = r2
            r13 = 4
            r17 = 3
            r18 = 2
        L_0x01e9:
            r12.recycle()
            java.lang.String r2 = ": Could not instantiate the LayoutManager: "
            if (r16 == 0) goto L_0x034c
            java.lang.String r0 = r16.trim()
            boolean r3 = r0.isEmpty()
            if (r3 != 0) goto L_0x034c
            char r3 = r0.charAt(r9)
            r4 = 46
            if (r3 != r4) goto L_0x0217
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = r14.getPackageName()
            r3.append(r4)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
        L_0x0215:
            r3 = r0
            goto L_0x023d
        L_0x0217:
            java.lang.String r3 = "."
            boolean r3 = r0.contains(r3)
            if (r3 == 0) goto L_0x0220
            goto L_0x0215
        L_0x0220:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.Class<androidx.recyclerview.widget.RecyclerView> r5 = androidx.recyclerview.widget.RecyclerView.class
            java.lang.Package r5 = r5.getPackage()
            java.lang.String r5 = r5.getName()
            r3.append(r5)
            r3.append(r4)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            goto L_0x0215
        L_0x023d:
            boolean r0 = r1.isInEditMode()     // Catch:{ ClassNotFoundException -> 0x0257, InvocationTargetException -> 0x0254, InstantiationException -> 0x0251, IllegalAccessException -> 0x024e, ClassCastException -> 0x024c }
            if (r0 == 0) goto L_0x025a
            java.lang.Class r0 = r1.getClass()     // Catch:{ ClassNotFoundException -> 0x0257, InvocationTargetException -> 0x0254, InstantiationException -> 0x0251, IllegalAccessException -> 0x024e, ClassCastException -> 0x024c }
            java.lang.ClassLoader r0 = r0.getClassLoader()     // Catch:{ ClassNotFoundException -> 0x0257, InvocationTargetException -> 0x0254, InstantiationException -> 0x0251, IllegalAccessException -> 0x024e, ClassCastException -> 0x024c }
            goto L_0x025e
        L_0x024c:
            r0 = move-exception
            goto L_0x02ba
        L_0x024e:
            r0 = move-exception
            goto L_0x02d8
        L_0x0251:
            r0 = move-exception
            goto L_0x02f6
        L_0x0254:
            r0 = move-exception
            goto L_0x0312
        L_0x0257:
            r0 = move-exception
            goto L_0x032e
        L_0x025a:
            java.lang.ClassLoader r0 = r14.getClassLoader()     // Catch:{ ClassNotFoundException -> 0x0257, InvocationTargetException -> 0x0254, InstantiationException -> 0x0251, IllegalAccessException -> 0x024e, ClassCastException -> 0x024c }
        L_0x025e:
            java.lang.Class r0 = java.lang.Class.forName(r3, r9, r0)     // Catch:{ ClassNotFoundException -> 0x0257, InvocationTargetException -> 0x0254, InstantiationException -> 0x0251, IllegalAccessException -> 0x024e, ClassCastException -> 0x024c }
            java.lang.Class<androidx.recyclerview.widget.RecyclerView$f> r4 = androidx.recyclerview.widget.RecyclerView.f.class
            java.lang.Class r4 = r0.asSubclass(r4)     // Catch:{ ClassNotFoundException -> 0x0257, InvocationTargetException -> 0x0254, InstantiationException -> 0x0251, IllegalAccessException -> 0x024e, ClassCastException -> 0x024c }
            java.lang.Class[] r0 = f3559z0     // Catch:{ NoSuchMethodException -> 0x0281 }
            java.lang.reflect.Constructor r0 = r4.getConstructor(r0)     // Catch:{ NoSuchMethodException -> 0x0281 }
            java.lang.Object[] r5 = new java.lang.Object[r13]     // Catch:{ NoSuchMethodException -> 0x0281 }
            r5[r9] = r14     // Catch:{ NoSuchMethodException -> 0x0281 }
            r5[r10] = r15     // Catch:{ NoSuchMethodException -> 0x0281 }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r11)     // Catch:{ NoSuchMethodException -> 0x0281 }
            r5[r18] = r6     // Catch:{ NoSuchMethodException -> 0x0281 }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r9)     // Catch:{ NoSuchMethodException -> 0x0281 }
            r5[r17] = r6     // Catch:{ NoSuchMethodException -> 0x0281 }
            goto L_0x028a
        L_0x0281:
            r0 = move-exception
            r5 = r0
            java.lang.Class[] r0 = new java.lang.Class[r9]     // Catch:{ NoSuchMethodException -> 0x0298 }
            java.lang.reflect.Constructor r0 = r4.getConstructor(r0)     // Catch:{ NoSuchMethodException -> 0x0298 }
            r5 = 0
        L_0x028a:
            r0.setAccessible(r10)     // Catch:{ ClassNotFoundException -> 0x0257, InvocationTargetException -> 0x0254, InstantiationException -> 0x0251, IllegalAccessException -> 0x024e, ClassCastException -> 0x024c }
            java.lang.Object r0 = r0.newInstance(r5)     // Catch:{ ClassNotFoundException -> 0x0257, InvocationTargetException -> 0x0254, InstantiationException -> 0x0251, IllegalAccessException -> 0x024e, ClassCastException -> 0x024c }
            androidx.recyclerview.widget.RecyclerView$f r0 = (androidx.recyclerview.widget.RecyclerView.f) r0     // Catch:{ ClassNotFoundException -> 0x0257, InvocationTargetException -> 0x0254, InstantiationException -> 0x0251, IllegalAccessException -> 0x024e, ClassCastException -> 0x024c }
            r1.setLayoutManager(r0)     // Catch:{ ClassNotFoundException -> 0x0257, InvocationTargetException -> 0x0254, InstantiationException -> 0x0251, IllegalAccessException -> 0x024e, ClassCastException -> 0x024c }
            goto L_0x034c
        L_0x0298:
            r0 = move-exception
            r0.initCause(r5)     // Catch:{ ClassNotFoundException -> 0x0257, InvocationTargetException -> 0x0254, InstantiationException -> 0x0251, IllegalAccessException -> 0x024e, ClassCastException -> 0x024c }
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch:{ ClassNotFoundException -> 0x0257, InvocationTargetException -> 0x0254, InstantiationException -> 0x0251, IllegalAccessException -> 0x024e, ClassCastException -> 0x024c }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ ClassNotFoundException -> 0x0257, InvocationTargetException -> 0x0254, InstantiationException -> 0x0251, IllegalAccessException -> 0x024e, ClassCastException -> 0x024c }
            r5.<init>()     // Catch:{ ClassNotFoundException -> 0x0257, InvocationTargetException -> 0x0254, InstantiationException -> 0x0251, IllegalAccessException -> 0x024e, ClassCastException -> 0x024c }
            java.lang.String r6 = r15.getPositionDescription()     // Catch:{ ClassNotFoundException -> 0x0257, InvocationTargetException -> 0x0254, InstantiationException -> 0x0251, IllegalAccessException -> 0x024e, ClassCastException -> 0x024c }
            r5.append(r6)     // Catch:{ ClassNotFoundException -> 0x0257, InvocationTargetException -> 0x0254, InstantiationException -> 0x0251, IllegalAccessException -> 0x024e, ClassCastException -> 0x024c }
            java.lang.String r6 = ": Error creating LayoutManager "
            r5.append(r6)     // Catch:{ ClassNotFoundException -> 0x0257, InvocationTargetException -> 0x0254, InstantiationException -> 0x0251, IllegalAccessException -> 0x024e, ClassCastException -> 0x024c }
            r5.append(r3)     // Catch:{ ClassNotFoundException -> 0x0257, InvocationTargetException -> 0x0254, InstantiationException -> 0x0251, IllegalAccessException -> 0x024e, ClassCastException -> 0x024c }
            java.lang.String r5 = r5.toString()     // Catch:{ ClassNotFoundException -> 0x0257, InvocationTargetException -> 0x0254, InstantiationException -> 0x0251, IllegalAccessException -> 0x024e, ClassCastException -> 0x024c }
            r4.<init>(r5, r0)     // Catch:{ ClassNotFoundException -> 0x0257, InvocationTargetException -> 0x0254, InstantiationException -> 0x0251, IllegalAccessException -> 0x024e, ClassCastException -> 0x024c }
            throw r4     // Catch:{ ClassNotFoundException -> 0x0257, InvocationTargetException -> 0x0254, InstantiationException -> 0x0251, IllegalAccessException -> 0x024e, ClassCastException -> 0x024c }
        L_0x02ba:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r15.getPositionDescription()
            r4.append(r5)
            java.lang.String r5 = ": Class is not a LayoutManager "
            r4.append(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r2.<init>(r3, r0)
            throw r2
        L_0x02d8:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r15.getPositionDescription()
            r4.append(r5)
            java.lang.String r5 = ": Cannot access non-public constructor "
            r4.append(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r2.<init>(r3, r0)
            throw r2
        L_0x02f6:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = r15.getPositionDescription()
            r5.append(r6)
            r5.append(r2)
            r5.append(r3)
            java.lang.String r2 = r5.toString()
            r4.<init>(r2, r0)
            throw r4
        L_0x0312:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = r15.getPositionDescription()
            r5.append(r6)
            r5.append(r2)
            r5.append(r3)
            java.lang.String r2 = r5.toString()
            r4.<init>(r2, r0)
            throw r4
        L_0x032e:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r15.getPositionDescription()
            r4.append(r5)
            java.lang.String r5 = ": Unable to find LayoutManager "
            r4.append(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r2.<init>(r3, r0)
            throw r2
        L_0x034c:
            int r0 = android.os.Build.VERSION.SDK_INT
            int[] r3 = f3555v0
            android.content.res.TypedArray r5 = r14.obtainStyledAttributes(r15, r3, r11, r9)
            r2 = 29
            if (r0 < r2) goto L_0x035e
            r6 = r11
            r2 = r14
            r4 = r15
            r1.saveAttributeDataForStyleable(r2, r3, r4, r5, r6, 0)
        L_0x035e:
            boolean r0 = r5.getBoolean(r9, r10)
            r5.recycle()
            r1.setNestedScrollingEnabled(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public final void dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr, int i6, int[] iArr2) {
        getScrollingChildHelper().dispatchNestedScroll(i2, i3, i4, i5, iArr, i6, iArr2);
    }

    public void smoothScrollBy(int i2, int i3, Interpolator interpolator, int i4) {
        a0(i2, i3, interpolator, i4, false);
    }

    public static class g extends ViewGroup.MarginLayoutParams {

        /* renamed from: a  reason: collision with root package name */
        public o f3657a;

        /* renamed from: b  reason: collision with root package name */
        public final Rect f3658b = new Rect();

        /* renamed from: c  reason: collision with root package name */
        public boolean f3659c = true;

        /* renamed from: d  reason: collision with root package name */
        public boolean f3660d = false;

        public g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public g(int i2, int i3) {
            super(i2, i3);
        }

        public g(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public g(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public g(g gVar) {
            super(gVar);
        }
    }

    public void addItemDecoration(e eVar) {
        addItemDecoration(eVar, -1);
    }

    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        f fVar = this.f3605m;
        if (fVar != null) {
            return fVar.p(layoutParams);
        }
        throw new IllegalStateException(I.c.i(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }
}
