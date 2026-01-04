package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import s0.C0711a;

public class IconCompatParcelizer {
    public static IconCompat read(C0711a aVar) {
        IconCompat iconCompat = new IconCompat();
        int i2 = iconCompat.f2929a;
        if (aVar.i(1)) {
            i2 = aVar.j();
        }
        iconCompat.f2929a = i2;
        byte[] bArr = iconCompat.f2931c;
        if (aVar.i(2)) {
            bArr = aVar.g();
        }
        iconCompat.f2931c = bArr;
        Parcelable parcelable = iconCompat.f2932d;
        if (aVar.i(3)) {
            parcelable = aVar.k();
        }
        iconCompat.f2932d = parcelable;
        int i3 = iconCompat.f2933e;
        if (aVar.i(4)) {
            i3 = aVar.j();
        }
        iconCompat.f2933e = i3;
        int i4 = iconCompat.f2934f;
        if (aVar.i(5)) {
            i4 = aVar.j();
        }
        iconCompat.f2934f = i4;
        Object obj = iconCompat.f2935g;
        if (aVar.i(6)) {
            obj = aVar.k();
        }
        iconCompat.f2935g = (ColorStateList) obj;
        String str = iconCompat.f2936i;
        if (aVar.i(7)) {
            str = aVar.l();
        }
        iconCompat.f2936i = str;
        String str2 = iconCompat.f2937j;
        if (aVar.i(8)) {
            str2 = aVar.l();
        }
        iconCompat.f2937j = str2;
        iconCompat.onPostParceling();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, C0711a aVar) {
        aVar.setSerializationFlags(true, true);
        iconCompat.onPreParceling(false);
        int i2 = iconCompat.f2929a;
        if (-1 != i2) {
            aVar.writeInt(i2, 1);
        }
        byte[] bArr = iconCompat.f2931c;
        if (bArr != null) {
            aVar.writeByteArray(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f2932d;
        if (parcelable != null) {
            aVar.writeParcelable(parcelable, 3);
        }
        int i3 = iconCompat.f2933e;
        if (i3 != 0) {
            aVar.writeInt(i3, 4);
        }
        int i4 = iconCompat.f2934f;
        if (i4 != 0) {
            aVar.writeInt(i4, 5);
        }
        ColorStateList colorStateList = iconCompat.f2935g;
        if (colorStateList != null) {
            aVar.writeParcelable(colorStateList, 6);
        }
        String str = iconCompat.f2936i;
        if (str != null) {
            aVar.writeString(str, 7);
        }
        String str2 = iconCompat.f2937j;
        if (str2 != null) {
            aVar.writeString(str2, 8);
        }
    }
}
