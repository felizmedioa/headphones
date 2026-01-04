package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import s0.C0711a;

public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(C0711a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        Object obj = remoteActionCompat.f2922a;
        if (aVar.i(1)) {
            obj = aVar.m();
        }
        remoteActionCompat.f2922a = (IconCompat) obj;
        CharSequence charSequence = remoteActionCompat.f2923b;
        if (aVar.i(2)) {
            charSequence = aVar.h();
        }
        remoteActionCompat.f2923b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f2924c;
        if (aVar.i(3)) {
            charSequence2 = aVar.h();
        }
        remoteActionCompat.f2924c = charSequence2;
        Object obj2 = remoteActionCompat.f2925d;
        if (aVar.i(4)) {
            obj2 = aVar.k();
        }
        remoteActionCompat.f2925d = (PendingIntent) obj2;
        boolean z2 = remoteActionCompat.f2926e;
        if (aVar.i(5)) {
            z2 = aVar.f();
        }
        remoteActionCompat.f2926e = z2;
        boolean z3 = remoteActionCompat.f2927f;
        if (aVar.i(6)) {
            z3 = aVar.f();
        }
        remoteActionCompat.f2927f = z3;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, C0711a aVar) {
        aVar.setSerializationFlags(false, false);
        aVar.writeVersionedParcelable(remoteActionCompat.f2922a, 1);
        aVar.writeCharSequence(remoteActionCompat.f2923b, 2);
        aVar.writeCharSequence(remoteActionCompat.f2924c, 3);
        aVar.writeParcelable(remoteActionCompat.f2925d, 4);
        aVar.writeBoolean(remoteActionCompat.f2926e, 5);
        aVar.writeBoolean(remoteActionCompat.f2927f, 6);
    }
}
