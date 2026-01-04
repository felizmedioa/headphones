package androidx.appcompat.app;

import S.C0167x0;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.widget.d;
import androidx.core.widget.NestedScrollView;
import com.syrstore.buds3prosamsung.R;
import f.C0412a;
import g.C0431e;
import g.C0432f;
import g.C0433g;
import g.C0434h;
import g.O;
import java.lang.ref.WeakReference;
import m.m;

public class AlertController {

    /* renamed from: A  reason: collision with root package name */
    public NestedScrollView f2223A;

    /* renamed from: B  reason: collision with root package name */
    public int f2224B = 0;

    /* renamed from: C  reason: collision with root package name */
    public Drawable f2225C;

    /* renamed from: D  reason: collision with root package name */
    public ImageView f2226D;

    /* renamed from: E  reason: collision with root package name */
    public TextView f2227E;

    /* renamed from: F  reason: collision with root package name */
    public TextView f2228F;

    /* renamed from: G  reason: collision with root package name */
    public View f2229G;

    /* renamed from: H  reason: collision with root package name */
    public ListAdapter f2230H;

    /* renamed from: I  reason: collision with root package name */
    public int f2231I = -1;

    /* renamed from: J  reason: collision with root package name */
    public final int f2232J;

    /* renamed from: K  reason: collision with root package name */
    public final int f2233K;

    /* renamed from: L  reason: collision with root package name */
    public final int f2234L;

    /* renamed from: M  reason: collision with root package name */
    public final int f2235M;
    public final int N;

    /* renamed from: O  reason: collision with root package name */
    public final boolean f2236O;

    /* renamed from: P  reason: collision with root package name */
    public int f2237P = 0;

    /* renamed from: Q  reason: collision with root package name */
    public final b f2238Q;

    /* renamed from: R  reason: collision with root package name */
    public final a f2239R = new a(this);

    /* renamed from: a  reason: collision with root package name */
    public final Context f2240a;

    /* renamed from: b  reason: collision with root package name */
    public final O f2241b;

    /* renamed from: c  reason: collision with root package name */
    public final Window f2242c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2243d;

    /* renamed from: e  reason: collision with root package name */
    public CharSequence f2244e;

    /* renamed from: f  reason: collision with root package name */
    public CharSequence f2245f;

    /* renamed from: g  reason: collision with root package name */
    public RecycleListView f2246g;
    public View h;

    /* renamed from: i  reason: collision with root package name */
    public int f2247i;

    /* renamed from: j  reason: collision with root package name */
    public int f2248j;

    /* renamed from: k  reason: collision with root package name */
    public int f2249k;

    /* renamed from: l  reason: collision with root package name */
    public int f2250l;

    /* renamed from: m  reason: collision with root package name */
    public int f2251m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f2252n = false;

    /* renamed from: o  reason: collision with root package name */
    public Button f2253o;

    /* renamed from: p  reason: collision with root package name */
    public CharSequence f2254p;

    /* renamed from: q  reason: collision with root package name */
    public Message f2255q;

    /* renamed from: r  reason: collision with root package name */
    public Drawable f2256r;

    /* renamed from: s  reason: collision with root package name */
    public Button f2257s;

    /* renamed from: t  reason: collision with root package name */
    public CharSequence f2258t;

    /* renamed from: u  reason: collision with root package name */
    public Message f2259u;

    /* renamed from: v  reason: collision with root package name */
    public Drawable f2260v;

    /* renamed from: w  reason: collision with root package name */
    public Button f2261w;

    /* renamed from: x  reason: collision with root package name */
    public CharSequence f2262x;

    /* renamed from: y  reason: collision with root package name */
    public Message f2263y;

    /* renamed from: z  reason: collision with root package name */
    public Drawable f2264z;

    public static class RecycleListView extends ListView {

        /* renamed from: a  reason: collision with root package name */
        public final int f2265a;

        /* renamed from: b  reason: collision with root package name */
        public final int f2266b;

        public RecycleListView(Context context) {
            this(context, (AttributeSet) null);
        }

