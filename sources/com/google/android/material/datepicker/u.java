package com.google.android.material.datepicker;

import A1.C0016a;
import S.C0123b;
import S.C0144l0;
import S.C0167x0;
import T0.b;
import V0.a;
import Y1.H;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.C0282w;
import com.google.android.material.internal.CheckableImageButton;
import com.syrstore.buds3prosamsung.R;
import j1.C0489a;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import k1.C0495c;
import o1.C0621i;
import s1.C0716c;
import w1.C0761h;

public final class u<S> extends C0282w {

    /* renamed from: A0  reason: collision with root package name */
    public CharSequence f4601A0;

    /* renamed from: B0  reason: collision with root package name */
    public boolean f4602B0;

    /* renamed from: C0  reason: collision with root package name */
    public int f4603C0;

    /* renamed from: D0  reason: collision with root package name */
    public int f4604D0;

    /* renamed from: E0  reason: collision with root package name */
    public CharSequence f4605E0;

    /* renamed from: F0  reason: collision with root package name */
    public int f4606F0;

    /* renamed from: G0  reason: collision with root package name */
    public CharSequence f4607G0;

    /* renamed from: H0  reason: collision with root package name */
    public int f4608H0;

    /* renamed from: I0  reason: collision with root package name */
    public CharSequence f4609I0;

    /* renamed from: J0  reason: collision with root package name */
    public int f4610J0;

    /* renamed from: K0  reason: collision with root package name */
    public CharSequence f4611K0;

    /* renamed from: L0  reason: collision with root package name */
    public TextView f4612L0;

    /* renamed from: M0  reason: collision with root package name */
    public CheckableImageButton f4613M0;

    /* renamed from: N0  reason: collision with root package name */
    public C0761h f4614N0;

    /* renamed from: O0  reason: collision with root package name */
    public boolean f4615O0;

    /* renamed from: P0  reason: collision with root package name */
    public CharSequence f4616P0;

    /* renamed from: Q0  reason: collision with root package name */
    public CharSequence f4617Q0;

    /* renamed from: q0  reason: collision with root package name */
    public final LinkedHashSet f4618q0 = new LinkedHashSet();

    /* renamed from: r0  reason: collision with root package name */
    public final LinkedHashSet f4619r0 = new LinkedHashSet();

    /* renamed from: s0  reason: collision with root package name */
    public final LinkedHashSet f4620s0 = new LinkedHashSet();

    /* renamed from: t0  reason: collision with root package name */
    public final LinkedHashSet f4621t0 = new LinkedHashSet();

    /* renamed from: u0  reason: collision with root package name */
    public int f4622u0;

    /* renamed from: v0  reason: collision with root package name */
    public D f4623v0;

    /* renamed from: w0  reason: collision with root package name */
    public C0374b f4624w0;

    /* renamed from: x0  reason: collision with root package name */
    public C0377e f4625x0;

    /* renamed from: y0  reason: collision with root package name */
    public s f4626y0;

    /* renamed from: z0  reason: collision with root package name */
    public int f4627z0;

