package com.google.android.material.datepicker;

import B0.g;
import S.C0123b;
import S.C0167x0;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import androidx.recyclerview.widget.B;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.syrstore.buds3prosamsung.R;

public final class s<S> extends D {

    /* renamed from: b0  reason: collision with root package name */
    public int f4589b0;

    /* renamed from: c0  reason: collision with root package name */
    public C0374b f4590c0;

    /* renamed from: d0  reason: collision with root package name */
    public C0377e f4591d0;

    /* renamed from: e0  reason: collision with root package name */
    public x f4592e0;

    /* renamed from: f0  reason: collision with root package name */
    public int f4593f0;

    /* renamed from: g0  reason: collision with root package name */
    public g f4594g0;

    /* renamed from: h0  reason: collision with root package name */
    public RecyclerView f4595h0;

    /* renamed from: i0  reason: collision with root package name */
    public RecyclerView f4596i0;

    /* renamed from: j0  reason: collision with root package name */
    public View f4597j0;

    /* renamed from: k0  reason: collision with root package name */
    public View f4598k0;

    /* renamed from: l0  reason: collision with root package name */
    public View f4599l0;

    /* renamed from: m0  reason: collision with root package name */
    public View f4600m0;

    public final View n(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i2;
        int i3;
        C0378f fVar;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(e(), this.f4589b0);
        this.f4594g0 = new g((Context) contextThemeWrapper);
        LayoutInflater cloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        x xVar = this.f4590c0.f4562a;
        if (u.x(contextThemeWrapper, 16843277)) {
            i3 = R.layout.mtrl_calendar_vertical;
            i2 = 1;
        } else {
            i3 = R.layout.mtrl_calendar_horizontal;
            i2 = 0;
        }
        View inflate = cloneInContext.inflate(i3, viewGroup, false);
        Resources resources = q().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(R.dimen.mtrl_calendar_navigation_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_days_of_week_height);
        int i4 = y.f4638d;
        int i5 = dimensionPixelOffset + dimensionPixelSize;
        inflate.setMinimumHeight(i5 + (resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_vertical_padding) * (i4 - 1)) + (resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * i4) + resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) inflate.findViewById(R.id.mtrl_calendar_days_of_week);
        C0167x0.setAccessibilityDelegate(gridView, new C0123b());
        int i6 = this.f4590c0.f4566e;
        if (i6 <= 0) {
            fVar = new C0378f();
        }
        gridView.setAdapter(fVar);
        gridView.setNumColumns(xVar.f4634d);
        gridView.setEnabled(false);
        this.f4596i0 = (RecyclerView) inflate.findViewById(R.id.mtrl_calendar_months);
        this.f4596i0.setLayoutManager(new C0382j(this, e(), i2, i2));
        this.f4596i0.setTag("MONTHS_VIEW_GROUP_TAG");
        B b3 = new B(contextThemeWrapper, this.f4590c0, this.f4591d0, new k(this));
        this.f4596i0.setAdapter(b3);
        int integer = contextThemeWrapper.getResources().getInteger(R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.mtrl_calendar_year_selector_frame);
        this.f4595h0 = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f4595h0.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f4595h0.setAdapter(new J(this));
            this.f4595h0.addItemDecoration(new m(this));
        }
        if (inflate.findViewById(R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) inflate.findViewById(R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            C0167x0.setAccessibilityDelegate(materialButton, new n(this));
            View findViewById = inflate.findViewById(R.id.month_navigation_previous);
            this.f4597j0 = findViewById;
            findViewById.setTag("NAVIGATION_PREV_TAG");
            View findViewById2 = inflate.findViewById(R.id.month_navigation_next);
            this.f4598k0 = findViewById2;
            findViewById2.setTag("NAVIGATION_NEXT_TAG");
            this.f4599l0 = inflate.findViewById(R.id.mtrl_calendar_year_selector_frame);
            this.f4600m0 = inflate.findViewById(R.id.mtrl_calendar_day_selector_frame);
            u(1);
            materialButton.setText(this.f4592e0.c());
            this.f4596i0.addOnScrollListener(new o(this, b3, materialButton));
            materialButton.setOnClickListener(new p(this));
            this.f4598k0.setOnClickListener(new q(this, b3));
            this.f4597j0.setOnClickListener(new C0379g(this, b3));
        }
        if (!u.x(contextThemeWrapper, 16843277)) {
            new B().attachToRecyclerView(this.f4596i0);
        }
        this.f4596i0.scrollToPosition(b3.f4551c.f4562a.d(this.f4592e0));
        C0167x0.setAccessibilityDelegate(this.f4596i0, new C0123b());
        return inflate;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = this.f3104g;
        }
        this.f4589b0 = bundle.getInt("THEME_RES_ID_KEY");
        if (bundle.getParcelable("GRID_SELECTOR_KEY") == null) {
            this.f4590c0 = (C0374b) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
            this.f4591d0 = (C0377e) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
            this.f4592e0 = (x) bundle.getParcelable("CURRENT_MONTH_KEY");
            return;
        }
        throw new ClassCastException();
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f4589b0);
        bundle.putParcelable("GRID_SELECTOR_KEY", (Parcelable) null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f4590c0);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f4591d0);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f4592e0);
    }

    public final void t(x xVar) {
        boolean z2;
        B b3 = (B) this.f4596i0.getAdapter();
        int d3 = b3.f4551c.f4562a.d(xVar);
        int d4 = d3 - b3.f4551c.f4562a.d(this.f4592e0);
        boolean z3 = false;
        if (Math.abs(d4) > 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (d4 > 0) {
            z3 = true;
        }
        this.f4592e0 = xVar;
        if (z2 && z3) {
            this.f4596i0.scrollToPosition(d3 - 3);
            this.f4596i0.post(new C0380h(this, d3));
        } else if (z2) {
            this.f4596i0.scrollToPosition(d3 + 3);
            this.f4596i0.post(new C0380h(this, d3));
        } else {
            this.f4596i0.post(new C0380h(this, d3));
        }
    }

    public final void u(int i2) {
        this.f4593f0 = i2;
        if (i2 == 2) {
            this.f4595h0.getLayoutManager().scrollToPosition(this.f4592e0.f4633c - ((J) this.f4595h0.getAdapter()).f4558c.f4590c0.f4562a.f4633c);
            this.f4599l0.setVisibility(0);
            this.f4600m0.setVisibility(8);
            this.f4597j0.setVisibility(8);
            this.f4598k0.setVisibility(8);
        } else if (i2 == 1) {
            this.f4599l0.setVisibility(8);
            this.f4600m0.setVisibility(0);
            this.f4597j0.setVisibility(0);
            this.f4598k0.setVisibility(0);
            t(this.f4592e0);
        }
    }
}