        public void setHasDecor(boolean z2, boolean z3) {
            int i2;
            int i3;
            if (!z3 || !z2) {
                int paddingLeft = getPaddingLeft();
                if (z2) {
                    i2 = getPaddingTop();
                } else {
                    i2 = this.f2265a;
                }
                int paddingRight = getPaddingRight();
                if (z3) {
                    i3 = getPaddingBottom();
                } else {
                    i3 = this.f2266b;
                }
                setPadding(paddingLeft, i2, paddingRight, i3);
            }
        }

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0412a.f5174u);
            this.f2266b = obtainStyledAttributes.getDimensionPixelOffset(0, -1);
            this.f2265a = obtainStyledAttributes.getDimensionPixelOffset(1, -1);
        }
    }

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final Context f2267a;

        /* renamed from: b  reason: collision with root package name */
        public final LayoutInflater f2268b;

        /* renamed from: c  reason: collision with root package name */
        public Drawable f2269c;

        /* renamed from: d  reason: collision with root package name */
        public CharSequence f2270d;

        /* renamed from: e  reason: collision with root package name */
        public View f2271e;

        /* renamed from: f  reason: collision with root package name */
        public m f2272f;

        /* renamed from: g  reason: collision with root package name */
        public ListAdapter f2273g;
        public DialogInterface.OnClickListener h;

        /* renamed from: i  reason: collision with root package name */
        public boolean f2274i;

        /* renamed from: j  reason: collision with root package name */
        public int f2275j = -1;

        public a(Context context) {
            this.f2267a = context;
            this.f2268b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        public void apply(AlertController alertController) {
            int i2;
            View view = this.f2271e;
            if (view != null) {
                alertController.setCustomTitle(view);
            } else {
                CharSequence charSequence = this.f2270d;
                if (charSequence != null) {
                    alertController.setTitle(charSequence);
                }
                Drawable drawable = this.f2269c;
                if (drawable != null) {
                    alertController.setIcon(drawable);
                }
            }
            if (this.f2273g != null) {
                RecycleListView recycleListView = (RecycleListView) this.f2268b.inflate(alertController.f2234L, (ViewGroup) null);
                if (this.f2274i) {
                    i2 = alertController.f2235M;
                } else {
                    i2 = alertController.N;
                }
                ListAdapter listAdapter = this.f2273g;
                if (listAdapter == null) {
                    listAdapter = new c(this.f2267a, i2, 16908308, (CharSequence[]) null);
                }
                alertController.f2230H = listAdapter;
                alertController.f2231I = this.f2275j;
                if (this.h != null) {
                    recycleListView.setOnItemClickListener(new b(this, alertController));
                }
                if (this.f2274i) {
                    recycleListView.setChoiceMode(1);
                }
                alertController.f2246g = recycleListView;
            }
        }
    }

    public static final class b extends Handler {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference f2276a;

        public b(DialogInterface dialogInterface) {
            this.f2276a = new WeakReference(dialogInterface);
        }

        public void handleMessage(Message message) {
            int i2 = message.what;
            if (i2 == -3 || i2 == -2 || i2 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.f2276a.get(), message.what);
            } else if (i2 == 1) {
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    public static class c extends ArrayAdapter {
        public c(Context context, int i2, int i3, CharSequence[] charSequenceArr) {
            super(context, i2, i3, charSequenceArr);
        }

        public final long getItemId(int i2) {
            return (long) i2;
        }

        public final boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, O o2, Window window) {
        this.f2240a = context;
        this.f2241b = o2;
        this.f2242c = window;
        this.f2238Q = new b(o2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, C0412a.f5159e, R.attr.alertDialogStyle, 0);
        this.f2232J = obtainStyledAttributes.getResourceId(0, 0);
        this.f2233K = obtainStyledAttributes.getResourceId(2, 0);
        this.f2234L = obtainStyledAttributes.getResourceId(4, 0);
        obtainStyledAttributes.getResourceId(5, 0);
        this.f2235M = obtainStyledAttributes.getResourceId(7, 0);
        this.N = obtainStyledAttributes.getResourceId(3, 0);
        this.f2236O = obtainStyledAttributes.getBoolean(6, true);
        this.f2243d = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        obtainStyledAttributes.recycle();
        o2.b().f(1);
    }

    public static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    public static void b(View view, View view2, View view3) {
        int i2;
        int i3 = 4;
        if (view2 != null) {
            if (view.canScrollVertically(-1)) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            view2.setVisibility(i2);
        }
        if (view3 != null) {
            if (view.canScrollVertically(1)) {
                i3 = 0;
            }
            view3.setVisibility(i3);
        }
    }

    public static ViewGroup c(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    public void installContent() {
        boolean z2;
        boolean z3;
        View view;
        boolean z4;
        boolean z5;
        boolean z6;
        char c3;
        ListAdapter listAdapter;
        View view2;
        View view3;
        View findViewById;
        int i2 = this.f2232J;
        int i3 = this.f2233K;
        if (i3 != 0 && this.f2237P == 1) {
            i2 = i3;
        }
        this.f2241b.setContentView(i2);
        Window window = this.f2242c;
        View findViewById2 = window.findViewById(R.id.parentPanel);
        View findViewById3 = findViewById2.findViewById(R.id.topPanel);
        View findViewById4 = findViewById2.findViewById(R.id.contentPanel);
        View findViewById5 = findViewById2.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) findViewById2.findViewById(R.id.customPanel);
        View view4 = this.h;
        Context context = this.f2240a;
        if (view4 == null) {
            if (this.f2247i != 0) {
                view4 = LayoutInflater.from(context).inflate(this.f2247i, viewGroup, false);
            } else {
                view4 = null;
            }
        }
        if (view4 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 || !a(view4)) {
            window.setFlags(131072, 131072);
        }
        if (z2) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(R.id.custom);
            frameLayout.addView(view4, new ViewGroup.LayoutParams(-1, -1));
            if (this.f2252n) {
                frameLayout.setPadding(this.f2248j, this.f2249k, this.f2250l, this.f2251m);
            }
            if (this.f2246g != null) {
                ((d.a) viewGroup.getLayoutParams()).weight = 0.0f;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View findViewById6 = viewGroup.findViewById(R.id.topPanel);
        View findViewById7 = viewGroup.findViewById(R.id.contentPanel);
        View findViewById8 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup c4 = c(findViewById6, findViewById3);
        ViewGroup c5 = c(findViewById7, findViewById4);
        ViewGroup c6 = c(findViewById8, findViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R.id.scrollView);
        this.f2223A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.f2223A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) c5.findViewById(16908299);
        this.f2228F = textView;
        if (textView != null) {
            CharSequence charSequence = this.f2245f;
            if (charSequence != null) {
                textView.setText(charSequence);
            } else {
                textView.setVisibility(8);
                this.f2223A.removeView(this.f2228F);
                if (this.f2246g != null) {
                    ViewGroup viewGroup2 = (ViewGroup) this.f2223A.getParent();
                    int indexOfChild = viewGroup2.indexOfChild(this.f2223A);
                    viewGroup2.removeViewAt(indexOfChild);
                    viewGroup2.addView(this.f2246g, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    c5.setVisibility(8);
                }
            }
        }
        Button button = (Button) c6.findViewById(16908313);
        this.f2253o = button;
        a aVar = this.f2239R;
        button.setOnClickListener(aVar);
        boolean isEmpty = TextUtils.isEmpty(this.f2254p);
        int i4 = this.f2243d;
        if (!isEmpty || this.f2256r != null) {
            this.f2253o.setText(this.f2254p);
            Drawable drawable = this.f2256r;
            if (drawable != null) {
                drawable.setBounds(0, 0, i4, i4);
                this.f2253o.setCompoundDrawables(this.f2256r, (Drawable) null, (Drawable) null, (Drawable) null);
            }
            this.f2253o.setVisibility(0);
            z3 = true;
        } else {
            this.f2253o.setVisibility(8);
            z3 = false;
        }
        Button button2 = (Button) c6.findViewById(16908314);
        this.f2257s = button2;
        button2.setOnClickListener(aVar);
        if (!TextUtils.isEmpty(this.f2258t) || this.f2260v != null) {
            this.f2257s.setText(this.f2258t);
            Drawable drawable2 = this.f2260v;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, i4, i4);
                this.f2257s.setCompoundDrawables(this.f2260v, (Drawable) null, (Drawable) null, (Drawable) null);
            }
            this.f2257s.setVisibility(0);
            z3 |= true;
        } else {
            this.f2257s.setVisibility(8);
        }
        Button button3 = (Button) c6.findViewById(16908315);
        this.f2261w = button3;
        button3.setOnClickListener(aVar);
        if (!TextUtils.isEmpty(this.f2262x) || this.f2264z != null) {
            this.f2261w.setText(this.f2262x);
            Drawable drawable3 = this.f2264z;
            if (drawable3 != null) {
                drawable3.setBounds(0, 0, i4, i4);
                view = null;
                this.f2261w.setCompoundDrawables(this.f2264z, (Drawable) null, (Drawable) null, (Drawable) null);
            } else {
                view = null;
            }
            this.f2261w.setVisibility(0);
            z3 |= true;
        } else {
            this.f2261w.setVisibility(8);
            view = null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (z3) {
                Button button4 = this.f2253o;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button4.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button4.setLayoutParams(layoutParams);
            } else if (z3) {
                Button button5 = this.f2257s;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button5.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button5.setLayoutParams(layoutParams2);
            } else if (z3) {
                Button button6 = this.f2261w;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button6.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button6.setLayoutParams(layoutParams3);
            }
        }
        if (!z3) {
            c6.setVisibility(8);
        }
        if (this.f2229G != null) {
            c4.addView(this.f2229G, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R.id.title_template).setVisibility(8);
        } else {
            this.f2226D = (ImageView) window.findViewById(16908294);
            if (TextUtils.isEmpty(this.f2244e) || !this.f2236O) {
                window.findViewById(R.id.title_template).setVisibility(8);
                this.f2226D.setVisibility(8);
                c4.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                this.f2227E = textView2;
                textView2.setText(this.f2244e);
                int i5 = this.f2224B;
                if (i5 != 0) {
                    this.f2226D.setImageResource(i5);
                } else {
                    Drawable drawable4 = this.f2225C;
                    if (drawable4 != null) {
                        this.f2226D.setImageDrawable(drawable4);
                    } else {
                        this.f2227E.setPadding(this.f2226D.getPaddingLeft(), this.f2226D.getPaddingTop(), this.f2226D.getPaddingRight(), this.f2226D.getPaddingBottom());
                        this.f2226D.setVisibility(8);
                    }
                }
            }
        }
        if (viewGroup.getVisibility() != 8) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (c4 == null || c4.getVisibility() == 8) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (c6.getVisibility() != 8) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (!z6 && (findViewById = c5.findViewById(R.id.textSpacerNoButtons)) != null) {
            findViewById.setVisibility(0);
        }
        if (z5) {
            NestedScrollView nestedScrollView2 = this.f2223A;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            if (this.f2245f == null && this.f2246g == null) {
                view3 = view;
            } else {
                view3 = c4.findViewById(R.id.titleDividerNoCustom);
            }
            c3 = 0;
            if (view3 != null) {
                view3.setVisibility(0);
            }
        } else {
            c3 = 0;
            View findViewById9 = c5.findViewById(R.id.textSpacerNoTitle);
            if (findViewById9 != null) {
                findViewById9.setVisibility(0);
            }
        }
        RecycleListView recycleListView = this.f2246g;
        if (recycleListView instanceof RecycleListView) {
            recycleListView.setHasDecor(z5, z6);
        }
        if (!z4) {
            View view5 = this.f2246g;
            if (view5 == null) {
                view5 = this.f2223A;
            }
            if (view5 != null) {
                if (z6) {
                    c3 = 2;
                }
                boolean z7 = z5 | c3;
                View findViewById10 = window.findViewById(R.id.scrollIndicatorUp);
                View findViewById11 = window.findViewById(R.id.scrollIndicatorDown);
                if (Build.VERSION.SDK_INT >= 23) {
                    C0167x0.setScrollIndicators(view5, z7 ? 1 : 0, 3);
                    if (findViewById10 != null) {
                        c5.removeView(findViewById10);
                    }
                    if (findViewById11 != null) {
                        c5.removeView(findViewById11);
                    }
                } else {
                    if (findViewById10 != null && (!z7 || !true)) {
                        c5.removeView(findViewById10);
                        findViewById10 = view;
                    }
                    if (findViewById11 == null || (z7 && true)) {
                        view2 = findViewById11;
                    } else {
                        c5.removeView(findViewById11);
                        view2 = view;
                    }
                    if (!(findViewById10 == null && view2 == null)) {
                        if (this.f2245f != null) {
                            this.f2223A.setOnScrollChangeListener(new C0431e(findViewById10, view2));
                            this.f2223A.post(new C0432f(this, findViewById10, view2));
                        } else {
                            RecycleListView recycleListView2 = this.f2246g;
                            if (recycleListView2 != null) {
                                recycleListView2.setOnScrollListener(new C0433g(findViewById10, view2));
                                this.f2246g.post(new C0434h(this, findViewById10, view2));
                            } else {
                                if (findViewById10 != null) {
                                    c5.removeView(findViewById10);
                                }
                                if (view2 != null) {
                                    c5.removeView(view2);
                                }
                            }
                        }
                    }
                }
            }
        }
        RecycleListView recycleListView3 = this.f2246g;
        if (recycleListView3 != null && (listAdapter = this.f2230H) != null) {
            recycleListView3.setAdapter(listAdapter);
            int i6 = this.f2231I;
            if (i6 > -1) {
                recycleListView3.setItemChecked(i6, true);
                recycleListView3.setSelection(i6);
            }
        }
    }

    public void setButton(int i2, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.f2238Q.obtainMessage(i2, onClickListener);
        }
        if (i2 == -3) {
            this.f2262x = charSequence;
            this.f2263y = message;
            this.f2264z = drawable;
        } else if (i2 == -2) {
            this.f2258t = charSequence;
            this.f2259u = message;
            this.f2260v = drawable;
        } else if (i2 == -1) {
            this.f2254p = charSequence;
            this.f2255q = message;
            this.f2256r = drawable;
        } else {
            throw new IllegalArgumentException("Button does not exist");
        }
    }

    public void setButtonPanelLayoutHint(int i2) {
        this.f2237P = i2;
    }

    public void setCustomTitle(View view) {
        this.f2229G = view;
    }

    public void setIcon(int i2) {
        this.f2225C = null;
        this.f2224B = i2;
        ImageView imageView = this.f2226D;
        if (imageView == null) {
            return;
        }
        if (i2 != 0) {
            imageView.setVisibility(0);
            this.f2226D.setImageResource(this.f2224B);
            return;
        }
        imageView.setVisibility(8);
    }

    public void setMessage(CharSequence charSequence) {
        this.f2245f = charSequence;
        TextView textView = this.f2228F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.f2244e = charSequence;
        TextView textView = this.f2227E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void setView(int i2) {
        this.h = null;
        this.f2247i = i2;
        this.f2252n = false;
    }

    public void setView(View view) {
        this.h = view;
        this.f2247i = 0;
        this.f2252n = false;
    }

    public void setIcon(Drawable drawable) {
        this.f2225C = drawable;
        this.f2224B = 0;
        ImageView imageView = this.f2226D;
        if (imageView == null) {
            return;
        }
        if (drawable != null) {
            imageView.setVisibility(0);
            this.f2226D.setImageDrawable(drawable);
            return;
        }
        imageView.setVisibility(8);
    }

    public void setView(View view, int i2, int i3, int i4, int i5) {
        this.h = view;
        this.f2247i = 0;
        this.f2252n = true;
        this.f2248j = i2;
        this.f2249k = i3;
        this.f2250l = i4;
        this.f2251m = i5;
    }
}
