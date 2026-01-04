package O;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.Method;

public abstract class o {

    /* renamed from: a  reason: collision with root package name */
    public static final long f1324a;

    /* renamed from: b  reason: collision with root package name */
    public static final Method f1325b;

    /* renamed from: c  reason: collision with root package name */
    public static final Method f1326c;

    /* renamed from: d  reason: collision with root package name */
    public static final Method f1327d;

    static {
        Class<String> cls = String.class;
        Class<Trace> cls2 = Trace.class;
        if (Build.VERSION.SDK_INT < 29) {
            try {
                f1324a = cls2.getField("TRACE_TAG_APP").getLong((Object) null);
                Class cls3 = Long.TYPE;
                cls2.getMethod("isTagEnabled", new Class[]{cls3});
                Class cls4 = Integer.TYPE;
                f1325b = cls2.getMethod("asyncTraceBegin", new Class[]{cls3, cls, cls4});
                f1326c = cls2.getMethod("asyncTraceEnd", new Class[]{cls3, cls, cls4});
                f1327d = cls2.getMethod("traceCounter", new Class[]{cls3, cls, cls4});
            } catch (Exception e2) {
                Log.i("TraceCompat", "Unable to initialize via reflection.", e2);
            }
        }
    }

    public static void beginAsyncSection(String str, int i2) {
        if (Build.VERSION.SDK_INT >= 29) {
            n.a(str, i2);
            return;
        }
        try {
            f1325b.invoke((Object) null, new Object[]{Long.valueOf(f1324a), str, Integer.valueOf(i2)});
        } catch (Exception unused) {
            Log.v("TraceCompat", "Unable to invoke asyncTraceBegin() via reflection.");
        }
    }

    public static void beginSection(String str) {
        Trace.beginSection(str);
    }

    public static void endAsyncSection(String str, int i2) {
        if (Build.VERSION.SDK_INT >= 29) {
            n.b(str, i2);
            return;
        }
        try {
            f1326c.invoke((Object) null, new Object[]{Long.valueOf(f1324a), str, Integer.valueOf(i2)});
        } catch (Exception unused) {
            Log.v("TraceCompat", "Unable to invoke endAsyncSection() via reflection.");
        }
    }

    public static void endSection() {
        Trace.endSection();
    }

    public static void setCounter(String str, int i2) {
        if (Build.VERSION.SDK_INT >= 29) {
            n.d(str, (long) i2);
            return;
        }
        try {
            f1327d.invoke((Object) null, new Object[]{Long.valueOf(f1324a), str, Integer.valueOf(i2)});
        } catch (Exception unused) {
            Log.v("TraceCompat", "Unable to invoke traceCounter() via reflection.");
        }
    }
}
