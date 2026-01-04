package s;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* renamed from: s.j  reason: case insensitive filesystem */
public final class C0707j implements Iterator, Map.Entry {

    /* renamed from: a  reason: collision with root package name */
    public int f6850a;

    /* renamed from: b  reason: collision with root package name */
    public int f6851b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f6852c = false;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0698a f6853d;

    public C0707j(C0698a aVar) {
        this.f6853d = aVar;
        this.f6850a = aVar.d() - 1;
        this.f6851b = -1;
    }

    public final boolean equals(Object obj) {
        if (!this.f6852c) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        } else if (!(obj instanceof Map.Entry)) {
            return false;
        } else {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            int i2 = this.f6851b;
            C0698a aVar = this.f6853d;
            Object b3 = aVar.b(i2, 0);
            if (key != b3 && (key == null || !key.equals(b3))) {
                return false;
            }
            Object value = entry.getValue();
            Object b4 = aVar.b(this.f6851b, 1);
            if (value == b4 || (value != null && value.equals(b4))) {
                return true;
            }
            return false;
        }
    }

    public final Object getKey() {
        if (this.f6852c) {
            return this.f6853d.b(this.f6851b, 0);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final Object getValue() {
        if (this.f6852c) {
            return this.f6853d.b(this.f6851b, 1);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final boolean hasNext() {
        if (this.f6851b < this.f6850a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i2;
        if (this.f6852c) {
            int i3 = this.f6851b;
            C0698a aVar = this.f6853d;
            int i4 = 0;
            Object b3 = aVar.b(i3, 0);
            Object b4 = aVar.b(this.f6851b, 1);
            if (b3 == null) {
                i2 = 0;
            } else {
                i2 = b3.hashCode();
            }
            if (b4 != null) {
                i4 = b4.hashCode();
            }
            return i2 ^ i4;
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final Object next() {
        if (hasNext()) {
            this.f6851b++;
            this.f6852c = true;
            return this;
        }
        throw new NoSuchElementException();
    }

    public void remove() {
        if (this.f6852c) {
            this.f6853d.g(this.f6851b);
            this.f6851b--;
            this.f6850a--;
            this.f6852c = false;
            return;
        }
        throw new IllegalStateException();
    }

    public final Object setValue(Object obj) {
        if (this.f6852c) {
            C0698a aVar = this.f6853d;
            int i2 = this.f6851b;
            switch (aVar.f6819d) {
                case 0:
                    return ((C0699b) aVar.f6820e).i(i2, obj);
                default:
                    throw new UnsupportedOperationException("not a map");
            }
        } else {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
