package P;

import java.util.Comparator;

public final /* synthetic */ class c implements Comparator {
    public final int compare(Object obj, Object obj2) {
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = (byte[]) obj2;
        if (bArr.length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i2 = 0; i2 < bArr.length; i2++) {
            byte b3 = bArr[i2];
            byte b4 = bArr2[i2];
            if (b3 != b4) {
                return b3 - b4;
            }
        }
        return 0;
    }
}
