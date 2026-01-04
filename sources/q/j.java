package Q;

import K.c;
import S.Y0;
import S.j1;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import o1.K;
import o1.L;
import o1.M;
import y1.C0809a;
import z0.C0831I;

public final class j implements K {

    /* renamed from: a  reason: collision with root package name */
    public boolean f1465a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1466b;

    public j() {
        this.f1466b = new Handler(Looper.getMainLooper(), new C0809a(1));
    }

    public boolean a() {
        return this.f1465a;
    }

    public boolean b(CharSequence charSequence, int i2) {
        if (charSequence == null || i2 < 0 || charSequence.length() - i2 < 0) {
            throw new IllegalArgumentException();
        } else if (((i) this.f1466b) == null) {
            return a();
        } else {
            char c3 = 2;
            for (int i3 = 0; i3 < i2 && c3 == 2; i3++) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i3));
                j jVar = k.f1467a;
                if (directionality != 0) {
                    if (!(directionality == 1 || directionality == 2)) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                break;
                            case 16:
                            case 17:
                                break;
                            default:
                                c3 = 2;
                                break;
                        }
                    }
                    c3 = 0;
                }
                c3 = 1;
            }
            if (c3 == 0) {
                return true;
            }
            if (c3 != 1) {
                return a();
            }
            return false;
        }
    }

    public synchronized void c(C0831I i2, boolean z2) {
        try {
            if (!this.f1465a) {
                if (!z2) {
                    this.f1465a = true;
                    i2.recycle();
                    this.f1465a = false;
                }
            }
            ((Handler) this.f1466b).obtainMessage(1, i2).sendToTarget();
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public Y0 h(View view, Y0 y02, L l2) {
        boolean z2;
        int i2;
        int i3;
        int i4;
        j1 j1Var = y02.f1589a;
        c g2 = j1Var.g(7);
        c g3 = j1Var.g(32);
        int i5 = g2.f1197b;
        BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f1466b;
        bottomSheetBehavior.f4462x = i5;
        boolean c3 = M.c(view);
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        if (bottomSheetBehavior.f4454p) {
            int a3 = y02.a();
            bottomSheetBehavior.f4461w = a3;
            paddingBottom = a3 + l2.f6398d;
        }
        boolean z3 = bottomSheetBehavior.f4455q;
        int i6 = g2.f1196a;
        if (z3) {
            if (c3) {
                i4 = l2.f6397c;
            } else {
                i4 = l2.f6395a;
            }
            paddingLeft = i4 + i6;
        }
        boolean z4 = bottomSheetBehavior.f4456r;
        int i7 = g2.f1198c;
        if (z4) {
            if (c3) {
                i3 = l2.f6395a;
            } else {
                i3 = l2.f6397c;
            }
            paddingRight = i3 + i7;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        boolean z5 = true;
        if (!bottomSheetBehavior.f4458t || marginLayoutParams.leftMargin == i6) {
            z2 = false;
        } else {
            marginLayoutParams.leftMargin = i6;
            z2 = true;
        }
        if (bottomSheetBehavior.f4459u && marginLayoutParams.rightMargin != i7) {
            marginLayoutParams.rightMargin = i7;
            z2 = true;
        }
        if (!bottomSheetBehavior.f4460v || marginLayoutParams.topMargin == (i2 = g2.f1197b)) {
            z5 = z2;
        } else {
            marginLayoutParams.topMargin = i2;
        }
        if (z5) {
            view.setLayoutParams(marginLayoutParams);
        }
        view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
        boolean z6 = this.f1465a;
        if (z6) {
            bottomSheetBehavior.f4452n = g3.f1199d;
        }
        if (!bottomSheetBehavior.f4454p && !z6) {
            return y02;
        }
        bottomSheetBehavior.B(false);
        return y02;
    }

    public j(i iVar, boolean z2) {
        this.f1466b = iVar;
        this.f1465a = z2;
    }

    public j(BottomSheetBehavior bottomSheetBehavior, boolean z2) {
        this.f1466b = bottomSheetBehavior;
        this.f1465a = z2;
    }
}
