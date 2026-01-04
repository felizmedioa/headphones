package u;

import java.util.Arrays;

public class m implements Comparable {

    /* renamed from: a  reason: collision with root package name */
    public boolean f6982a;

    /* renamed from: b  reason: collision with root package name */
    public String f6983b;

    /* renamed from: c  reason: collision with root package name */
    public int f6984c = -1;

    /* renamed from: d  reason: collision with root package name */
    public int f6985d = -1;

    /* renamed from: e  reason: collision with root package name */
    public int f6986e = 0;

    /* renamed from: f  reason: collision with root package name */
    public float f6987f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f6988g = false;
    public final float[] h = new float[9];

    /* renamed from: i  reason: collision with root package name */
    public final float[] f6989i = new float[9];

    /* renamed from: j  reason: collision with root package name */
    public l f6990j;

    /* renamed from: k  reason: collision with root package name */
    public c[] f6991k = new c[16];

    /* renamed from: l  reason: collision with root package name */
    public int f6992l = 0;

    /* renamed from: m  reason: collision with root package name */
    public int f6993m = 0;

    /* renamed from: n  reason: collision with root package name */
    public boolean f6994n = false;

    /* renamed from: o  reason: collision with root package name */
    public int f6995o = -1;

    /* renamed from: p  reason: collision with root package name */
    public float f6996p = 0.0f;

    public m(String str, l lVar) {
        this.f6983b = str;
        this.f6990j = lVar;
    }

    public final void addToRow(c cVar) {
        int i2 = 0;
        while (true) {
            int i3 = this.f6992l;
            if (i2 >= i3) {
                c[] cVarArr = this.f6991k;
                if (i3 >= cVarArr.length) {
                    this.f6991k = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
                }
                c[] cVarArr2 = this.f6991k;
                int i4 = this.f6992l;
                cVarArr2[i4] = cVar;
                this.f6992l = i4 + 1;
                return;
            } else if (this.f6991k[i2] != cVar) {
                i2++;
            } else {
                return;
            }
        }
    }

    public final int compareTo(Object obj) {
        return this.f6984c - ((m) obj).f6984c;
    }

    public final void removeFromRow(c cVar) {
        int i2 = this.f6992l;
        int i3 = 0;
        while (i3 < i2) {
            if (this.f6991k[i3] == cVar) {
                while (i3 < i2 - 1) {
                    c[] cVarArr = this.f6991k;
                    int i4 = i3 + 1;
                    cVarArr[i3] = cVarArr[i4];
                    i3 = i4;
                }
                this.f6992l--;
                return;
            }
            i3++;
        }
    }

    public void reset() {
        this.f6983b = null;
        this.f6990j = l.f6980d;
        this.f6986e = 0;
        this.f6984c = -1;
        this.f6985d = -1;
        this.f6987f = 0.0f;
        this.f6988g = false;
        this.f6994n = false;
        this.f6995o = -1;
        this.f6996p = 0.0f;
        int i2 = this.f6992l;
        for (int i3 = 0; i3 < i2; i3++) {
            this.f6991k[i3] = null;
        }
        this.f6992l = 0;
        this.f6993m = 0;
        this.f6982a = false;
        Arrays.fill(this.f6989i, 0.0f);
    }

    public void setFinalValue(f fVar, float f2) {
        this.f6987f = f2;
        this.f6988g = true;
        this.f6994n = false;
        this.f6995o = -1;
        this.f6996p = 0.0f;
        int i2 = this.f6992l;
        this.f6985d = -1;
        for (int i3 = 0; i3 < i2; i3++) {
            this.f6991k[i3].updateFromFinalVariable(fVar, this, false);
        }
        this.f6992l = 0;
    }

    public void setName(String str) {
        this.f6983b = str;
    }

    public void setSynonym(f fVar, m mVar, float f2) {
        this.f6994n = true;
        this.f6995o = mVar.f6984c;
        this.f6996p = f2;
        int i2 = this.f6992l;
        this.f6985d = -1;
        for (int i3 = 0; i3 < i2; i3++) {
            this.f6991k[i3].updateFromSynonymVariable(fVar, this, false);
        }
        this.f6992l = 0;
        fVar.displayReadableRows();
    }

    public void setType(l lVar, String str) {
        this.f6990j = lVar;
    }

    public final String toString() {
        if (this.f6983b != null) {
            return "" + this.f6983b;
        }
        return "" + this.f6984c;
    }

    public final void updateReferencesWithNewDefinition(f fVar, c cVar) {
        int i2 = this.f6992l;
        for (int i3 = 0; i3 < i2; i3++) {
            this.f6991k[i3].updateFromRow(fVar, cVar, false);
        }
        this.f6992l = 0;
    }

    public m(l lVar, String str) {
        this.f6990j = lVar;
    }
}
