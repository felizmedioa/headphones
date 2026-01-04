package com.google.android.material.timepicker;

import S.C0123b;
import S.C0167x0;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.material.chip.Chip;
import com.google.android.material.textfield.TextInputLayout;
import com.syrstore.buds3prosamsung.R;
import java.lang.reflect.Method;
import java.util.Arrays;
import o1.M;

class ChipTextInputComboView extends FrameLayout implements Checkable {

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ int f4876e = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Chip f4877a;

    /* renamed from: b  reason: collision with root package name */
    public final EditText f4878b;

    /* renamed from: c  reason: collision with root package name */
    public final a f4879c;

    /* renamed from: d  reason: collision with root package name */
    public final TextView f4880d;

    public ChipTextInputComboView(Context context) {
        this(context, (AttributeSet) null);
    }

    public final String a(CharSequence charSequence) {
        try {
            return String.format(getResources().getConfiguration().locale, "%02d", new Object[]{Integer.valueOf(Integer.parseInt(String.valueOf(charSequence)))});
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public void addInputFilter(InputFilter inputFilter) {
        EditText editText = this.f4878b;
        InputFilter[] filters = editText.getFilters();
        InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
        inputFilterArr[filters.length] = inputFilter;
        editText.setFilters(inputFilterArr);
    }

    public final boolean isChecked() {
        return this.f4877a.isChecked();
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (Build.VERSION.SDK_INT >= 24) {
            this.f4878b.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
        }
    }

    public void setChecked(boolean z2) {
        int i2;
        int i3;
        Chip chip = this.f4877a;
        chip.setChecked(z2);
        if (z2) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        EditText editText = this.f4878b;
        editText.setVisibility(i2);
        if (z2) {
            i3 = 8;
        } else {
            i3 = 0;
        }
        chip.setVisibility(i3);
        if (chip.isChecked()) {
            M.requestFocusAndShowKeyboard(editText, false);
        }
    }

    public void setChipDelegate(C0123b bVar) {
        C0167x0.setAccessibilityDelegate(this.f4877a, bVar);
    }

    public void setCursorVisible(boolean z2) {
        this.f4878b.setCursorVisible(z2);
    }

    public void setHelperText(CharSequence charSequence) {
        this.f4880d.setText(charSequence);
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f4877a.setOnClickListener(onClickListener);
    }

    public void setTag(int i2, Object obj) {
        this.f4877a.setTag(i2, obj);
    }

    public void setText(CharSequence charSequence) {
        String a3 = a(charSequence);
        this.f4877a.setText(a3);
        if (!TextUtils.isEmpty(a3)) {
            a aVar = this.f4879c;
            EditText editText = this.f4878b;
            editText.removeTextChangedListener(aVar);
            editText.setText(a3);
            editText.addTextChangedListener(aVar);
        }
    }

    public void toggle() {
        this.f4877a.toggle();
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        LayoutInflater from = LayoutInflater.from(context);
        Chip chip = (Chip) from.inflate(R.layout.material_time_chip, this, false);
        this.f4877a = chip;
        chip.setAccessibilityClassName("android.view.View");
        TextInputLayout textInputLayout = (TextInputLayout) from.inflate(R.layout.material_time_input, this, false);
        EditText editText = textInputLayout.getEditText();
        this.f4878b = editText;
        editText.setVisibility(4);
        a aVar = new a(this);
        this.f4879c = aVar;
        editText.addTextChangedListener(aVar);
        if (Build.VERSION.SDK_INT >= 24) {
            editText.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
        }
        addView(chip);
        addView(textInputLayout);
        TextView textView = (TextView) findViewById(R.id.material_label);
        this.f4880d = textView;
        Method method = C0167x0.f1675a;
        editText.setId(View.generateViewId());
        C0167x0.setLabelFor(textView, editText.getId());
        editText.setSaveEnabled(false);
        editText.setLongClickable(false);
    }
}
