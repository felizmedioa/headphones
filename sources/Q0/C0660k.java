package q0;

import J.b;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.syrstore.buds3prosamsung.R;
import java.util.HashMap;

/* renamed from: q0.k  reason: case insensitive filesystem */
public class C0660k extends C0640D {

    /* renamed from: E  reason: collision with root package name */
    public static final String[] f6657E = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* renamed from: F  reason: collision with root package name */
    public static final C0651b f6658F;

    /* renamed from: G  reason: collision with root package name */
    public static final C0652c f6659G;

    /* renamed from: H  reason: collision with root package name */
    public static final C0653d f6660H;

    /* renamed from: I  reason: collision with root package name */
    public static final C0654e f6661I;

    /* renamed from: J  reason: collision with root package name */
    public static final C0655f f6662J;

    /* renamed from: K  reason: collision with root package name */
    public static final C0671w f6663K = new Object();

    /* renamed from: D  reason: collision with root package name */
    public boolean f6664D = false;

    /* JADX WARNING: type inference failed for: r0v2, types: [q0.b, android.util.Property] */
    /* JADX WARNING: type inference failed for: r0v3, types: [q0.c, android.util.Property] */
    /* JADX WARNING: type inference failed for: r0v4, types: [q0.d, android.util.Property] */
    /* JADX WARNING: type inference failed for: r0v5, types: [q0.e, android.util.Property] */
    /* JADX WARNING: type inference failed for: r0v6, types: [q0.f, android.util.Property] */
    /* JADX WARNING: type inference failed for: r0v7, types: [java.lang.Object, q0.w] */
    static {
        Class<PointF> cls = PointF.class;
        f6658F = new Property(cls, "topLeft");
        f6659G = new Property(cls, "bottomRight");
        f6660H = new Property(cls, "bottomRight");
        f6661I = new Property(cls, "topLeft");
        f6662J = new Property(cls, "position");
    }

    public C0660k() {
    }

    public final void D(S s2) {
        View view = s2.f6602b;
        if (view.isLaidOut() || view.getWidth() != 0 || view.getHeight() != 0) {
            HashMap hashMap = s2.f6601a;
            hashMap.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            hashMap.put("android:changeBounds:parent", s2.f6602b.getParent());
            if (this.f6664D) {
                hashMap.put("android:changeBounds:clip", view.getClipBounds());
            }
        }
    }

    public void captureEndValues(S s2) {
        D(s2);
    }

    public void captureStartValues(S s2) {
        Rect rect;
        D(s2);
        if (this.f6664D && (rect = (Rect) s2.f6602b.getTag(R.id.transition_clip)) != null) {
            s2.f6601a.put("android:changeBounds:clip", rect);
        }
    }

