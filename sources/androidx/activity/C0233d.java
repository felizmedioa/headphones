package androidx.activity;

import Q1.l;

/* renamed from: androidx.activity.d  reason: case insensitive filesystem */
public final /* synthetic */ class C0233d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2188a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ComponentActivity f2189b;

    public /* synthetic */ C0233d(ComponentActivity componentActivity, int i2) {
        this.f2188a = i2;
        this.f2189b = componentActivity;
    }

    public final void run() {
        ComponentActivity componentActivity = this.f2189b;
        switch (this.f2188a) {
            case 0:
                int i2 = ComponentActivity.f2157a;
                componentActivity.invalidateMenu();
                return;
            default:
                try {
                    C0233d.super.onBackPressed();
                    return;
                } catch (IllegalStateException e2) {
                    if (!l.a(e2.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e2;
                    }
                    return;
                } catch (NullPointerException e3) {
                    if (!l.a(e3.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e3;
                    }
                    return;
                }
        }
    }
}
