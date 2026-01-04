package androidx.emoji2.text;

import android.content.pm.PackageManager;
import android.content.pm.Signature;

/* renamed from: androidx.emoji2.text.f  reason: case insensitive filesystem */
public class C0241f extends C0240e {
    public final Signature[] b(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }
}
