package g;

import android.content.Context;
import android.content.ContextWrapper;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import n.C0564m0;
import n.C0580s;
import n.C0584u;
import n.J;
import s.C0709l;

public class P {

    /* renamed from: b  reason: collision with root package name */
    public static final Class[] f5343b = {Context.class, AttributeSet.class};

    /* renamed from: c  reason: collision with root package name */
    public static final int[] f5344c = {16843375};

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f5345d = {16844160};

    /* renamed from: e  reason: collision with root package name */
    public static final int[] f5346e = {16844156};

    /* renamed from: f  reason: collision with root package name */
    public static final int[] f5347f = {16844148};

    /* renamed from: g  reason: collision with root package name */
    public static final String[] f5348g = {"android.widget.", "android.view.", "android.webkit."};
    public static final C0709l h = new C0709l();

    /* renamed from: a  reason: collision with root package name */
    public final Object[] f5349a = new Object[2];

    public static class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        public final View f5350a;

        /* renamed from: b  reason: collision with root package name */
        public final String f5351b;

        /* renamed from: c  reason: collision with root package name */
        public Method f5352c;

        /* renamed from: d  reason: collision with root package name */
        public Context f5353d;

        public a(View view, String str) {
            this.f5350a = view;
            this.f5351b = str;
        }

        public void onClick(View view) {
            String str;
            Method method;
            if (this.f5352c == null) {
                View view2 = this.f5350a;
                Context context = view2.getContext();
                while (true) {
                    String str2 = this.f5351b;
                    if (context != null) {
                        try {
                            if (!context.isRestricted() && (method = context.getClass().getMethod(str2, new Class[]{View.class})) != null) {
                                this.f5352c = method;
                                this.f5353d = context;
                                break;
                            }
                        } catch (NoSuchMethodException unused) {
                        }
                        if (context instanceof ContextWrapper) {
                            context = ((ContextWrapper) context).getBaseContext();
                        } else {
                            context = null;
                        }
                    } else {
                        int id = view2.getId();
                        if (id == -1) {
                            str = "";
                        } else {
                            str = " with id '" + view2.getContext().getResources().getResourceEntryName(id) + "'";
                        }
                        throw new IllegalStateException("Could not find method " + str2 + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + view2.getClass() + str);
                    }
                }
            }
            try {
                this.f5352c.invoke(this.f5353d, new Object[]{view});
            } catch (IllegalAccessException e2) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e2);
            } catch (InvocationTargetException e3) {
                throw new IllegalStateException("Could not execute method for android:onClick", e3);
            }
        }
    }

    public C0580s a(Context context, AttributeSet attributeSet) {
        return new C0580s(context, attributeSet);
    }

    public AppCompatButton b(Context context, AttributeSet attributeSet) {
        return new AppCompatButton(context, attributeSet);
    }

    public C0584u c(Context context, AttributeSet attributeSet) {
        return new C0584u(context, attributeSet);
    }

    public J d(Context context, AttributeSet attributeSet) {
        return new J(context, attributeSet);
    }

    public C0564m0 e(Context context, AttributeSet attributeSet) {
        return new C0564m0(context, attributeSet);
    }

    public final View f(Context context, String str, String str2) {
        String str3;
        C0709l lVar = h;
        Constructor<? extends U> constructor = (Constructor) lVar.getOrDefault(str, (Object) null);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    str3 = str2.concat(str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                str3 = str;
            }
            constructor = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f5343b);
            lVar.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.f5349a);
    }
}
