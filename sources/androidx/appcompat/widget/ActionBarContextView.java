package androidx.appcompat.widget;

import S.C0167x0;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.a;
import com.syrstore.buds3prosamsung.R;
import f.C0412a;
import l.C0497b;
import m.C0508B;
import m.l;
import n.A1;
import n.C0533c;
import n.C0545g;
import n.R1;

public class ActionBarContextView extends C0533c {

    /* renamed from: i  reason: collision with root package name */
    public CharSequence f2320i;

    /* renamed from: j  reason: collision with root package name */
    public CharSequence f2321j;

    /* renamed from: k  reason: collision with root package name */
    public View f2322k;

    /* renamed from: l  reason: collision with root package name */
    public View f2323l;

    /* renamed from: m  reason: collision with root package name */
    public View f2324m;

    /* renamed from: n  reason: collision with root package name */
    public LinearLayout f2325n;

    /* renamed from: o  reason: collision with root package name */
    public TextView f2326o;

    /* renamed from: p  reason: collision with root package name */
    public TextView f2327p;

    /* renamed from: q  reason: collision with root package name */
    public final int f2328q;

    /* renamed from: r  reason: collision with root package name */
    public final int f2329r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f2330s;

    /* renamed from: t  reason: collision with root package name */
    public final int f2331t;

    public ActionBarContextView(Context context) {
        this(context, (AttributeSet) null);
    }

    public /* bridge */ /* synthetic */ void animateToVisibility(int i2) {
        super.animateToVisibility(i2);
    }

    public void closeMode() {
        if (this.f2322k == null) {
            killMode();
        }
    }

    public /* bridge */ /* synthetic */ void dismissPopupMenus() {
        super.dismissPopupMenus();
    }

