package androidx.appcompat.widget;

import I.c;
import S.C0167x0;
import S.H0;
import Y1.H;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.SpinnerAdapter;
import androidx.appcompat.widget.Toolbar;
import com.syrstore.buds3prosamsung.R;
import f.C0412a;
import m.j;
import m.l;
import m.y;
import n.A1;
import n.C0589w0;
import n.H1;
import n.I1;
import n.T;

public class o implements C0589w0 {

    /* renamed from: a  reason: collision with root package name */
    public final Toolbar f2602a;

    /* renamed from: b  reason: collision with root package name */
    public int f2603b;

    /* renamed from: c  reason: collision with root package name */
    public g f2604c;

    /* renamed from: d  reason: collision with root package name */
    public T f2605d;

    /* renamed from: e  reason: collision with root package name */
    public View f2606e;

    /* renamed from: f  reason: collision with root package name */
    public Drawable f2607f;

    /* renamed from: g  reason: collision with root package name */
    public Drawable f2608g;
    public Drawable h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f2609i;

    /* renamed from: j  reason: collision with root package name */
    public CharSequence f2610j;

    /* renamed from: k  reason: collision with root package name */
    public CharSequence f2611k;

    /* renamed from: l  reason: collision with root package name */
    public CharSequence f2612l;

    /* renamed from: m  reason: collision with root package name */
    public Window.Callback f2613m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f2614n;

    /* renamed from: o  reason: collision with root package name */
    public a f2615o;

    /* renamed from: p  reason: collision with root package name */
    public int f2616p;

    /* renamed from: q  reason: collision with root package name */
    public int f2617q;

    /* renamed from: r  reason: collision with root package name */
    public Drawable f2618r;

    public o(Toolbar toolbar, boolean z2) {
        this(toolbar, z2, R.string.abc_action_bar_up_description, R.drawable.abc_ic_ab_back_material);
    }

    public final void a() {
        if (this.f2605d == null) {
            this.f2605d = new T(this.f2602a.getContext(), (AttributeSet) null, R.attr.actionDropDownStyle);
            this.f2605d.setLayoutParams(new Toolbar.a(-2, -2, 8388627));
        }
    }

    public void animateToVisibility(int i2) {
        b(200, i2).start();
    }

    public final H0 b(long j2, int i2) {
        float f2;
        H0 a3 = C0167x0.a(this.f2602a);
        if (i2 == 0) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        a3.a(f2);
        a3.b(j2);
        a3.c(new I1(this, i2));
        return a3;
    }

    public final void c() {
        if ((this.f2603b & 4) != 0) {
            boolean isEmpty = TextUtils.isEmpty(this.f2612l);
            Toolbar toolbar = this.f2602a;
            if (isEmpty) {
                toolbar.setNavigationContentDescription(this.f2617q);
            } else {
                toolbar.setNavigationContentDescription(this.f2612l);
            }
        }
    }

    public void collapseActionView() {
        this.f2602a.collapseActionView();
    }

    public final void d() {
        int i2 = this.f2603b & 4;
        Toolbar toolbar = this.f2602a;
        if (i2 != 0) {
            Drawable drawable = this.h;
            if (drawable == null) {
                drawable = this.f2618r;
            }
            toolbar.setNavigationIcon(drawable);
            return;
        }
        toolbar.setNavigationIcon((Drawable) null);
    }

    public void dismissPopupMenus() {
        this.f2602a.dismissPopupMenus();
    }

    public final void e() {
        Drawable drawable;
        int i2 = this.f2603b;
        if ((i2 & 2) == 0) {
            drawable = null;
        } else if ((i2 & 1) != 0) {
            drawable = this.f2608g;
            if (drawable == null) {
                drawable = this.f2607f;
            }
        } else {
            drawable = this.f2607f;
        }
        this.f2602a.setLogo(drawable);
    }

    public void initIndeterminateProgress() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    public void initProgress() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    public void restoreHierarchyState(SparseArray<Parcelable> sparseArray) {
        this.f2602a.restoreHierarchyState(sparseArray);
    }

    public void saveHierarchyState(SparseArray<Parcelable> sparseArray) {
        this.f2602a.saveHierarchyState(sparseArray);
    }

    public void setBackgroundDrawable(Drawable drawable) {
        this.f2602a.setBackground(drawable);
    }

    public void setCollapsible(boolean z2) {
        this.f2602a.setCollapsible(z2);
    }

