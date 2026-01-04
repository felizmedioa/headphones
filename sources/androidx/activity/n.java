package androidx.activity;

import A1.C0019d;
import Q1.g;
import Q1.l;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.C0300o;
import androidx.lifecycle.C0302q;
import androidx.lifecycle.C0308x;
import androidx.lifecycle.C0309y;
import androidx.lifecycle.c0;
import androidx.savedstate.a;
import n0.C0598c;
import n0.C0599d;
import n0.C0600e;

public class n extends Dialog implements C0308x, D, C0599d {

    /* renamed from: a  reason: collision with root package name */
    public C0309y f2203a;

    /* renamed from: b  reason: collision with root package name */
    public final C0598c f2204b;

    /* renamed from: c  reason: collision with root package name */
    public final OnBackPressedDispatcher f2205c;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public n(Context context) {
        this(context, 0, 2, (g) null);
        l.checkNotNullParameter(context, "context");
    }

    public static void a(n nVar) {
        super.onBackPressed();
    }

    public static /* synthetic */ void getOnBackPressedDispatcher$annotations() {
    }

    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        l.checkNotNullParameter(view, "view");
        initializeViewTreeOwners();
        super.addContentView(view, layoutParams);
    }

    public final C0302q getLifecycle() {
        C0309y yVar = this.f2203a;
        if (yVar != null) {
            return yVar;
        }
        C0309y yVar2 = new C0309y(this);
        this.f2203a = yVar2;
        return yVar2;
    }

    public final OnBackPressedDispatcher getOnBackPressedDispatcher() {
        return this.f2205c;
    }

    public final a getSavedStateRegistry() {
        return this.f2204b.f6275b;
    }

    public void initializeViewTreeOwners() {
        Window window = getWindow();
        l.checkNotNull(window);
        View decorView = window.getDecorView();
        l.checkNotNullExpressionValue(decorView, "window!!.decorView");
        c0.set(decorView, this);
        Window window2 = getWindow();
        l.checkNotNull(window2);
        View decorView2 = window2.getDecorView();
        l.checkNotNullExpressionValue(decorView2, "window!!.decorView");
        F.set(decorView2, this);
        Window window3 = getWindow();
        l.checkNotNull(window3);
        View decorView3 = window3.getDecorView();
        l.checkNotNullExpressionValue(decorView3, "window!!.decorView");
        C0600e.set(decorView3, this);
    }

    public void onBackPressed() {
        this.f2205c.onBackPressed();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher e2 = getOnBackInvokedDispatcher();
            l.checkNotNullExpressionValue(e2, "onBackInvokedDispatcher");
            this.f2205c.setOnBackInvokedDispatcher(e2);
        }
        this.f2204b.performRestore(bundle);
        C0309y yVar = this.f2203a;
        if (yVar == null) {
            yVar = new C0309y(this);
            this.f2203a = yVar;
        }
        yVar.handleLifecycleEvent(C0300o.ON_CREATE);
    }

    public final Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        l.checkNotNullExpressionValue(onSaveInstanceState, "super.onSaveInstanceState()");
        this.f2204b.performSave(onSaveInstanceState);
        return onSaveInstanceState;
    }

    public void onStart() {
        super.onStart();
        C0309y yVar = this.f2203a;
        if (yVar == null) {
            yVar = new C0309y(this);
            this.f2203a = yVar;
        }
        yVar.handleLifecycleEvent(C0300o.ON_RESUME);
    }

    public void onStop() {
        C0309y yVar = this.f2203a;
        if (yVar == null) {
            yVar = new C0309y(this);
            this.f2203a = yVar;
        }
        yVar.handleLifecycleEvent(C0300o.ON_DESTROY);
        this.f2203a = null;
        super.onStop();
    }

    public void setContentView(int i2) {
        initializeViewTreeOwners();
        super.setContentView(i2);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(Context context, int i2, int i3, g gVar) {
        this(context, (i3 & 2) != 0 ? 0 : i2);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n(Context context, int i2) {
        super(context, i2);
        l.checkNotNullParameter(context, "context");
        C0598c.f6273d.getClass();
        this.f2204b = C0598c.a.a(this);
        this.f2205c = new OnBackPressedDispatcher(new C0019d(5, this));
    }

    public void setContentView(View view) {
        l.checkNotNullParameter(view, "view");
        initializeViewTreeOwners();
        super.setContentView(view);
    }

    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        l.checkNotNullParameter(view, "view");
        initializeViewTreeOwners();
        super.setContentView(view, layoutParams);
    }
}
