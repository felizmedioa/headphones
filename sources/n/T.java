package n;

import F0.g;
import S.C0126c0;
import Y1.H;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import com.syrstore.buds3prosamsung.R;

public class T extends Spinner implements C0126c0 {

    /* renamed from: i  reason: collision with root package name */
    public static final int[] f6038i = {16843505};

    /* renamed from: a  reason: collision with root package name */
    public final C0582t f6039a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f6040b;

    /* renamed from: c  reason: collision with root package name */
    public final O f6041c;

    /* renamed from: d  reason: collision with root package name */
    public SpinnerAdapter f6042d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f6043e;

    /* renamed from: f  reason: collision with root package name */
    public final Y f6044f;

    /* renamed from: g  reason: collision with root package name */
    public int f6045g;
    public final Rect h;

    public static class a implements ListAdapter, SpinnerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final SpinnerAdapter f6046a;

        /* renamed from: b  reason: collision with root package name */
        public final ListAdapter f6047b;

        public a(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.f6046a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f6047b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && Build.VERSION.SDK_INT >= 23 && g.x(spinnerAdapter)) {
                Q.a(g.h(spinnerAdapter), theme);
            }
        }

        public final boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f6047b;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        public final int getCount() {
            SpinnerAdapter spinnerAdapter = this.f6046a;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        public final View getDropDownView(int i2, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f6046a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i2, view, viewGroup);
        }

        public final Object getItem(int i2) {
            SpinnerAdapter spinnerAdapter = this.f6046a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i2);
        }

        public final long getItemId(int i2) {
            SpinnerAdapter spinnerAdapter = this.f6046a;
            if (spinnerAdapter == null) {
                return -1;
            }
            return spinnerAdapter.getItemId(i2);
        }

        public final int getItemViewType(int i2) {
            return 0;
        }

        public final View getView(int i2, View view, ViewGroup viewGroup) {
            return getDropDownView(i2, view, viewGroup);
        }

        public final int getViewTypeCount() {
            return 1;
        }

        public final boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f6046a;
            if (spinnerAdapter == null || !spinnerAdapter.hasStableIds()) {
                return false;
            }
            return true;
        }

        public final boolean isEmpty() {
            if (getCount() == 0) {
                return true;
            }
            return false;
        }

        public final boolean isEnabled(int i2) {
            ListAdapter listAdapter = this.f6047b;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i2);
            }
            return true;
        }

        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f6046a;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f6046a;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    public class b extends W0 implements Y {

        /* renamed from: J  reason: collision with root package name */
        public CharSequence f6048J;

        /* renamed from: K  reason: collision with root package name */
        public ListAdapter f6049K;

        /* renamed from: L  reason: collision with root package name */
        public final Rect f6050L = new Rect();

        /* renamed from: M  reason: collision with root package name */
        public int f6051M;

        public b(Context context, AttributeSet attributeSet, int i2) {
            super(context, attributeSet, i2);
            setAnchorView(T.this);
            setModal(true);
            setPromptPosition(0);
            setOnItemClickListener(new U(this));
        }

        public final CharSequence e() {
            return this.f6048J;
        }

        public final void i() {
            int i2;
            int i3;
            G g2 = this.f6067F;
            Drawable background = g2.getBackground();
            T t2 = T.this;
            if (background != null) {
                background.getPadding(t2.h);
                boolean z2 = R1.f6030a;
                int layoutDirection = t2.getLayoutDirection();
                Rect rect = t2.h;
                if (layoutDirection == 1) {
                    i2 = rect.right;
                } else {
                    i2 = -rect.left;
                }
            } else {
                Rect rect2 = t2.h;
                rect2.right = 0;
                rect2.left = 0;
                i2 = 0;
            }
            int paddingLeft = t2.getPaddingLeft();
            int paddingRight = t2.getPaddingRight();
            int width = t2.getWidth();
            int i4 = t2.f6045g;
            if (i4 == -2) {
                int a3 = t2.a((SpinnerAdapter) this.f6049K, g2.getBackground());
                int i5 = t2.getContext().getResources().getDisplayMetrics().widthPixels;
                Rect rect3 = t2.h;
                int i6 = (i5 - rect3.left) - rect3.right;
                if (a3 > i6) {
                    a3 = i6;
                }
                setContentWidth(Math.max(a3, (width - paddingLeft) - paddingRight));
            } else if (i4 == -1) {
                setContentWidth((width - paddingLeft) - paddingRight);
            } else {
                setContentWidth(i4);
            }
            boolean z3 = R1.f6030a;
            if (t2.getLayoutDirection() == 1) {
                i3 = (((width - paddingRight) - this.f6072e) - this.f6051M) + i2;
            } else {
                i3 = paddingLeft + this.f6051M + i2;
            }
            setHorizontalOffset(i3);
        }

        public void setAdapter(ListAdapter listAdapter) {
            super.setAdapter(listAdapter);
            this.f6049K = listAdapter;
        }

        public void setHorizontalOriginalOffset(int i2) {
            this.f6051M = i2;
        }

        public void setPromptText(CharSequence charSequence) {
            this.f6048J = charSequence;
        }

        public void show(int i2, int i3) {
            ViewTreeObserver viewTreeObserver;
            boolean isShowing = this.f6067F.isShowing();
            i();
            setInputMethodMode(2);
            super.show();
            G0 g02 = this.f6070c;
            g02.setChoiceMode(1);
            g02.setTextDirection(i2);
            g02.setTextAlignment(i3);
            T t2 = T.this;
            setSelection(t2.getSelectedItemPosition());
            if (!isShowing && (viewTreeObserver = t2.getViewTreeObserver()) != null) {
                V v2 = new V(this);
                viewTreeObserver.addOnGlobalLayoutListener(v2);
                setOnDismissListener(new W(this, v2));
            }
        }
    }

    public T(Context context) {
        this(context, (AttributeSet) null);
    }

    public final int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i2 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int max = Math.max(0, getSelectedItemPosition());
        int min = Math.min(spinnerAdapter.getCount(), max + 15);
        View view = null;
        int i3 = 0;
        for (int max2 = Math.max(0, max - (15 - (min - max))); max2 < min; max2++) {
            int itemViewType = spinnerAdapter.getItemViewType(max2);
            if (itemViewType != i2) {
                view = null;
                i2 = itemViewType;
            }
            view = spinnerAdapter.getView(max2, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i3 = Math.max(i3, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return i3;
        }
        Rect rect = this.h;
        drawable.getPadding(rect);
        return rect.left + rect.right + i3;
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0582t tVar = this.f6039a;
        if (tVar != null) {
            tVar.a();
        }
    }

    public int getDropDownHorizontalOffset() {
        Y y2 = this.f6044f;
        if (y2 != null) {
            return y2.b();
        }
        return super.getDropDownHorizontalOffset();
    }

    public int getDropDownVerticalOffset() {
        Y y2 = this.f6044f;
        if (y2 != null) {
            return y2.c();
        }
        return super.getDropDownVerticalOffset();
    }

    public int getDropDownWidth() {
        if (this.f6044f != null) {
            return this.f6045g;
        }
        return super.getDropDownWidth();
    }

    public final Y getInternalPopup() {
        return this.f6044f;
    }

    public Drawable getPopupBackground() {
        Y y2 = this.f6044f;
        if (y2 != null) {
            return y2.d();
        }
        return super.getPopupBackground();
    }

    public Context getPopupContext() {
        return this.f6040b;
    }

    public CharSequence getPrompt() {
        Y y2 = this.f6044f;
        if (y2 != null) {
            return y2.e();
        }
        return super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0582t tVar = this.f6039a;
        if (tVar != null) {
            return tVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0582t tVar = this.f6039a;
        if (tVar != null) {
            return tVar.c();
        }
        return null;
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Y y2 = this.f6044f;
        if (y2 != null && y2.a()) {
            y2.dismiss();
        }
    }

    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.f6044f != null && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i2)), getMeasuredHeight());
        }
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        X x2 = (X) parcelable;
        super.onRestoreInstanceState(x2.getSuperState());
        if (x2.f6093a && (viewTreeObserver = getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new P(this));
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.View$BaseSavedState, android.os.Parcelable, n.X] */
    public final Parcelable onSaveInstanceState() {
        boolean z2;
        ? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        Y y2 = this.f6044f;
        if (y2 == null || !y2.a()) {
            z2 = false;
        } else {
            z2 = true;
        }
        baseSavedState.f6093a = z2;
        return baseSavedState;
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        O o2 = this.f6041c;
        if (o2 == null || !o2.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public final boolean performClick() {
        Y y2 = this.f6044f;
        if (y2 == null) {
            return super.performClick();
        }
        if (y2.a()) {
            return true;
        }
        this.f6044f.show(getTextDirection(), getTextAlignment());
        return true;
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0582t tVar = this.f6039a;
        if (tVar != null) {
            tVar.e();
        }
    }

    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        C0582t tVar = this.f6039a;
        if (tVar != null) {
            tVar.f(i2);
        }
    }

    public void setDropDownHorizontalOffset(int i2) {
        Y y2 = this.f6044f;
        if (y2 != null) {
            y2.setHorizontalOriginalOffset(i2);
            y2.setHorizontalOffset(i2);
            return;
        }
        super.setDropDownHorizontalOffset(i2);
    }

    public void setDropDownVerticalOffset(int i2) {
        Y y2 = this.f6044f;
        if (y2 != null) {
            y2.setVerticalOffset(i2);
        } else {
            super.setDropDownVerticalOffset(i2);
        }
    }

    public void setDropDownWidth(int i2) {
        if (this.f6044f != null) {
            this.f6045g = i2;
        } else {
            super.setDropDownWidth(i2);
        }
    }

    public void setPopupBackgroundDrawable(Drawable drawable) {
        Y y2 = this.f6044f;
        if (y2 != null) {
            y2.setBackgroundDrawable(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    public void setPopupBackgroundResource(int i2) {
        setPopupBackgroundDrawable(H.q(getPopupContext(), i2));
    }

    public void setPrompt(CharSequence charSequence) {
        Y y2 = this.f6044f;
        if (y2 != null) {
            y2.setPromptText(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0582t tVar = this.f6039a;
        if (tVar != null) {
            tVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0582t tVar = this.f6039a;
        if (tVar != null) {
            tVar.i(mode);
        }
    }

    public T(Context context, int i2) {
        this(context, (AttributeSet) null, R.attr.spinnerStyle, i2);
    }

    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f6043e) {
            this.f6042d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        Y y2 = this.f6044f;
        if (y2 != null) {
            Context context = this.f6040b;
            if (context == null) {
                context = getContext();
            }
            y2.setAdapter(new a(spinnerAdapter, context.getTheme()));
        }
    }

    public T(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.spinnerStyle);
    }

    public T(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, -1);
    }

    public T(Context context, AttributeSet attributeSet, int i2, int i3) {
        this(context, attributeSet, i2, i3, (Resources.Theme) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0065, code lost:
        if (r14 != null) goto L_0x0056;
     */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x006a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public T(android.content.Context r10, android.util.AttributeSet r11, int r12, int r13, android.content.res.Resources.Theme r14) {
        /*
            r9 = this;
            r9.<init>(r10, r11, r12)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r9.h = r0
            android.content.Context r0 = r9.getContext()
            n.w1.checkAppCompatTheme(r9, r0)
            int[] r0 = f.C0412a.f5176w
            r1 = 0
            n.A1 r2 = n.A1.e(r10, r11, r0, r12, r1)
            n.t r3 = new n.t
            r3.<init>(r9)
            r9.f6039a = r3
            android.content.res.TypedArray r3 = r2.f5931b
            if (r14 == 0) goto L_0x002b
            l.d r4 = new l.d
            r4.<init>((android.content.Context) r10, (android.content.res.Resources.Theme) r14)
            r9.f6040b = r4
            goto L_0x003c
        L_0x002b:
            r14 = 4
            int r14 = r3.getResourceId(r14, r1)
            if (r14 == 0) goto L_0x003a
            l.d r4 = new l.d
            r4.<init>((android.content.Context) r10, (int) r14)
            r9.f6040b = r4
            goto L_0x003c
        L_0x003a:
            r9.f6040b = r10
        L_0x003c:
            r14 = -1
            r4 = 0
            if (r13 != r14) goto L_0x006e
            int[] r14 = f6038i     // Catch:{ Exception -> 0x005c, all -> 0x005a }
            android.content.res.TypedArray r14 = r10.obtainStyledAttributes(r11, r14, r12, r1)     // Catch:{ Exception -> 0x005c, all -> 0x005a }
            boolean r5 = r14.hasValue(r1)     // Catch:{ Exception -> 0x0054 }
            if (r5 == 0) goto L_0x0056
            int r13 = r14.getInt(r1, r1)     // Catch:{ Exception -> 0x0054 }
            goto L_0x0056
        L_0x0051:
            r10 = move-exception
            r4 = r14
            goto L_0x0068
        L_0x0054:
            r5 = move-exception
            goto L_0x005e
        L_0x0056:
            r14.recycle()
            goto L_0x006e
        L_0x005a:
            r10 = move-exception
            goto L_0x0068
        L_0x005c:
            r5 = move-exception
            r14 = r4
        L_0x005e:
            java.lang.String r6 = "AppCompatSpinner"
            java.lang.String r7 = "Could not read android:spinnerMode"
            android.util.Log.i(r6, r7, r5)     // Catch:{ all -> 0x0051 }
            if (r14 == 0) goto L_0x006e
            goto L_0x0056
        L_0x0068:
            if (r4 == 0) goto L_0x006d
            r4.recycle()
        L_0x006d:
            throw r10
        L_0x006e:
            r14 = 2
            r5 = 1
            if (r13 == 0) goto L_0x00a7
            if (r13 == r5) goto L_0x0075
            goto L_0x00b5
        L_0x0075:
            n.T$b r13 = new n.T$b
            android.content.Context r6 = r9.f6040b
            r13.<init>(r6, r11, r12)
            android.content.Context r6 = r9.f6040b
            n.A1 r0 = n.A1.e(r6, r11, r0, r12, r1)
            r6 = 3
            r7 = -2
            android.content.res.TypedArray r8 = r0.f5931b
            int r6 = r8.getLayoutDimension(r6, r7)
            r9.f6045g = r6
            android.graphics.drawable.Drawable r6 = r0.b(r5)
            r13.setBackgroundDrawable(r6)
            java.lang.String r14 = r3.getString(r14)
            r13.setPromptText(r14)
            r0.recycle()
            r9.f6044f = r13
            n.O r14 = new n.O
            r14.<init>(r9, r9, r13)
            r9.f6041c = r14
            goto L_0x00b5
        L_0x00a7:
            n.S r13 = new n.S
            r13.<init>(r9)
            r9.f6044f = r13
            java.lang.String r14 = r3.getString(r14)
            r13.setPromptText(r14)
        L_0x00b5:
            java.lang.CharSequence[] r13 = r3.getTextArray(r1)
            if (r13 == 0) goto L_0x00cc
            android.widget.ArrayAdapter r14 = new android.widget.ArrayAdapter
            r0 = 17367048(0x1090008, float:2.5162948E-38)
            r14.<init>(r10, r0, r13)
            r10 = 2131427442(0x7f0b0072, float:1.84765E38)
            r14.setDropDownViewResource(r10)
            r9.setAdapter((android.widget.SpinnerAdapter) r14)
        L_0x00cc:
            r2.recycle()
            r9.f6043e = r5
            android.widget.SpinnerAdapter r10 = r9.f6042d
            if (r10 == 0) goto L_0x00da
            r9.setAdapter((android.widget.SpinnerAdapter) r10)
            r9.f6042d = r4
        L_0x00da:
            n.t r10 = r9.f6039a
            r10.d(r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n.T.<init>(android.content.Context, android.util.AttributeSet, int, int, android.content.res.Resources$Theme):void");
    }
}
