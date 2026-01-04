package androidx.emoji2.text;

import R.g;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import java.lang.reflect.Array;
import java.util.ArrayList;

public final class H extends SpannableStringBuilder {

    /* renamed from: a  reason: collision with root package name */
    public final Class f2990a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f2991b = new ArrayList();

    public H(Class cls, CharSequence charSequence) {
        super(charSequence);
        g.b(cls, "watcherClass cannot be null");
        this.f2990a = cls;
    }

    public final void a() {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f2991b;
            if (i2 < arrayList.size()) {
                ((G) arrayList.get(i2)).f2989b.incrementAndGet();
                i2++;
            } else {
                return;
            }
        }
    }

    public final Editable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    public final G b(Object obj) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f2991b;
            if (i2 >= arrayList.size()) {
                return null;
            }
            G g2 = (G) arrayList.get(i2);
            if (g2.f2988a == obj) {
                return g2;
            }
            i2++;
        }
    }

    public void beginBatchEdit() {
        a();
    }

    public final boolean c(Object obj) {
        if (obj == null || this.f2990a != obj.getClass()) {
            return false;
        }
        return true;
    }

    public final void d() {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f2991b;
            if (i2 < arrayList.size()) {
                ((G) arrayList.get(i2)).f2989b.decrementAndGet();
                i2++;
            } else {
                return;
            }
        }
    }

    public final Editable delete(int i2, int i3) {
        super.delete(i2, i3);
        return this;
    }

    public void endBatchEdit() {
        d();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f2991b;
            if (i2 < arrayList.size()) {
                ((G) arrayList.get(i2)).onTextChanged(this, 0, length(), length());
                i2++;
            } else {
                return;
            }
        }
    }

    public final int getSpanEnd(Object obj) {
        G b3;
        if (c(obj) && (b3 = b(obj)) != null) {
            obj = b3;
        }
        return super.getSpanEnd(obj);
    }

    public final int getSpanFlags(Object obj) {
        G b3;
        if (c(obj) && (b3 = b(obj)) != null) {
            obj = b3;
        }
        return super.getSpanFlags(obj);
    }

    public final int getSpanStart(Object obj) {
        G b3;
        if (c(obj) && (b3 = b(obj)) != null) {
            obj = b3;
        }
        return super.getSpanStart(obj);
    }

    public final Object[] getSpans(int i2, int i3, Class cls) {
        if (this.f2990a != cls) {
            return super.getSpans(i2, i3, cls);
        }
        G[] gArr = (G[]) super.getSpans(i2, i3, G.class);
        Object[] objArr = (Object[]) Array.newInstance(cls, gArr.length);
        for (int i4 = 0; i4 < gArr.length; i4++) {
            objArr[i4] = gArr[i4].f2988a;
        }
        return objArr;
    }

    public final Editable insert(int i2, CharSequence charSequence) {
        super.insert(i2, charSequence);
        return this;
    }

    public final int nextSpanTransition(int i2, int i3, Class<G> cls) {
        if (cls == null || this.f2990a == cls) {
            cls = G.class;
        }
        return super.nextSpanTransition(i2, i3, cls);
    }

    public void removeSpan(Object obj) {
        G g2;
        if (c(obj)) {
            g2 = b(obj);
            if (g2 != null) {
                obj = g2;
            }
        } else {
            g2 = null;
        }
        super.removeSpan(obj);
        if (g2 != null) {
            this.f2991b.remove(g2);
        }
    }

    public void setSpan(Object obj, int i2, int i3, int i4) {
        if (c(obj)) {
            G g2 = new G(obj);
            this.f2991b.add(g2);
            obj = g2;
        }
        super.setSpan(obj, i2, i3, i4);
    }

    public final CharSequence subSequence(int i2, int i3) {
        return new H(this.f2990a, this, i2, i3);
    }

    /* renamed from: append  reason: collision with other method in class */
    public final SpannableStringBuilder m1append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    /* renamed from: delete  reason: collision with other method in class */
    public final SpannableStringBuilder m6delete(int i2, int i3) {
        super.delete(i2, i3);
        return this;
    }

    /* renamed from: insert  reason: collision with other method in class */
    public final SpannableStringBuilder m7insert(int i2, CharSequence charSequence) {
        super.insert(i2, charSequence);
        return this;
    }

    /* renamed from: append  reason: collision with other method in class */
    public final Appendable m4append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    public final Editable insert(int i2, CharSequence charSequence, int i3, int i4) {
        super.insert(i2, charSequence, i3, i4);
        return this;
    }

    public final SpannableStringBuilder replace(int i2, int i3, CharSequence charSequence) {
        a();
        super.replace(i2, i3, charSequence);
        d();
        return this;
    }

    public final Editable append(char c3) {
        super.append(c3);
        return this;
    }

    /* renamed from: insert  reason: collision with other method in class */
    public final SpannableStringBuilder m8insert(int i2, CharSequence charSequence, int i3, int i4) {
        super.insert(i2, charSequence, i3, i4);
        return this;
    }

    public H(Class cls, H h, int i2, int i3) {
        super(h, i2, i3);
        g.b(cls, "watcherClass cannot be null");
        this.f2990a = cls;
    }

    /* renamed from: append  reason: collision with other method in class */
    public final SpannableStringBuilder m0append(char c3) {
        super.append(c3);
        return this;
    }

    /* renamed from: append  reason: collision with other method in class */
    public final Appendable m3append(char c3) {
        super.append(c3);
        return this;
    }

    public final SpannableStringBuilder replace(int i2, int i3, CharSequence charSequence, int i4, int i5) {
        a();
        super.replace(i2, i3, charSequence, i4, i5);
        d();
        return this;
    }

    public final Editable append(CharSequence charSequence, int i2, int i3) {
        super.append(charSequence, i2, i3);
        return this;
    }

    /* renamed from: append  reason: collision with other method in class */
    public final SpannableStringBuilder m2append(CharSequence charSequence, int i2, int i3) {
        super.append(charSequence, i2, i3);
        return this;
    }

    /* renamed from: append  reason: collision with other method in class */
    public final Appendable m5append(CharSequence charSequence, int i2, int i3) {
        super.append(charSequence, i2, i3);
        return this;
    }

    public final SpannableStringBuilder append(CharSequence charSequence, Object obj, int i2) {
        super.append(charSequence, obj, i2);
        return this;
    }
}
