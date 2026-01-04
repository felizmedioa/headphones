package H;

import a.C0210b;
import a.C0211c;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class E implements Handler.Callback, ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    public final Context f984a;

    /* renamed from: b  reason: collision with root package name */
    public final Handler f985b;

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f986c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    public HashSet f987d = new HashSet();

    public E(Context context) {
        this.f984a = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.f985b = new Handler(handlerThread.getLooper(), this);
    }

    public final void a(D d3) {
        boolean z2;
        ArrayDeque arrayDeque;
        boolean isLoggable = Log.isLoggable("NotifManCompat", 3);
        ComponentName componentName = d3.f979a;
        if (isLoggable) {
            Log.d("NotifManCompat", "Processing component " + componentName + ", " + d3.f982d.size() + " queued tasks");
        }
        if (!d3.f982d.isEmpty()) {
            if (d3.f980b) {
                z2 = true;
            } else {
                Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
                Context context = this.f984a;
                boolean bindService = context.bindService(component, this, 33);
                d3.f980b = bindService;
                if (bindService) {
                    d3.f983e = 0;
                } else {
                    Log.w("NotifManCompat", "Unable to bind to listener " + componentName);
                    context.unbindService(this);
                }
                z2 = d3.f980b;
            }
            if (!z2 || d3.f981c == null) {
                b(d3);
                return;
            }
            while (true) {
                arrayDeque = d3.f982d;
                F f2 = (F) arrayDeque.peek();
                if (f2 == null) {
                    break;
                }
                try {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Sending task " + f2);
                    }
                    ((B) f2).send(d3.f981c);
                    arrayDeque.remove();
                } catch (DeadObjectException unused) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Remote service has died: " + componentName);
                    }
                } catch (RemoteException e2) {
                    Log.w("NotifManCompat", "RemoteException communicating with " + componentName, e2);
                }
            }
            if (!arrayDeque.isEmpty()) {
                b(d3);
            }
        }
    }

    public final void b(D d3) {
        Handler handler = this.f985b;
        ComponentName componentName = d3.f979a;
        if (!handler.hasMessages(3, componentName)) {
            int i2 = d3.f983e;
            int i3 = i2 + 1;
            d3.f983e = i3;
            if (i3 > 6) {
                StringBuilder sb = new StringBuilder("Giving up on delivering ");
                ArrayDeque arrayDeque = d3.f982d;
                sb.append(arrayDeque.size());
                sb.append(" tasks to ");
                sb.append(componentName);
                sb.append(" after ");
                sb.append(d3.f983e);
                sb.append(" retries");
                Log.w("NotifManCompat", sb.toString());
                arrayDeque.clear();
                return;
            }
            int i4 = (1 << i2) * 1000;
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Scheduling retry for " + i4 + " ms");
            }
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), (long) i4);
        }
    }

    /* JADX WARNING: type inference failed for: r2v7, types: [a.a, java.lang.Object] */
    public final boolean handleMessage(Message message) {
        HashSet hashSet;
        int i2 = message.what;
        C0211c cVar = null;
        if (i2 == 0) {
            F f2 = (F) message.obj;
            String string = Settings.Secure.getString(this.f984a.getContentResolver(), "enabled_notification_listeners");
            synchronized (G.f988c) {
                if (string != null) {
                    try {
                        if (!string.equals(G.f989d)) {
                            String[] split = string.split(":", -1);
                            HashSet hashSet2 = new HashSet(split.length);
                            for (String unflattenFromString : split) {
                                ComponentName unflattenFromString2 = ComponentName.unflattenFromString(unflattenFromString);
                                if (unflattenFromString2 != null) {
                                    hashSet2.add(unflattenFromString2.getPackageName());
                                }
                            }
                            G.f990e = hashSet2;
                            G.f989d = string;
                        }
                    } finally {
                        while (true) {
                        }
                    }
                }
                hashSet = G.f990e;
            }
            if (!hashSet.equals(this.f987d)) {
                this.f987d = hashSet;
                List<ResolveInfo> queryIntentServices = this.f984a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
                HashSet hashSet3 = new HashSet();
                for (ResolveInfo next : queryIntentServices) {
                    if (hashSet.contains(next.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = next.serviceInfo;
                        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        if (next.serviceInfo.permission != null) {
                            Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                        } else {
                            hashSet3.add(componentName);
                        }
                    }
                }
                Iterator it = hashSet3.iterator();
                while (it.hasNext()) {
                    ComponentName componentName2 = (ComponentName) it.next();
                    if (!this.f986c.containsKey(componentName2)) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                        }
                        this.f986c.put(componentName2, new D(componentName2));
                    }
                }
                Iterator it2 = this.f986c.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (!hashSet3.contains(entry.getKey())) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Removing listener record for " + entry.getKey());
                        }
                        D d3 = (D) entry.getValue();
                        if (d3.f980b) {
                            this.f984a.unbindService(this);
                            d3.f980b = false;
                        }
                        d3.f981c = null;
                        it2.remove();
                    }
                }
            }
            for (D d4 : this.f986c.values()) {
                d4.f982d.add(f2);
                a(d4);
            }
        } else if (i2 == 1) {
            C c3 = (C) message.obj;
            ComponentName componentName3 = c3.f977a;
            IBinder iBinder = c3.f978b;
            D d5 = (D) this.f986c.get(componentName3);
            if (d5 != null) {
                int i3 = C0210b.f2072b;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface(C0211c.f2073a);
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof C0211c)) {
                        ? obj = new Object();
                        obj.f2071b = iBinder;
                        cVar = obj;
                    } else {
                        cVar = (C0211c) queryLocalInterface;
                    }
                }
                d5.f981c = cVar;
                d5.f983e = 0;
                a(d5);
                return true;
            }
        } else if (i2 == 2) {
            D d6 = (D) this.f986c.get((ComponentName) message.obj);
            if (d6 != null) {
                if (d6.f980b) {
                    this.f984a.unbindService(this);
                    d6.f980b = false;
                }
                d6.f981c = null;
                return true;
            }
        } else if (i2 != 3) {
            return false;
        } else {
            D d7 = (D) this.f986c.get((ComponentName) message.obj);
            if (d7 != null) {
                a(d7);
                return true;
            }
        }
        return true;
    }

    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Connected to service " + componentName);
        }
        this.f985b.obtainMessage(1, new C(componentName, iBinder)).sendToTarget();
    }

    public void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Disconnected from service " + componentName);
        }
        this.f985b.obtainMessage(2, componentName).sendToTarget();
    }

    public void queueTask(F f2) {
        this.f985b.obtainMessage(0, f2).sendToTarget();
    }
}
