package S;

import R.g;
import S.N0;
import T.h;
import T.z;
import V.a;
import Y.D;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.PathInterpolator;
import com.syrstore.buds3prosamsung.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import n.A;

/* renamed from: S.x0  reason: case insensitive filesystem */
public abstract class C0167x0 {

    /* renamed from: a  reason: collision with root package name */
    public static Method f1675a = null;

    /* renamed from: b  reason: collision with root package name */
    public static Method f1676b = null;

    /* renamed from: c  reason: collision with root package name */
    public static boolean f1677c = false;

    /* renamed from: d  reason: collision with root package name */
    public static WeakHashMap f1678d = null;

    /* renamed from: e  reason: collision with root package name */
    public static Method f1679e = null;

    /* renamed from: f  reason: collision with root package name */
    public static Field f1680f = null;

    /* renamed from: g  reason: collision with root package name */
    public static boolean f1681g = false;
    public static ThreadLocal h;

    /* renamed from: i  reason: collision with root package name */
    public static final int[] f1682i = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};

    /* renamed from: j  reason: collision with root package name */
    public static final C0134g0 f1683j = new Object();

    /* renamed from: k  reason: collision with root package name */
    public static final C0138i0 f1684k = new C0138i0();

    public static H0 a(View view) {
        if (f1678d == null) {
            f1678d = new WeakHashMap();
        }
        H0 h02 = (H0) f1678d.get(view);
        if (h02 != null) {
            return h02;
        }
        H0 h03 = new H0(view);
        f1678d.put(view, h03);
        return h03;
    }

    public static void addKeyboardNavigationClusters(View view, Collection<View> collection, int i2) {
        if (Build.VERSION.SDK_INT >= 26) {
            C0150o0.a(view, collection, i2);
        }
    }

    public static void addOnUnhandledKeyEventListener(View view, C0163v0 v0Var) {
        if (Build.VERSION.SDK_INT >= 28) {
            C0154q0.a(view, v0Var);
            return;
        }
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
        if (arrayList == null) {
            arrayList = new ArrayList();
            view.setTag(R.id.tag_unhandled_key_listeners, arrayList);
        }
        arrayList.add(v0Var);
        if (arrayList.size() == 1) {
            ArrayList arrayList2 = C0165w0.f1671d;
            synchronized (arrayList2) {
                try {
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        if (((WeakReference) it.next()).get() == view) {
                            return;
                        }
                    }
                    C0165w0.f1671d.add(new WeakReference(view));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void b() {
        Class<View> cls = View.class;
        try {
            f1675a = cls.getDeclaredMethod("dispatchStartTemporaryDetach", new Class[0]);
            f1676b = cls.getDeclaredMethod("dispatchFinishTemporaryDetach", new Class[0]);
        } catch (NoSuchMethodException e2) {
            Log.e("ViewCompat", "Couldn't find method", e2);
        }
        f1677c = true;
    }

    /* JADX WARNING: type inference failed for: r1v5, types: [S.w0, java.lang.Object] */
    public static boolean c(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList = C0165w0.f1671d;
        C0165w0 w0Var = (C0165w0) view.getTag(R.id.tag_unhandled_key_event_manager);
        C0165w0 w0Var2 = w0Var;
        if (w0Var == null) {
            ? obj = new Object();
            obj.f1672a = null;
            obj.f1673b = null;
            obj.f1674c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, obj);
            w0Var2 = obj;
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap weakHashMap = w0Var2.f1672a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList2 = C0165w0.f1671d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    try {
                        if (w0Var2.f1672a == null) {
                            w0Var2.f1672a = new WeakHashMap();
                        }
                        for (int size = arrayList2.size() - 1; size >= 0; size--) {
                            ArrayList arrayList3 = C0165w0.f1671d;
                            View view2 = (View) ((WeakReference) arrayList3.get(size)).get();
                            if (view2 == null) {
                                arrayList3.remove(size);
                            } else {
                                w0Var2.f1672a.put(view2, Boolean.TRUE);
                                for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                    w0Var2.f1672a.put((View) parent, Boolean.TRUE);
                                }
                            }
                        }
                    } finally {
                    }
                }
            }
        }
        View a3 = w0Var2.a(view);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (a3 != null && !KeyEvent.isModifierKey(keyCode)) {
                if (w0Var2.f1673b == null) {
                    w0Var2.f1673b = new SparseArray();
                }
                w0Var2.f1673b.put(keyCode, new WeakReference(a3));
            }
        }
        if (a3 != null) {
            return true;
        }
        return false;
    }

    public static void cancelDragAndDrop(View view) {
        if (Build.VERSION.SDK_INT >= 24) {
            C0148n0.a(view);
        }
    }

    public static View.AccessibilityDelegate d(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return C0155r0.a(view);
        }
        if (f1681g) {
            return null;
        }
        if (f1680f == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f1680f = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f1681g = true;
                return null;
            }
        }
        try {
            Object obj = f1680f.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f1681g = true;
            return null;
        }
    }

    public static void dispatchFinishTemporaryDetach(View view) {
        if (Build.VERSION.SDK_INT >= 24) {
            C0148n0.b(view);
            return;
        }
        if (!f1677c) {
            b();
        }
        Method method = f1676b;
        if (method != null) {
            try {
                method.invoke(view, new Object[0]);
            } catch (Exception e2) {
                Log.d("ViewCompat", "Error calling dispatchFinishTemporaryDetach", e2);
            }
        } else {
            view.onFinishTemporaryDetach();
        }
    }

    public static void dispatchNestedScroll(View view, int i2, int i3, int i4, int i5, int[] iArr, int i6, int[] iArr2) {
        if (view instanceof K) {
            ((K) view).dispatchNestedScroll(i2, i3, i4, i5, iArr, i6, iArr2);
            return;
        }
        int i7 = i6;
        int[] iArr3 = iArr;
        int i8 = i5;
        int i9 = i4;
        int i10 = i3;
        int i11 = i2;
        if (view instanceof J) {
            ((J) view).a(i11, i10, i9, i8, iArr3, i7);
        } else if (i7 == 0) {
            C0144l0.f(view, i11, i10, i9, i8, iArr3);
        }
    }

    public static void dispatchStartTemporaryDetach(View view) {
        if (Build.VERSION.SDK_INT >= 24) {
            C0148n0.c(view);
            return;
        }
        if (!f1677c) {
            b();
        }
        Method method = f1675a;
        if (method != null) {
            try {
                method.invoke(view, new Object[0]);
            } catch (Exception e2) {
                Log.d("ViewCompat", "Error calling dispatchStartTemporaryDetach", e2);
            }
        } else {
            view.onStartTemporaryDetach();
        }
    }

    public static CharSequence e(View view) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            obj = C0154q0.b(view);
        } else {
            obj = view.getTag(R.id.tag_accessibility_pane_title);
            if (!CharSequence.class.isInstance(obj)) {
                obj = null;
            }
        }
        return (CharSequence) obj;
    }

    public static void enableAccessibleClickableSpanSupport(View view) {
        C0123b bVar;
        View.AccessibilityDelegate d3 = d(view);
        if (d3 == null) {
            bVar = null;
        } else if (d3 instanceof C0121a) {
            bVar = ((C0121a) d3).f1598a;
        } else {
            bVar = new C0123b(d3);
        }
        if (bVar == null) {
            bVar = new C0123b();
        }
        setAccessibilityDelegate(view, bVar);
    }

    public static ArrayList f(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    public static Rect g() {
        if (h == null) {
            h = new ThreadLocal();
        }
        Rect rect = (Rect) h.get();
        if (rect == null) {
            rect = new Rect();
            h.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    public static String[] h(A a3) {
        if (Build.VERSION.SDK_INT >= 31) {
            return C0159t0.a(a3);
        }
        return (String[]) a3.getTag(R.id.tag_on_receive_content_mime_types);
    }

    public static Y0 i(View view) {
        if (Build.VERSION.SDK_INT >= 23) {
            return C0146m0.a(view);
        }
        return C0144l0.j(view);
    }

    public static t1 j(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return C0157s0.c(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return new t1(window, view);
                }
                return null;
            }
        }
        return null;
    }

    @Deprecated
    public static void jumpDrawablesToCurrentState(View view) {
        view.jumpDrawablesToCurrentState();
    }

    public static void k(View view, int i2) {
        boolean z2;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            if (e(view) == null || !view.isShown() || view.getWindowVisibility() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            int i3 = 32;
            if (view.getAccessibilityLiveRegion() != 0 || z2) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain();
                if (!z2) {
                    i3 = 2048;
                }
                obtain.setEventType(i3);
                obtain.setContentChangeTypes(i2);
                if (z2) {
                    obtain.getText().add(e(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(obtain);
            } else if (i2 == 32) {
                AccessibilityEvent obtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(obtain2);
                obtain2.setEventType(32);
                obtain2.setContentChangeTypes(i2);
                obtain2.setSource(view);
                view.onPopulateAccessibilityEvent(obtain2);
                obtain2.getText().add(e(view));
                accessibilityManager.sendAccessibilityEvent(obtain2);
            } else if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i2);
                } catch (AbstractMethodError e2) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e2);
                }
            }
        }
    }

    public static C0145m l(View view, C0145m mVar) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + mVar + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return C0159t0.b(view, mVar);
        }
        T t2 = (T) view.getTag(R.id.tag_on_receive_content_listener);
        U u2 = f1683j;
        if (t2 != null) {
            C0145m a3 = ((D) t2).a(view, mVar);
            if (a3 == null) {
                return null;
            }
            if (view instanceof U) {
                u2 = (U) view;
            }
            return u2.a(a3);
        }
        if (view instanceof U) {
            u2 = (U) view;
        }
        return u2.a(mVar);
    }

    public static void m(View view, int i2) {
        ArrayList f2 = f(view);
        for (int i3 = 0; i3 < f2.size(); i3++) {
            if (((h.a) f2.get(i3)).a() == i2) {
                f2.remove(i3);
                return;
            }
        }
    }

    public static void n(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }

    public static void offsetLeftAndRight(View view, int i2) {
        boolean z2;
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetLeftAndRight(i2);
            return;
        }
        Rect g2 = g();
        ViewParent parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            g2.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z2 = !g2.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z2 = false;
        }
        view.offsetLeftAndRight(i2);
        if (view.getVisibility() == 0) {
            n(view);
            ViewParent parent2 = view.getParent();
            if (parent2 instanceof View) {
                n((View) parent2);
            }
        }
        if (z2 && g2.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(g2);
        }
    }

    public static void offsetTopAndBottom(View view, int i2) {
        boolean z2;
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetTopAndBottom(i2);
            return;
        }
        Rect g2 = g();
        ViewParent parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            g2.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z2 = !g2.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z2 = false;
        }
        view.offsetTopAndBottom(i2);
        if (view.getVisibility() == 0) {
            n(view);
            ViewParent parent2 = view.getParent();
            if (parent2 instanceof View) {
                n((View) parent2);
            }
        }
        if (z2 && g2.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(g2);
        }
    }

    @Deprecated
    public static void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        view.onInitializeAccessibilityEvent(accessibilityEvent);
    }

    @Deprecated
    public static void onInitializeAccessibilityNodeInfo(View view, h hVar) {
        view.onInitializeAccessibilityNodeInfo(hVar.f1698a);
    }

    @Deprecated
    public static void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        view.onPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Deprecated
    public static void postInvalidateOnAnimation(View view) {
        view.postInvalidateOnAnimation();
    }

    @Deprecated
    public static void postOnAnimation(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    @SuppressLint({"LambdaLast"})
    @Deprecated
    public static void postOnAnimationDelayed(View view, Runnable runnable, long j2) {
        view.postOnAnimationDelayed(runnable, j2);
    }

    public static void removeAccessibilityAction(View view, int i2) {
        m(view, i2);
        k(view, 0);
    }

    public static void removeOnUnhandledKeyEventListener(View view, C0163v0 v0Var) {
        if (Build.VERSION.SDK_INT >= 28) {
            C0154q0.e(view, v0Var);
            return;
        }
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
        if (arrayList != null) {
            arrayList.remove(v0Var);
            if (arrayList.size() == 0) {
                synchronized (C0165w0.f1671d) {
                    int i2 = 0;
                    while (true) {
                        try {
                            ArrayList arrayList2 = C0165w0.f1671d;
                            if (i2 >= arrayList2.size()) {
                                return;
                            }
                            if (((WeakReference) arrayList2.get(i2)).get() == view) {
                                arrayList2.remove(i2);
                                return;
                            }
                            i2++;
                        } finally {
                        }
                    }
                }
            }
        }
    }

    public static void replaceAccessibilityAction(View view, h.a aVar, CharSequence charSequence, z zVar) {
        C0123b bVar;
        if (zVar == null && charSequence == null) {
            removeAccessibilityAction(view, aVar.a());
            return;
        }
        h.a aVar2 = new h.a((Object) null, aVar.f1709b, charSequence, zVar, aVar.f1710c);
        View.AccessibilityDelegate d3 = d(view);
        if (d3 == null) {
            bVar = null;
        } else if (d3 instanceof C0121a) {
            bVar = ((C0121a) d3).f1598a;
        } else {
            bVar = new C0123b(d3);
        }
        if (bVar == null) {
            bVar = new C0123b();
        }
        setAccessibilityDelegate(view, bVar);
        m(view, aVar2.a());
        f(view).add(aVar2);
        k(view, 0);
    }

    public static void requestApplyInsets(View view) {
        C0140j0.c(view);
    }

    public static void saveAttributeDataForStyleable(View view, @SuppressLint({"ContextFirst"}) Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i2, int i3) {
        if (Build.VERSION.SDK_INT >= 29) {
            C0155r0.d(view, context, iArr, attributeSet, typedArray, i2, i3);
        }
    }

    public static void setAccessibilityDelegate(View view, C0123b bVar) {
        C0121a aVar;
        if (bVar == null && (d(view) instanceof C0121a)) {
            bVar = new C0123b();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        if (bVar == null) {
            aVar = null;
        } else {
            aVar = bVar.f1604b;
        }
        view.setAccessibilityDelegate(aVar);
    }

    public static void setAccessibilityHeading(View view, boolean z2) {
        new C0136h0(R.id.tag_accessibility_heading, Boolean.class, 0, 28, 3).a(view, Boolean.valueOf(z2));
    }

    @Deprecated
    public static void setAccessibilityLiveRegion(View view, int i2) {
        view.setAccessibilityLiveRegion(i2);
    }

    public static void setAccessibilityPaneTitle(View view, CharSequence charSequence) {
        boolean z2;
        new C0136h0(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28, 1).a(view, charSequence);
        C0138i0 i0Var = f1684k;
        if (charSequence != null) {
            WeakHashMap weakHashMap = i0Var.f1636a;
            if (!view.isShown() || view.getWindowVisibility() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            weakHashMap.put(view, Boolean.valueOf(z2));
            view.addOnAttachStateChangeListener(i0Var);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(i0Var);
                return;
            }
            return;
        }
        i0Var.f1636a.remove(view);
        view.removeOnAttachStateChangeListener(i0Var);
        view.getViewTreeObserver().removeOnGlobalLayoutListener(i0Var);
    }

    @Deprecated
    public static void setActivated(View view, boolean z2) {
        view.setActivated(z2);
    }

    @Deprecated
    public static void setAlpha(View view, float f2) {
        view.setAlpha(f2);
    }

    public static void setAutofillHints(View view, String... strArr) {
        if (Build.VERSION.SDK_INT >= 26) {
            C0150o0.k(view, strArr);
        }
    }

    public static void setAutofillId(View view, a aVar) {
        if (Build.VERSION.SDK_INT >= 28) {
            C0154q0.setAutofillId(view, aVar);
        }
    }

    @Deprecated
    public static void setBackground(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    public static void setBackgroundTintList(View view, ColorStateList colorStateList) {
        boolean z2;
        int i2 = Build.VERSION.SDK_INT;
        C0144l0.q(view, colorStateList);
        if (i2 == 21) {
            Drawable background = view.getBackground();
            if (C0144l0.g(view) == null && C0144l0.h(view) == null) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (background != null && z2) {
                if (background.isStateful()) {
                    background.setState(view.getDrawableState());
                }
                view.setBackground(background);
            }
        }
    }

    public static void setBackgroundTintMode(View view, PorterDuff.Mode mode) {
        boolean z2;
        int i2 = Build.VERSION.SDK_INT;
        C0144l0.r(view, mode);
        if (i2 == 21) {
            Drawable background = view.getBackground();
            if (C0144l0.g(view) == null && C0144l0.h(view) == null) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (background != null && z2) {
                if (background.isStateful()) {
                    background.setState(view.getDrawableState());
                }
                view.setBackground(background);
            }
        }
    }

    @SuppressLint({"BanUncheckedReflection"})
    @Deprecated
    public static void setChildrenDrawingOrderEnabled(ViewGroup viewGroup, boolean z2) {
        if (f1679e == null) {
            Class<ViewGroup> cls = ViewGroup.class;
            try {
                f1679e = cls.getDeclaredMethod("setChildrenDrawingOrderEnabled", new Class[]{Boolean.TYPE});
            } catch (NoSuchMethodException e2) {
                Log.e("ViewCompat", "Unable to find childrenDrawingOrderEnabled", e2);
            }
            f1679e.setAccessible(true);
        }
        try {
            f1679e.invoke(viewGroup, new Object[]{Boolean.valueOf(z2)});
        } catch (IllegalAccessException e3) {
            Log.e("ViewCompat", "Unable to invoke childrenDrawingOrderEnabled", e3);
        } catch (IllegalArgumentException e4) {
            Log.e("ViewCompat", "Unable to invoke childrenDrawingOrderEnabled", e4);
        } catch (InvocationTargetException e5) {
            Log.e("ViewCompat", "Unable to invoke childrenDrawingOrderEnabled", e5);
        }
    }

    @Deprecated
    public static void setClipBounds(View view, Rect rect) {
        view.setClipBounds(rect);
    }

    public static void setContentCaptureSession(View view, W.a aVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            C0155r0.e(view, aVar);
        }
    }

    public static void setElevation(View view, float f2) {
        C0144l0.s(view, f2);
    }

    @Deprecated
    public static void setFitsSystemWindows(View view, boolean z2) {
        view.setFitsSystemWindows(z2);
    }

    public static void setFocusedByDefault(View view, boolean z2) {
        if (Build.VERSION.SDK_INT >= 26) {
            C0150o0.l(view, z2);
        }
    }

    @Deprecated
    public static void setHasTransientState(View view, boolean z2) {
        view.setHasTransientState(z2);
    }

    @Deprecated
    public static void setImportantForAccessibility(View view, int i2) {
        view.setImportantForAccessibility(i2);
    }

    public static void setImportantForAutofill(View view, int i2) {
        if (Build.VERSION.SDK_INT >= 26) {
            C0150o0.m(view, i2);
        }
    }

    public static void setImportantForContentCapture(View view, int i2) {
        if (Build.VERSION.SDK_INT >= 30) {
            C0157s0.e(view, i2);
        }
    }

    public static void setKeyboardNavigationCluster(View view, boolean z2) {
        if (Build.VERSION.SDK_INT >= 26) {
            C0150o0.n(view, z2);
        }
    }

    @Deprecated
    public static void setLabelFor(View view, int i2) {
        view.setLabelFor(i2);
    }

    @Deprecated
    public static void setLayerPaint(View view, Paint paint) {
        view.setLayerPaint(paint);
    }

    @Deprecated
    public static void setLayerType(View view, int i2, Paint paint) {
        view.setLayerType(i2, paint);
    }

    @Deprecated
    public static void setLayoutDirection(View view, int i2) {
        view.setLayoutDirection(i2);
    }

    public static void setNestedScrollingEnabled(View view, boolean z2) {
        C0144l0.t(view, z2);
    }

    public static void setNextClusterForwardId(View view, int i2) {
        if (Build.VERSION.SDK_INT >= 26) {
            C0150o0.o(view, i2);
        }
    }

    public static void setOnApplyWindowInsetsListener(View view, S s2) {
        C0144l0.u(view, s2);
    }

    public static void setOnReceiveContentListener(View view, String[] strArr, T t2) {
        boolean z2;
        if (Build.VERSION.SDK_INT >= 31) {
            C0159t0.setOnReceiveContentListener(view, strArr, t2);
            return;
        }
        if (strArr == null || strArr.length == 0) {
            strArr = null;
        }
        boolean z3 = false;
        if (t2 != null) {
            if (strArr != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            g.checkArgument(z2, "When the listener is set, MIME types must also be set");
        }
        if (strArr != null) {
            int length = strArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                } else if (strArr[i2].startsWith("*")) {
                    z3 = true;
                    break;
                } else {
                    i2++;
                }
            }
            g.checkArgument(!z3, "A MIME type set here must not start with *: " + Arrays.toString(strArr));
        }
        view.setTag(R.id.tag_on_receive_content_mime_types, strArr);
        view.setTag(R.id.tag_on_receive_content_listener, t2);
    }

    @Deprecated
    public static void setOverScrollMode(View view, int i2) {
        view.setOverScrollMode(i2);
    }

    @Deprecated
    public static void setPaddingRelative(View view, int i2, int i3, int i4, int i5) {
        view.setPaddingRelative(i2, i3, i4, i5);
    }

    @Deprecated
    public static void setPivotX(View view, float f2) {
        view.setPivotX(f2);
    }

    @Deprecated
    public static void setPivotY(View view, float f2) {
        view.setPivotY(f2);
    }

    public static void setPointerIcon(View view, W w2) {
        if (Build.VERSION.SDK_INT >= 24) {
            C0148n0.d(view, (PointerIcon) null);
        }
    }

    @Deprecated
    public static void setRotation(View view, float f2) {
        view.setRotation(f2);
    }

    @Deprecated
    public static void setRotationX(View view, float f2) {
        view.setRotationX(f2);
    }

    @Deprecated
    public static void setRotationY(View view, float f2) {
        view.setRotationY(f2);
    }

    @Deprecated
    public static void setSaveFromParentEnabled(View view, boolean z2) {
        view.setSaveFromParentEnabled(z2);
    }

    @Deprecated
    public static void setScaleX(View view, float f2) {
        view.setScaleX(f2);
    }

    @Deprecated
    public static void setScaleY(View view, float f2) {
        view.setScaleY(f2);
    }

    public static void setScreenReaderFocusable(View view, boolean z2) {
        new C0136h0(R.id.tag_screen_reader_focusable, Boolean.class, 0, 28, 0).a(view, Boolean.valueOf(z2));
    }

    public static void setScrollIndicators(View view, int i2) {
        if (Build.VERSION.SDK_INT >= 23) {
            C0146m0.c(view, i2);
        }
    }

    public static void setStateDescription(View view, CharSequence charSequence) {
        new C0136h0(R.id.tag_state_description, CharSequence.class, 64, 30, 2).a(view, charSequence);
    }

    public static void setSystemGestureExclusionRects(View view, List<Rect> list) {
        if (Build.VERSION.SDK_INT >= 29) {
            C0155r0.f(view, list);
        }
    }

    public static void setTooltipText(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            C0150o0.p(view, charSequence);
        }
    }

    public static void setTransitionName(View view, String str) {
        C0144l0.v(view, str);
    }

    @Deprecated
    public static void setTranslationX(View view, float f2) {
        view.setTranslationX(f2);
    }

    @Deprecated
    public static void setTranslationY(View view, float f2) {
        view.setTranslationY(f2);
    }

    public static void setTranslationZ(View view, float f2) {
        C0144l0.w(view, f2);
    }

    public static void setWindowInsetsAnimationCallback(View view, N0.b bVar) {
        if (Build.VERSION.SDK_INT >= 30) {
            U0.setCallback(view, bVar);
            return;
        }
        PathInterpolator pathInterpolator = S0.f1567e;
        Object tag = view.getTag(R.id.tag_on_apply_window_listener);
        if (bVar == null) {
            view.setTag(R.id.tag_window_insets_animation_callback, (Object) null);
            if (tag == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) null);
                return;
            }
            return;
        }
        R0 r02 = new R0(view, bVar);
        view.setTag(R.id.tag_window_insets_animation_callback, r02);
        if (tag == null) {
            view.setOnApplyWindowInsetsListener(r02);
        }
    }

    @Deprecated
    public static void setX(View view, float f2) {
        view.setX(f2);
    }

    @Deprecated
    public static void setY(View view, float f2) {
        view.setY(f2);
    }

    public static void setZ(View view, float f2) {
        C0144l0.x(view, f2);
    }

    public static void stopNestedScroll(View view) {
        C0144l0.z(view);
    }

    public static void updateDragShadow(View view, View.DragShadowBuilder dragShadowBuilder) {
        if (Build.VERSION.SDK_INT >= 24) {
            C0148n0.f(view, dragShadowBuilder);
        }
    }

    @Deprecated
    public static void postInvalidateOnAnimation(View view, int i2, int i3, int i4, int i5) {
        view.postInvalidateOnAnimation(i2, i3, i4, i5);
    }

    public static void stopNestedScroll(View view, int i2) {
        if (view instanceof J) {
            ((J) view).stopNestedScroll(i2);
        } else if (i2 == 0) {
            stopNestedScroll(view);
        }
    }

    public static void setScrollIndicators(View view, int i2, int i3) {
        if (Build.VERSION.SDK_INT >= 23) {
            C0146m0.d(view, i2, i3);
        }
    }
}
