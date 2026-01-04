package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.DialogInterface;

/* renamed from: androidx.fragment.app.s  reason: case insensitive filesystem */
public final class C0278s implements DialogInterface.OnCancelListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0282w f3332a;

    public C0278s(C0282w wVar) {
        this.f3332a = wVar;
    }

    @SuppressLint({"SyntheticAccessor"})
    public void onCancel(DialogInterface dialogInterface) {
        C0282w wVar = this.f3332a;
        Dialog dialog = wVar.f3366l0;
        if (dialog != null) {
            wVar.onCancel(dialog);
        }
    }
}