    public void setCustomView(View view) {
        View view2 = this.f2606e;
        Toolbar toolbar = this.f2602a;
        if (!(view2 == null || (this.f2603b & 16) == 0)) {
            toolbar.removeView(view2);
        }
        this.f2606e = view;
        if (view != null && (this.f2603b & 16) != 0) {
            toolbar.addView(view);
        }
    }

    public void setDefaultNavigationContentDescription(int i2) {
        if (i2 != this.f2617q) {
            this.f2617q = i2;
            if (TextUtils.isEmpty(this.f2602a.getNavigationContentDescription())) {
                setNavigationContentDescription(this.f2617q);
            }
        }
    }

    public void setDefaultNavigationIcon(Drawable drawable) {
        if (this.f2618r != drawable) {
            this.f2618r = drawable;
            d();
        }
    }

    public void setDisplayOptions(int i2) {
        View view;
        int i3 = this.f2603b ^ i2;
        this.f2603b = i2;
        if (i3 != 0) {
            if ((i3 & 4) != 0) {
                if ((i2 & 4) != 0) {
                    c();
                }
                d();
            }
            if ((i3 & 3) != 0) {
                e();
            }
            int i4 = i3 & 8;
            Toolbar toolbar = this.f2602a;
            if (i4 != 0) {
                if ((i2 & 8) != 0) {
                    toolbar.setTitle(this.f2610j);
                    toolbar.setSubtitle(this.f2611k);
                } else {
                    toolbar.setTitle((CharSequence) null);
                    toolbar.setSubtitle((CharSequence) null);
                }
            }
            if ((i3 & 16) != 0 && (view = this.f2606e) != null) {
                if ((i2 & 16) != 0) {
                    toolbar.addView(view);
                } else {
                    toolbar.removeView(view);
                }
            }
        }
    }

    public void setDropdownParams(SpinnerAdapter spinnerAdapter, AdapterView.OnItemSelectedListener onItemSelectedListener) {
        a();
        this.f2605d.setAdapter(spinnerAdapter);
        this.f2605d.setOnItemSelectedListener(onItemSelectedListener);
    }

    public void setDropdownSelectedPosition(int i2) {
        T t2 = this.f2605d;
        if (t2 != null) {
            t2.setSelection(i2);
            return;
        }
        throw new IllegalStateException("Can't set dropdown selected position without an adapter");
    }

    public void setEmbeddedTabView(g gVar) {
        g gVar2 = this.f2604c;
        Toolbar toolbar = this.f2602a;
        if (gVar2 != null && gVar2.getParent() == toolbar) {
            toolbar.removeView(this.f2604c);
        }
        this.f2604c = gVar;
        if (gVar != null && this.f2616p == 2) {
            toolbar.addView(gVar, 0);
            Toolbar.a aVar = (Toolbar.a) this.f2604c.getLayoutParams();
            aVar.width = -2;
            aVar.height = -2;
            aVar.f5371a = 8388691;
            gVar.setAllowCollapse(true);
        }
    }

    public void setHomeButtonEnabled(boolean z2) {
    }

    public void setIcon(int i2) {
        setIcon(i2 != 0 ? H.q(this.f2602a.getContext(), i2) : null);
    }

    public void setLogo(int i2) {
        setLogo(i2 != 0 ? H.q(this.f2602a.getContext(), i2) : null);
    }

    public void setMenu(Menu menu, y yVar) {
        a aVar = this.f2615o;
        Toolbar toolbar = this.f2602a;
        if (aVar == null) {
            a aVar2 = new a(toolbar.getContext());
            this.f2615o = aVar2;
            aVar2.setId(R.id.action_menu_presenter);
        }
        this.f2615o.setCallback(yVar);
        toolbar.setMenu((l) menu, this.f2615o);
    }

    public void setMenuCallbacks(y yVar, j jVar) {
        this.f2602a.setMenuCallbacks(yVar, jVar);
    }

    public void setMenuPrepared() {
        this.f2614n = true;
    }

    public void setNavigationContentDescription(int i2) {
        String str;
        if (i2 == 0) {
            str = null;
        } else {
            str = this.f2602a.getContext().getString(i2);
        }
        setNavigationContentDescription((CharSequence) str);
    }

    public void setNavigationIcon(int i2) {
        setNavigationIcon(i2 != 0 ? H.q(this.f2602a.getContext(), i2) : null);
    }