    public final Animator j(ViewGroup viewGroup, S s2, S s3) {
        int i2;
        View view;
        AnimatorSet animatorSet;
        int i3;
        int i4;
        int i5;
        boolean z2;
        int i6;
        Rect rect;
        boolean z3;
        Rect rect2;
        ObjectAnimator objectAnimator;
        ObjectAnimator a3;
        S s4 = s2;
        S s5 = s3;
        if (!(s4 == null || s5 == null)) {
            HashMap hashMap = s4.f6601a;
            HashMap hashMap2 = s5.f6601a;
            ViewGroup viewGroup2 = (ViewGroup) hashMap.get("android:changeBounds:parent");
            ViewGroup viewGroup3 = (ViewGroup) hashMap2.get("android:changeBounds:parent");
            if (!(viewGroup2 == null || viewGroup3 == null)) {
                Rect rect3 = (Rect) hashMap.get("android:changeBounds:bounds");
                Rect rect4 = (Rect) hashMap2.get("android:changeBounds:bounds");
                int i7 = rect3.left;
                int i8 = rect4.left;
                int i9 = rect3.top;
                int i10 = rect4.top;
                int i11 = rect3.right;
                int i12 = rect4.right;
                int i13 = rect3.bottom;
                int i14 = rect4.bottom;
                int i15 = i11 - i7;
                int i16 = i13 - i9;
                int i17 = i12 - i8;
                int i18 = i14 - i10;
                Rect rect5 = (Rect) hashMap.get("android:changeBounds:clip");
                Rect rect6 = (Rect) hashMap2.get("android:changeBounds:clip");
                if ((i15 == 0 || i16 == 0) && (i17 == 0 || i18 == 0)) {
                    i2 = 0;
                } else {
                    if (i7 == i8 && i9 == i10) {
                        i2 = 0;
                    } else {
                        i2 = 1;
                    }
                    if (!(i11 == i12 && i13 == i14)) {
                        i2++;
                    }
                }
                if ((rect5 != null && !rect5.equals(rect6)) || (rect5 == null && rect6 != null)) {
                    i2++;
                }
                if (i2 <= 0) {
                    return null;
                }
                Rect rect7 = rect5;
                boolean z4 = this.f6664D;
                View view2 = s5.f6602b;
                boolean z5 = z4;
                C0655f fVar = f6662J;
                if (!z5) {
                    W.a(view2, i7, i9, i11, i13);
                    if (i2 == 2) {
                        if (i15 == i17 && i16 == i18) {
                            animatorSet = C0669u.a(view2, fVar, this.f6578y.a((float) i7, (float) i9, (float) i8, (float) i10));
                        } else {
                            C0659j jVar = new C0659j(view2);
                            ObjectAnimator a4 = C0669u.a(jVar, f6658F, this.f6578y.a((float) i7, (float) i9, (float) i8, (float) i10));
                            ObjectAnimator a5 = C0669u.a(jVar, f6659G, this.f6578y.a((float) i11, (float) i13, (float) i12, (float) i14));
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            animatorSet2.playTogether(new Animator[]{a4, a5});
                            animatorSet2.addListener(new C0656g(jVar));
                            view = view2;
                            animatorSet = animatorSet2;
                        }
                    } else if (i7 == i8 && i9 == i10) {
                        animatorSet = C0669u.a(view2, f6660H, this.f6578y.a((float) i11, (float) i13, (float) i12, (float) i14));
                    } else {
                        animatorSet = C0669u.a(view2, f6661I, this.f6578y.a((float) i7, (float) i9, (float) i8, (float) i10));
                    }
                    view = view2;
                } else {
                    int i19 = i18;
                    Rect rect8 = rect6;
                    int i20 = i14;
                    W.a(view2, i7, i9, i7 + Math.max(i15, i17), i9 + Math.max(i16, i19));
                    if (i7 == i8 && i9 == i10) {
                        a3 = null;
                        i4 = i13;
                        i5 = i7;
                        i3 = i8;
                    } else {
                        i4 = i13;
                        i5 = i7;
                        i3 = i8;
                        a3 = C0669u.a(view2, fVar, this.f6578y.a((float) i7, (float) i9, (float) i8, (float) i10));
                    }
                    int i21 = i10;
                    if (rect7 == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        i6 = 0;
                        rect = new Rect(0, 0, i15, i16);
                    } else {
                        i6 = 0;
                        rect = rect7;
                    }
                    int i22 = i12;
                    if (rect8 == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        rect2 = new Rect(i6, i6, i17, i19);
                    } else {
                        rect2 = rect8;
                    }
                    if (!rect.equals(rect2)) {
                        view2.setClipBounds(rect);
                        Object[] objArr = new Object[2];
                        objArr[i6] = rect;
                        objArr[1] = rect2;
                        objectAnimator = ObjectAnimator.ofObject(view2, "clipBounds", f6663K, objArr);
                        view = view2;
                        int i23 = i5;
                        int i24 = i9;
                        C0657h hVar = new C0657h(view, rect, z2, rect2, z3, i23, i24, i11, i4, i3, i21, i22, i20);
                        objectAnimator.addListener(hVar);
                        a(hVar);
                    } else {
                        view = view2;
                        objectAnimator = null;
                    }
                    boolean z6 = Q.f6600a;
                    if (animatorSet == null) {
                        animatorSet = objectAnimator;
                    } else if (objectAnimator != null) {
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        animatorSet3.playTogether(new Animator[]{animatorSet, objectAnimator});
                        animatorSet = animatorSet3;
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                    C0673y.a(viewGroup4, true);
                    o().a(new C0658i(viewGroup4));
                }
                return animatorSet;
            }
        }
        return null;
    }

    public final String[] q() {
        return f6657E;
    }

    public void setResizeClip(boolean z2) {
        this.f6664D = z2;
    }

    public C0660k(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        boolean z2 = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0673y.f6685b);
        z2 = b.d((XmlResourceParser) attributeSet, "resizeClip") ? obtainStyledAttributes.getBoolean(0, false) : z2;
        obtainStyledAttributes.recycle();
        setResizeClip(z2);
    }
}
