package p0;

import android.annotation.SuppressLint;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: p0.a  reason: case insensitive filesystem */
public abstract class C0633a {

    /* renamed from: a  reason: collision with root package name */
    public static long f6536a;

    /* renamed from: b  reason: collision with root package name */
    public static Method f6537b;

    /* renamed from: c  reason: collision with root package name */
    public static Method f6538c;

    /* renamed from: d  reason: collision with root package name */
    public static Method f6539d;

    /* renamed from: e  reason: collision with root package name */
    public static Method f6540e;

    public static void a(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    public static boolean b() {
        try {
            if (f6537b == null) {
                return Trace.isEnabled();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        Class<Trace> cls = Trace.class;
        try {
            if (f6537b == null) {
                f6536a = cls.getField("TRACE_TAG_APP").getLong((Object) null);
                f6537b = cls.getMethod("isTagEnabled", new Class[]{Long.TYPE});
            }
            return ((Boolean) f6537b.invoke((Object) null, new Object[]{Long.valueOf(f6536a)})).booleanValue();
        } catch (Exception e2) {
            a("isTagEnabled", e2);
            return false;
        }
    }

    @SuppressLint({"NewApi"})
    public static void beginAsyncSection(String str, int i2) {
        try {
            if (f6538c == null) {
                C0635c.beginAsyncSection(str, i2);
                return;
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (f6538c == null) {
                f6538c = Trace.class.getMethod("asyncTraceBegin", new Class[]{Long.TYPE, String.class, Integer.TYPE});
            }
            f6538c.invoke((Object) null, new Object[]{Long.valueOf(f6536a), str, Integer.valueOf(i2)});
        } catch (Exception e2) {
            a("asyncTraceBegin", e2);
        }
    }

    public static void beginSection(String str) {
        C0634b.beginSection(str);
    }

    @SuppressLint({"NewApi"})
    public static void endAsyncSection(String str, int i2) {
        try {
            if (f6539d == null) {
                C0635c.endAsyncSection(str, i2);
                return;
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (f6539d == null) {
                f6539d = Trace.class.getMethod("asyncTraceEnd", new Class[]{Long.TYPE, String.class, Integer.TYPE});
            }
            f6539d.invoke((Object) null, new Object[]{Long.valueOf(f6536a), str, Integer.valueOf(i2)});
        } catch (Exception e2) {
            a("asyncTraceEnd", e2);
        }
    }

    public static void endSection() {
        C0634b.endSection();
    }

    @SuppressLint({"NewApi"})
    public static void setCounter(String str, int i2) {
        try {
            if (f6540e == null) {
                C0635c.setCounter(str, i2);
                return;
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (f6540e == null) {
                f6540e = Trace.class.getMethod("traceCounter", new Class[]{Long.TYPE, String.class, Integer.TYPE});
            }
            f6540e.invoke((Object) null, new Object[]{Long.valueOf(f6536a), str, Integer.valueOf(i2)});
        } catch (Exception e2) {
            a("traceCounter", e2);
        }
    }
}