    public void setNavigationMode(int i2) {
        g gVar;
        int i3 = this.f2616p;
        if (i2 != i3) {
            Toolbar toolbar = this.f2602a;
            if (i3 == 1) {
                T t2 = this.f2605d;
                if (t2 != null && t2.getParent() == toolbar) {
                    toolbar.removeView(this.f2605d);
                }
            } else if (i3 == 2 && (gVar = this.f2604c) != null && gVar.getParent() == toolbar) {
                toolbar.removeView(this.f2604c);
            }
            this.f2616p = i2;
            if (i2 == 0) {
                return;
            }
            if (i2 == 1) {
                a();
                toolbar.addView(this.f2605d, 0);
            } else if (i2 == 2) {
                g gVar2 = this.f2604c;
                if (gVar2 != null) {
                    toolbar.addView(gVar2, 0);
                    Toolbar.a aVar = (Toolbar.a) this.f2604c.getLayoutParams();
                    aVar.width = -2;
                    aVar.height = -2;
                    aVar.f5371a = 8388691;
                }
            } else {
                throw new IllegalArgumentException(c.h(i2, "Invalid navigation mode "));
            }
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f2611k = charSequence;
        if ((this.f2603b & 8) != 0) {
            this.f2602a.setSubtitle(charSequence);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.f2609i = true;
        this.f2610j = charSequence;
        if ((this.f2603b & 8) != 0) {
            Toolbar toolbar = this.f2602a;
            toolbar.setTitle(charSequence);
            if (this.f2609i) {
                C0167x0.setAccessibilityPaneTitle(toolbar.getRootView(), charSequence);
            }
        }
    }

    public void setVisibility(int i2) {
        this.f2602a.setVisibility(i2);
    }

    public void setWindowCallback(Window.Callback callback) {
        this.f2613m = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        if (!this.f2609i) {
            this.f2610j = charSequence;
            if ((this.f2603b & 8) != 0) {
                Toolbar toolbar = this.f2602a;
                toolbar.setTitle(charSequence);
                if (this.f2609i) {
                    C0167x0.setAccessibilityPaneTitle(toolbar.getRootView(), charSequence);
                }
            }
        }
    }

    public o(Toolbar toolbar, boolean z2, int i2, int i3) {
        Drawable drawable;
        this.f2616p = 0;
        this.f2617q = 0;
        this.f2602a = toolbar;
        this.f2610j = toolbar.getTitle();
        this.f2611k = toolbar.getSubtitle();
        this.f2609i = this.f2610j != null;
        this.h = toolbar.getNavigationIcon();
        A1 e2 = A1.e(toolbar.getContext(), (AttributeSet) null, C0412a.f5155a, R.attr.actionBarStyle, 0);
        int i4 = 15;
        this.f2618r = e2.b(15);
        if (z2) {
            TypedArray typedArray = e2.f5931b;
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                setTitle(text);
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                setSubtitle(text2);
            }
            Drawable b3 = e2.b(20);
            if (b3 != null) {
                setLogo(b3);
            }
            Drawable b4 = e2.b(17);
            if (b4 != null) {
                setIcon(b4);
            }
            if (this.h == null && (drawable = this.f2618r) != null) {
                setNavigationIcon(drawable);
            }
            setDisplayOptions(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                setCustomView(LayoutInflater.from(toolbar.getContext()).inflate(resourceId, toolbar, false));
                setDisplayOptions(this.f2603b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
                layoutParams.height = layoutDimension;
                toolbar.setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                toolbar.setContentInsetsRelative(Math.max(dimensionPixelOffset, 0), Math.max(dimensionPixelOffset2, 0));
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                toolbar.setTitleTextAppearance(toolbar.getContext(), resourceId2);
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                toolbar.setSubtitleTextAppearance(toolbar.getContext(), resourceId3);
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                toolbar.setPopupTheme(resourceId4);
            }
        } else {
            if (toolbar.getNavigationIcon() != null) {
                this.f2618r = toolbar.getNavigationIcon();
            } else {
                i4 = 11;
            }
            this.f2603b = i4;
        }
        e2.recycle();
        setDefaultNavigationContentDescription(i2);
        this.f2612l = toolbar.getNavigationContentDescription();
        toolbar.setNavigationOnClickListener(new H1(this));
    }

    public void setIcon(Drawable drawable) {
        this.f2607f = drawable;
        e();
    }

    public void setLogo(Drawable drawable) {
        this.f2608g = drawable;
        e();
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        this.f2612l = charSequence;
        c();
    }

    public void setNavigationIcon(Drawable drawable) {
        this.h = drawable;
        d();
    }
}
