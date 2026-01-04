package g;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.app.AlertController;
import androidx.core.widget.NestedScrollView;
import com.syrstore.buds3prosamsung.R;

/* renamed from: g.i  reason: case insensitive filesystem */
public final class C0435i extends O implements DialogInterface {

    /* renamed from: f  reason: collision with root package name */
    public final AlertController f5426f = new AlertController(getContext(), this, getWindow());

    public C0435i(Context context, int i2) {
        super(context, e(context, i2));
    }

    public static int e(Context context, int i2) {
        if (((i2 >>> 24) & 255) >= 1) {
            return i2;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f5426f.installContent();
    }

    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f5426f.f2223A;
        if (nestedScrollView == null || !nestedScrollView.e(keyEvent)) {
            return super.onKeyDown(i2, keyEvent);
        }
        return true;
    }

    public final boolean onKeyUp(int i2, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f5426f.f2223A;
        if (nestedScrollView == null || !nestedScrollView.e(keyEvent)) {
            return super.onKeyUp(i2, keyEvent);
        }
        return true;
    }

    public void setButton(int i2, CharSequence charSequence, Message message) {
        this.f5426f.setButton(i2, charSequence, (DialogInterface.OnClickListener) null, message, (Drawable) null);
    }

    public void setCustomTitle(View view) {
        this.f5426f.setCustomTitle(view);
    }

    public void setIcon(int i2) {
        this.f5426f.setIcon(i2);
    }

    public void setIconAttribute(int i2) {
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(i2, typedValue, true);
        this.f5426f.setIcon(typedValue.resourceId);
    }

    public void setMessage(CharSequence charSequence) {
        this.f5426f.setMessage(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f5426f.setTitle(charSequence);
    }

    public void setView(View view) {
        this.f5426f.setView(view);
    }

    public void setButton(int i2, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        this.f5426f.setButton(i2, charSequence, onClickListener, (Message) null, (Drawable) null);
    }

    public void setIcon(Drawable drawable) {
        this.f5426f.setIcon(drawable);
    }

    public void setView(View view, int i2, int i3, int i4, int i5) {
        this.f5426f.setView(view, i2, i3, i4, i5);
    }

    public void setButton(int i2, CharSequence charSequence, Drawable drawable, DialogInterface.OnClickListener onClickListener) {
        this.f5426f.setButton(i2, charSequence, onClickListener, (Message) null, drawable);
    }
}