    public final void f() {
        int i2;
        if (this.f2325n == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f2325n = linearLayout;
            this.f2326o = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f2327p = (TextView) this.f2325n.findViewById(R.id.action_bar_subtitle);
            int i3 = this.f2328q;
            if (i3 != 0) {
                this.f2326o.setTextAppearance(getContext(), i3);
            }
            int i4 = this.f2329r;
            if (i4 != 0) {
                this.f2327p.setTextAppearance(getContext(), i4);
            }
        }
        this.f2326o.setText(this.f2320i);
        this.f2327p.setText(this.f2321j);
        boolean isEmpty = TextUtils.isEmpty(this.f2320i);
        boolean isEmpty2 = TextUtils.isEmpty(this.f2321j);
        TextView textView = this.f2327p;
        int i5 = 8;
        if (!isEmpty2) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        textView.setVisibility(i2);
        LinearLayout linearLayout2 = this.f2325n;
        if (!isEmpty || !isEmpty2) {
            i5 = 0;
        }
        linearLayout2.setVisibility(i5);
        if (this.f2325n.getParent() == null) {
            addView(this.f2325n);
        }
    }

    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        if (this.f6124f != null) {
            return this.f6119a.f6104b;
        }
        return getVisibility();
    }

    public int getContentHeight() {
        return this.f6123e;
    }

    public CharSequence getSubtitle() {
        return this.f2321j;
    }

    public CharSequence getTitle() {
        return this.f2320i;
    }

    public void initForMode(C0497b bVar) {
        View view = this.f2322k;
        if (view == null) {
            View inflate = LayoutInflater.from(getContext()).inflate(this.f2331t, this, false);
            this.f2322k = inflate;
            addView(inflate);
        } else if (view.getParent() == null) {
            addView(this.f2322k);
        }
        View findViewById = this.f2322k.findViewById(R.id.action_mode_close_button);
        this.f2323l = findViewById;
        findViewById.setOnClickListener(new C0545g(bVar));
        l c3 = bVar.c();
        a aVar = this.f6122d;
        if (aVar != null) {
            aVar.i();
            a.C0006a aVar2 = aVar.f2556y;
            if (aVar2 != null) {
                aVar2.dismiss();
            }
        }
        a aVar3 = new a(getContext());
        this.f6122d = aVar3;
        aVar3.setReserveOverflow(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        c3.addMenuPresenter(this.f6122d, this.f6120b);
        a aVar4 = this.f6122d;
        C0508B b3 = aVar4.h;
        if (b3 == null) {
            C0508B b4 = (C0508B) aVar4.f5742d.inflate(aVar4.f5744f, this, false);
            aVar4.h = b4;
            b4.initialize(aVar4.f5741c);
            aVar4.updateMenuView(true);
        }
        C0508B b5 = aVar4.h;
        if (b3 != b5) {
            ((ActionMenuView) b5).setPresenter(aVar4);
        }
        ActionMenuView actionMenuView = (ActionMenuView) b5;
        this.f6121c = actionMenuView;
        actionMenuView.setBackground((Drawable) null);
        addView(this.f6121c, layoutParams);
    }

    public void killMode() {
        removeAllViews();
        this.f2324m = null;
        this.f6121c = null;
        this.f6122d = null;
        View view = this.f2323l;
        if (view != null) {
            view.setOnClickListener((View.OnClickListener) null);
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a aVar = this.f6122d;
        if (aVar != null) {
            aVar.i();
            a.C0006a aVar2 = this.f6122d.f2556y;
            if (aVar2 != null) {
                aVar2.dismiss();
            }
        }
    }

    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        boolean z3;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z4 = R1.f6030a;
        if (getLayoutDirection() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            i6 = (i4 - i2) - getPaddingRight();
        } else {
            i6 = getPaddingLeft();
        }
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i5 - i3) - getPaddingTop()) - getPaddingBottom();
        View view = this.f2322k;
        if (!(view == null || view.getVisibility() == 8)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f2322k.getLayoutParams();
            if (z3) {
                i8 = marginLayoutParams.rightMargin;
            } else {
                i8 = marginLayoutParams.leftMargin;
            }
            if (z3) {
                i9 = marginLayoutParams.leftMargin;
            } else {
                i9 = marginLayoutParams.rightMargin;
            }
            if (z3) {
                i10 = i6 - i8;
            } else {
                i10 = i6 + i8;
            }
            int d3 = C0533c.d(this.f2322k, i10, paddingTop, paddingTop2, z3) + i10;
            if (z3) {
                i11 = d3 - i9;
            } else {
                i11 = d3 + i9;
            }
            i6 = i11;
        }
        LinearLayout linearLayout = this.f2325n;
        if (!(linearLayout == null || this.f2324m != null || linearLayout.getVisibility() == 8)) {
            i6 += C0533c.d(this.f2325n, i6, paddingTop, paddingTop2, z3);
        }
        View view2 = this.f2324m;
        if (view2 != null) {
            C0533c.d(view2, i6, paddingTop, paddingTop2, z3);
        }
        if (z3) {
            i7 = getPaddingLeft();
        } else {
            i7 = (i4 - i2) - getPaddingRight();
        }
        ActionMenuView actionMenuView = this.f6121c;
        if (actionMenuView != null) {
            C0533c.d(actionMenuView, i7, paddingTop, paddingTop2, !z3);
        }
    }

    public final void onMeasure(int i2, int i3) {
        int i4;
        boolean z2;
        int i5;
        int i6 = 1073741824;
        if (View.MeasureSpec.getMode(i2) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        } else if (View.MeasureSpec.getMode(i3) != 0) {
            int size = View.MeasureSpec.getSize(i2);
            int i7 = this.f6123e;
            if (i7 <= 0) {
                i7 = View.MeasureSpec.getSize(i3);
            }
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
            int i8 = i7 - paddingBottom;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE);
            View view = this.f2322k;
            if (view != null) {
                int c3 = C0533c.c(view, paddingLeft, makeMeasureSpec);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f2322k.getLayoutParams();
                paddingLeft = c3 - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
            }
            ActionMenuView actionMenuView = this.f6121c;
            if (actionMenuView != null && actionMenuView.getParent() == this) {
                paddingLeft = C0533c.c(this.f6121c, paddingLeft, makeMeasureSpec);
            }
            LinearLayout linearLayout = this.f2325n;
            if (linearLayout != null && this.f2324m == null) {
                if (this.f2330s) {
                    this.f2325n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                    int measuredWidth = this.f2325n.getMeasuredWidth();
                    if (measuredWidth <= paddingLeft) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        paddingLeft -= measuredWidth;
                    }
                    LinearLayout linearLayout2 = this.f2325n;
                    if (z2) {
                        i5 = 0;
                    } else {
                        i5 = 8;
                    }
                    linearLayout2.setVisibility(i5);
                } else {
                    paddingLeft = C0533c.c(linearLayout, paddingLeft, makeMeasureSpec);
                }
            }
            View view2 = this.f2324m;
            if (view2 != null) {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                int i9 = layoutParams.width;
                if (i9 != -2) {
                    i4 = 1073741824;
                } else {
                    i4 = Integer.MIN_VALUE;
                }
                if (i9 >= 0) {
                    paddingLeft = Math.min(i9, paddingLeft);
                }
                int i10 = layoutParams.height;
                if (i10 == -2) {
                    i6 = Integer.MIN_VALUE;
                }
                if (i10 >= 0) {
                    i8 = Math.min(i10, i8);
                }
                this.f2324m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i4), View.MeasureSpec.makeMeasureSpec(i8, i6));
            }
            if (this.f6123e <= 0) {
                int childCount = getChildCount();
                int i11 = 0;
                for (int i12 = 0; i12 < childCount; i12++) {
                    int measuredHeight = getChildAt(i12).getMeasuredHeight() + paddingBottom;
                    if (measuredHeight > i11) {
                        i11 = measuredHeight;
                    }
                }
                setMeasuredDimension(size, i11);
                return;
            }
            setMeasuredDimension(size, i7);
        } else {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
    }

    public /* bridge */ /* synthetic */ void postShowOverflowMenu() {
        super.postShowOverflowMenu();
    }

    public void setContentHeight(int i2) {
        this.f6123e = i2;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f2324m;
        if (view2 != null) {
            removeView(view2);
        }
        this.f2324m = view;
        if (!(view == null || (linearLayout = this.f2325n) == null)) {
            removeView(linearLayout);
            this.f2325n = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f2321j = charSequence;
        f();
    }

    public void setTitle(CharSequence charSequence) {
        this.f2320i = charSequence;
        f();
        C0167x0.setAccessibilityPaneTitle(this, charSequence);
    }

    public void setTitleOptional(boolean z2) {
        if (z2 != this.f2330s) {
            requestLayout();
        }
        this.f2330s = z2;
    }

    public /* bridge */ /* synthetic */ void setVisibility(int i2) {
        super.setVisibility(i2);
    }

    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.actionModeStyle);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0412a.f5158d, i2, 0);
        A1 a12 = new A1(context, obtainStyledAttributes);
        setBackground(a12.b(0));
        this.f2328q = obtainStyledAttributes.getResourceId(5, 0);
        this.f2329r = obtainStyledAttributes.getResourceId(4, 0);
        this.f6123e = obtainStyledAttributes.getLayoutDimension(3, 0);
        this.f2331t = obtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        a12.recycle();
    }
}
