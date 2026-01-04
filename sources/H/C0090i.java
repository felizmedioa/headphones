package H;

import A1.C0019d;
import I.c;
import I.g;
import I.i;
import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.HashSet;

/* renamed from: H.i  reason: case insensitive filesystem */
public abstract class C0090i extends g {
    public static void finishAffinity(Activity activity) {
        activity.finishAffinity();
    }

    public static void finishAfterTransition(Activity activity) {
        C0083b.a(activity);
    }

    public static void postponeEnterTransition(Activity activity) {
        C0083b.b(activity);
    }

    public static void recreate(Activity activity) {
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
        } else {
            new Handler(activity.getMainLooper()).post(new C0019d(3, activity));
        }
    }

    public static void requestPermissions(Activity activity, String[] strArr, int i2) {
        String[] strArr2;
        HashSet hashSet = new HashSet();
        int i3 = 0;
        while (i3 < strArr.length) {
            if (!TextUtils.isEmpty(strArr[i3])) {
                if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(strArr[i3], "android.permission.POST_NOTIFICATIONS")) {
                    hashSet.add(Integer.valueOf(i3));
                }
                i3++;
            } else {
                throw new IllegalArgumentException(c.m(new StringBuilder("Permission request for permissions "), Arrays.toString(strArr), " must not contain null or empty values"));
            }
        }
        int size = hashSet.size();
        if (size > 0) {
            strArr2 = new String[(strArr.length - size)];
        } else {
            strArr2 = strArr;
        }
        if (size > 0) {
            if (size != strArr.length) {
                int i4 = 0;
                for (int i5 = 0; i5 < strArr.length; i5++) {
                    if (!hashSet.contains(Integer.valueOf(i5))) {
                        strArr2[i4] = strArr[i5];
                        i4++;
                    }
                }
            } else {
                return;
            }
        }
        if (Build.VERSION.SDK_INT >= 23) {
            if (activity instanceof C0088g) {
                ((C0088g) activity).validateRequestPermissionsRequestCode(i2);
            }
            C0084c.b(activity, strArr, i2);
        } else if (activity instanceof C0086e) {
            new Handler(Looper.getMainLooper()).post(new C0082a(activity, strArr2, i2));
        }
    }

    public static void setEnterSharedElementCallback(Activity activity, N n2) {
        C0089h hVar;
        if (n2 != null) {
            hVar = new C0089h(n2);
        } else {
            hVar = null;
        }
        C0083b.c(activity, hVar);
    }

    public static void setExitSharedElementCallback(Activity activity, N n2) {
        C0089h hVar;
        if (n2 != null) {
            hVar = new C0089h(n2);
        } else {
            hVar = null;
        }
        C0083b.d(activity, hVar);
    }

    public static void setLocusContext(Activity activity, i iVar, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 30) {
            C0085d.b(activity, iVar, bundle);
        }
    }

    public static void startActivityForResult(Activity activity, Intent intent, int i2, Bundle bundle) {
        activity.startActivityForResult(intent, i2, bundle);
    }

    public static void startIntentSenderForResult(Activity activity, IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5, Bundle bundle) {
        activity.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5, bundle);
    }

    public static void startPostponedEnterTransition(Activity activity) {
        C0083b.e(activity);
    }

    public static void setPermissionCompatDelegate(C0087f fVar) {
    }
}
