package androidx.activity;

import C.O;
import P1.a;
import Q1.m;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.P;
import androidx.lifecycle.T;
import androidx.lifecycle.b0;

public final class l extends m implements a {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f2200b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ b0 f2201c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(b0 b0Var, int i2) {
        super(0);
        this.f2200b = i2;
        this.f2201c = b0Var;
    }

    public final Object b() {
        Bundle bundle;
        switch (this.f2200b) {
            case 0:
                ComponentActivity componentActivity = (ComponentActivity) this.f2201c;
                Application application = componentActivity.getApplication();
                if (componentActivity.getIntent() != null) {
                    bundle = componentActivity.getIntent().getExtras();
                } else {
                    bundle = null;
                }
                return new T(application, componentActivity, bundle);
            case 1:
                ComponentActivity componentActivity2 = (ComponentActivity) this.f2201c;
                return new o(componentActivity2.reportFullyDrawnExecutor, new m(componentActivity2));
            case 2:
                ComponentActivity componentActivity3 = (ComponentActivity) this.f2201c;
                OnBackPressedDispatcher onBackPressedDispatcher = new OnBackPressedDispatcher(new C0233d(componentActivity3, 1));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (!Q1.l.a(Looper.myLooper(), Looper.getMainLooper())) {
                        new Handler(Looper.getMainLooper()).post(new O(2, componentActivity3, onBackPressedDispatcher));
                    } else {
                        ComponentActivity.access$addObserverForBackInvoker(componentActivity3, onBackPressedDispatcher);
                    }
                }
                return onBackPressedDispatcher;
            default:
                return P.b(this.f2201c);
        }
    }
}
