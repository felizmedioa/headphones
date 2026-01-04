package n;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import com.syrstore.buds3prosamsung.R;
import f.C0412a;
import java.lang.reflect.Method;
import m.D;

public class W0 implements D {

    /* renamed from: G  reason: collision with root package name */
    public static final Method f6059G;

    /* renamed from: H  reason: collision with root package name */
    public static final Method f6060H;

    /* renamed from: I  reason: collision with root package name */
    public static final Method f6061I;

    /* renamed from: A  reason: collision with root package name */
    public N0 f6062A;

    /* renamed from: B  reason: collision with root package name */
    public final Handler f6063B;

    /* renamed from: C  reason: collision with root package name */
    public final Rect f6064C;

    /* renamed from: D  reason: collision with root package name */
    public Rect f6065D;

    /* renamed from: E  reason: collision with root package name */
    public boolean f6066E;

    /* renamed from: F  reason: collision with root package name */
    public final G f6067F;

    /* renamed from: a  reason: collision with root package name */
    public final Context f6068a;

    /* renamed from: b  reason: collision with root package name */
    public ListAdapter f6069b;

    /* renamed from: c  reason: collision with root package name */
    public G0 f6070c;

    /* renamed from: d  reason: collision with root package name */
    public int f6071d;

    /* renamed from: e  reason: collision with root package name */
    public int f6072e;

    /* renamed from: f  reason: collision with root package name */
    public int f6073f;

    /* renamed from: g  reason: collision with root package name */
    public int f6074g;
    public int h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f6075i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f6076j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f6077k;

    /* renamed from: l  reason: collision with root package name */
    public int f6078l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f6079m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f6080n;

    /* renamed from: o  reason: collision with root package name */
    public final int f6081o;

    /* renamed from: p  reason: collision with root package name */
    public View f6082p;

    /* renamed from: q  reason: collision with root package name */
    public int f6083q;

    /* renamed from: r  reason: collision with root package name */
    public S0 f6084r;

    /* renamed from: s  reason: collision with root package name */
    public View f6085s;

    /* renamed from: t  reason: collision with root package name */
    public Drawable f6086t;

    /* renamed from: u  reason: collision with root package name */
    public AdapterView.OnItemClickListener f6087u;

    /* renamed from: v  reason: collision with root package name */
    public AdapterView.OnItemSelectedListener f6088v;

    /* renamed from: w  reason: collision with root package name */
    public final V0 f6089w;

    /* renamed from: x  reason: collision with root package name */
    public final U0 f6090x;

    /* renamed from: y  reason: collision with root package name */
    public final T0 f6091y;

    /* renamed from: z  reason: collision with root package name */
    public final R0 f6092z;

    static {
        int i2 = Build.VERSION.SDK_INT;
        Class cls = Boolean.TYPE;
        Class<PopupWindow> cls2 = PopupWindow.class;
        if (i2 <= 28) {
            try {
                f6059G = cls2.getDeclaredMethod("setClipToScreenEnabled", new Class[]{cls});
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f6061I = cls2.getDeclaredMethod("setEpicenterBounds", new Class[]{Rect.class});
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                f6060H = cls2.getDeclaredMethod("getMaxAvailableHeight", new Class[]{View.class, Integer.TYPE, cls});
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public W0(Context context) {
        this(context, (AttributeSet) null, R.attr.listPopupWindowStyle);
    }

    public final boolean a() {
        return this.f6067F.isShowing();
    }

    public final int b() {
        return this.f6073f;
    }

    public final int c() {
        if (!this.f6075i) {
            return 0;
        }
        return this.f6074g;
    }

    public void clearListSelection() {
        G0 g02 = this.f6070c;
        if (g02 != null) {
            g02.setListSelectionHidden(true);
            g02.requestLayout();
        }
    }

    public final Drawable d() {
        return this.f6067F.getBackground();
    }

    public void dismiss() {
        G g2 = this.f6067F;
        g2.dismiss();
        View view = this.f6082p;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f6082p);
            }
        }
        g2.setContentView((View) null);
        this.f6070c = null;
        this.f6063B.removeCallbacks(this.f6089w);
    }

