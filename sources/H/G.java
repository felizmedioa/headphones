package H;

import A0.m;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

public final class G {

    /* renamed from: c  reason: collision with root package name */
    public static final Object f988c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public static String f989d;

    /* renamed from: e  reason: collision with root package name */
    public static HashSet f990e = new HashSet();

    /* renamed from: f  reason: collision with root package name */
    public static final Object f991f = new Object();

    /* renamed from: g  reason: collision with root package name */
    public static E f992g;

    /* renamed from: a  reason: collision with root package name */
    public final Context f993a;

    /* renamed from: b  reason: collision with root package name */
    public final NotificationManager f994b;

    public G(Context context) {
        this.f993a = context;
        this.f994b = (NotificationManager) context.getSystemService("notification");
    }

    public void cancel(int i2) {
        cancel((String) null, i2);
    }

    public void cancelAll() {
        this.f994b.cancelAll();
    }

    public void createNotificationChannel(NotificationChannel notificationChannel) {
        if (Build.VERSION.SDK_INT >= 26) {
            y.a(this.f994b, notificationChannel);
        }
    }

    public void createNotificationChannelGroup(NotificationChannelGroup notificationChannelGroup) {
        if (Build.VERSION.SDK_INT >= 26) {
            y.b(this.f994b, notificationChannelGroup);
        }
    }

    public void createNotificationChannelGroups(List<NotificationChannelGroup> list) {
        if (Build.VERSION.SDK_INT >= 26) {
            y.c(this.f994b, list);
        }
    }

    public void createNotificationChannelGroupsCompat(List<w> list) {
        if (Build.VERSION.SDK_INT >= 26 && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList(list.size());
            Iterator<w> it = list.iterator();
            if (!it.hasNext()) {
                y.c(this.f994b, arrayList);
            } else {
                it.next().getClass();
                throw new ClassCastException();
            }
        }
    }

    public void createNotificationChannels(List<NotificationChannel> list) {
        if (Build.VERSION.SDK_INT >= 26) {
            y.d(this.f994b, list);
        }
    }

    public void createNotificationChannelsCompat(List<v> list) {
        if (Build.VERSION.SDK_INT >= 26 && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList(list.size());
            Iterator<v> it = list.iterator();
            if (!it.hasNext()) {
                y.d(this.f994b, arrayList);
            } else {
                it.next().getClass();
                throw new ClassCastException();
            }
        }
    }

    public void deleteNotificationChannel(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            y.e(this.f994b, str);
        }
    }

    public void deleteNotificationChannelGroup(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            y.f(this.f994b, str);
        }
    }

    public void deleteUnlistedNotificationChannels(Collection<String> collection) {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationManager notificationManager = this.f994b;
            for (NotificationChannel b3 : y.k(notificationManager)) {
                NotificationChannel b4 = m.b(b3);
                if (!collection.contains(y.g(b4)) && (Build.VERSION.SDK_INT < 30 || !collection.contains(z.b(b4)))) {
                    y.e(notificationManager, y.g(b4));
                }
            }
        }
    }

    public void notify(int i2, Notification notification) {
        notify((String) null, i2, notification);
    }

    public void cancel(String str, int i2) {
        this.f994b.cancel(str, i2);
    }

    public void notify(List<A> list) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            A a3 = list.get(i2);
            notify(a3.f970a, a3.f971b, a3.f972c);
        }
    }

    public void createNotificationChannel(v vVar) {
        throw null;
    }

    public void createNotificationChannelGroup(w wVar) {
        throw null;
    }

    public void notify(String str, int i2, Notification notification) {
        Bundle bundle = notification.extras;
        NotificationManager notificationManager = this.f994b;
        if (bundle == null || !bundle.getBoolean("android.support.useSideChannel")) {
            notificationManager.notify(str, i2, notification);
            return;
        }
        B b3 = new B(this.f993a.getPackageName(), i2, str, notification);
        synchronized (f991f) {
            try {
                if (f992g == null) {
                    f992g = new E(this.f993a.getApplicationContext());
                }
                f992g.queueTask(b3);
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        notificationManager.cancel(str, i2);
    }
}
