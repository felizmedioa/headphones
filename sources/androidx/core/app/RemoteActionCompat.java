package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import s0.C0713c;

public final class RemoteActionCompat implements C0713c {

    /* renamed from: a  reason: collision with root package name */
    public IconCompat f2922a;

    /* renamed from: b  reason: collision with root package name */
    public CharSequence f2923b;

    /* renamed from: c  reason: collision with root package name */
    public CharSequence f2924c;

    /* renamed from: d  reason: collision with root package name */
    public PendingIntent f2925d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f2926e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f2927f;

    public RemoteActionCompat(IconCompat iconCompat, CharSequence charSequence, CharSequence charSequence2, PendingIntent pendingIntent) {
        iconCompat.getClass();
        this.f2922a = iconCompat;
        charSequence.getClass();
        this.f2923b = charSequence;
        charSequence2.getClass();
        this.f2924c = charSequence2;
        pendingIntent.getClass();
        this.f2925d = pendingIntent;
        this.f2926e = true;
        this.f2927f = true;
    }

    public void setEnabled(boolean z2) {
        this.f2926e = z2;
    }

    public void setShouldShowIcon(boolean z2) {
        this.f2927f = z2;
    }

    public RemoteActionCompat() {
    }

    public RemoteActionCompat(RemoteActionCompat remoteActionCompat) {
        remoteActionCompat.getClass();
        this.f2922a = remoteActionCompat.f2922a;
        this.f2923b = remoteActionCompat.f2923b;
        this.f2924c = remoteActionCompat.f2924c;
        this.f2925d = remoteActionCompat.f2925d;
        this.f2926e = remoteActionCompat.f2926e;
        this.f2927f = remoteActionCompat.f2927f;
    }
}
