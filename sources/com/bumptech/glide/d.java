package com.bumptech.glide;

import I.c;
import I.g;
import I1.k;
import J.j;
import J.r;
import K.a;
import Q1.l;
import S.C0167x0;
import Y1.H;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.emoji2.text.C;
import c0.C0362d;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import g1.C0461e;
import g1.C0462f;
import g1.C0464h;
import g1.C0465i;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.Arrays;
import l.C0499d;
import n.A1;
import n.I0;
import s1.C0716c;
import t.C0721c;
import t.C0724f;
import t.C0725g;

public abstract class d implements I0 {

    /* renamed from: a  reason: collision with root package name */
    public static volatile boolean f4157a = true;

    public static int E(int i2) {
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 1;
        }
        if (i2 == 4) {
            return 2;
        }
        if (i2 == 8) {
            return 3;
        }
        if (i2 == 16) {
            return 4;
        }
        if (i2 == 32) {
            return 5;
        }
        if (i2 == 64) {
            return 6;
        }
        if (i2 == 128) {
            return 7;
        }
        if (i2 == 256) {
            return 8;
        }
        throw new IllegalArgumentException(c.h(i2, "type needs to be >= FIRST and <= LAST, type="));
    }

    public static boolean F(int i2, Rect rect, Rect rect2) {
        if (i2 == 17) {
            int i3 = rect.right;
            int i4 = rect2.right;
            if ((i3 > i4 || rect.left >= i4) && rect.left > rect2.left) {
                return true;
            }
            return false;
        } else if (i2 == 33) {
            int i5 = rect.bottom;
            int i6 = rect2.bottom;
            if ((i5 > i6 || rect.top >= i6) && rect.top > rect2.top) {
                return true;
            }
            return false;
        } else if (i2 == 66) {
            int i7 = rect.left;
            int i8 = rect2.left;
            if ((i7 < i8 || rect.right <= i8) && rect.right < rect2.right) {
                return true;
            }
            return false;
        } else if (i2 == 130) {
            int i9 = rect.top;
            int i10 = rect2.top;
            if ((i9 < i10 || rect.bottom <= i10) && rect.bottom < rect2.bottom) {
                return true;
            }
            return false;
        } else {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
    }

    public static boolean G(int i2) {
        if (i2 == 0) {
            return false;
        }
        ThreadLocal threadLocal = a.f1194a;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr == null) {
            dArr = new double[3];
            threadLocal.set(dArr);
        }
        a.colorToXYZ(i2, dArr);
        if (dArr[1] / 100.0d > 0.5d) {
            return true;
        }
        return false;
    }

    public static boolean I(Context context) {
        if (context.getResources().getConfiguration().fontScale >= 1.3f) {
            return true;
        }
        return false;
    }

    public static int L(int i2, int i3, float f2) {
        return a.b(a.e(i3, Math.round(((float) Color.alpha(i3)) * f2)), i2);
    }

    public static Drawable M(Context context, int i2, Resources.Theme theme) {
        if (theme != null) {
            C0499d dVar = new C0499d(context, theme);
            dVar.applyOverrideConfiguration(theme.getResources().getConfiguration());
            context = dVar;
        }
        return H.q(context, i2);
    }

    public static int N(int i2, Rect rect, Rect rect2) {
        int i3;
        int i4;
        if (i2 == 17) {
            i3 = rect.left;
            i4 = rect2.right;
        } else if (i2 == 33) {
            i3 = rect.top;
            i4 = rect2.bottom;
        } else if (i2 == 66) {
            i3 = rect2.left;
            i4 = rect.right;
        } else if (i2 == 130) {
            i3 = rect2.top;
            i4 = rect.bottom;
        } else {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        return Math.max(0, i3 - i4);
    }

    public static int O(int i2, Rect rect, Rect rect2) {
        if (i2 != 17) {
            if (i2 != 33) {
                if (i2 != 66) {
                    if (i2 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return Math.abs(((rect.width() / 2) + rect.left) - ((rect2.width() / 2) + rect2.left));
        }
        return Math.abs(((rect.height() / 2) + rect.top) - ((rect2.height() / 2) + rect2.top));
    }

    public static k Q(k kVar, k kVar2) {
        l.checkNotNullParameter(kVar2, "context");
        if (kVar2 == I1.l.f1126a) {
            return kVar;
        }
        return (k) kVar2.h(kVar, I1.c.f1121d);
    }

    public static C0362d T(MappedByteBuffer mappedByteBuffer) {
        ByteBuffer byteBuffer;
        long j2;
        ByteBuffer duplicate = mappedByteBuffer.duplicate();
        C c3 = new C(duplicate);
        c3.skip(4);
        short s2 = duplicate.getShort() & 65535;
        if (s2 <= 100) {
            c3.skip(6);
            int i2 = 0;
            while (true) {
                byteBuffer = c3.f2979a;
                if (i2 >= s2) {
                    j2 = -1;
                    break;
                }
                int i3 = duplicate.getInt();
                c3.skip(4);
                j2 = ((long) byteBuffer.getInt()) & 4294967295L;
                c3.skip(4);
                if (1835365473 == i3) {
                    break;
                }
                i2++;
            }
            if (j2 != -1) {
                c3.skip((int) (j2 - ((long) duplicate.position())));
                c3.skip(12);
                long j3 = ((long) byteBuffer.getInt()) & 4294967295L;
                for (int i4 = 0; ((long) i4) < j3; i4++) {
                    int i5 = duplicate.getInt();
                    long j4 = ((long) byteBuffer.getInt()) & 4294967295L;
                    byteBuffer.getInt();
                    if (1164798569 == i5 || 1701669481 == i5) {
                        duplicate.position((int) (j4 + j2));
                        C0362d dVar = new C0362d();
                        duplicate.order(ByteOrder.LITTLE_ENDIAN);
                        dVar.__init(duplicate.position() + duplicate.getInt(duplicate.position()), duplicate);
                        return dVar;
                    }
                }
            }
            throw new IOException("Cannot read metadata.");
        }
        throw new IOException("Cannot read metadata.");
    }

    public static void U(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() != null && colorStateList != null && colorStateList.isStateful()) {
            int[] drawableState = textInputLayout.getDrawableState();
            int[] drawableState2 = checkableImageButton.getDrawableState();
            int length = drawableState.length;
            int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
            System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
            int colorForState = colorStateList.getColorForState(copyOf, colorStateList.getDefaultColor());
            Drawable mutate = L.c.d(drawable).mutate();
            L.c.setTintList(mutate, ColorStateList.valueOf(colorForState));
            checkableImageButton.setImageDrawable(mutate);
        }
    }

    public static void V(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean z2;
        Method method = C0167x0.f1675a;
        boolean hasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z3 = false;
        int i2 = 1;
        if (onLongClickListener != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (hasOnClickListeners || z2) {
            z3 = true;
        }
        checkableImageButton.setFocusable(z3);
        checkableImageButton.setClickable(hasOnClickListeners);
        checkableImageButton.setPressable(hasOnClickListeners);
        checkableImageButton.setLongClickable(z2);
        if (!z3) {
            i2 = 2;
        }
        C0167x0.setImportantForAccessibility(checkableImageButton, i2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0099 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final long X(java.lang.String r23, long r24, long r26, long r28) {
        /*
            r0 = r23
            r1 = r26
            r3 = r28
            r5 = 1
            int r6 = a2.A.f2096a
            java.lang.String r7 = java.lang.System.getProperty(r0)     // Catch:{ SecurityException -> 0x000e }
            goto L_0x0010
        L_0x000e:
            r7 = 0
        L_0x0010:
            if (r7 != 0) goto L_0x0013
            return r24
        L_0x0013:
            java.lang.String r8 = "<this>"
            Q1.l.checkNotNullParameter(r7, r8)
            Q1.l.checkNotNullParameter(r7, r8)
            U1.c r8 = new U1.c
            r9 = 2
            r10 = 36
            r8.<init>(r9, r10)
            int r11 = r8.f1757a
            r12 = 10
            if (r11 > r12) goto L_0x0107
            int r8 = r8.f1758b
            if (r12 > r8) goto L_0x0107
            int r8 = r7.length()
            if (r8 != 0) goto L_0x0034
            goto L_0x0091
        L_0x0034:
            r9 = 0
            char r10 = r7.charAt(r9)
            r11 = 48
            r13 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r10 >= r11) goto L_0x0053
            if (r8 != r5) goto L_0x0045
            goto L_0x0091
        L_0x0045:
            r11 = 45
            if (r10 != r11) goto L_0x004e
            r13 = -9223372036854775808
            r9 = 1
            r10 = 1
            goto L_0x0054
        L_0x004e:
            r11 = 43
            if (r10 != r11) goto L_0x0091
            r9 = 1
        L_0x0053:
            r10 = 0
        L_0x0054:
            r15 = -256204778801521550(0xfc71c71c71c71c72, double:-2.772000429909333E291)
            r17 = 0
            r5 = r17
            r18 = r15
        L_0x005f:
            r11 = 1
            if (r9 >= r8) goto L_0x0099
            r24 = 1
            char r11 = r7.charAt(r9)
            int r11 = java.lang.Character.digit(r11, r12)
            if (r11 >= 0) goto L_0x006f
            goto L_0x0091
        L_0x006f:
            int r20 = (r5 > r18 ? 1 : (r5 == r18 ? 0 : -1))
            if (r20 >= 0) goto L_0x0083
            int r20 = (r18 > r15 ? 1 : (r18 == r15 ? 0 : -1))
            if (r20 != 0) goto L_0x0091
            r25 = r8
            r20 = r9
            long r8 = (long) r12
            long r18 = r13 / r8
            int r8 = (r5 > r18 ? 1 : (r5 == r18 ? 0 : -1))
            if (r8 >= 0) goto L_0x0087
            goto L_0x0091
        L_0x0083:
            r25 = r8
            r20 = r9
        L_0x0087:
            long r8 = (long) r12
            long r5 = r5 * r8
            long r8 = (long) r11
            long r21 = r13 + r8
            int r11 = (r5 > r21 ? 1 : (r5 == r21 ? 0 : -1))
            if (r11 >= 0) goto L_0x0093
        L_0x0091:
            r6 = 0
            goto L_0x00a2
        L_0x0093:
            long r5 = r5 - r8
            int r9 = r20 + 1
            r8 = r25
            goto L_0x005f
        L_0x0099:
            if (r10 == 0) goto L_0x00a0
        L_0x009b:
            java.lang.Long r6 = java.lang.Long.valueOf(r5)
            goto L_0x00a2
        L_0x00a0:
            long r5 = -r5
            goto L_0x009b
        L_0x00a2:
            r5 = 39
            java.lang.String r8 = "System property '"
            if (r6 == 0) goto L_0x00e6
            long r6 = r6.longValue()
            int r9 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r9 > 0) goto L_0x00b5
            int r9 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r9 > 0) goto L_0x00b5
            return r6
        L_0x00b5:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r8)
            r10.append(r0)
            java.lang.String r0 = "' should be in range "
            r10.append(r0)
            r10.append(r1)
            java.lang.String r0 = ".."
            r10.append(r0)
            r10.append(r3)
            java.lang.String r0 = ", but is '"
            r10.append(r0)
            r10.append(r6)
            r10.append(r5)
            java.lang.String r0 = r10.toString()
            java.lang.String r0 = r0.toString()
            r9.<init>(r0)
            throw r9
        L_0x00e6:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r8)
            r2.append(r0)
            java.lang.String r0 = "' has unrecognized value '"
            r2.append(r0)
            r2.append(r7)
            r2.append(r5)
            java.lang.String r0 = r2.toString()
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L_0x0107:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "radix 10 was not in valid range "
            r1.<init>(r2)
            U1.c r2 = new U1.c
            r2.<init>(r9, r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.d.X(java.lang.String, long, long, long):long");
    }

    public static int Y(String str, int i2, int i3) {
        int i4;
        if ((i3 & 8) != 0) {
            i4 = Integer.MAX_VALUE;
        } else {
            i4 = 2097150;
        }
        return (int) X(str, (long) i2, (long) 1, (long) i4);
    }

    public static float a(int i2, float f2, float f3) {
        return (((float) Math.max(0, i2 - 1)) * f3) + f2;
    }

    public static float b(int i2, float f2, float f3) {
        if (i2 > 0) {
            return (f3 / 2.0f) + f2;
        }
        return f2;
    }

    public static float b0(float f2, float f3, float f4, int i2) {
        if (i2 > 0) {
            return (f4 / 2.0f) + f3;
        }
        return f2;
    }

    public static void c(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = L.c.d(drawable).mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                L.c.setTintList(drawable, colorStateList);
            } else {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
                L.c.setTintList(drawable, ColorStateList.valueOf(colorStateList.getColorForState(copyOf, colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                L.c.setTintMode(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0032, code lost:
        if (r9.right <= r11.left) goto L_0x0042;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0039, code lost:
        if (r9.top >= r11.bottom) goto L_0x0042;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0040, code lost:
        if (r9.left >= r11.right) goto L_0x0042;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0025, code lost:
        if (r9.bottom <= r11.top) goto L_0x0042;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean d(int r8, android.graphics.Rect r9, android.graphics.Rect r10, android.graphics.Rect r11) {
        /*
            boolean r0 = e(r8, r9, r10)
            boolean r1 = e(r8, r9, r11)
            if (r1 != 0) goto L_0x0075
            if (r0 != 0) goto L_0x000e
            goto L_0x0075
        L_0x000e:
            java.lang.String r0 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            r1 = 130(0x82, float:1.82E-43)
            r2 = 33
            r3 = 66
            r4 = 17
            r5 = 1
            if (r8 == r4) goto L_0x003c
            if (r8 == r2) goto L_0x0035
            if (r8 == r3) goto L_0x002e
            if (r8 != r1) goto L_0x0028
            int r6 = r9.bottom
            int r7 = r11.top
            if (r6 > r7) goto L_0x0074
            goto L_0x0042
        L_0x0028:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r0)
            throw r8
        L_0x002e:
            int r6 = r9.right
            int r7 = r11.left
            if (r6 > r7) goto L_0x0074
            goto L_0x0042
        L_0x0035:
            int r6 = r9.top
            int r7 = r11.bottom
            if (r6 < r7) goto L_0x0074
            goto L_0x0042
        L_0x003c:
            int r6 = r9.left
            int r7 = r11.right
            if (r6 < r7) goto L_0x0074
        L_0x0042:
            if (r8 == r4) goto L_0x0074
            if (r8 != r3) goto L_0x0047
            goto L_0x0074
        L_0x0047:
            int r10 = N(r8, r9, r10)
            if (r8 == r4) goto L_0x0069
            if (r8 == r2) goto L_0x0064
            if (r8 == r3) goto L_0x005f
            if (r8 != r1) goto L_0x0059
            int r8 = r11.bottom
            int r9 = r9.bottom
        L_0x0057:
            int r8 = r8 - r9
            goto L_0x006e
        L_0x0059:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r0)
            throw r8
        L_0x005f:
            int r8 = r11.right
            int r9 = r9.right
            goto L_0x0057
        L_0x0064:
            int r8 = r9.top
            int r9 = r11.top
            goto L_0x0057
        L_0x0069:
            int r8 = r9.left
            int r9 = r11.left
            goto L_0x0057
        L_0x006e:
            int r8 = java.lang.Math.max(r5, r8)
            if (r10 >= r8) goto L_0x0075
        L_0x0074:
            return r5
        L_0x0075:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.d.d(int, android.graphics.Rect, android.graphics.Rect, android.graphics.Rect):boolean");
    }

    public static boolean e(int i2, Rect rect, Rect rect2) {
        if (i2 != 17) {
            if (i2 != 33) {
                if (i2 != 66) {
                    if (i2 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            if (rect2.right < rect.left || rect2.left > rect.right) {
                return false;
            }
            return true;
        }
        if (rect2.bottom < rect.top || rect2.top > rect.bottom) {
            return false;
        }
        return true;
    }

    public static int k(int i2, int i3, int i4) {
        if (i2 < i3) {
            return i3;
        }
        if (i2 > i4) {
            return i4;
        }
        return i2;
    }

    public static ImageView.ScaleType l(int i2) {
        if (i2 == 0) {
            return ImageView.ScaleType.FIT_XY;
        }
        if (i2 == 1) {
            return ImageView.ScaleType.FIT_START;
        }
        if (i2 == 2) {
            return ImageView.ScaleType.FIT_CENTER;
        }
        if (i2 == 3) {
            return ImageView.ScaleType.FIT_END;
        }
        if (i2 == 5) {
            return ImageView.ScaleType.CENTER_CROP;
        }
        if (i2 != 6) {
            return ImageView.ScaleType.CENTER;
        }
        return ImageView.ScaleType.CENTER_INSIDE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static androidx.emoji2.text.y m(android.content.Context r8) {
        /*
            androidx.emoji2.text.c r0 = new androidx.emoji2.text.c
            r1 = 0
            r0.<init>(r1)
            android.content.pm.PackageManager r2 = r8.getPackageManager()
            java.lang.String r3 = "Package manager required to locate emoji font provider"
            R.g.b(r2, r3)
            android.content.Intent r3 = new android.content.Intent
            java.lang.String r4 = "androidx.content.action.LOAD_EMOJI_FONT"
            r3.<init>(r4)
            androidx.emoji2.text.d r0 = r0.f3004a
            java.util.List r3 = r0.c(r2, r3)
            java.util.Iterator r3 = r3.iterator()
        L_0x0020:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x003d
            java.lang.Object r4 = r3.next()
            android.content.pm.ResolveInfo r4 = (android.content.pm.ResolveInfo) r4
            android.content.pm.ProviderInfo r4 = r0.a(r4)
            if (r4 == 0) goto L_0x0020
            android.content.pm.ApplicationInfo r5 = r4.applicationInfo
            if (r5 == 0) goto L_0x0020
            int r5 = r5.flags
            r6 = 1
            r5 = r5 & r6
            if (r5 != r6) goto L_0x0020
            goto L_0x003e
        L_0x003d:
            r4 = r1
        L_0x003e:
            if (r4 != 0) goto L_0x0042
        L_0x0040:
            r2 = r1
            goto L_0x0072
        L_0x0042:
            java.lang.String r3 = r4.authority     // Catch:{ NameNotFoundException -> 0x006b }
            java.lang.String r4 = r4.packageName     // Catch:{ NameNotFoundException -> 0x006b }
            android.content.pm.Signature[] r0 = r0.b(r2, r4)     // Catch:{ NameNotFoundException -> 0x006b }
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ NameNotFoundException -> 0x006b }
            r2.<init>()     // Catch:{ NameNotFoundException -> 0x006b }
            int r5 = r0.length     // Catch:{ NameNotFoundException -> 0x006b }
            r6 = 0
        L_0x0051:
            if (r6 >= r5) goto L_0x005f
            r7 = r0[r6]     // Catch:{ NameNotFoundException -> 0x006b }
            byte[] r7 = r7.toByteArray()     // Catch:{ NameNotFoundException -> 0x006b }
            r2.add(r7)     // Catch:{ NameNotFoundException -> 0x006b }
            int r6 = r6 + 1
            goto L_0x0051
        L_0x005f:
            java.util.List r0 = java.util.Collections.singletonList(r2)     // Catch:{ NameNotFoundException -> 0x006b }
            P.h r2 = new P.h     // Catch:{ NameNotFoundException -> 0x006b }
            java.lang.String r5 = "emojicompat-emoji-font"
            r2.<init>((java.lang.String) r3, (java.lang.String) r4, (java.lang.String) r5, (java.util.List<java.util.List<byte[]>>) r0)     // Catch:{ NameNotFoundException -> 0x006b }
            goto L_0x0072
        L_0x006b:
            r0 = move-exception
            java.lang.String r2 = "emoji2.text.DefaultEmojiConfig"
            android.util.Log.wtf(r2, r0)
            goto L_0x0040
        L_0x0072:
            if (r2 != 0) goto L_0x0075
            goto L_0x007a
        L_0x0075:
            androidx.emoji2.text.y r1 = new androidx.emoji2.text.y
            r1.<init>(r8, r2)
        L_0x007a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.d.m(android.content.Context):androidx.emoji2.text.y");
    }

    public static AnimatorSet n(C0465i iVar, float f2, float f3, float f4) {
        ObjectAnimator ofObject = ObjectAnimator.ofObject(iVar, C0462f.f5472a, C0461e.f5470b, new C0464h[]{new C0464h(f2, f3, f4)});
        C0464h revealInfo = iVar.getRevealInfo();
        if (revealInfo != null) {
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal((View) iVar, (int) f2, (int) f3, revealInfo.f5476c, f4);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(new Animator[]{ofObject, createCircularReveal});
            return animatorSet;
        }
        throw new IllegalStateException("Caller must set a non-null RevealInfo before calling this.");
    }

    public static float o(float f2, float f3, float f4, float f5) {
        return (float) Math.hypot((double) (f4 - f2), (double) (f5 - f3));
    }

    public static float p(float f2, float f3, float f4, float f5) {
        float o2 = o(f2, f3, 0.0f, 0.0f);
        float o3 = o(f2, f3, f4, 0.0f);
        float o4 = o(f2, f3, f4, f5);
        float o5 = o(f2, f3, 0.0f, f5);
        if (o2 > o3 && o2 > o4 && o2 > o5) {
            return o2;
        }
        if (o3 > o4 && o3 > o5) {
            return o3;
        }
        if (o4 > o5) {
            return o4;
        }
        return o5;
    }

    public static int q(Context context, int i2, int i3) {
        Integer num;
        int i4;
        TypedValue a3 = C0716c.a(context, i2);
        if (a3 != null) {
            int i5 = a3.resourceId;
            if (i5 != 0) {
                i4 = g.b(context, i5);
            } else {
                i4 = a3.data;
            }
            num = Integer.valueOf(i4);
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return i3;
    }

    public static int r(View view, int i2) {
        Context context = view.getContext();
        TypedValue c3 = C0716c.c(view.getContext(), i2, view.getClass().getCanonicalName());
        int i3 = c3.resourceId;
        if (i3 != 0) {
            return g.b(context, i3);
        }
        return c3.data;
    }

    public static ColorStateList s(Context context, TypedArray typedArray, int i2) {
        int resourceId;
        ColorStateList c3;
        if (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (c3 = g.c(context, resourceId)) == null) {
            return typedArray.getColorStateList(i2);
        }
        return c3;
    }

    public static ColorStateList t(Context context, A1 a12, int i2) {
        int resourceId;
        ColorStateList c3;
        TypedArray typedArray = a12.f5931b;
        if (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (c3 = g.c(context, resourceId)) == null) {
            return a12.a(i2);
        }
        return c3;
    }

    public static Drawable v(Context context, Context context2, int i2, Resources.Theme theme) {
        try {
            if (f4157a) {
                return M(context2, i2, theme);
            }
        } catch (NoClassDefFoundError unused) {
            f4157a = false;
        } catch (IllegalStateException e2) {
            if (!context.getPackageName().equals(context2.getPackageName())) {
                return I.a.b(context2, i2);
            }
            throw e2;
        } catch (Resources.NotFoundException unused2) {
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        Resources resources = context2.getResources();
        ThreadLocal threadLocal = r.f1163a;
        return j.a(resources, i2, theme);
    }

    public static Drawable w(Context context, TypedArray typedArray, int i2) {
        int resourceId;
        Drawable q2;
        if (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (q2 = H.q(context, resourceId)) == null) {
            return typedArray.getDrawable(i2);
        }
        return q2;
    }

    public abstract int A();

    public abstract int B(View view);

    public abstract int C(CoordinatorLayout coordinatorLayout);

    public abstract int D();

    public abstract boolean H(float f2);

    public abstract boolean J(View view);

    public abstract boolean K(float f2, float f3);

    public abstract void P(Rect rect);

    public abstract void R(C0724f fVar, C0724f fVar2);

    public abstract void S(C0724f fVar, Thread thread);

    public abstract boolean W(View view, float f2);

    public abstract void Z(ViewGroup.MarginLayoutParams marginLayoutParams, int i2);

    public abstract void a0(ViewGroup.MarginLayoutParams marginLayoutParams, int i2, int i3);

    public abstract int f(ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract float g(int i2);

    public abstract boolean h(C0725g gVar, C0721c cVar, C0721c cVar2);

    public abstract boolean i(C0725g gVar, Object obj, Object obj2);

    public abstract boolean j(C0725g gVar, C0724f fVar, C0724f fVar2);

    public abstract int u(ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract int x();

    public abstract int y();

    public abstract int z();
}
