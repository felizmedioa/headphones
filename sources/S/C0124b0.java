package S;

import B0.q;
import android.os.Build;
import android.view.View;
import android.view.WindowInsetsController;

/* renamed from: S.b0  reason: case insensitive filesystem */
public final class C0124b0 {

    /* renamed from: a  reason: collision with root package name */
    public final q f1605a;

    /* JADX WARNING: type inference failed for: r0v2, types: [S.a0, B0.q] */
    public C0124b0(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            ? qVar = new q(5, view);
            qVar.f1599c = view;
            this.f1605a = qVar;
            return;
        }
        this.f1605a = new q(5, view);
    }

    public void hide() {
        this.f1605a.m();
    }

    public void show() {
        this.f1605a.n();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [S.a0, B0.q] */
    public C0124b0(WindowInsetsController windowInsetsController) {
        ? qVar = new q(5, (Object) null);
        qVar.f1600d = windowInsetsController;
        this.f1605a = qVar;
    }
}