    public final G0 f() {
        return this.f6070c;
    }

    public G0 g(Context context, boolean z2) {
        return new G0(context, z2);
    }

    public void postShow() {
        this.f6063B.post(this.f6062A);
    }

    public void setAdapter(ListAdapter listAdapter) {
        S0 s02 = this.f6084r;
        if (s02 == null) {
            this.f6084r = new S0(this);
        } else {
            ListAdapter listAdapter2 = this.f6069b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(s02);
            }
        }
        this.f6069b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f6084r);
        }
        G0 g02 = this.f6070c;
        if (g02 != null) {
            g02.setAdapter(this.f6069b);
        }
    }

    public void setAnchorView(View view) {
        this.f6085s = view;
    }

    public void setAnimationStyle(int i2) {
        this.f6067F.setAnimationStyle(i2);
    }

    public void setBackgroundDrawable(Drawable drawable) {
        this.f6067F.setBackgroundDrawable(drawable);
    }

    public void setContentWidth(int i2) {
        Drawable background = this.f6067F.getBackground();
        if (background != null) {
            Rect rect = this.f6064C;
            background.getPadding(rect);
            this.f6072e = rect.left + rect.right + i2;
            return;
        }
        setWidth(i2);
    }

    public void setDropDownAlwaysVisible(boolean z2) {
        this.f6079m = z2;
    }

    public void setDropDownGravity(int i2) {
        this.f6078l = i2;
    }

    public void setEpicenterBounds(Rect rect) {
        Rect rect2;
        if (rect != null) {
            rect2 = new Rect(rect);
        } else {
            rect2 = null;
        }
        this.f6065D = rect2;
    }

    public void setForceIgnoreOutsideTouch(boolean z2) {
        this.f6080n = z2;
    }

    public void setHeight(int i2) {
        if (i2 >= 0 || -2 == i2 || -1 == i2) {
            this.f6071d = i2;
            return;
        }
        throw new IllegalArgumentException("Invalid height. Must be a positive value, MATCH_PARENT, or WRAP_CONTENT.");
    }

    public void setHorizontalOffset(int i2) {
        this.f6073f = i2;
    }

    public void setInputMethodMode(int i2) {
        this.f6067F.setInputMethodMode(i2);
    }

    public void setListSelector(Drawable drawable) {
        this.f6086t = drawable;
    }

    public void setModal(boolean z2) {
        this.f6066E = z2;
        this.f6067F.setFocusable(z2);
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f6067F.setOnDismissListener(onDismissListener);
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.f6087u = onItemClickListener;
    }

    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f6088v = onItemSelectedListener;
    }

    public void setOverlapAnchor(boolean z2) {
        this.f6077k = true;
        this.f6076j = z2;
    }

    public void setPromptPosition(int i2) {
        this.f6083q = i2;
    }

    public void setPromptView(View view) {
        View view2;
        boolean isShowing = this.f6067F.isShowing();
        if (isShowing && (view2 = this.f6082p) != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f6082p);
            }
        }
        this.f6082p = view;
        if (isShowing) {
            show();
        }
    }

    public void setSelection(int i2) {
        G0 g02 = this.f6070c;
        if (this.f6067F.isShowing() && g02 != null) {
            g02.setListSelectionHidden(false);
            g02.setSelection(i2);
            if (g02.getChoiceMode() != 0) {
                g02.setItemChecked(i2, true);
            }
        }
    }

    public void setSoftInputMode(int i2) {
        this.f6067F.setSoftInputMode(i2);
    }

    public void setVerticalOffset(int i2) {
        this.f6074g = i2;
        this.f6075i = true;
    }

    public void setWidth(int i2) {
        this.f6072e = i2;
    }

    public void setWindowLayoutType(int i2) {
        this.h = i2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v28, resolved type: n.G0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v29, resolved type: n.G0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v4, resolved type: android.widget.LinearLayout} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v36, resolved type: n.G0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x021a  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x014c  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x019c  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x01a5  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x01a7  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x01b3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void show() {
        /*
            r18 = this;
            r1 = r18
            r0 = 2
            r2 = 1
            r3 = 0
            n.G0 r4 = r1.f6070c
            n.G r5 = r1.f6067F
            android.content.Context r6 = r1.f6068a
            java.lang.String r7 = "ListPopupWindow"
            r8 = -1
            r9 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r4 != 0) goto L_0x00be
            n.N0 r4 = new n.N0
            r4.<init>(r1)
            r1.f6062A = r4
            boolean r4 = r1.f6066E
            r4 = r4 ^ r2
            n.G0 r4 = r1.g(r6, r4)
            r1.f6070c = r4
            android.graphics.drawable.Drawable r10 = r1.f6086t
            if (r10 == 0) goto L_0x0029
            r4.setSelector(r10)
        L_0x0029:
            n.G0 r4 = r1.f6070c
            android.widget.ListAdapter r10 = r1.f6069b
            r4.setAdapter(r10)
            n.G0 r4 = r1.f6070c
            android.widget.AdapterView$OnItemClickListener r10 = r1.f6087u
            r4.setOnItemClickListener(r10)
            n.G0 r4 = r1.f6070c
            r4.setFocusable(r2)
            n.G0 r4 = r1.f6070c
            r4.setFocusableInTouchMode(r2)
            n.G0 r4 = r1.f6070c
            n.O0 r10 = new n.O0
            r10.<init>(r1)
            r4.setOnItemSelectedListener(r10)
            n.G0 r4 = r1.f6070c
            n.T0 r10 = r1.f6091y
            r4.setOnScrollListener(r10)
            android.widget.AdapterView$OnItemSelectedListener r4 = r1.f6088v
            if (r4 == 0) goto L_0x005b
            n.G0 r10 = r1.f6070c
            r10.setOnItemSelectedListener(r4)
        L_0x005b:
            n.G0 r4 = r1.f6070c
            android.view.View r10 = r1.f6082p
            if (r10 == 0) goto L_0x00b9
            android.widget.LinearLayout r11 = new android.widget.LinearLayout
            r11.<init>(r6)
            r11.setOrientation(r2)
            android.widget.LinearLayout$LayoutParams r12 = new android.widget.LinearLayout$LayoutParams
            r13 = 1065353216(0x3f800000, float:1.0)
            r12.<init>(r8, r3, r13)
            int r13 = r1.f6083q
            if (r13 == 0) goto L_0x0091
            if (r13 == r2) goto L_0x008a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r12 = "Invalid hint position "
            r4.<init>(r12)
            int r12 = r1.f6083q
            r4.append(r12)
            java.lang.String r4 = r4.toString()
            android.util.Log.e(r7, r4)
            goto L_0x0097
        L_0x008a:
            r11.addView(r4, r12)
            r11.addView(r10)
            goto L_0x0097
        L_0x0091:
            r11.addView(r10)
            r11.addView(r4, r12)
        L_0x0097:
            int r4 = r1.f6072e
            if (r4 < 0) goto L_0x009e
            r12 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L_0x00a0
        L_0x009e:
            r4 = 0
            r12 = 0
        L_0x00a0:
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r12)
            r10.measure(r4, r3)
            android.view.ViewGroup$LayoutParams r4 = r10.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r4 = (android.widget.LinearLayout.LayoutParams) r4
            int r10 = r10.getMeasuredHeight()
            int r12 = r4.topMargin
            int r10 = r10 + r12
            int r4 = r4.bottomMargin
            int r10 = r10 + r4
            r4 = r11
            goto L_0x00ba
        L_0x00b9:
            r10 = 0
        L_0x00ba:
            r5.setContentView(r4)
            goto L_0x00da
        L_0x00be:
            android.view.View r4 = r5.getContentView()
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            android.view.View r4 = r1.f6082p
            if (r4 == 0) goto L_0x00d9
            android.view.ViewGroup$LayoutParams r10 = r4.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r10 = (android.widget.LinearLayout.LayoutParams) r10
            int r4 = r4.getMeasuredHeight()
            int r11 = r10.topMargin
            int r4 = r4 + r11
            int r10 = r10.bottomMargin
            int r10 = r10 + r4
            goto L_0x00da
        L_0x00d9:
            r10 = 0
        L_0x00da:
            android.graphics.drawable.Drawable r4 = r5.getBackground()
            android.graphics.Rect r11 = r1.f6064C
            if (r4 == 0) goto L_0x00f2
            r4.getPadding(r11)
            int r4 = r11.top
            int r12 = r11.bottom
            int r12 = r12 + r4
            boolean r13 = r1.f6075i
            if (r13 != 0) goto L_0x00f6
            int r4 = -r4
            r1.f6074g = r4
            goto L_0x00f6
        L_0x00f2:
            r11.setEmpty()
            r12 = 0
        L_0x00f6:
            int r4 = r5.getInputMethodMode()
            if (r4 != r0) goto L_0x00fe
            r4 = 1
            goto L_0x00ff
        L_0x00fe:
            r4 = 0
        L_0x00ff:
            android.view.View r13 = r1.f6085s
            int r14 = r1.f6074g
            int r15 = android.os.Build.VERSION.SDK_INT
            r16 = 1
            r2 = 23
            if (r15 > r2) goto L_0x013c
            java.lang.reflect.Method r2 = f6060H
            if (r2 == 0) goto L_0x0135
            java.lang.Integer r15 = java.lang.Integer.valueOf(r14)     // Catch:{ Exception -> 0x012d }
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)     // Catch:{ Exception -> 0x012d }
            r17 = 0
            r3 = 3
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch:{ Exception -> 0x012f }
            r3[r17] = r13     // Catch:{ Exception -> 0x012f }
            r3[r16] = r15     // Catch:{ Exception -> 0x012f }
            r3[r0] = r4     // Catch:{ Exception -> 0x012f }
            java.lang.Object r2 = r2.invoke(r5, r3)     // Catch:{ Exception -> 0x012f }
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch:{ Exception -> 0x012f }
            int r2 = r2.intValue()     // Catch:{ Exception -> 0x012f }
            goto L_0x0142
        L_0x012d:
            r17 = 0
        L_0x012f:
            java.lang.String r2 = "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version."
            android.util.Log.i(r7, r2)
            goto L_0x0137
        L_0x0135:
            r17 = 0
        L_0x0137:
            int r2 = r5.getMaxAvailableHeight(r13, r14)
            goto L_0x0142
        L_0x013c:
            r17 = 0
            int r2 = n.P0.a(r5, r13, r14, r4)
        L_0x0142:
            boolean r3 = r1.f6079m
            r4 = -2
            if (r3 != 0) goto L_0x019c
            int r3 = r1.f6071d
            if (r3 != r8) goto L_0x014c
            goto L_0x019c
        L_0x014c:
            int r3 = r1.f6072e
            if (r3 == r4) goto L_0x016e
            r9 = 1073741824(0x40000000, float:2.0)
            if (r3 == r8) goto L_0x0159
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r9)
            goto L_0x0182
        L_0x0159:
            android.content.res.Resources r3 = r6.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            int r3 = r3.widthPixels
            int r6 = r11.left
            int r11 = r11.right
            int r6 = r6 + r11
            int r3 = r3 - r6
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r9)
            goto L_0x0182
        L_0x016e:
            android.content.res.Resources r3 = r6.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            int r3 = r3.widthPixels
            int r6 = r11.left
            int r11 = r11.right
            int r6 = r6 + r11
            int r3 = r3 - r6
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r9)
        L_0x0182:
            n.G0 r6 = r1.f6070c
            int r2 = r2 - r10
            int r2 = r6.a(r3, r2)
            if (r2 <= 0) goto L_0x019a
            n.G0 r3 = r1.f6070c
            int r3 = r3.getPaddingTop()
            n.G0 r6 = r1.f6070c
            int r6 = r6.getPaddingBottom()
            int r6 = r6 + r3
            int r6 = r6 + r12
            int r10 = r10 + r6
        L_0x019a:
            int r2 = r2 + r10
            goto L_0x019d
        L_0x019c:
            int r2 = r2 + r12
        L_0x019d:
            n.G r3 = r1.f6067F
            int r3 = r3.getInputMethodMode()
            if (r3 != r0) goto L_0x01a7
            r0 = 1
            goto L_0x01a8
        L_0x01a7:
            r0 = 0
        L_0x01a8:
            int r3 = r1.h
            Y.v.setWindowLayoutType(r5, r3)
            boolean r3 = r5.isShowing()
            if (r3 == 0) goto L_0x021a
            android.view.View r3 = r1.f6085s
            boolean r3 = r3.isAttachedToWindow()
            if (r3 != 0) goto L_0x01bd
            goto L_0x02c1
        L_0x01bd:
            int r3 = r1.f6072e
            if (r3 != r8) goto L_0x01c3
            r3 = -1
            goto L_0x01cb
        L_0x01c3:
            if (r3 != r4) goto L_0x01cb
            android.view.View r3 = r1.f6085s
            int r3 = r3.getWidth()
        L_0x01cb:
            int r6 = r1.f6071d
            if (r6 != r8) goto L_0x01f2
            if (r0 == 0) goto L_0x01d2
            goto L_0x01d3
        L_0x01d2:
            r2 = -1
        L_0x01d3:
            if (r0 == 0) goto L_0x01e4
            int r0 = r1.f6072e
            if (r0 != r8) goto L_0x01db
            r0 = -1
            goto L_0x01dc
        L_0x01db:
            r0 = 0
        L_0x01dc:
            r5.setWidth(r0)
            r0 = 0
            r5.setHeight(r0)
            goto L_0x01f6
        L_0x01e4:
            int r0 = r1.f6072e
            if (r0 != r8) goto L_0x01ea
            r0 = -1
            goto L_0x01eb
        L_0x01ea:
            r0 = 0
        L_0x01eb:
            r5.setWidth(r0)
            r5.setHeight(r8)
            goto L_0x01f6
        L_0x01f2:
            if (r6 != r4) goto L_0x01f5
            goto L_0x01f6
        L_0x01f5:
            r2 = r6
        L_0x01f6:
            boolean r0 = r1.f6080n
            if (r0 != 0) goto L_0x0200
            boolean r0 = r1.f6079m
            if (r0 != 0) goto L_0x0200
            r0 = 1
            goto L_0x0201
        L_0x0200:
            r0 = 0
        L_0x0201:
            r5.setOutsideTouchable(r0)
            android.view.View r6 = r1.f6085s
            int r7 = r1.f6073f
            r9 = -1
            int r8 = r1.f6074g
            if (r3 >= 0) goto L_0x020e
            r3 = -1
        L_0x020e:
            if (r2 >= 0) goto L_0x0213
            r10 = -1
        L_0x0211:
            r9 = r3
            goto L_0x0215
        L_0x0213:
            r10 = r2
            goto L_0x0211
        L_0x0215:
            r5.update(r6, r7, r8, r9, r10)
            goto L_0x02c1
        L_0x021a:
            r9 = -1
            int r0 = r1.f6072e
            if (r0 != r9) goto L_0x0221
            r0 = -1
            goto L_0x0229
        L_0x0221:
            if (r0 != r4) goto L_0x0229
            android.view.View r0 = r1.f6085s
            int r0 = r0.getWidth()
        L_0x0229:
            int r3 = r1.f6071d
            if (r3 != r9) goto L_0x022f
            r2 = -1
            goto L_0x0233
        L_0x022f:
            if (r3 != r4) goto L_0x0232
            goto L_0x0233
        L_0x0232:
            r2 = r3
        L_0x0233:
            r5.setWidth(r0)
            r5.setHeight(r2)
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 28
            if (r0 > r2) goto L_0x0256
            java.lang.reflect.Method r0 = f6059G
            if (r0 == 0) goto L_0x025a
            r3 = 1
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch:{ Exception -> 0x0250 }
            java.lang.Boolean r3 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x0250 }
            r17 = 0
            r4[r17] = r3     // Catch:{ Exception -> 0x0250 }
            r0.invoke(r5, r4)     // Catch:{ Exception -> 0x0250 }
            goto L_0x025a
        L_0x0250:
            java.lang.String r0 = "Could not call setClipToScreenEnabled() on PopupWindow. Oh well."
            android.util.Log.i(r7, r0)
            goto L_0x025a
        L_0x0256:
            r3 = 1
            n.Q0.b(r5, r3)
        L_0x025a:
            boolean r0 = r1.f6080n
            if (r0 != 0) goto L_0x0264
            boolean r0 = r1.f6079m
            if (r0 != 0) goto L_0x0264
            r0 = 1
            goto L_0x0265
        L_0x0264:
            r0 = 0
        L_0x0265:
            r5.setOutsideTouchable(r0)
            n.U0 r0 = r1.f6090x
            r5.setTouchInterceptor(r0)
            boolean r0 = r1.f6077k
            if (r0 == 0) goto L_0x0276
            boolean r0 = r1.f6076j
            Y.v.setOverlapAnchor(r5, r0)
        L_0x0276:
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 > r2) goto L_0x0292
            java.lang.reflect.Method r0 = f6061I
            if (r0 == 0) goto L_0x0297
            android.graphics.Rect r2 = r1.f6065D     // Catch:{ Exception -> 0x028b }
            r3 = 1
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch:{ Exception -> 0x028b }
            r17 = 0
            r3[r17] = r2     // Catch:{ Exception -> 0x028b }
            r0.invoke(r5, r3)     // Catch:{ Exception -> 0x028b }
            goto L_0x0297
        L_0x028b:
            r0 = move-exception
            java.lang.String r2 = "Could not invoke setEpicenterBounds on PopupWindow"
            android.util.Log.e(r7, r2, r0)
            goto L_0x0297
        L_0x0292:
            android.graphics.Rect r0 = r1.f6065D
            n.Q0.a(r5, r0)
        L_0x0297:
            android.view.View r0 = r1.f6085s
            int r2 = r1.f6073f
            int r3 = r1.f6074g
            int r4 = r1.f6078l
            Y.v.showAsDropDown(r5, r0, r2, r3, r4)
            n.G0 r0 = r1.f6070c
            r0.setSelection(r9)
            boolean r0 = r1.f6066E
            if (r0 == 0) goto L_0x02b3
            n.G0 r0 = r1.f6070c
            boolean r0 = r0.isInTouchMode()
            if (r0 == 0) goto L_0x02b6
        L_0x02b3:
            r1.clearListSelection()
        L_0x02b6:
            boolean r0 = r1.f6066E
            if (r0 != 0) goto L_0x02c1
            android.os.Handler r0 = r1.f6063B
            n.R0 r2 = r1.f6092z
            r0.post(r2)
        L_0x02c1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n.W0.show():void");
    }

    public W0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listPopupWindowStyle);
    }

    public W0(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, 0);
    }

    public W0(Context context, AttributeSet attributeSet, int i2, int i3) {
        this.f6071d = -2;
        this.f6072e = -2;
        this.h = 1002;
        this.f6078l = 0;
        this.f6079m = false;
        this.f6080n = false;
        this.f6081o = Integer.MAX_VALUE;
        this.f6083q = 0;
        this.f6089w = new V0(this);
        this.f6090x = new U0(this);
        this.f6091y = new T0(this);
        this.f6092z = new R0(this);
        this.f6064C = new Rect();
        this.f6068a = context;
        this.f6063B = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0412a.f5169p, i2, i3);
        this.f6073f = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f6074g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f6075i = true;
        }
        obtainStyledAttributes.recycle();
        G g2 = new G(context, attributeSet, i2, i3);
        this.f6067F = g2;
        g2.setInputMethodMode(1);
    }
}
