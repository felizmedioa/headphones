package androidx.emoji2.text;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

public final class A extends ContentObserver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ B f2968a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public A(B b3, Handler handler) {
        super(handler);
        this.f2968a = b3;
    }

    public void onChange(boolean z2, Uri uri) {
        this.f2968a.b();
    }
}
