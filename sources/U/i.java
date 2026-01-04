package u;

public final class i implements h {

    /* renamed from: a  reason: collision with root package name */
    public final Object[] f6970a = new Object[256];

    /* renamed from: b  reason: collision with root package name */
    public int f6971b;

    public final boolean a(c cVar) {
        int i2 = this.f6971b;
        Object[] objArr = this.f6970a;
        if (i2 >= objArr.length) {
            return false;
        }
        objArr[i2] = cVar;
        this.f6971b = i2 + 1;
        return true;
    }

    public void releaseAll(Object[] objArr, int i2) {
        if (i2 > objArr.length) {
            i2 = objArr.length;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            Object obj = objArr[i3];
            int i4 = this.f6971b;
            Object[] objArr2 = this.f6970a;
            if (i4 < objArr2.length) {
                objArr2[i4] = obj;
                this.f6971b = i4 + 1;
            }
        }
    }
}
