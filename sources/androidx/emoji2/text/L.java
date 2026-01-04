package androidx.emoji2.text;

import B0.s;
import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

public final class L implements Spannable {

    /* renamed from: a  reason: collision with root package name */
    public boolean f3001a = false;

    /* renamed from: b  reason: collision with root package name */
    public Spannable f3002b;

    public L(Spannable spannable) {
        this.f3002b = spannable;
    }

    public final void a() {
        s sVar;
        Spannable spannable = this.f3002b;
        if (!this.f3001a) {
            if (Build.VERSION.SDK_INT < 28) {
                sVar = new s(7);
            } else {
                sVar = new s(7);
            }
            if (sVar.a(spannable)) {
                this.f3002b = new SpannableString(spannable);
            }
        }
        this.f3001a = true;
    }

    public final char charAt(int i2) {
        return this.f3002b.charAt(i2);
    }

    public final IntStream chars() {
        return this.f3002b.chars();
    }

    public final IntStream codePoints() {
        return this.f3002b.codePoints();
    }

    public final int getSpanEnd(Object obj) {
        return this.f3002b.getSpanEnd(obj);
    }

    public final int getSpanFlags(Object obj) {
        return this.f3002b.getSpanFlags(obj);
    }

    public final int getSpanStart(Object obj) {
        return this.f3002b.getSpanStart(obj);
    }

    public final Object[] getSpans(int i2, int i3, Class cls) {
        return this.f3002b.getSpans(i2, i3, cls);
    }

    public final int length() {
        return this.f3002b.length();
    }

    public final int nextSpanTransition(int i2, int i3, Class cls) {
        return this.f3002b.nextSpanTransition(i2, i3, cls);
    }

    public void removeSpan(Object obj) {
        a();
        this.f3002b.removeSpan(obj);
    }

    public void setSpan(Object obj, int i2, int i3, int i4) {
        a();
        this.f3002b.setSpan(obj, i2, i3, i4);
    }

    public final CharSequence subSequence(int i2, int i3) {
        return this.f3002b.subSequence(i2, i3);
    }

    public final String toString() {
        return this.f3002b.toString();
    }
}
