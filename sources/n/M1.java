package n;

import S.B0;
import S.C0167x0;
import S.C0171z0;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import com.syrstore.buds3prosamsung.R;
import java.lang.reflect.Method;

public final class M1 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* renamed from: k  reason: collision with root package name */
    public static M1 f5999k;

    /* renamed from: l  reason: collision with root package name */
    public static M1 f6000l;

    /* renamed from: a  reason: collision with root package name */
    public final View f6001a;

    /* renamed from: b  reason: collision with root package name */
    public final CharSequence f6002b;

    /* renamed from: c  reason: collision with root package name */
    public final int f6003c;

    /* renamed from: d  reason: collision with root package name */
    public final L1 f6004d = new L1(this, 0);

    /* renamed from: e  reason: collision with root package name */
    public final L1 f6005e = new L1(this, 1);

    /* renamed from: f  reason: collision with root package name */
    public int f6006f;

    /* renamed from: g  reason: collision with root package name */
    public int f6007g;
    public N1 h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f6008i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f6009j;

    public M1(View view, CharSequence charSequence) {
        int i2;
        this.f6001a = view;
        this.f6002b = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = B0.f1526a;
        if (Build.VERSION.SDK_INT >= 28) {
            i2 = C0171z0.a(viewConfiguration);
        } else {
            i2 = viewConfiguration.getScaledTouchSlop() / 2;
        }
        this.f6003c = i2;
        this.f6009j = true;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void b(M1 m12) {
        M1 m13 = f5999k;
        if (m13 != null) {
            m13.f6001a.removeCallbacks(m13.f6004d);
        }
        f5999k = m12;
        if (m12 != null) {
            m12.f6001a.postDelayed(m12.f6004d, (long) ViewConfiguration.getLongPressTimeout());
        }
    }

    public static void setTooltipText(View view, CharSequence charSequence) {
        M1 m12 = f5999k;
        if (m12 != null && m12.f6001a == view) {
            b((M1) null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            M1 m13 = f6000l;
            if (m13 != null && m13.f6001a == view) {
                m13.a();
            }
            view.setOnLongClickListener((View.OnLongClickListener) null);
            view.setLongClickable(false);
            view.setOnHoverListener((View.OnHoverListener) null);
            return;
        }
        new M1(view, charSequence);
    }

    public final void a() {
        M1 m12 = f6000l;
        View view = this.f6001a;
        if (m12 == this) {
            f6000l = null;
            N1 n12 = this.h;
            if (n12 != null) {
                View view2 = (View) n12.f6017b;
                if (view2.getParent() != null) {
                    ((WindowManager) ((Context) n12.f6016a).getSystemService("window")).removeView(view2);
                }
                this.h = null;
                this.f6009j = true;
                view.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f5999k == this) {
            b((M1) null);
        }
        view.removeCallbacks(this.f6005e);
    }

    public final void c(boolean z2) {
        int i2;
        int i3;
        int i4;
        long j2;
        long longPressTimeout;
        long j3;
        int i5;
        int i6;
        char c3;
        int i7;
        int i8;
        View view = this.f6001a;
        if (view.isAttachedToWindow()) {
            b((M1) null);
            M1 m12 = f6000l;
            if (m12 != null) {
                m12.a();
            }
            f6000l = this;
            this.f6008i = z2;
            N1 n12 = new N1(view.getContext());
            this.h = n12;
            int i9 = this.f6006f;
            int i10 = this.f6007g;
            boolean z3 = this.f6008i;
            View view2 = (View) n12.f6017b;
            ViewParent parent = view2.getParent();
            Context context = (Context) n12.f6016a;
            if (!(parent == null || view2.getParent() == null)) {
                ((WindowManager) context.getSystemService("window")).removeView(view2);
            }
            ((TextView) n12.f6018c).setText(this.f6002b);
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) n12.f6019d;
            layoutParams.token = view.getApplicationWindowToken();
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
            if (view.getWidth() < dimensionPixelOffset) {
                i9 = view.getWidth() / 2;
            }
            if (view.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
                i2 = i10 + dimensionPixelOffset2;
                i3 = i10 - dimensionPixelOffset2;
            } else {
                i2 = view.getHeight();
                i3 = 0;
            }
            layoutParams.gravity = 49;
            Resources resources = context.getResources();
            if (z3) {
                i4 = R.dimen.tooltip_y_offset_touch;
            } else {
                i4 = R.dimen.tooltip_y_offset_non_touch;
            }
            int dimensionPixelOffset3 = resources.getDimensionPixelOffset(i4);
            View rootView = view.getRootView();
            ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
            if (!(layoutParams2 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams2).type != 2) {
                Context context2 = view.getContext();
                while (true) {
                    if (!(context2 instanceof ContextWrapper)) {
                        break;
                    } else if (context2 instanceof Activity) {
                        rootView = ((Activity) context2).getWindow().getDecorView();
                        break;
                    } else {
                        context2 = ((ContextWrapper) context2).getBaseContext();
                    }
                }
            }
            if (rootView == null) {
                Log.e("TooltipPopup", "Cannot find app view");
            } else {
                Rect rect = (Rect) n12.f6020e;
                rootView.getWindowVisibleDisplayFrame(rect);
                if (rect.left >= 0 || rect.top >= 0) {
                    i6 = i9;
                    i5 = i3;
                    i7 = 0;
                    c3 = 1;
                } else {
                    Resources resources2 = context.getResources();
                    c3 = 1;
                    i6 = i9;
                    i5 = i3;
                    int identifier = resources2.getIdentifier("status_bar_height", "dimen", "android");
                    if (identifier != 0) {
                        i8 = resources2.getDimensionPixelSize(identifier);
                    } else {
                        i8 = 0;
                    }
                    DisplayMetrics displayMetrics = resources2.getDisplayMetrics();
                    i7 = 0;
                    rect.set(0, i8, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                int[] iArr = (int[]) n12.f6022g;
                rootView.getLocationOnScreen(iArr);
                int[] iArr2 = (int[]) n12.f6021f;
                view.getLocationOnScreen(iArr2);
                int i11 = iArr2[i7] - iArr[i7];
                iArr2[i7] = i11;
                iArr2[c3] = iArr2[c3] - iArr[c3];
                layoutParams.x = (i11 + i6) - (rootView.getWidth() / 2);
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, i7);
                view2.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredHeight = view2.getMeasuredHeight();
                int i12 = iArr2[c3];
                int i13 = ((i12 + i5) - dimensionPixelOffset3) - measuredHeight;
                int i14 = i12 + i2 + dimensionPixelOffset3;
                if (z3) {
                    if (i13 >= 0) {
                        layoutParams.y = i13;
                    } else {
                        layoutParams.y = i14;
                    }
                } else if (measuredHeight + i14 <= rect.height()) {
                    layoutParams.y = i14;
                } else {
                    layoutParams.y = i13;
                }
            }
            ((WindowManager) context.getSystemService("window")).addView(view2, layoutParams);
            view.addOnAttachStateChangeListener(this);
            if (this.f6008i) {
                j2 = 2500;
            } else {
                Method method = C0167x0.f1675a;
                if ((view.getWindowSystemUiVisibility() & 1) == 1) {
                    longPressTimeout = (long) ViewConfiguration.getLongPressTimeout();
                    j3 = 3000;
                } else {
                    longPressTimeout = (long) ViewConfiguration.getLongPressTimeout();
                    j3 = 15000;
                }
                j2 = j3 - longPressTimeout;
            }
            L1 l12 = this.f6005e;
            view.removeCallbacks(l12);
            view.postDelayed(l12, j2);
        }
    }

    public final boolean onHover(View view, MotionEvent motionEvent) {
        int i2;
        if (this.h == null || !this.f6008i) {
            View view2 = this.f6001a;
            AccessibilityManager accessibilityManager = (AccessibilityManager) view2.getContext().getSystemService("accessibility");
            if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                if (action != 7) {
                    if (action == 10) {
                        this.f6009j = true;
                        a();
                        return false;
                    }
                } else if (view2.isEnabled() && this.h == null) {
                    int x2 = (int) motionEvent.getX();
                    int y2 = (int) motionEvent.getY();
                    if (this.f6009j || Math.abs(x2 - this.f6006f) > (i2 = this.f6003c) || Math.abs(y2 - this.f6007g) > i2) {
                        this.f6006f = x2;
                        this.f6007g = y2;
                        this.f6009j = false;
                        b(this);
                    }
                }
            }
        }
        return false;
    }

    public final boolean onLongClick(View view) {
        this.f6006f = view.getWidth() / 2;
        this.f6007g = view.getHeight() / 2;
        c(true);
        return true;
    }

    public void onViewDetachedFromWindow(View view) {
        a();
    }

    public void onViewAttachedToWindow(View view) {
    }
}
