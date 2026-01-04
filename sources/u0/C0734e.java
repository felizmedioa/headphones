package u0;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: u0.e  reason: case insensitive filesystem */
public final class C0734e extends RecyclerView.i {

    /* renamed from: a  reason: collision with root package name */
    public C0731b f7002a;

    /* renamed from: b  reason: collision with root package name */
    public final m f7003b;

    /* renamed from: c  reason: collision with root package name */
    public final s f7004c;

    /* renamed from: d  reason: collision with root package name */
    public final LinearLayoutManager f7005d;

    /* renamed from: e  reason: collision with root package name */
    public int f7006e;

    /* renamed from: f  reason: collision with root package name */
    public int f7007f;

    /* renamed from: g  reason: collision with root package name */
    public final C0733d f7008g = new Object();
    public int h;

    /* renamed from: i  reason: collision with root package name */
    public int f7009i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f7010j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f7011k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f7012l;

    /* JADX WARNING: type inference failed for: r1v4, types: [u0.d, java.lang.Object] */
    public C0734e(m mVar) {
        this.f7003b = mVar;
        s sVar = mVar.f7025j;
        this.f7004c = sVar;
        this.f7005d = (LinearLayoutManager) sVar.getLayoutManager();
        b();
    }

    public final void a(int i2) {
        if ((this.f7006e != 3 || this.f7007f != 0) && this.f7007f != i2) {
            this.f7007f = i2;
            C0731b bVar = this.f7002a;
            if (bVar != null) {
                bVar.onPageScrollStateChanged(i2);
            }
        }
    }

