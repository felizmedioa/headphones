package n;

import android.graphics.Typeface;
import android.widget.TextView;

/* renamed from: n.c0  reason: case insensitive filesystem */
public final class C0534c0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TextView f6126a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Typeface f6127b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f6128c;

    public C0534c0(TextView textView, Typeface typeface, int i2) {
        this.f6126a = textView;
        this.f6127b = typeface;
        this.f6128c = i2;
    }

    public void run() {
        this.f6126a.setTypeface(this.f6127b, this.f6128c);
    }
}
