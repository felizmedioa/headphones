package H;

import android.app.NotificationChannel;
import android.app.NotificationManager;

public abstract class z {
    public static NotificationChannel a(NotificationManager notificationManager, String str, String str2) {
        return notificationManager.getNotificationChannel(str, str2);
    }

    public static String b(NotificationChannel notificationChannel) {
        return notificationChannel.getParentChannelId();
    }
}
