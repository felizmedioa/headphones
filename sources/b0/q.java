package B0;

import C0.g;
import H0.C0108k;
import S.C0131f;
import S.C0141k;
import S.C0167x0;
import S.S;
import S.X;
import S.Y0;
import T.z;
import U0.c;
import U0.d;
import android.animation.AnimatorSet;
import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.bottomappbar.BottomAppBar;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import n.N1;
import n.r;
import o1.K;
import o1.L;
import z0.n;
import z0.t;
import z0.y;

public class q implements S, C0141k, z, K, r, c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f278a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f279b;

    public /* synthetic */ q(int i2, Object obj) {
        this.f278a = i2;
        this.f279b = obj;
    }

    public Uri a() {
        return ((ContentInfo) this.f279b).getLinkUri();
    }

    public ClipData b() {
        return ((ContentInfo) this.f279b).getClip();
    }

    public boolean c(View view) {
        int i2;
        SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) this.f279b;
        boolean z2 = false;
        if (!swipeDismissBehavior.l(view)) {
            return false;
        }
        Method method = C0167x0.f1675a;
        if (view.getLayoutDirection() == 1) {
            z2 = true;
        }
        int i3 = swipeDismissBehavior.f4373f;
        if ((i3 != 0 || !z2) && (i3 != 1 || z2)) {
            i2 = view.getWidth();
        } else {
            i2 = -view.getWidth();
        }
        C0167x0.offsetLeftAndRight(view, i2);
        view.setAlpha(0.0f);
        return true;
    }

    public int d() {
        return ((ContentInfo) this.f279b).getFlags();
    }

    public ContentInfo e() {
        return (ContentInfo) this.f279b;
    }

    public Bundle f() {
        return ((ContentInfo) this.f279b).getExtras();
    }

    public int g() {
        return ((ContentInfo) this.f279b).getSource();
    }

    public Y0 h(View view, Y0 y02, L l2) {
        boolean z2;
        BottomAppBar bottomAppBar = (BottomAppBar) this.f279b;
        if (bottomAppBar.f4390j0) {
            bottomAppBar.f4397q0 = y02.a();
        }
        boolean z3 = true;
        boolean z4 = false;
        if (bottomAppBar.f4391k0) {
            if (bottomAppBar.f4399s0 != y02.b()) {
                z2 = true;
            } else {
                z2 = false;
            }
            bottomAppBar.f4399s0 = y02.b();
        } else {
            z2 = false;
        }
        if (bottomAppBar.f4392l0) {
            if (bottomAppBar.f4398r0 == y02.c()) {
                z3 = false;
            }
            bottomAppBar.f4398r0 = y02.c();
            z4 = z3;
        }
        if (!z2 && !z4) {
            return y02;
        }
        AnimatorSet animatorSet = bottomAppBar.f4381a0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = bottomAppBar.f4380W;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        bottomAppBar.G();
        bottomAppBar.F();
        return y02;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00c9, code lost:
        r5 = (android.view.ViewGroup.MarginLayoutParams) r5.getLayoutParams();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public S.Y0 i(android.view.View r18, S.Y0 r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = 0
            java.lang.Object r4 = r0.f279b
            int r6 = r0.f278a
            switch(r6) {
                case 1: goto L_0x01a4;
                case 6: goto L_0x0177;
                default: goto L_0x000e;
            }
        L_0x000e:
            int r6 = r2.d()
            g.M r4 = (g.M) r4
            r4.getClass()
            int r7 = r2.d()
            androidx.appcompat.widget.ActionBarContextView r8 = r4.f5335v
            r9 = 8
            if (r8 == 0) goto L_0x0132
            android.view.ViewGroup$LayoutParams r8 = r8.getLayoutParams()
            boolean r8 = r8 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r8 == 0) goto L_0x0132
            androidx.appcompat.widget.ActionBarContextView r8 = r4.f5335v
            android.view.ViewGroup$LayoutParams r8 = r8.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r8 = (android.view.ViewGroup.MarginLayoutParams) r8
            androidx.appcompat.widget.ActionBarContextView r10 = r4.f5335v
            boolean r10 = r10.isShown()
            if (r10 == 0) goto L_0x011c
            android.graphics.Rect r10 = r4.f5318d0
            if (r10 != 0) goto L_0x004b
            android.graphics.Rect r10 = new android.graphics.Rect
            r10.<init>()
            r4.f5318d0 = r10
            android.graphics.Rect r10 = new android.graphics.Rect
            r10.<init>()
            r4.f5319e0 = r10
        L_0x004b:
            android.graphics.Rect r10 = r4.f5318d0
            android.graphics.Rect r11 = r4.f5319e0
            int r12 = r2.b()
            int r13 = r2.d()
            int r14 = r2.c()
            int r15 = r2.a()
            r10.set(r12, r13, r14, r15)
            android.view.ViewGroup r12 = r4.f5291B
            n.R1.computeFitSystemWindows(r12, r10, r11)
            int r11 = r10.top
            int r12 = r10.left
            int r10 = r10.right
            android.view.ViewGroup r13 = r4.f5291B
            S.Y0 r13 = S.C0167x0.i(r13)
            if (r13 != 0) goto L_0x0077
            r14 = 0
            goto L_0x007b
        L_0x0077:
            int r14 = r13.b()
        L_0x007b:
            if (r13 != 0) goto L_0x007f
            r13 = 0
            goto L_0x0083
        L_0x007f:
            int r13 = r13.c()
        L_0x0083:
            int r15 = r8.topMargin
            if (r15 != r11) goto L_0x0092
            int r15 = r8.leftMargin
            if (r15 != r12) goto L_0x0092
            int r15 = r8.rightMargin
            if (r15 == r10) goto L_0x0090
            goto L_0x0092
        L_0x0090:
            r10 = 0
            goto L_0x0099
        L_0x0092:
            r8.topMargin = r11
            r8.leftMargin = r12
            r8.rightMargin = r10
            r10 = 1
        L_0x0099:
            android.content.Context r12 = r4.f5324k
            if (r11 <= 0) goto L_0x00c3
            android.view.View r11 = r4.f5293D
            if (r11 != 0) goto L_0x00c3
            android.view.View r11 = new android.view.View
            r11.<init>(r12)
            r4.f5293D = r11
            r11.setVisibility(r9)
            android.widget.FrameLayout$LayoutParams r11 = new android.widget.FrameLayout$LayoutParams
            int r15 = r8.topMargin
            r16 = 1
            r5 = 51
            r9 = -1
            r11.<init>(r9, r15, r5)
            r11.leftMargin = r14
            r11.rightMargin = r13
            android.view.ViewGroup r5 = r4.f5291B
            android.view.View r13 = r4.f5293D
            r5.addView(r13, r9, r11)
            goto L_0x00e8
        L_0x00c3:
            r16 = 1
            android.view.View r5 = r4.f5293D
            if (r5 == 0) goto L_0x00e8
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r5 = (android.view.ViewGroup.MarginLayoutParams) r5
            int r9 = r5.height
            int r11 = r8.topMargin
            if (r9 != r11) goto L_0x00dd
            int r9 = r5.leftMargin
            if (r9 != r14) goto L_0x00dd
            int r9 = r5.rightMargin
            if (r9 == r13) goto L_0x00e8
        L_0x00dd:
            r5.height = r11
            r5.leftMargin = r14
            r5.rightMargin = r13
            android.view.View r9 = r4.f5293D
            r9.setLayoutParams(r5)
        L_0x00e8:
            android.view.View r5 = r4.f5293D
            if (r5 == 0) goto L_0x00ed
            goto L_0x00ef
        L_0x00ed:
            r16 = 0
        L_0x00ef:
            if (r16 == 0) goto L_0x0113
            int r5 = r5.getVisibility()
            if (r5 == 0) goto L_0x0113
            android.view.View r5 = r4.f5293D
            int r9 = r5.getWindowSystemUiVisibility()
            r9 = r9 & 8192(0x2000, float:1.14794E-41)
            if (r9 == 0) goto L_0x0109
            r9 = 2131034118(0x7f050006, float:1.7678745E38)
            int r9 = I.g.b(r12, r9)
            goto L_0x0110
        L_0x0109:
            r9 = 2131034117(0x7f050005, float:1.7678742E38)
            int r9 = I.g.b(r12, r9)
        L_0x0110:
            r5.setBackgroundColor(r9)
        L_0x0113:
            boolean r5 = r4.f5298I
            if (r5 != 0) goto L_0x011a
            if (r16 == 0) goto L_0x011a
            r7 = 0
        L_0x011a:
            r5 = r10
            goto L_0x012a
        L_0x011c:
            r16 = 1
            int r5 = r8.topMargin
            if (r5 == 0) goto L_0x0128
            r8.topMargin = r3
            r5 = 1
        L_0x0125:
            r16 = 0
            goto L_0x012a
        L_0x0128:
            r5 = 0
            goto L_0x0125
        L_0x012a:
            if (r5 == 0) goto L_0x0134
            androidx.appcompat.widget.ActionBarContextView r5 = r4.f5335v
            r5.setLayoutParams(r8)
            goto L_0x0134
        L_0x0132:
            r16 = 0
        L_0x0134:
            android.view.View r4 = r4.f5293D
            if (r4 == 0) goto L_0x0140
            if (r16 == 0) goto L_0x013b
            goto L_0x013d
        L_0x013b:
            r3 = 8
        L_0x013d:
            r4.setVisibility(r3)
        L_0x0140:
            if (r6 == r7) goto L_0x0160
            int r3 = r2.b()
            int r4 = r2.c()
            int r5 = r2.a()
            S.Y0$a r6 = new S.Y0$a
            r6.<init>(r2)
            K.c r2 = K.c.b(r3, r7, r4, r5)
            S.c1 r3 = r6.f1590a
            r3.g(r2)
            S.Y0 r2 = r3.b()
        L_0x0160:
            java.lang.reflect.Method r3 = S.C0167x0.f1675a
            android.view.WindowInsets r3 = r2.f()
            if (r3 == 0) goto L_0x0176
            android.view.WindowInsets r4 = S.C0140j0.b(r1, r3)
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L_0x0176
            S.Y0 r2 = S.Y0.g(r1, r4)
        L_0x0176:
            return r2
        L_0x0177:
            r16 = 1
            com.google.android.material.appbar.AppBarLayout r4 = (com.google.android.material.appbar.AppBarLayout) r4
            java.lang.reflect.Method r1 = S.C0167x0.f1675a
            boolean r1 = r4.getFitsSystemWindows()
            if (r1 == 0) goto L_0x0185
            r1 = r2
            goto L_0x0186
        L_0x0185:
            r1 = 0
        L_0x0186:
            S.Y0 r5 = r4.f4314g
            boolean r5 = java.util.Objects.equals(r5, r1)
            if (r5 != 0) goto L_0x01a3
            r4.f4314g = r1
            android.graphics.drawable.Drawable r1 = r4.f4328v
            if (r1 == 0) goto L_0x019b
            int r1 = r4.getTopInset()
            if (r1 <= 0) goto L_0x019b
            r3 = 1
        L_0x019b:
            r1 = r3 ^ 1
            r4.setWillNotDraw(r1)
            r4.requestLayout()
        L_0x01a3:
            return r2
        L_0x01a4:
            r16 = 1
            androidx.coordinatorlayout.widget.CoordinatorLayout r4 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r4
            S.Y0 r1 = r4.f2899n
            boolean r1 = java.util.Objects.equals(r1, r2)
            if (r1 != 0) goto L_0x01fd
            r4.f2899n = r2
            int r1 = r2.d()
            if (r1 <= 0) goto L_0x01ba
            r1 = 1
            goto L_0x01bb
        L_0x01ba:
            r1 = 0
        L_0x01bb:
            r4.f2900o = r1
            if (r1 != 0) goto L_0x01c7
            android.graphics.drawable.Drawable r1 = r4.getBackground()
            if (r1 != 0) goto L_0x01c7
            r1 = 1
            goto L_0x01c8
        L_0x01c7:
            r1 = 0
        L_0x01c8:
            r4.setWillNotDraw(r1)
            S.j1 r1 = r2.f1589a
            boolean r5 = r1.n()
            if (r5 == 0) goto L_0x01d4
            goto L_0x01fa
        L_0x01d4:
            int r5 = r4.getChildCount()
        L_0x01d8:
            if (r3 >= r5) goto L_0x01fa
            android.view.View r6 = r4.getChildAt(r3)
            java.lang.reflect.Method r7 = S.C0167x0.f1675a
            boolean r7 = r6.getFitsSystemWindows()
            if (r7 == 0) goto L_0x01f7
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$b r6 = (androidx.coordinatorlayout.widget.CoordinatorLayout.b) r6
            androidx.coordinatorlayout.widget.CoordinatorLayout$a r6 = r6.f2905a
            if (r6 == 0) goto L_0x01f7
            boolean r6 = r1.n()
            if (r6 == 0) goto L_0x01f7
            goto L_0x01fa
        L_0x01f7:
            int r3 = r3 + 1
            goto L_0x01d8
        L_0x01fa:
            r4.requestLayout()
        L_0x01fd:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: B0.q.i(android.view.View, S.Y0):S.Y0");
    }

    public Object j() {
        switch (this.f278a) {
            case 15:
                z0.r rVar = (z0.r) this.f279b;
                return new n(rVar.f8007a, rVar.f8008b);
            default:
                N1 n12 = (N1) this.f279b;
                return new y((g) n12.f6016a, (g) n12.f6017b, (g) n12.f6018c, (g) n12.f6019d, (t) n12.f6020e, (t) n12.f6021f, (d) n12.f6022g);
        }
    }

    public int k() {
        switch (this.f278a) {
            case 2:
                return (l() << 8) | l();
            default:
                return (l() << 8) | l();
        }
    }

    public short l() {
        switch (this.f278a) {
            case 2:
                ByteBuffer byteBuffer = (ByteBuffer) this.f279b;
                if (byteBuffer.remaining() >= 1) {
                    return (short) (byteBuffer.get() & 255);
                }
                throw new C0108k();
            default:
                int read = ((InputStream) this.f279b).read();
                if (read != -1) {
                    return (short) read;
                }
                throw new C0108k();
        }
    }

    public void m() {
        View view = (View) this.f279b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public void n() {
        View view;
        View view2 = (View) this.f279b;
        if (view2 != null) {
            if (view2.isInEditMode() || view2.onCheckIsTextEditor()) {
                view2.requestFocus();
                view = view2;
            } else {
                view = view2.getRootView().findFocus();
            }
            if (view == null) {
                view = view2.getRootView().findViewById(16908290);
            }
            if (view != null && view.hasWindowFocus()) {
                view.post(new X(view, 0));
            }
        }
    }

    public long o(long j2) {
        switch (this.f278a) {
            case 2:
                ByteBuffer byteBuffer = (ByteBuffer) this.f279b;
                int min = (int) Math.min((long) byteBuffer.remaining(), j2);
                byteBuffer.position(byteBuffer.position() + min);
                return (long) min;
            default:
                if (j2 < 0) {
                    return 0;
                }
                long j3 = j2;
                while (j3 > 0) {
                    InputStream inputStream = (InputStream) this.f279b;
                    long skip = inputStream.skip(j3);
                    if (skip > 0) {
                        j3 -= skip;
                    } else if (inputStream.read() == -1) {
                        return j2 - j3;
                    } else {
                        j3--;
                    }
                }
                return j2 - j3;
        }
    }

    public String toString() {
        switch (this.f278a) {
            case 4:
                return "ContentInfoCompat{" + ((ContentInfo) this.f279b) + "}";
            default:
                return super.toString();
        }
    }

    public q(ContentInfo contentInfo) {
        this.f278a = 4;
        contentInfo.getClass();
        this.f279b = C0131f.j(contentInfo);
    }

    public q(ByteBuffer byteBuffer) {
        this.f278a = 2;
        this.f279b = byteBuffer;
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
    }
}
