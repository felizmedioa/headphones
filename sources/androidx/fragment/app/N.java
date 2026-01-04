package androidx.fragment.app;

import H.C0090i;
import R.g;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;

public abstract class N extends K {

    /* renamed from: a  reason: collision with root package name */
    public final Activity f3212a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f3213b;

    /* renamed from: c  reason: collision with root package name */
    public final Handler f3214c;

    /* renamed from: d  reason: collision with root package name */
    public final C0267j0 f3215d;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public N(Context context, Handler handler, int i2) {
        this(context instanceof Activity ? (Activity) context : null, context, handler);
    }

    public View a(int i2) {
        return null;
    }

    public boolean b() {
        return true;
    }

    public void onDump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    @Deprecated
    public void onRequestPermissionsFromFragment(D d3, String[] strArr, int i2) {
    }

    public void onStartActivityFromFragment(D d3, @SuppressLint({"UnknownNullness"}) Intent intent, int i2) {
        onStartActivityFromFragment(d3, intent, i2, (Bundle) null);
    }

    @Deprecated
    public void onStartIntentSenderFromFragment(D d3, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5, Bundle bundle) {
        if (i2 == -1) {
            C0090i.startIntentSenderForResult(this.f3212a, intentSender, i2, intent, i3, i4, i5, bundle);
            return;
        }
        throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
    }

    public void onSupportInvalidateOptionsMenu() {
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [androidx.fragment.app.j0, androidx.fragment.app.FragmentManager] */
    public N(Activity activity, Context context, Handler handler) {
        this.f3215d = new FragmentManager();
        this.f3212a = activity;
        g.b(context, "context == null");
        this.f3213b = context;
        g.b(handler, "handler == null");
        this.f3214c = handler;
    }

    public void onStartActivityFromFragment(D d3, @SuppressLint({"UnknownNullness"}) Intent intent, int i2, Bundle bundle) {
        if (i2 == -1) {
            I.g.startActivity(this.f3213b, intent, bundle);
            return;
        }
        throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
    }
}
