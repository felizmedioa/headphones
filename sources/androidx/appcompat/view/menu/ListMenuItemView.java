package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.syrstore.buds3prosamsung.R;
import f.C0412a;
import m.C0507A;
import m.p;
import n.A1;

public class ListMenuItemView extends LinearLayout implements C0507A, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: a  reason: collision with root package name */
    public p f2295a;

    /* renamed from: b  reason: collision with root package name */
    public ImageView f2296b;

    /* renamed from: c  reason: collision with root package name */
    public RadioButton f2297c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f2298d;

    /* renamed from: e  reason: collision with root package name */
    public CheckBox f2299e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f2300f;

    /* renamed from: g  reason: collision with root package name */
    public ImageView f2301g;
    public ImageView h;

    /* renamed from: i  reason: collision with root package name */
    public LinearLayout f2302i;

    /* renamed from: j  reason: collision with root package name */
    public final Drawable f2303j;

    /* renamed from: k  reason: collision with root package name */
    public final int f2304k;

    /* renamed from: l  reason: collision with root package name */
    public final Context f2305l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f2306m;

    /* renamed from: n  reason: collision with root package name */
    public final Drawable f2307n;

    /* renamed from: o  reason: collision with root package name */
    public final boolean f2308o;

    /* renamed from: p  reason: collision with root package name */
    public LayoutInflater f2309p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f2310q;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listMenuViewStyle);
    }

    private LayoutInflater getInflater() {
        if (this.f2309p == null) {
            this.f2309p = LayoutInflater.from(getContext());
        }
        return this.f2309p;
    }

    private void setSubMenuArrowVisible(boolean z2) {
        int i2;
        ImageView imageView = this.f2301g;
        if (imageView != null) {
            if (z2) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            imageView.setVisibility(i2);
        }
    }

    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.h;
        if (imageView != null && imageView.getVisibility() == 0) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.h.getLayoutParams();
            rect.top = this.h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
        }
    }

    public p getItemData() {
        return this.f2295a;
    }

    public void initialize(p pVar, int i2) {
        int i3;
        char c3;
        char c4;
        this.f2295a = pVar;
        boolean z2 = false;
        if (pVar.isVisible()) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        setVisibility(i3);
        setTitle(pVar.f5838e);
        setCheckable(pVar.isCheckable());
        if (pVar.f5846n.l()) {
            if (pVar.f5846n.k()) {
                c4 = pVar.f5842j;
            } else {
                c4 = pVar.h;
            }
            if (c4 != 0) {
                z2 = true;
            }
        }
        if (pVar.f5846n.k()) {
            c3 = pVar.f5842j;
        } else {
            c3 = pVar.h;
        }
        setShortcut(z2, c3);
        setIcon(pVar.getIcon());
        setEnabled(pVar.isEnabled());
        setSubMenuArrowVisible(pVar.hasSubMenu());
        setContentDescription(pVar.f5849q);
    }

    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f2303j);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f2298d = textView;
        int i2 = this.f2304k;
        if (i2 != -1) {
            textView.setTextAppearance(this.f2305l, i2);
        }
        this.f2300f = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f2301g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f2307n);
        }
        this.h = (ImageView) findViewById(R.id.group_divider);
        this.f2302i = (LinearLayout) findViewById(R.id.content);
    }

    public final void onMeasure(int i2, int i3) {
        if (this.f2296b != null && this.f2306m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f2296b.getLayoutParams();
            int i4 = layoutParams.height;
            if (i4 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i4;
            }
        }
        super.onMeasure(i2, i3);
    }

    public void setCheckable(boolean z2) {
        View view;
        CompoundButton compoundButton;
        if (z2 || this.f2297c != null || this.f2299e != null) {
            if ((this.f2295a.f5856x & 4) != 0) {
                if (this.f2297c == null) {
                    RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, this, false);
                    this.f2297c = radioButton;
                    LinearLayout linearLayout = this.f2302i;
                    if (linearLayout != null) {
                        linearLayout.addView(radioButton, -1);
                    } else {
                        addView(radioButton, -1);
                    }
                }
                compoundButton = this.f2297c;
                view = this.f2299e;
            } else {
                if (this.f2299e == null) {
                    CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, this, false);
                    this.f2299e = checkBox;
                    LinearLayout linearLayout2 = this.f2302i;
                    if (linearLayout2 != null) {
                        linearLayout2.addView(checkBox, -1);
                    } else {
                        addView(checkBox, -1);
                    }
                }
                compoundButton = this.f2299e;
                view = this.f2297c;
            }
            if (z2) {
                compoundButton.setChecked(this.f2295a.isChecked());
                if (compoundButton.getVisibility() != 0) {
                    compoundButton.setVisibility(0);
                }
                if (view != null && view.getVisibility() != 8) {
                    view.setVisibility(8);
                    return;
                }
                return;
            }
            CheckBox checkBox2 = this.f2299e;
            if (checkBox2 != null) {
                checkBox2.setVisibility(8);
            }
            RadioButton radioButton2 = this.f2297c;
            if (radioButton2 != null) {
                radioButton2.setVisibility(8);
            }
        }
    }

    public void setChecked(boolean z2) {
        CompoundButton compoundButton;
        if ((this.f2295a.f5856x & 4) != 0) {
            if (this.f2297c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, this, false);
                this.f2297c = radioButton;
                LinearLayout linearLayout = this.f2302i;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f2297c;
        } else {
            if (this.f2299e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, this, false);
                this.f2299e = checkBox;
                LinearLayout linearLayout2 = this.f2302i;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f2299e;
        }
        compoundButton.setChecked(z2);
    }

    public void setForceShowIcon(boolean z2) {
        this.f2310q = z2;
        this.f2306m = z2;
    }

    public void setGroupDividerEnabled(boolean z2) {
        int i2;
        ImageView imageView = this.h;
        if (imageView != null) {
            if (this.f2308o || !z2) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            imageView.setVisibility(i2);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z2;
        if (this.f2295a.f5846n.f5818t || this.f2310q) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 || this.f2306m) {
            ImageView imageView = this.f2296b;
            if (imageView != null || drawable != null || this.f2306m) {
                if (imageView == null) {
                    ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, this, false);
                    this.f2296b = imageView2;
                    LinearLayout linearLayout = this.f2302i;
                    if (linearLayout != null) {
                        linearLayout.addView(imageView2, 0);
                    } else {
                        addView(imageView2, 0);
                    }
                }
                if (drawable != null || this.f2306m) {
                    ImageView imageView3 = this.f2296b;
                    if (!z2) {
                        drawable = null;
                    }
                    imageView3.setImageDrawable(drawable);
                    if (this.f2296b.getVisibility() != 0) {
                        this.f2296b.setVisibility(0);
                        return;
                    }
                    return;
                }
                this.f2296b.setVisibility(8);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0022, code lost:
        if (r9 == false) goto L_0x0025;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setShortcut(boolean r9, char r10) {
        /*
            r8 = this;
            r10 = 1
            r0 = 8
            if (r9 == 0) goto L_0x0025
            m.p r9 = r8.f2295a
            m.l r1 = r9.f5846n
            boolean r1 = r1.l()
            r2 = 0
            if (r1 == 0) goto L_0x0021
            m.l r1 = r9.f5846n
            boolean r1 = r1.k()
            if (r1 == 0) goto L_0x001b
            char r9 = r9.f5842j
            goto L_0x001d
        L_0x001b:
            char r9 = r9.h
        L_0x001d:
            if (r9 == 0) goto L_0x0021
            r9 = 1
            goto L_0x0022
        L_0x0021:
            r9 = 0
        L_0x0022:
            if (r9 == 0) goto L_0x0025
            goto L_0x0027
        L_0x0025:
            r2 = 8
        L_0x0027:
            if (r2 != 0) goto L_0x00e5
            android.widget.TextView r9 = r8.f2300f
            m.p r1 = r8.f2295a
            m.l r3 = r1.f5846n
            boolean r3 = r3.k()
            if (r3 == 0) goto L_0x0038
            char r3 = r1.f5842j
            goto L_0x003a
        L_0x0038:
            char r3 = r1.h
        L_0x003a:
            if (r3 != 0) goto L_0x0040
            java.lang.String r10 = ""
            goto L_0x00e2
        L_0x0040:
            m.l r4 = r1.f5846n
            android.content.Context r5 = r4.f5800a
            android.content.res.Resources r5 = r5.getResources()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            android.content.Context r7 = r4.f5800a
            android.view.ViewConfiguration r7 = android.view.ViewConfiguration.get(r7)
            boolean r7 = r7.hasPermanentMenuKey()
            if (r7 == 0) goto L_0x0063
            r7 = 2131755025(0x7f100011, float:1.9140918E38)
            java.lang.String r7 = r5.getString(r7)
            r6.append(r7)
        L_0x0063:
            boolean r4 = r4.k()
            if (r4 == 0) goto L_0x006c
            int r1 = r1.f5843k
            goto L_0x006e
        L_0x006c:
            int r1 = r1.f5841i
        L_0x006e:
            r4 = 2131755021(0x7f10000d, float:1.914091E38)
            java.lang.String r4 = r5.getString(r4)
            r7 = 65536(0x10000, float:9.18355E-41)
            m.p.c(r1, r7, r4, r6)
            r4 = 2131755017(0x7f100009, float:1.9140901E38)
            java.lang.String r4 = r5.getString(r4)
            r7 = 4096(0x1000, float:5.74E-42)
            m.p.c(r1, r7, r4, r6)
            r4 = 2131755016(0x7f100008, float:1.91409E38)
            java.lang.String r4 = r5.getString(r4)
            r7 = 2
            m.p.c(r1, r7, r4, r6)
            r4 = 2131755022(0x7f10000e, float:1.9140912E38)
            java.lang.String r4 = r5.getString(r4)
            m.p.c(r1, r10, r4, r6)
            r10 = 2131755024(0x7f100010, float:1.9140916E38)
            java.lang.String r10 = r5.getString(r10)
            r4 = 4
            m.p.c(r1, r4, r10, r6)
            r10 = 2131755020(0x7f10000c, float:1.9140907E38)
            java.lang.String r10 = r5.getString(r10)
            m.p.c(r1, r0, r10, r6)
            if (r3 == r0) goto L_0x00d4
            r10 = 10
            if (r3 == r10) goto L_0x00c9
            r10 = 32
            if (r3 == r10) goto L_0x00be
            r6.append(r3)
            goto L_0x00de
        L_0x00be:
            r10 = 2131755023(0x7f10000f, float:1.9140914E38)
            java.lang.String r10 = r5.getString(r10)
            r6.append(r10)
            goto L_0x00de
        L_0x00c9:
            r10 = 2131755019(0x7f10000b, float:1.9140905E38)
            java.lang.String r10 = r5.getString(r10)
            r6.append(r10)
            goto L_0x00de
        L_0x00d4:
            r10 = 2131755018(0x7f10000a, float:1.9140903E38)
            java.lang.String r10 = r5.getString(r10)
            r6.append(r10)
        L_0x00de:
            java.lang.String r10 = r6.toString()
        L_0x00e2:
            r9.setText(r10)
        L_0x00e5:
            android.widget.TextView r9 = r8.f2300f
            int r9 = r9.getVisibility()
            if (r9 == r2) goto L_0x00f2
            android.widget.TextView r9 = r8.f2300f
            r9.setVisibility(r2)
        L_0x00f2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.ListMenuItemView.setShortcut(boolean, char):void");
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence != null) {
            this.f2298d.setText(charSequence);
            if (this.f2298d.getVisibility() != 0) {
                this.f2298d.setVisibility(0);
            }
        } else if (this.f2298d.getVisibility() != 8) {
            this.f2298d.setVisibility(8);
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet);
        A1 e2 = A1.e(getContext(), attributeSet, C0412a.f5172s, i2, 0);
        this.f2303j = e2.b(5);
        TypedArray typedArray = e2.f5931b;
        this.f2304k = typedArray.getResourceId(1, -1);
        this.f2306m = typedArray.getBoolean(7, false);
        this.f2305l = context;
        this.f2307n = e2.b(8);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes((AttributeSet) null, new int[]{16843049}, R.attr.dropDownListViewStyle, 0);
        this.f2308o = obtainStyledAttributes.hasValue(0);
        e2.recycle();
        obtainStyledAttributes.recycle();
    }
}
