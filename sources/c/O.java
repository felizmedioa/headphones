package C;

import J.o;
import Q1.l;
import android.graphics.Typeface;
import android.util.Log;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import g.C0443q;

public final /* synthetic */ class O implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f481a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f482b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f483c;

    public /* synthetic */ O(int i2, Object obj, Object obj2) {
        this.f481a = i2;
        this.f482b = obj;
        this.f483c = obj2;
    }

    public final void run() {
        switch (this.f481a) {
            case 0:
                Q q2 = (Q) this.f482b;
                int i2 = q2.f510p;
                View[] viewArr = (View[]) this.f483c;
                if (i2 != -1) {
                    for (View tag : viewArr) {
                        tag.setTag(q2.f510p, Long.valueOf(System.nanoTime()));
                    }
                }
                if (q2.f511q != -1) {
                    for (View tag2 : viewArr) {
                        tag2.setTag(q2.f511q, (Object) null);
                    }
                    return;
                }
                return;
            case 1:
                ((o) this.f482b).onFontRetrieved((Typeface) this.f483c);
                return;
            case 2:
                ComponentActivity.access$addObserverForBackInvoker((ComponentActivity) this.f482b, (OnBackPressedDispatcher) this.f483c);
                return;
            case 3:
                Runnable runnable = (Runnable) this.f483c;
                C0443q qVar = (C0443q) this.f482b;
                qVar.getClass();
                try {
                    runnable.run();
                    return;
                } finally {
                    qVar.a();
                }
            default:
                g0.o oVar = (g0.o) this.f483c;
                l.checkNotNullParameter(oVar, "$violation");
                Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in " + ((String) this.f482b), oVar);
                throw oVar;
        }
    }
}