    public final void b() {
        this.f7006e = 0;
        this.f7007f = 0;
        C0733d dVar = this.f7008g;
        dVar.f6999a = -1;
        dVar.f7000b = 0.0f;
        dVar.f7001c = 0;
        this.h = -1;
        this.f7009i = -1;
        this.f7010j = false;
        this.f7011k = false;
        this.f7012l = false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:55:0x012f, code lost:
        if (r5[r1 - 1][1] >= r6) goto L_0x0132;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0136, code lost:
        if (r0.r() <= 1) goto L_0x0138;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c() {
        /*
            r13 = this;
            androidx.recyclerview.widget.LinearLayoutManager r0 = r13.f7005d
            int r1 = r0.i0()
            u0.d r2 = r13.f7008g
            r2.f6999a = r1
            r3 = 0
            r4 = 0
            r5 = -1
            if (r1 != r5) goto L_0x0016
            r2.f6999a = r5
            r2.f7000b = r4
            r2.f7001c = r3
            return
        L_0x0016:
            android.view.View r1 = r0.m(r1)
            if (r1 != 0) goto L_0x0023
            r2.f6999a = r5
            r2.f7000b = r4
            r2.f7001c = r3
            return
        L_0x0023:
            android.view.ViewGroup$LayoutParams r5 = r1.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$g r5 = (androidx.recyclerview.widget.RecyclerView.g) r5
            android.graphics.Rect r5 = r5.f3658b
            int r5 = r5.left
            android.view.ViewGroup$LayoutParams r6 = r1.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$g r6 = (androidx.recyclerview.widget.RecyclerView.g) r6
            android.graphics.Rect r6 = r6.f3658b
            int r6 = r6.right
            android.view.ViewGroup$LayoutParams r7 = r1.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$g r7 = (androidx.recyclerview.widget.RecyclerView.g) r7
            android.graphics.Rect r7 = r7.f3658b
            int r7 = r7.top
            android.view.ViewGroup$LayoutParams r8 = r1.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$g r8 = (androidx.recyclerview.widget.RecyclerView.g) r8
            android.graphics.Rect r8 = r8.f3658b
            int r8 = r8.bottom
            android.view.ViewGroup$LayoutParams r9 = r1.getLayoutParams()
            boolean r10 = r9 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r10 == 0) goto L_0x0061
            android.view.ViewGroup$MarginLayoutParams r9 = (android.view.ViewGroup.MarginLayoutParams) r9
            int r10 = r9.leftMargin
            int r5 = r5 + r10
            int r10 = r9.rightMargin
            int r6 = r6 + r10
            int r10 = r9.topMargin
            int r7 = r7 + r10
            int r9 = r9.bottomMargin
            int r8 = r8 + r9
        L_0x0061:
            int r9 = r1.getHeight()
            int r9 = r9 + r7
            int r9 = r9 + r8
            int r8 = r1.getWidth()
            int r8 = r8 + r5
            int r8 = r8 + r6
            int r6 = r0.f3535q
            r10 = 1
            u0.s r11 = r13.f7004c
            if (r6 != 0) goto L_0x008b
            int r1 = r1.getLeft()
            int r1 = r1 - r5
            int r5 = r11.getPaddingLeft()
            int r1 = r1 - r5
            u0.m r5 = r13.f7003b
            u0.l r5 = r5.f7023g
            int r5 = r5.x()
            if (r5 != r10) goto L_0x0089
            int r1 = -r1
        L_0x0089:
            r9 = r8
            goto L_0x0095
        L_0x008b:
            int r1 = r1.getTop()
            int r1 = r1 - r7
            int r5 = r11.getPaddingTop()
            int r1 = r1 - r5
        L_0x0095:
            int r1 = -r1
            r2.f7001c = r1
            if (r1 >= 0) goto L_0x0163
            u0.a r1 = new u0.a
            int r1 = r0.r()
            if (r1 != 0) goto L_0x00a4
            goto L_0x0132
        L_0x00a4:
            int r4 = r0.f3535q
            if (r4 != 0) goto L_0x00aa
            r4 = 1
            goto L_0x00ab
        L_0x00aa:
            r4 = 0
        L_0x00ab:
            r5 = 2
            int[] r6 = new int[r5]
            r6[r10] = r5
            r6[r3] = r1
            java.lang.Class r5 = java.lang.Integer.TYPE
            java.lang.Object r5 = java.lang.reflect.Array.newInstance(r5, r6)
            int[][] r5 = (int[][]) r5
            r6 = 0
        L_0x00bb:
            if (r6 >= r1) goto L_0x0105
            android.view.View r7 = r0.q(r6)
            if (r7 == 0) goto L_0x00fd
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            boolean r9 = r8 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r9 == 0) goto L_0x00ce
            android.view.ViewGroup$MarginLayoutParams r8 = (android.view.ViewGroup.MarginLayoutParams) r8
            goto L_0x00d0
        L_0x00ce:
            android.view.ViewGroup$MarginLayoutParams r8 = u0.C0730a.f6997a
        L_0x00d0:
            r9 = r5[r6]
            if (r4 == 0) goto L_0x00dc
            int r11 = r7.getLeft()
            int r12 = r8.leftMargin
        L_0x00da:
            int r11 = r11 - r12
            goto L_0x00e3
        L_0x00dc:
            int r11 = r7.getTop()
            int r12 = r8.topMargin
            goto L_0x00da
        L_0x00e3:
            r9[r3] = r11
            r9 = r5[r6]
            if (r4 == 0) goto L_0x00f1
            int r7 = r7.getRight()
            int r8 = r8.rightMargin
        L_0x00ef:
            int r7 = r7 + r8
            goto L_0x00f8
        L_0x00f1:
            int r7 = r7.getBottom()
            int r8 = r8.bottomMargin
            goto L_0x00ef
        L_0x00f8:
            r9[r10] = r7
            int r6 = r6 + 1
            goto L_0x00bb
        L_0x00fd:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "null view contained in the view hierarchy"
            r0.<init>(r1)
            throw r0
        L_0x0105:
            F.c r4 = new F.c
            r6 = 4
            r4.<init>(r6)
            java.util.Arrays.sort(r5, r4)
            r4 = 1
        L_0x010f:
            if (r4 >= r1) goto L_0x0121
            int r6 = r4 + -1
            r6 = r5[r6]
            r6 = r6[r10]
            r7 = r5[r4]
            r7 = r7[r3]
            if (r6 == r7) goto L_0x011e
            goto L_0x0138
        L_0x011e:
            int r4 = r4 + 1
            goto L_0x010f
        L_0x0121:
            r4 = r5[r3]
            r6 = r4[r10]
            r4 = r4[r3]
            int r6 = r6 - r4
            if (r4 > 0) goto L_0x0138
            int r1 = r1 - r10
            r1 = r5[r1]
            r1 = r1[r10]
            if (r1 >= r6) goto L_0x0132
            goto L_0x0138
        L_0x0132:
            int r1 = r0.r()
            if (r1 > r10) goto L_0x0153
        L_0x0138:
            int r1 = r0.r()
        L_0x013c:
            if (r3 >= r1) goto L_0x0153
            android.view.View r4 = r0.q(r3)
            boolean r4 = u0.C0730a.a(r4)
            if (r4 != 0) goto L_0x014b
            int r3 = r3 + 1
            goto L_0x013c
        L_0x014b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started."
            r0.<init>(r1)
            throw r0
        L_0x0153:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.util.Locale r1 = java.util.Locale.US
            int r1 = r2.f7001c
            java.lang.String r2 = "Page can only be offset by a positive amount, not by "
            java.lang.String r1 = I.c.h(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x0163:
            if (r9 != 0) goto L_0x0166
            goto L_0x016a
        L_0x0166:
            float r0 = (float) r1
            float r1 = (float) r9
            float r4 = r0 / r1
        L_0x016a:
            r2.f7000b = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.C0734e.c():void");
    }

    public void onScrollStateChanged(RecyclerView recyclerView, int i2) {
        boolean z2;
        C0731b bVar;
        C0731b bVar2;
        int i3 = this.f7006e;
        boolean z3 = true;
        if (!(i3 == 1 && this.f7007f == 1) && i2 == 1) {
            this.f7006e = 1;
            int i4 = this.f7009i;
            if (i4 != -1) {
                this.h = i4;
                this.f7009i = -1;
            } else if (this.h == -1) {
                this.h = this.f7005d.i0();
            }
            a(1);
            return;
        }
        if (i3 == 1 || i3 == 4) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 || i2 != 2) {
            if (!(i3 == 1 || i3 == 4)) {
                z3 = false;
            }
            C0733d dVar = this.f7008g;
            if (z3 && i2 == 0) {
                c();
                if (!this.f7011k) {
                    int i5 = dVar.f6999a;
                    if (!(i5 == -1 || (bVar2 = this.f7002a) == null)) {
                        bVar2.onPageScrolled(i5, 0.0f, 0);
                    }
                } else if (dVar.f7001c == 0) {
                    int i6 = this.h;
                    int i7 = dVar.f6999a;
                    if (!(i6 == i7 || (bVar = this.f7002a) == null)) {
                        bVar.onPageSelected(i7);
                    }
                }
                a(0);
                b();
            }
            if (this.f7006e == 2 && i2 == 0 && this.f7012l) {
                c();
                if (dVar.f7001c == 0) {
                    int i8 = this.f7009i;
                    int i9 = dVar.f6999a;
                    if (i8 != i9) {
                        if (i9 == -1) {
                            i9 = 0;
                        }
                        C0731b bVar3 = this.f7002a;
                        if (bVar3 != null) {
                            bVar3.onPageSelected(i9);
                        }
                    }
                    a(0);
                    b();
                }
            }
        } else if (this.f7011k) {
            a(2);
            this.f7010j = true;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0026, code lost:
        if (r7 == r8) goto L_0x0028;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onScrolled(androidx.recyclerview.widget.RecyclerView r6, int r7, int r8) {
        /*
            r5 = this;
            r6 = 1
            r5.f7011k = r6
            r5.c()
            boolean r0 = r5.f7010j
            u0.d r1 = r5.f7008g
            r2 = -1
            r3 = 0
            if (r0 == 0) goto L_0x0040
            r5.f7010j = r3
            if (r8 > 0) goto L_0x0028
            if (r8 != 0) goto L_0x0030
            if (r7 >= 0) goto L_0x0018
            r7 = 1
            goto L_0x0019
        L_0x0018:
            r7 = 0
        L_0x0019:
            u0.m r8 = r5.f7003b
            u0.l r8 = r8.f7023g
            int r8 = r8.x()
            if (r8 != r6) goto L_0x0025
            r8 = 1
            goto L_0x0026
        L_0x0025:
            r8 = 0
        L_0x0026:
            if (r7 != r8) goto L_0x0030
        L_0x0028:
            int r7 = r1.f7001c
            if (r7 == 0) goto L_0x0030
            int r7 = r1.f6999a
            int r7 = r7 + r6
            goto L_0x0032
        L_0x0030:
            int r7 = r1.f6999a
        L_0x0032:
            r5.f7009i = r7
            int r8 = r5.h
            if (r8 == r7) goto L_0x0050
            u0.b r8 = r5.f7002a
            if (r8 == 0) goto L_0x0050
            r8.onPageSelected(r7)
            goto L_0x0050
        L_0x0040:
            int r7 = r5.f7006e
            if (r7 != 0) goto L_0x0050
            int r7 = r1.f6999a
            if (r7 != r2) goto L_0x0049
            r7 = 0
        L_0x0049:
            u0.b r8 = r5.f7002a
            if (r8 == 0) goto L_0x0050
            r8.onPageSelected(r7)
        L_0x0050:
            int r7 = r1.f6999a
            if (r7 != r2) goto L_0x0055
            r7 = 0
        L_0x0055:
            float r8 = r1.f7000b
            int r0 = r1.f7001c
            u0.b r4 = r5.f7002a
            if (r4 == 0) goto L_0x0060
            r4.onPageScrolled(r7, r8, r0)
        L_0x0060:
            int r7 = r1.f6999a
            int r8 = r5.f7009i
            if (r7 == r8) goto L_0x0068
            if (r8 != r2) goto L_0x0076
        L_0x0068:
            int r7 = r1.f7001c
            if (r7 != 0) goto L_0x0076
            int r7 = r5.f7007f
            if (r7 == r6) goto L_0x0076
            r5.a(r3)
            r5.b()
        L_0x0076:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.C0734e.onScrolled(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
