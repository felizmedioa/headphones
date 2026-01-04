package com.google.android.material.timepicker;

import android.text.Editable;
import android.text.TextUtils;
import com.google.android.material.chip.Chip;
import o1.E;

public final class a extends E {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ChipTextInputComboView f4918a;

    public a(ChipTextInputComboView chipTextInputComboView) {
        this.f4918a = chipTextInputComboView;
    }

    public void afterTextChanged(Editable editable) {
        boolean isEmpty = TextUtils.isEmpty(editable);
        ChipTextInputComboView chipTextInputComboView = this.f4918a;
        if (isEmpty) {
            chipTextInputComboView.f4877a.setText(chipTextInputComboView.a("00"));
            return;
        }
        int i2 = ChipTextInputComboView.f4876e;
        String a3 = chipTextInputComboView.a(editable);
        Chip chip = chipTextInputComboView.f4877a;
        if (TextUtils.isEmpty(a3)) {
            a3 = chipTextInputComboView.a("00");
        }
        chip.setText(a3);
    }
}
