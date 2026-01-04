package a;

import android.app.Notification;
import android.os.IInterface;

/* renamed from: a.c  reason: case insensitive filesystem */
public interface C0211c extends IInterface {

    /* renamed from: a  reason: collision with root package name */
    public static final String f2073a = "android$support$v4$app$INotificationSideChannel".replace('$', '.');

    void cancel(String str, int i2, String str2);

    void cancelAll(String str);

    void notify(String str, int i2, String str2, Notification notification);
}
