package androidx.emoji2.text;

import android.os.Build;

/* renamed from: androidx.emoji2.text.c  reason: case insensitive filesystem */
public class C0238c {

    /* renamed from: a  reason: collision with root package name */
    public final C0239d f3004a;

    public C0238c(C0239d dVar) {
        if (dVar == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                dVar = new C0241f();
            } else {
                dVar = new C0240e();
            }
        }
        this.f3004a = dVar;
    }
}
