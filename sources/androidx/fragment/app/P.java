package androidx.fragment.app;

import I.c;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.I;
import f0.C0413a;
import g0.C0456e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public final class P implements LayoutInflater.Factory2 {

    /* renamed from: a  reason: collision with root package name */
    public final FragmentManager f3218a;

    public P(FragmentManager fragmentManager) {
        this.f3218a = fragmentManager;
    }

    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView((View) null, str, context, attributeSet);
    }

    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z2;
        t0 t0Var;
        D d3;
        String str2 = str;
        Context context2 = context;
        AttributeSet attributeSet2 = attributeSet;
        boolean equals = FragmentContainerView.class.getName().equals(str2);
        FragmentManager fragmentManager = this.f3218a;
        if (equals) {
            return new FragmentContainerView(context2, attributeSet2, fragmentManager);
        }
        D d4 = null;
        if ("fragment".equals(str2)) {
            String attributeValue = attributeSet2.getAttributeValue((String) null, "class");
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet2, C0413a.f5180a);
            int i2 = 0;
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z2 = D.class.isAssignableFrom(M.b(context2.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z2 = false;
                }
                if (z2) {
                    if (view != null) {
                        i2 = view.getId();
                    }
                    if (i2 == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet2.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    D A2 = resourceId != -1 ? fragmentManager.A(resourceId) : null;
                    if (A2 == null && string != null) {
                        u0 u0Var = fragmentManager.f3160c;
                        ArrayList arrayList = (ArrayList) u0Var.f3341a;
                        int size = arrayList.size() - 1;
                        while (true) {
                            if (size < 0) {
                                D d5 = d4;
                                Iterator it = ((HashMap) u0Var.f3342b).values().iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        d3 = d5;
                                        break;
                                    }
                                    t0 t0Var2 = (t0) it.next();
                                    if (t0Var2 != null) {
                                        D d6 = t0Var2.f3337c;
                                        if (string.equals(d6.f3122z)) {
                                            d3 = d6;
                                            break;
                                        }
                                    }
                                }
                            } else {
                                D d7 = (D) arrayList.get(size);
                                D d8 = d4;
                                if (d7 != null && string.equals(d7.f3122z)) {
                                    d3 = d7;
                                    break;
                                }
                                size--;
                                d4 = d8;
                            }
                        }
                        A2 = d3;
                    }
                    if (A2 == null && i2 != -1) {
                        A2 = fragmentManager.A(i2);
                    }
                    if (A2 == null) {
                        A2 = fragmentManager.C().a(context2.getClassLoader(), attributeValue);
                        A2.f3111o = true;
                        A2.f3120x = resourceId != 0 ? resourceId : i2;
                        A2.f3121y = i2;
                        A2.f3122z = string;
                        A2.f3112p = true;
                        A2.f3116t = fragmentManager;
                        I.a aVar = fragmentManager.f3178v;
                        A2.f3117u = aVar;
                        A2.onInflate(aVar.f3213b, attributeSet2, A2.f3099b);
                        t0Var = fragmentManager.a(A2);
                        if (FragmentManager.F(2)) {
                            Log.v("FragmentManager", "Fragment " + A2 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else if (!A2.f3112p) {
                        A2.f3112p = true;
                        A2.f3116t = fragmentManager;
                        I.a aVar2 = fragmentManager.f3178v;
                        A2.f3117u = aVar2;
                        A2.onInflate(aVar2.f3213b, attributeSet2, A2.f3099b);
                        t0Var = fragmentManager.f(A2);
                        if (FragmentManager.F(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + A2 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        throw new IllegalArgumentException(attributeSet2.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(i2) + " with another fragment for " + attributeValue);
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    C0456e.onFragmentTagUsage(A2, viewGroup);
                    A2.f3081H = viewGroup;
                    t0Var.k();
                    t0Var.j();
                    View view2 = A2.f3082I;
                    if (view2 != null) {
                        if (resourceId != 0) {
                            view2.setId(resourceId);
                        }
                        if (A2.f3082I.getTag() == null) {
                            A2.f3082I.setTag(string);
                        }
                        A2.f3082I.addOnAttachStateChangeListener(new O(this, t0Var));
                        return A2.f3082I;
                    }
                    throw new IllegalStateException(c.l("Fragment ", attributeValue, " did not create a view."));
                }
            }
        }
        return null;
    }
}
