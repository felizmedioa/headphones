package H;

import android.app.Activity;
import android.content.pm.PackageManager;

/* renamed from: H.a  reason: case insensitive filesystem */
public final class C0082a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String[] f999a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Activity f1000b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f1001c;

    public C0082a(Activity activity, String[] strArr, int i2) {
        this.f999a = strArr;
        this.f1000b = activity;
        this.f1001c = i2;
    }

    public void run() {
        String[] strArr = this.f999a;
        int[] iArr = new int[strArr.length];
        Activity activity = this.f1000b;
        PackageManager packageManager = activity.getPackageManager();
        String packageName = activity.getPackageName();
        int length = strArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = packageManager.checkPermission(strArr[i2], packageName);
        }
        ((C0086e) activity).onRequestPermissionsResult(this.f1001c, strArr, iArr);
    }
}
