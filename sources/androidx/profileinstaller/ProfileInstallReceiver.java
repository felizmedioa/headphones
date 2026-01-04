package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import java.io.File;
import k0.d;
import k0.h;
import k0.j;

public class ProfileInstallReceiver extends BroadcastReceiver {
    /* JADX WARNING: type inference failed for: r7v14, types: [java.util.concurrent.Executor, java.lang.Object] */
    public void onReceive(Context context, Intent intent) {
        Bundle extras;
        File file;
        if (intent != null) {
            String action = intent.getAction();
            if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
                h.b(context, new Object(), new d(this), true);
            } else if ("androidx.profileinstaller.action.SKIP_FILE".equals(action)) {
                Bundle extras2 = intent.getExtras();
                if (extras2 != null) {
                    String string = extras2.getString("EXTRA_SKIP_FILE_OPERATION");
                    if ("WRITE_SKIP_FILE".equals(string)) {
                        d dVar = new d(this);
                        try {
                            h.a(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                            dVar.onResultReceived(10, (Object) null);
                        } catch (PackageManager.NameNotFoundException e2) {
                            dVar.onResultReceived(7, e2);
                        }
                    } else if ("DELETE_SKIP_FILE".equals(string)) {
                        d dVar2 = new d(this);
                        new File(context.getFilesDir(), "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
                        dVar2.onResultReceived(11, (Object) null);
                    }
                }
            } else if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
                d dVar3 = new d(this);
                if (Build.VERSION.SDK_INT >= 24) {
                    Process.sendSignal(Process.myPid(), 10);
                    dVar3.onResultReceived(12, (Object) null);
                    return;
                }
                dVar3.onResultReceived(13, (Object) null);
            } else if ("androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) && (extras = intent.getExtras()) != null) {
                String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
                d dVar4 = new d(this);
                if ("DROP_SHADER_CACHE".equals(string2)) {
                    int i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 34) {
                        file = context.createDeviceProtectedStorageContext().getCacheDir();
                    } else if (i2 >= 24) {
                        file = context.createDeviceProtectedStorageContext().getCodeCacheDir();
                    } else if (i2 == 23) {
                        file = context.getCodeCacheDir();
                    } else {
                        file = context.getCacheDir();
                    }
                    if (j.c(file)) {
                        dVar4.onResultReceived(14, (Object) null);
                    } else {
                        dVar4.onResultReceived(15, (Object) null);
                    }
                } else {
                    dVar4.onResultReceived(16, (Object) null);
                }
            }
        }
    }
}
