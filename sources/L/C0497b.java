package l;

import android.view.MenuInflater;
import android.view.View;
import m.l;

/* renamed from: l.b  reason: case insensitive filesystem */
public abstract class C0497b {

    /* renamed from: a  reason: collision with root package name */
    public Object f5622a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f5623b;

    public abstract View b();

    public abstract l c();

    public abstract MenuInflater d();

    public abstract CharSequence e();

    public abstract CharSequence f();

    public abstract void finish();

    public boolean g() {
        return false;
    }

    public abstract void invalidate();

    public abstract void setCustomView(View view);

    public abstract void setSubtitle(int i2);

    public abstract void setSubtitle(CharSequence charSequence);

    public void setTag(Object obj) {
        this.f5622a = obj;
    }

    public abstract void setTitle(int i2);

    public abstract void setTitle(CharSequence charSequence);

    public void setTitleOptionalHint(boolean z2) {
        this.f5623b = z2;
    }
}
