package g;

import Y1.H;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.F;
import androidx.activity.n;
import androidx.lifecycle.c0;
import l.C0496a;
import l.C0497b;
import n0.C0600e;

public class O extends n implements C0439m {

    /* renamed from: d  reason: collision with root package name */
    public M f5341d;

    /* renamed from: e  reason: collision with root package name */
    public final N f5342e;

    public O(Context context) {
        this(context, 0);
    }

    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        b().addContentView(view, layoutParams);
    }

    public final C0444s b() {
        if (this.f5341d == null) {
            C0443q qVar = C0444s.f5435a;
            this.f5341d = new M(getContext(), getWindow(), this, this);
        }
        return this.f5341d;
    }

    public final void c() {
        c0.set(getWindow().getDecorView(), this);
        C0600e.set(getWindow().getDecorView(), this);
        F.set(getWindow().getDecorView(), this);
    }

    public final boolean d(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public void dismiss() {
        super.dismiss();
        b().onDestroy();
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return H.m(this.f5342e, getWindow().getDecorView(), this, keyEvent);
    }

    public final View findViewById(int i2) {
        M m2 = (M) b();
        m2.r();
        return m2.f5325l.findViewById(i2);
    }

    public void invalidateOptionsMenu() {
        b().invalidateOptionsMenu();
    }

    public void onCreate(Bundle bundle) {
        b().installViewFactory();
        super.onCreate(bundle);
        b().onCreate(bundle);
    }

    public final void onStop() {
        super.onStop();
        b().onStop();
    }

    public final C0497b onWindowStartingSupportActionMode(C0496a aVar) {
        return null;
    }

    public void setContentView(int i2) {
        c();
        b().setContentView(i2);
    }

    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        b().setTitle(charSequence);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public O(android.content.Context r5, int r6) {
        /*
            r4 = this;
            r0 = 1
            r1 = 2130903418(0x7f03017a, float:1.7413653E38)
            if (r6 != 0) goto L_0x0015
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            android.content.res.Resources$Theme r3 = r5.getTheme()
            r3.resolveAttribute(r1, r2, r0)
            int r2 = r2.resourceId
            goto L_0x0016
        L_0x0015:
            r2 = r6
        L_0x0016:
            r4.<init>(r5, r2)
            g.N r2 = new g.N
            r2.<init>(r4)
            r4.f5342e = r2
            g.s r2 = r4.b()
            if (r6 != 0) goto L_0x0034
            android.util.TypedValue r6 = new android.util.TypedValue
            r6.<init>()
            android.content.res.Resources$Theme r5 = r5.getTheme()
            r5.resolveAttribute(r1, r6, r0)
            int r6 = r6.resourceId
        L_0x0034:
            r2.setTheme(r6)
            r5 = 0
            r2.onCreate(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g.O.<init>(android.content.Context, int):void");
    }

    public void setContentView(View view) {
        c();
        b().setContentView(view);
    }

    public void setTitle(int i2) {
        super.setTitle(i2);
        b().setTitle(getContext().getString(i2));
    }

    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        c();
        b().setContentView(view, layoutParams);
    }

    public void onSupportActionModeFinished(C0497b bVar) {
    }

    public void onSupportActionModeStarted(C0497b bVar) {
    }
}
