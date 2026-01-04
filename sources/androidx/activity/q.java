package androidx.activity;

import P1.a;
import Q1.l;
import Q1.m;
import android.view.inputmethod.InputMethodManager;
import androidx.activity.ImmLeaksCleaner;
import java.lang.reflect.Field;

public final class q extends m implements a {

    /* renamed from: b  reason: collision with root package name */
    public static final q f2213b = new m(0);

    public final Object b() {
        Class<InputMethodManager> cls = InputMethodManager.class;
        try {
            Field declaredField = cls.getDeclaredField("mServedView");
            declaredField.setAccessible(true);
            Field declaredField2 = cls.getDeclaredField("mNextServedView");
            declaredField2.setAccessible(true);
            Field declaredField3 = cls.getDeclaredField("mH");
            declaredField3.setAccessible(true);
            l.checkNotNullExpressionValue(declaredField3, "hField");
            l.checkNotNullExpressionValue(declaredField, "servedViewField");
            l.checkNotNullExpressionValue(declaredField2, "nextServedViewField");
            return new ImmLeaksCleaner.c(declaredField3, declaredField, declaredField2);
        } catch (NoSuchFieldException unused) {
            return r.f2214a;
        }
    }
}
