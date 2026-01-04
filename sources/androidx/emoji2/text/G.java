package androidx.emoji2.text;

import android.os.Build;
import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.TextWatcher;
import java.util.concurrent.atomic.AtomicInteger;

public final class G implements TextWatcher, SpanWatcher {

    /* renamed from: a  reason: collision with root package name */
    public final Object f2988a;

    /* renamed from: b  reason: collision with root package name */
    public final AtomicInteger f2989b = new AtomicInteger(0);

    public G(Object obj) {
        this.f2988a = obj;
    }

    public void afterTextChanged(Editable editable) {
        ((TextWatcher) this.f2988a).afterTextChanged(editable);
    }

    public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        ((TextWatcher) this.f2988a).beforeTextChanged(charSequence, i2, i3, i4);
    }

    public void onSpanAdded(Spannable spannable, Object obj, int i2, int i3) {
        if (this.f2989b.get() <= 0 || !(obj instanceof J)) {
            ((SpanWatcher) this.f2988a).onSpanAdded(spannable, obj, i2, i3);
        }
    }

    public void onSpanChanged(Spannable spannable, Object obj, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        if (this.f2989b.get() <= 0 || !(obj instanceof J)) {
            if (Build.VERSION.SDK_INT < 28) {
                if (i2 > i3) {
                    i2 = 0;
                }
                if (i4 > i5) {
                    i7 = i2;
                    i6 = 0;
                    ((SpanWatcher) this.f2988a).onSpanChanged(spannable, obj, i7, i3, i6, i5);
                }
            }
            i7 = i2;
            i6 = i4;
            ((SpanWatcher) this.f2988a).onSpanChanged(spannable, obj, i7, i3, i6, i5);
        }
    }

    public void onSpanRemoved(Spannable spannable, Object obj, int i2, int i3) {
        if (this.f2989b.get() <= 0 || !(obj instanceof J)) {
            ((SpanWatcher) this.f2988a).onSpanRemoved(spannable, obj, i2, i3);
        }
    }

    public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        ((TextWatcher) this.f2988a).onTextChanged(charSequence, i2, i3, i4);
    }
}
