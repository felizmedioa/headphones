package z0;

import android.util.Log;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import x0.C0783a;
import x0.C0789g;

/* renamed from: z0.E  reason: case insensitive filesystem */
public final class C0827E extends Exception {

    /* renamed from: f  reason: collision with root package name */
    public static final StackTraceElement[] f7883f = new StackTraceElement[0];

    /* renamed from: a  reason: collision with root package name */
    public final List f7884a;

    /* renamed from: b  reason: collision with root package name */
    public C0789g f7885b;

    /* renamed from: c  reason: collision with root package name */
    public C0783a f7886c;

    /* renamed from: d  reason: collision with root package name */
    public Class f7887d;

    /* renamed from: e  reason: collision with root package name */
    public final String f7888e;

    public C0827E(String str) {
        this(str, (List<Throwable>) Collections.EMPTY_LIST);
    }

    public static void a(Throwable th, ArrayList arrayList) {
        if (th instanceof C0827E) {
            for (Throwable a3 : ((C0827E) th).f7884a) {
                a(a3, arrayList);
            }
            return;
        }
        arrayList.add(th);
    }

    public static void b(List list, C0826D d3) {
        try {
            c(list, d3);
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static void c(List list, C0826D d3) {
        int size = list.size();
        int i2 = 0;
        while (i2 < size) {
            d3.append((CharSequence) "Cause (");
            int i3 = i2 + 1;
            d3.append((CharSequence) String.valueOf(i3));
            d3.append(" of ");
            d3.append(String.valueOf(size));
            d3.append("): ");
            Throwable th = (Throwable) list.get(i2);
            if (th instanceof C0827E) {
                C0827E e2 = (C0827E) th;
                e2.getClass();
                d(e2, d3);
                b(e2.f7884a, new C0826D(d3));
            } else {
                d(th, d3);
            }
            i2 = i3;
        }
    }

    public static void d(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append(10);
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    public final String getMessage() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.f7888e);
        String str3 = "";
        if (this.f7887d != null) {
            str = ", " + this.f7887d;
        } else {
            str = str3;
        }
        sb.append(str);
        if (this.f7886c != null) {
            str2 = ", " + this.f7886c;
        } else {
            str2 = str3;
        }
        sb.append(str2);
        if (this.f7885b != null) {
            str3 = ", " + this.f7885b;
        }
        sb.append(str3);
        ArrayList arrayList = new ArrayList();
        a(this, arrayList);
        if (arrayList.isEmpty()) {
            return sb.toString();
        }
        if (arrayList.size() == 1) {
            sb.append("\nThere was 1 root cause:");
        } else {
            sb.append("\nThere were ");
            sb.append(arrayList.size());
            sb.append(" root causes:");
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Throwable th = (Throwable) it.next();
            sb.append(10);
            sb.append(th.getClass().getName());
            sb.append('(');
            sb.append(th.getMessage());
            sb.append(')');
        }
        sb.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb.toString();
    }

    public void logRootCauses(String str) {
        ArrayList arrayList = new ArrayList();
        a(this, arrayList);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            StringBuilder sb = new StringBuilder("Root cause (");
            int i3 = i2 + 1;
            sb.append(i3);
            sb.append(" of ");
            sb.append(size);
            sb.append(")");
            Log.i(str, sb.toString(), (Throwable) arrayList.get(i2));
            i2 = i3;
        }
    }

    public void printStackTrace() {
        printStackTrace(System.err);
    }

    public C0827E(String str, Throwable th) {
        this(str, (List<Throwable>) Collections.singletonList(th));
    }

    public void printStackTrace(PrintStream printStream) {
        d(this, printStream);
        b(this.f7884a, new C0826D(printStream));
    }

    public C0827E(String str, List<Throwable> list) {
        this.f7888e = str;
        setStackTrace(f7883f);
        this.f7884a = list;
    }

    public void printStackTrace(PrintWriter printWriter) {
        d(this, printWriter);
        b(this.f7884a, new C0826D(printWriter));
    }

    public void setOrigin(Exception exc) {
    }

    public final Throwable fillInStackTrace() {
        return this;
    }
}
