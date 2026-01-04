package androidx.fragment.app;

import g0.C0456e;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

public abstract class w0 {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f3371a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public int f3372b;

    /* renamed from: c  reason: collision with root package name */
    public int f3373c;

    /* renamed from: d  reason: collision with root package name */
    public int f3374d;

    /* renamed from: e  reason: collision with root package name */
    public int f3375e;

    /* renamed from: f  reason: collision with root package name */
    public int f3376f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f3377g;
    public String h;

    /* renamed from: i  reason: collision with root package name */
    public int f3378i;

    /* renamed from: j  reason: collision with root package name */
    public CharSequence f3379j;

    /* renamed from: k  reason: collision with root package name */
    public int f3380k;

    /* renamed from: l  reason: collision with root package name */
    public CharSequence f3381l;

    /* renamed from: m  reason: collision with root package name */
    public ArrayList f3382m;

    /* renamed from: n  reason: collision with root package name */
    public ArrayList f3383n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f3384o = false;

    @Deprecated
    public w0() {
    }

    public final void b(v0 v0Var) {
        this.f3371a.add(v0Var);
        v0Var.f3350d = this.f3372b;
        v0Var.f3351e = this.f3373c;
        v0Var.f3352f = this.f3374d;
        v0Var.f3353g = this.f3375e;
    }

    public void c(int i2, D d3, String str, int i3) {
        String str2 = d3.f3088P;
        if (str2 != null) {
            C0456e.onFragmentReuse(d3, str2);
        }
        Class<?> cls = d3.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = d3.f3122z;
            if (str3 == null || str.equals(str3)) {
                d3.f3122z = str;
            } else {
                throw new IllegalStateException("Can't change tag of fragment " + d3 + ": was " + d3.f3122z + " now " + str);
            }
        }
        if (i2 != 0) {
            if (i2 != -1) {
                int i4 = d3.f3120x;
                if (i4 == 0 || i4 == i2) {
                    d3.f3120x = i2;
                    d3.f3121y = i2;
                } else {
                    throw new IllegalStateException("Can't change container ID of fragment " + d3 + ": was " + d3.f3120x + " now " + i2);
                }
            } else {
                throw new IllegalArgumentException("Can't add fragment " + d3 + " with tag " + str + " to container view with no id");
            }
        }
        b(new v0(d3, i3));
    }

    public abstract void commitNow();

    public abstract void commitNowAllowingStateLoss();

    public w0(int i2) {
    }
}
