package n;

import Y.n;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.syrstore.buds3prosamsung.R;
import i.m;
import java.lang.reflect.InvocationTargetException;

public class G0 extends ListView {

    /* renamed from: a  reason: collision with root package name */
    public final Rect f5961a = new Rect();

    /* renamed from: b  reason: collision with root package name */
    public int f5962b = 0;

    /* renamed from: c  reason: collision with root package name */
    public int f5963c = 0;

    /* renamed from: d  reason: collision with root package name */
    public int f5964d = 0;

    /* renamed from: e  reason: collision with root package name */
    public int f5965e = 0;

    /* renamed from: f  reason: collision with root package name */
    public int f5966f;

    /* renamed from: g  reason: collision with root package name */
    public D0 f5967g;
    public boolean h;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f5968i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f5969j;

    /* renamed from: k  reason: collision with root package name */
    public n f5970k;

    /* renamed from: l  reason: collision with root package name */
    public F0 f5971l;

    public G0(Context context, boolean z2) {
        super(context, (AttributeSet) null, R.attr.dropDownListViewStyle);
        this.f5968i = z2;
        setCacheColorHint(0);
    }

    public final int a(int i2, int i3) {
        int i4;
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int i5 = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        View view = null;
        int i6 = 0;
        for (int i7 = 0; i7 < count; i7++) {
            int itemViewType = adapter.getItemViewType(i7);
            if (itemViewType != i6) {
                view = null;
                i6 = itemViewType;
            }
            view = adapter.getView(i7, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i8 = layoutParams.height;
            if (i8 > 0) {
                i4 = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
            } else {
                i4 = View.MeasureSpec.makeMeasureSpec(0, 0);
            }
            view.measure(i2, i4);
            view.forceLayout();
            if (i7 > 0) {
                i5 += dividerHeight;
            }
            i5 += view.getMeasuredHeight();
            if (i5 >= i3) {
                return i3;
            }
        }
        return i5;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0022  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0160  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0165  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x017b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b(android.view.MotionEvent r18, int r19) {
        /*
            r17 = this;
            r1 = r17
            r2 = r18
            int r3 = r2.getActionMasked()
            r4 = 0
            r5 = 1
            if (r3 == r5) goto L_0x001a
            r0 = 2
            if (r3 == r0) goto L_0x0018
            r0 = 3
            if (r3 == r0) goto L_0x0015
            r0 = 1
            goto L_0x0146
        L_0x0015:
            r0 = 0
            goto L_0x0146
        L_0x0018:
            r0 = 1
            goto L_0x001b
        L_0x001a:
            r0 = 0
        L_0x001b:
            int r6 = r18.findPointerIndex(r19)
            if (r6 >= 0) goto L_0x0022
            goto L_0x0015
        L_0x0022:
            float r7 = r2.getX(r6)
            int r7 = (int) r7
            float r6 = r2.getY(r6)
            int r6 = (int) r6
            int r8 = r1.pointToPosition(r7, r6)
            r9 = -1
            if (r8 != r9) goto L_0x0036
            r4 = 1
            goto L_0x0146
        L_0x0036:
            int r0 = r1.getFirstVisiblePosition()
            int r0 = r8 - r0
            android.view.View r10 = r1.getChildAt(r0)
            float r7 = (float) r7
            float r6 = (float) r6
            r1.f5969j = r5
            int r0 = android.os.Build.VERSION.SDK_INT
            n.A0.a(r1, r7, r6)
            boolean r11 = r1.isPressed()
            if (r11 != 0) goto L_0x0052
            r1.setPressed(r5)
        L_0x0052:
            r1.layoutChildren()
            int r11 = r1.f5966f
            if (r11 == r9) goto L_0x006f
            int r12 = r1.getFirstVisiblePosition()
            int r11 = r11 - r12
            android.view.View r11 = r1.getChildAt(r11)
            if (r11 == 0) goto L_0x006f
            if (r11 == r10) goto L_0x006f
            boolean r12 = r11.isPressed()
            if (r12 == 0) goto L_0x006f
            r11.setPressed(r4)
        L_0x006f:
            r1.f5966f = r8
            int r11 = r10.getLeft()
            float r11 = (float) r11
            float r11 = r7 - r11
            int r12 = r10.getTop()
            float r12 = (float) r12
            float r12 = r6 - r12
            n.A0.a(r10, r11, r12)
            boolean r11 = r10.isPressed()
            if (r11 != 0) goto L_0x008b
            r10.setPressed(r5)
        L_0x008b:
            android.graphics.drawable.Drawable r11 = r1.getSelector()
            if (r11 == 0) goto L_0x0095
            if (r8 == r9) goto L_0x0095
            r12 = 1
            goto L_0x0096
        L_0x0095:
            r12 = 0
        L_0x0096:
            if (r12 == 0) goto L_0x009b
            r11.setVisible(r4, r4)
        L_0x009b:
            int r13 = r10.getLeft()
            int r14 = r10.getTop()
            int r15 = r10.getRight()
            r16 = 1
            int r5 = r10.getBottom()
            android.graphics.Rect r4 = r1.f5961a
            r4.set(r13, r14, r15, r5)
            int r5 = r4.left
            int r13 = r1.f5962b
            int r5 = r5 - r13
            r4.left = r5
            int r5 = r4.top
            int r13 = r1.f5963c
            int r5 = r5 - r13
            r4.top = r5
            int r5 = r4.right
            int r13 = r1.f5964d
            int r5 = r5 + r13
            r4.right = r5
            int r5 = r4.bottom
            int r13 = r1.f5965e
            int r5 = r5 + r13
            r4.bottom = r5
            r5 = 33
            if (r0 < r5) goto L_0x00d7
            boolean r0 = n.C0.a(r1)
            goto L_0x00e5
        L_0x00d7:
            java.lang.reflect.Field r0 = n.E0.f5954a
            if (r0 == 0) goto L_0x00e4
            boolean r0 = r0.getBoolean(r1)     // Catch:{ IllegalAccessException -> 0x00e0 }
            goto L_0x00e5
        L_0x00e0:
            r0 = move-exception
            r0.printStackTrace()
        L_0x00e4:
            r0 = 0
        L_0x00e5:
            boolean r13 = r10.isEnabled()
            if (r13 == r0) goto L_0x010a
            r0 = r0 ^ 1
            int r13 = android.os.Build.VERSION.SDK_INT
            if (r13 < r5) goto L_0x00f5
            n.C0.b(r1, r0)
            goto L_0x0105
        L_0x00f5:
            java.lang.reflect.Field r5 = n.E0.f5954a
            if (r5 == 0) goto L_0x0105
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch:{ IllegalAccessException -> 0x0101 }
            r5.set(r1, r0)     // Catch:{ IllegalAccessException -> 0x0101 }
            goto L_0x0105
        L_0x0101:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0105:
            if (r8 == r9) goto L_0x010a
            r1.refreshDrawableState()
        L_0x010a:
            if (r12 == 0) goto L_0x0125
            float r0 = r4.exactCenterX()
            float r4 = r4.exactCenterY()
            int r5 = r1.getVisibility()
            if (r5 != 0) goto L_0x011d
            r5 = 1
        L_0x011b:
            r12 = 0
            goto L_0x011f
        L_0x011d:
            r5 = 0
            goto L_0x011b
        L_0x011f:
            r11.setVisible(r5, r12)
            L.c.setHotspot(r11, r0, r4)
        L_0x0125:
            android.graphics.drawable.Drawable r0 = r1.getSelector()
            if (r0 == 0) goto L_0x0130
            if (r8 == r9) goto L_0x0130
            L.c.setHotspot(r0, r7, r6)
        L_0x0130:
            n.D0 r0 = r1.f5967g
            if (r0 == 0) goto L_0x0137
            r12 = 0
            r0.f5949b = r12
        L_0x0137:
            r1.refreshDrawableState()
            r4 = 1
            if (r3 != r4) goto L_0x0144
            long r3 = r1.getItemIdAtPosition(r8)
            r1.performItemClick(r10, r8, r3)
        L_0x0144:
            r0 = 1
            r4 = 0
        L_0x0146:
            if (r0 == 0) goto L_0x014a
            if (r4 == 0) goto L_0x0163
        L_0x014a:
            r12 = 0
            r1.f5969j = r12
            r1.setPressed(r12)
            r1.drawableStateChanged()
            int r3 = r1.f5966f
            int r4 = r1.getFirstVisiblePosition()
            int r3 = r3 - r4
            android.view.View r3 = r1.getChildAt(r3)
            if (r3 == 0) goto L_0x0163
            r3.setPressed(r12)
        L_0x0163:
            if (r0 == 0) goto L_0x017b
            Y.n r3 = r1.f5970k
            if (r3 != 0) goto L_0x0170
            Y.n r3 = new Y.n
            r3.<init>(r1)
            r1.f5970k = r3
        L_0x0170:
            Y.n r3 = r1.f5970k
            boolean r4 = r3.f1903p
            r4 = 1
            r3.f1903p = r4
            r3.onTouch(r1, r2)
            goto L_0x0195
        L_0x017b:
            Y.n r2 = r1.f5970k
            if (r2 == 0) goto L_0x0195
            boolean r3 = r2.f1903p
            if (r3 == 0) goto L_0x0192
            boolean r3 = r2.f1900m
            if (r3 == 0) goto L_0x018b
            r12 = 0
            r2.f1902o = r12
            goto L_0x0193
        L_0x018b:
            r12 = 0
            Y.a r3 = r2.f1889a
            r3.requestStop()
            goto L_0x0193
        L_0x0192:
            r12 = 0
        L_0x0193:
            r2.f1903p = r12
        L_0x0195:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: n.G0.b(android.view.MotionEvent, int):boolean");
    }

    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f5961a;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    public final void drawableStateChanged() {
        if (this.f5971l == null) {
            super.drawableStateChanged();
            D0 d02 = this.f5967g;
            if (d02 != null) {
                d02.f5949b = true;
            }
            Drawable selector = getSelector();
            if (selector != null && this.f5969j && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
    }

    public final boolean hasFocus() {
        if (this.f5968i || super.hasFocus()) {
            return true;
        }
        return false;
    }

    public final boolean hasWindowFocus() {
        if (this.f5968i || super.hasWindowFocus()) {
            return true;
        }
        return false;
    }

    public final boolean isFocused() {
        if (this.f5968i || super.isFocused()) {
            return true;
        }
        return false;
    }

    public final boolean isInTouchMode() {
        if ((!this.f5968i || !this.h) && !super.isInTouchMode()) {
            return false;
        }
        return true;
    }

    public final void onDetachedFromWindow() {
        this.f5971l = null;
        super.onDetachedFromWindow();
    }

    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f5971l == null) {
            F0 f02 = new F0(this);
            this.f5971l = f02;
            f02.post();
        }
        boolean onHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (!(pointToPosition == -1 || pointToPosition == getSelectedItemPosition())) {
                View childAt = getChildAt(pointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    requestFocus();
                    if (i2 < 30 || !B0.f5938d) {
                        setSelectionFromTop(pointToPosition, childAt.getTop() - getTop());
                    } else {
                        try {
                            B0.f5935a.invoke(this, new Object[]{Integer.valueOf(pointToPosition), childAt, Boolean.FALSE, -1, -1});
                            B0.f5936b.invoke(this, new Object[]{Integer.valueOf(pointToPosition)});
                            B0.f5937c.invoke(this, new Object[]{Integer.valueOf(pointToPosition)});
                        } catch (IllegalAccessException e2) {
                            e2.printStackTrace();
                        } catch (InvocationTargetException e3) {
                            e3.printStackTrace();
                        }
                    }
                }
                Drawable selector = getSelector();
                if (selector != null && this.f5969j && isPressed()) {
                    selector.setState(getDrawableState());
                }
            }
            return onHoverEvent;
        }
        setSelection(-1);
        return onHoverEvent;
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f5966f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        F0 f02 = this.f5971l;
        if (f02 != null) {
            f02.cancel();
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z2) {
        this.h = z2;
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [i.m, n.D0] */
    public void setSelector(Drawable drawable) {
        D0 d02;
        if (drawable != null) {
            ? mVar = new m(drawable);
            mVar.f5949b = true;
            d02 = mVar;
        } else {
            d02 = null;
        }
        this.f5967g = d02;
        super.setSelector(d02);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f5962b = rect.left;
        this.f5963c = rect.top;
        this.f5964d = rect.right;
        this.f5965e = rect.bottom;
    }
}
