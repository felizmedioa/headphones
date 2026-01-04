package n;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.c;
import g.C0435i;

public final class S implements Y, DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public C0435i f6033a;

    /* renamed from: b  reason: collision with root package name */
    public ListAdapter f6034b;

    /* renamed from: c  reason: collision with root package name */
    public CharSequence f6035c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ T f6036d;

    public S(T t2) {
        this.f6036d = t2;
    }

    public final boolean a() {
        C0435i iVar = this.f6033a;
        if (iVar != null) {
            return iVar.isShowing();
        }
        return false;
    }

    public final int b() {
        return 0;
    }

    public final int c() {
        return 0;
    }

    public final Drawable d() {
        return null;
    }

    public void dismiss() {
        C0435i iVar = this.f6033a;
        if (iVar != null) {
            iVar.dismiss();
            this.f6033a = null;
        }
    }

    public final CharSequence e() {
        return this.f6035c;
    }

    public void onClick(DialogInterface dialogInterface, int i2) {
        T t2 = this.f6036d;
        t2.setSelection(i2);
        if (t2.getOnItemClickListener() != null) {
            t2.performItemClick((View) null, i2, this.f6034b.getItemId(i2));
        }
        dismiss();
    }

    public void setAdapter(ListAdapter listAdapter) {
        this.f6034b = listAdapter;
    }

    public void setBackgroundDrawable(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    public void setHorizontalOffset(int i2) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    public void setHorizontalOriginalOffset(int i2) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    public void setPromptText(CharSequence charSequence) {
        this.f6035c = charSequence;
    }

    public void setVerticalOffset(int i2) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    public void show(int i2, int i3) {
        if (this.f6034b != null) {
            T t2 = this.f6036d;
            c cVar = new c(t2.getPopupContext());
            CharSequence charSequence = this.f6035c;
            AlertController.a aVar = cVar.f2280a;
            if (charSequence != null) {
                aVar.f2270d = charSequence;
            }
            ListAdapter listAdapter = this.f6034b;
            int selectedItemPosition = t2.getSelectedItemPosition();
            aVar.f2273g = listAdapter;
            aVar.h = this;
            aVar.f2275j = selectedItemPosition;
            aVar.f2274i = true;
            C0435i a3 = cVar.a();
            this.f6033a = a3;
            AlertController.RecycleListView recycleListView = a3.f5426f.f2246g;
            recycleListView.setTextDirection(i2);
            recycleListView.setTextAlignment(i3);
            this.f6033a.show();
        }
    }
}
