package androidx.activity;

import F1.e;
import F1.l;
import Q1.g;
import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.C0306v;
import java.lang.reflect.Field;

public final class ImmLeaksCleaner implements C0306v {

    /* renamed from: b  reason: collision with root package name */
    public static final b f2165b = new b((g) null);

    /* renamed from: c  reason: collision with root package name */
    public static final l f2166c = e.a(q.f2213b);

    /* renamed from: a  reason: collision with root package name */
    public final Activity f2167a;

    public static abstract class a {
        public a(g gVar) {
        }

        public abstract boolean a(InputMethodManager inputMethodManager);

        public abstract Object b(InputMethodManager inputMethodManager);

        public abstract View c(InputMethodManager inputMethodManager);
    }

    public static final class b {
        public b(g gVar) {
        }
    }

    public static final class c extends a {

        /* renamed from: a  reason: collision with root package name */
        public final Field f2168a;

        /* renamed from: b  reason: collision with root package name */
        public final Field f2169b;

        /* renamed from: c  reason: collision with root package name */
        public final Field f2170c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(Field field, Field field2, Field field3) {
            super((g) null);
            Q1.l.checkNotNullParameter(field, "hField");
            Q1.l.checkNotNullParameter(field2, "servedViewField");
            Q1.l.checkNotNullParameter(field3, "nextServedViewField");
            this.f2168a = field;
            this.f2169b = field2;
            this.f2170c = field3;
        }

        public final boolean a(InputMethodManager inputMethodManager) {
            Q1.l.checkNotNullParameter(inputMethodManager, "<this>");
            try {
                this.f2170c.set(inputMethodManager, (Object) null);
                return true;
            } catch (IllegalAccessException unused) {
                return false;
            }
        }

        public final Object b(InputMethodManager inputMethodManager) {
            Q1.l.checkNotNullParameter(inputMethodManager, "<this>");
            try {
                return this.f2168a.get(inputMethodManager);
            } catch (IllegalAccessException unused) {
                return null;
            }
        }

        public final View c(InputMethodManager inputMethodManager) {
            Q1.l.checkNotNullParameter(inputMethodManager, "<this>");
            try {
                return (View) this.f2169b.get(inputMethodManager);
            } catch (ClassCastException | IllegalAccessException unused) {
                return null;
            }
        }
    }

    public ImmLeaksCleaner(Activity activity) {
        Q1.l.checkNotNullParameter(activity, "activity");
        this.f2167a = activity;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0048, code lost:
        if (r4 == false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x004a, code lost:
        r3.isActive();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onStateChanged(androidx.lifecycle.C0308x r3, androidx.lifecycle.C0300o r4) {
        /*
            r2 = this;
            java.lang.String r0 = "source"
            Q1.l.checkNotNullParameter(r3, r0)
            java.lang.String r3 = "event"
            Q1.l.checkNotNullParameter(r4, r3)
            androidx.lifecycle.o r3 = androidx.lifecycle.C0300o.ON_DESTROY
            if (r4 == r3) goto L_0x000f
            goto L_0x004d
        L_0x000f:
            android.app.Activity r3 = r2.f2167a
            java.lang.String r4 = "input_method"
            java.lang.Object r3 = r3.getSystemService(r4)
            java.lang.String r4 = "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"
            Q1.l.checkNotNull(r3, r4)
            android.view.inputmethod.InputMethodManager r3 = (android.view.inputmethod.InputMethodManager) r3
            androidx.activity.ImmLeaksCleaner$b r4 = f2165b
            r4.getClass()
            F1.l r4 = f2166c
            java.lang.Object r4 = r4.a()
            androidx.activity.ImmLeaksCleaner$a r4 = (androidx.activity.ImmLeaksCleaner.a) r4
            java.lang.Object r0 = r4.b(r3)
            if (r0 != 0) goto L_0x0032
            goto L_0x004d
        L_0x0032:
            monitor-enter(r0)
            android.view.View r1 = r4.c(r3)     // Catch:{ all -> 0x004e }
            if (r1 != 0) goto L_0x003b
            monitor-exit(r0)
            return
        L_0x003b:
            boolean r1 = r1.isAttachedToWindow()     // Catch:{ all -> 0x004e }
            if (r1 == 0) goto L_0x0043
            monitor-exit(r0)
            return
        L_0x0043:
            boolean r4 = r4.a(r3)     // Catch:{ all -> 0x004e }
            monitor-exit(r0)
            if (r4 == 0) goto L_0x004d
            r3.isActive()
        L_0x004d:
            return
        L_0x004e:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.activity.ImmLeaksCleaner.onStateChanged(androidx.lifecycle.x, androidx.lifecycle.o):void");
    }
}
