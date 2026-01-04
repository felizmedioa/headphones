package f1;

import T.h;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import b0.C0341c;
import com.google.android.material.chip.Chip;
import com.syrstore.buds3prosamsung.R;
import java.util.ArrayList;

/* renamed from: f1.d  reason: case insensitive filesystem */
public final class C0417d extends C0341c {

    /* renamed from: q  reason: collision with root package name */
    public final /* synthetic */ Chip f5185q;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0417d(Chip chip, Chip chip2) {
        super(chip2);
        this.f5185q = chip;
    }

    public final void h(ArrayList arrayList) {
        C0419f fVar;
        arrayList.add(0);
        Rect rect = Chip.f4528x;
        Chip chip = this.f5185q;
        if (chip.c() && (fVar = chip.f4531e) != null && fVar.f5206L && chip.h != null) {
            arrayList.add(1);
        }
    }

    public final boolean k(int i2, int i3) {
        boolean z2 = false;
        if (i3 == 16) {
            Chip chip = this.f5185q;
            if (i2 == 0) {
                return chip.performClick();
            }
            if (i2 == 1) {
                chip.playSoundEffect(0);
                View.OnClickListener onClickListener = chip.h;
                if (onClickListener != null) {
                    onClickListener.onClick(chip);
                    z2 = true;
                }
                if (chip.f4545t) {
                    chip.f4544s.p(1, 1);
                }
            }
        }
        return z2;
    }

    public final void l(h hVar) {
        boolean z2;
        Chip chip = this.f5185q;
        C0419f fVar = chip.f4531e;
        if (fVar == null || !fVar.f5211R) {
            z2 = false;
        } else {
            z2 = true;
        }
        hVar.setCheckable(z2);
        hVar.setClickable(chip.isClickable());
        hVar.setClassName(chip.getAccessibilityClassName());
        CharSequence text = chip.getText();
        if (Build.VERSION.SDK_INT >= 23) {
            hVar.setText(text);
        } else {
            hVar.setContentDescription(text);
        }
    }

    public final void m(int i2, h hVar) {
        CharSequence charSequence = "";
        if (i2 == 1) {
            Chip chip = this.f5185q;
            CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                hVar.setContentDescription(closeIconContentDescription);
            } else {
                CharSequence text = chip.getText();
                Context context = chip.getContext();
                if (!TextUtils.isEmpty(text)) {
                    charSequence = text;
                }
                hVar.setContentDescription(context.getString(R.string.mtrl_chip_close_icon_content_description, new Object[]{charSequence}).trim());
            }
            hVar.setBoundsInParent(chip.getCloseIconTouchBoundsInt());
            hVar.addAction(h.a.f1701e);
            hVar.setEnabled(chip.isEnabled());
            return;
        }
        hVar.setContentDescription(charSequence);
        hVar.setBoundsInParent(Chip.f4528x);
    }

    public final void n(int i2, boolean z2) {
        if (i2 == 1) {
            Chip chip = this.f5185q;
            chip.f4539n = z2;
            chip.refreshDrawableState();
        }
    }
}