    public static int w(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_content_padding);
        Calendar b3 = H.b();
        b3.set(5, 1);
        Calendar a3 = H.a(b3);
        a3.get(2);
        a3.get(1);
        int maximum = a3.getMaximum(7);
        a3.getActualMaximum(5);
        a3.getTimeInMillis();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_width) * maximum;
        return ((maximum - 1) * resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_horizontal_padding)) + dimensionPixelSize + (dimensionPixelOffset * 2);
    }

    public static boolean x(Context context, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(C0716c.c(context, R.attr.materialCalendarStyle, s.class.getCanonicalName()).data, new int[]{i2});
        boolean z2 = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return z2;
    }

    public void clearOnCancelListeners() {
        this.f4620s0.clear();
    }

    public void clearOnDismissListeners() {
        this.f4621t0.clear();
    }

    public void clearOnNegativeButtonClickListeners() {
        this.f4619r0.clear();
    }

    public void clearOnPositiveButtonClickListeners() {
        this.f4618q0.clear();
    }

    public final View n(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i2;
        String str;
        if (this.f4602B0) {
            i2 = R.layout.mtrl_picker_fullscreen;
        } else {
            i2 = R.layout.mtrl_picker_dialog;
        }
        View inflate = layoutInflater.inflate(i2, viewGroup);
        Context context = inflate.getContext();
        C0377e eVar = this.f4625x0;
        if (eVar != null) {
            eVar.initialize(context);
        }
        if (this.f4602B0) {
            inflate.findViewById(R.id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(w(context), -2));
        } else {
            inflate.findViewById(R.id.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(w(context), -1));
        }
        C0167x0.setAccessibilityLiveRegion((TextView) inflate.findViewById(R.id.mtrl_picker_header_selection_text), 1);
        this.f4613M0 = (CheckableImageButton) inflate.findViewById(R.id.mtrl_picker_header_toggle);
        this.f4612L0 = (TextView) inflate.findViewById(R.id.mtrl_picker_title_text);
        this.f4613M0.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.f4613M0;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842912}, H.q(context, R.drawable.material_ic_calendar_black_24dp));
        boolean z2 = false;
        stateListDrawable.addState(new int[0], H.q(context, R.drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        CheckableImageButton checkableImageButton2 = this.f4613M0;
        if (this.f4603C0 != 0) {
            z2 = true;
        }
        checkableImageButton2.setChecked(z2);
        C0167x0.setAccessibilityDelegate(this.f4613M0, (C0123b) null);
        CheckableImageButton checkableImageButton3 = this.f4613M0;
        if (this.f4603C0 == 1) {
            str = checkableImageButton3.getContext().getString(R.string.mtrl_picker_toggle_to_calendar_input_mode);
        } else {
            str = checkableImageButton3.getContext().getString(R.string.mtrl_picker_toggle_to_text_input_mode);
        }
        this.f4613M0.setContentDescription(str);
        this.f4613M0.setOnClickListener(new C0016a(3, this));
        Button button = (Button) inflate.findViewById(R.id.confirm_button);
        v();
        throw null;
    }

    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f4620s0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = this.f3104g;
        }
        this.f4622u0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        if (bundle.getParcelable("DATE_SELECTOR_KEY") == null) {
            this.f4624w0 = (C0374b) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
            this.f4625x0 = (C0377e) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
            this.f4627z0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
            this.f4601A0 = bundle.getCharSequence("TITLE_TEXT_KEY");
            this.f4603C0 = bundle.getInt("INPUT_MODE_KEY");
            this.f4604D0 = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
            this.f4605E0 = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
            this.f4606F0 = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
            this.f4607G0 = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
            this.f4608H0 = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
            this.f4609I0 = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
            this.f4610J0 = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
            this.f4611K0 = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
            CharSequence charSequence = this.f4601A0;
            if (charSequence == null) {
                charSequence = q().getResources().getText(this.f4627z0);
            }
            this.f4616P0 = charSequence;
            if (charSequence != null) {
                CharSequence[] split = TextUtils.split(String.valueOf(charSequence), "\n");
                if (split.length > 1) {
                    charSequence = split[0];
                }
            } else {
                charSequence = null;
            }
            this.f4617Q0 = charSequence;
            return;
        }
        throw new ClassCastException();
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.f4621t0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) this.f3082I;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    /* JADX WARNING: type inference failed for: r2v2, types: [java.lang.Object, com.google.android.material.datepicker.a] */
    public final void onSaveInstanceState(Bundle bundle) {
        x xVar;
        Bundle bundle2 = bundle;
        super.onSaveInstanceState(bundle);
        bundle2.putInt("OVERRIDE_THEME_RES_ID", this.f4622u0);
        x xVar2 = null;
        bundle2.putParcelable("DATE_SELECTOR_KEY", (Parcelable) null);
        C0374b bVar = this.f4624w0;
        ? obj = new Object();
        int i2 = C0373a.f4560b;
        int i3 = C0373a.f4560b;
        long j2 = bVar.f4562a.f4636f;
        long j3 = bVar.f4563b.f4636f;
        obj.f4561a = Long.valueOf(bVar.f4565d.f4636f);
        s sVar = this.f4626y0;
        if (sVar == null) {
            xVar = null;
        } else {
            xVar = sVar.f4592e0;
        }
        if (xVar != null) {
            obj.f4561a = Long.valueOf(xVar.f4636f);
        }
        Bundle bundle3 = new Bundle();
        bundle3.putParcelable("DEEP_COPY_VALIDATOR_KEY", bVar.f4564c);
        x b3 = x.b(j2);
        x b4 = x.b(j3);
        C0376d dVar = (C0376d) bundle3.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l2 = obj.f4561a;
        if (l2 != null) {
            xVar2 = x.b(l2.longValue());
        }
        bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", new C0374b(b3, b4, dVar, xVar2, bVar.f4566e));
        bundle2.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f4625x0);
        bundle2.putInt("TITLE_TEXT_RES_ID_KEY", this.f4627z0);
        bundle2.putCharSequence("TITLE_TEXT_KEY", this.f4601A0);
        bundle2.putInt("INPUT_MODE_KEY", this.f4603C0);
        bundle2.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f4604D0);
        bundle2.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f4605E0);
        bundle2.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f4606F0);
        bundle2.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f4607G0);
        bundle2.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f4608H0);
        bundle2.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f4609I0);
        bundle2.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f4610J0);
        bundle2.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f4611K0);
    }

    public void onStart() {
        CharSequence charSequence;
        Integer num;
        super.onStart();
        Dialog dialog = this.f3366l0;
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (this.f4602B0) {
                window.setLayout(-1, -1);
                window.setBackgroundDrawable(this.f4614N0);
                if (!this.f4615O0) {
                    View findViewById = r().findViewById(R.id.fullscreen_header);
                    ColorStateList b3 = C0495c.b(findViewById.getBackground());
                    if (b3 != null) {
                        num = Integer.valueOf(b3.getDefaultColor());
                    } else {
                        num = null;
                    }
                    C0621i.applyEdgeToEdge(window, true, num, (Integer) null);
                    C0167x0.setOnApplyWindowInsetsListener(findViewById, new b(findViewById, findViewById.getLayoutParams().height, findViewById.getPaddingTop()));
                    this.f4615O0 = true;
                }
            } else {
                window.setLayout(-2, -2);
                int dimensionPixelOffset = q().getResources().getDimensionPixelOffset(R.dimen.mtrl_calendar_dialog_background_inset);
                Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
                window.setBackgroundDrawable(new InsetDrawable(this.f4614N0, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
                View decorView = window.getDecorView();
                Dialog dialog2 = this.f3366l0;
                if (dialog2 != null) {
                    decorView.setOnTouchListener(new C0489a(dialog2, rect));
                } else {
                    throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
                }
            }
            q();
            int i2 = this.f4622u0;
            if (i2 != 0) {
                v();
                C0374b bVar = this.f4624w0;
                C0377e eVar = this.f4625x0;
                s sVar = new s();
                Bundle bundle = new Bundle();
                bundle.putInt("THEME_RES_ID_KEY", i2);
                bundle.putParcelable("GRID_SELECTOR_KEY", (Parcelable) null);
                bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar);
                bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", eVar);
                bundle.putParcelable("CURRENT_MONTH_KEY", bVar.f4565d);
                sVar.setArguments(bundle);
                this.f4626y0 = sVar;
                D d3 = sVar;
                if (this.f4603C0 == 1) {
                    v();
                    C0374b bVar2 = this.f4624w0;
                    D wVar = new w();
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("THEME_RES_ID_KEY", i2);
                    bundle2.putParcelable("DATE_SELECTOR_KEY", (Parcelable) null);
                    bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar2);
                    wVar.setArguments(bundle2);
                    d3 = wVar;
                }
                this.f4623v0 = d3;
                TextView textView = this.f4612L0;
                if (this.f4603C0 == 1 && q().getResources().getConfiguration().orientation == 2) {
                    charSequence = this.f4617Q0;
                } else {
                    charSequence = this.f4616P0;
                }
                textView.setText(charSequence);
                v();
                throw null;
            }
            v();
            throw null;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    public void onStop() {
        this.f4623v0.f4555a0.clear();
        super.onStop();
    }

    public final Dialog u() {
        Context q2 = q();
        q();
        int i2 = this.f4622u0;
        if (i2 != 0) {
            Dialog dialog = new Dialog(q2, i2);
            Context context = dialog.getContext();
            this.f4602B0 = x(context, 16843277);
            this.f4614N0 = new C0761h(context, (AttributeSet) null, R.attr.materialCalendarStyle, 2131821603);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, a.f1796u, R.attr.materialCalendarStyle, 2131821603);
            int color = obtainStyledAttributes.getColor(1, 0);
            obtainStyledAttributes.recycle();
            this.f4614N0.initializeElevationOverlay(context);
            this.f4614N0.setFillColor(ColorStateList.valueOf(color));
            C0761h hVar = this.f4614N0;
            View decorView = dialog.getWindow().getDecorView();
            Method method = C0167x0.f1675a;
            hVar.setElevation(C0144l0.i(decorView));
            return dialog;
        }
        v();
        throw null;
    }

    public final void v() {
        if (this.f3104g.getParcelable("DATE_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
    }
}
