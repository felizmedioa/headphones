package H;

import I.c;
import a.C0211c;
import android.app.Notification;

public final class B implements F {

    /* renamed from: a  reason: collision with root package name */
    public final String f973a;

    /* renamed from: b  reason: collision with root package name */
    public final int f974b;

    /* renamed from: c  reason: collision with root package name */
    public final String f975c;

    /* renamed from: d  reason: collision with root package name */
    public final Notification f976d;

    public B(String str, int i2, String str2, Notification notification) {
        this.f973a = str;
        this.f974b = i2;
        this.f975c = str2;
        this.f976d = notification;
    }

    public void send(C0211c cVar) {
        cVar.notify(this.f973a, this.f974b, this.f975c, this.f976d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotifyTask[packageName:");
        sb.append(this.f973a);
        sb.append(", id:");
        sb.append(this.f974b);
        sb.append(", tag:");
        return c.m(sb, this.f975c, "]");
    }
}
