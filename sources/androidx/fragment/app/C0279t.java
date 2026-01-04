package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.DialogInterface;

/* renamed from: androidx.fragment.app.t  reason: case insensitive filesystem */
public final class C0279t implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0282w f3334a;

    public C0279t(C0282w wVar) {
        this.f3334a = wVar;
    }

    @SuppressLint({"SyntheticAccessor"})
    public void onDismiss(DialogInterface dialogInterface) {
        C0282w wVar = this.f3334a;
        Dialog dialog = wVar.f3366l0;
        if (dialog != null) {
            wVar.onDismiss(dialog);
        }
    }
}
