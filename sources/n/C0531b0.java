package n;

import J.o;
import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* renamed from: n.b0  reason: case insensitive filesystem */
public final class C0531b0 extends o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6106a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f6107b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ WeakReference f6108c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0549h0 f6109d;

    public C0531b0(C0549h0 h0Var, int i2, int i3, WeakReference weakReference) {
        this.f6109d = h0Var;
        this.f6106a = i2;
        this.f6107b = i3;
        this.f6108c = weakReference;
    }

    public void onFontRetrieved(Typeface typeface) {
        int i2;
        boolean z2;
        if (Build.VERSION.SDK_INT >= 28 && (i2 = this.f6106a) != -1) {
            if ((this.f6107b & 2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            typeface = C0546g0.a(typeface, i2, z2);
        }
        C0549h0 h0Var = this.f6109d;
        if (h0Var.f6154m) {
            h0Var.f6153l = typeface;
            TextView textView = (TextView) this.f6108c.get();
            if (textView == null) {
                return;
            }
            if (textView.isAttachedToWindow()) {
                textView.post(new C0534c0(textView, typeface, h0Var.f6151j));
            } else {
                textView.setTypeface(typeface, h0Var.f6151j);
            }
        }
    }

    public void onFontRetrievalFailed(int i2) {
    }
}
