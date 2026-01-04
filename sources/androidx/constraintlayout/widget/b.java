package androidx.constraintlayout.widget;

import D.h;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.g;
import java.util.Arrays;
import java.util.HashMap;
import z.l;
import z.m;

public abstract class b extends View {

    /* renamed from: a  reason: collision with root package name */
    public int[] f2715a = new int[32];

    /* renamed from: b  reason: collision with root package name */
    public int f2716b;

    /* renamed from: c  reason: collision with root package name */
    public final Context f2717c;

    /* renamed from: d  reason: collision with root package name */
    public m f2718d;

    /* renamed from: e  reason: collision with root package name */
    public String f2719e;

    /* renamed from: f  reason: collision with root package name */
    public String f2720f;

    /* renamed from: g  reason: collision with root package name */
    public View[] f2721g = null;
    public final HashMap h = new HashMap();

    public b(Context context) {
        super(context);
        this.f2717c = context;
        h((AttributeSet) null);
    }

    public final void a(String str) {
        if (str != null && str.length() != 0 && this.f2717c != null) {
            String trim = str.trim();
            int g2 = g(trim);
            if (g2 != 0) {
                this.h.put(Integer.valueOf(g2), trim);
                b(g2);
                return;
            }
            Log.w("ConstraintHelper", "Could not find id of \"" + trim + "\"");
        }
    }

    public void addView(View view) {
        if (view != this) {
            if (view.getId() == -1) {
                Log.e("ConstraintHelper", "Views added to a ConstraintHelper need to have an id");
            } else if (view.getParent() == null) {
                Log.e("ConstraintHelper", "Views added to a ConstraintHelper need to have a parent");
            } else {
                this.f2719e = null;
                b(view.getId());
                requestLayout();
            }
        }
    }

    public void applyHelperParams() {
    }

    public final void b(int i2) {
        if (i2 != getId()) {
            int i3 = this.f2716b + 1;
            int[] iArr = this.f2715a;
            if (i3 > iArr.length) {
                this.f2715a = Arrays.copyOf(iArr, iArr.length * 2);
            }
            int[] iArr2 = this.f2715a;
            int i4 = this.f2716b;
            iArr2[i4] = i2;
            this.f2716b = i4 + 1;
        }
    }

    public final void c(String str) {
        ConstraintLayout constraintLayout;
        if (str != null && str.length() != 0 && this.f2717c != null) {
            String trim = str.trim();
            if (getParent() instanceof ConstraintLayout) {
                constraintLayout = (ConstraintLayout) getParent();
            } else {
                constraintLayout = null;
            }
            if (constraintLayout == null) {
                Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
                return;
            }
            int childCount = constraintLayout.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = constraintLayout.getChildAt(i2);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if ((layoutParams instanceof ConstraintLayout.a) && trim.equals(((ConstraintLayout.a) layoutParams).f2668Y)) {
                    if (childAt.getId() == -1) {
                        Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                    } else {
                        b(childAt.getId());
                    }
                }
            }
        }
    }

    public final void d(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i2 = 0; i2 < this.f2716b; i2++) {
            View c3 = constraintLayout.c(this.f2715a[i2]);
            if (c3 != null) {
                c3.setVisibility(visibility);
                if (elevation > 0.0f) {
                    c3.setTranslationZ(c3.getTranslationZ() + elevation);
                }
            }
        }
    }

    public void e(ConstraintLayout constraintLayout) {
    }

    public final int f(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String str2;
        if (!(str == null || (resources = this.f2717c.getResources()) == null)) {
            int childCount = constraintLayout.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = constraintLayout.getChildAt(i2);
                if (childAt.getId() != -1) {
                    try {
                        str2 = resources.getResourceEntryName(childAt.getId());
                    } catch (Resources.NotFoundException unused) {
                        str2 = null;
                    }
                    if (str.equals(str2)) {
                        return childAt.getId();
                    }
                }
            }
        }
        return 0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int g(java.lang.String r5) {
        /*
            r4 = this;
            android.view.ViewParent r0 = r4.getParent()
            boolean r0 = r0 instanceof androidx.constraintlayout.widget.ConstraintLayout
            r1 = 0
            if (r0 == 0) goto L_0x0010
            android.view.ViewParent r0 = r4.getParent()
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            goto L_0x0011
        L_0x0010:
            r0 = r1
        L_0x0011:
            boolean r2 = r4.isInEditMode()
            if (r2 == 0) goto L_0x003a
            if (r0 == 0) goto L_0x003a
            boolean r2 = r5 instanceof java.lang.String
            if (r2 == 0) goto L_0x002e
            java.util.HashMap r2 = r0.f2640m
            if (r2 == 0) goto L_0x002e
            boolean r2 = r2.containsKey(r5)
            if (r2 == 0) goto L_0x002e
            java.util.HashMap r2 = r0.f2640m
            java.lang.Object r2 = r2.get(r5)
            goto L_0x002f
        L_0x002e:
            r2 = r1
        L_0x002f:
            boolean r3 = r2 instanceof java.lang.Integer
            if (r3 == 0) goto L_0x003a
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            goto L_0x003b
        L_0x003a:
            r2 = 0
        L_0x003b:
            if (r2 != 0) goto L_0x0043
            if (r0 == 0) goto L_0x0043
            int r2 = r4.f(r0, r5)
        L_0x0043:
            if (r2 != 0) goto L_0x0051
            java.lang.Class<D.g> r0 = D.g.class
            java.lang.reflect.Field r0 = r0.getField(r5)     // Catch:{ Exception -> 0x0050 }
            int r2 = r0.getInt(r1)     // Catch:{ Exception -> 0x0050 }
            goto L_0x0051
        L_0x0050:
        L_0x0051:
            if (r2 != 0) goto L_0x0063
            android.content.Context r0 = r4.f2717c
            android.content.res.Resources r1 = r0.getResources()
            java.lang.String r2 = "id"
            java.lang.String r0 = r0.getPackageName()
            int r2 = r1.getIdentifier(r5, r2, r0)
        L_0x0063:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.b.g(java.lang.String):int");
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f2715a, this.f2716b);
    }

    public void h(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.f728b);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 35) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f2719e = string;
                    setIds(string);
                } else if (index == 36) {
                    String string2 = obtainStyledAttributes.getString(index);
                    this.f2720f = string2;
                    setReferenceTags(string2);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public void loadParameters(g.a aVar, m mVar, ConstraintLayout.a aVar2, SparseArray<z.g> sparseArray) {
        g.b bVar = aVar.f2754e;
        int[] iArr = bVar.f2801j0;
        int i2 = 0;
        g.b bVar2 = aVar.f2754e;
        if (iArr != null) {
            setReferencedIds(iArr);
        } else {
            String str = bVar.f2803k0;
            if (str != null) {
                if (str.length() > 0) {
                    String[] split = bVar2.f2803k0.split(",");
                    int[] iArr2 = new int[split.length];
                    int i3 = 0;
                    for (String trim : split) {
                        int g2 = g(trim.trim());
                        if (g2 != 0) {
                            iArr2[i3] = g2;
                            i3++;
                        }
                    }
                    if (i3 != split.length) {
                        iArr2 = Arrays.copyOf(iArr2, i3);
                    }
                    bVar2.f2801j0 = iArr2;
                } else {
                    bVar2.f2801j0 = null;
                }
            }
        }
        if (mVar != null) {
            mVar.removeAllIds();
            if (bVar2.f2801j0 != null) {
                while (true) {
                    int[] iArr3 = bVar2.f2801j0;
                    if (i2 < iArr3.length) {
                        z.g gVar = sparseArray.get(iArr3[i2]);
                        if (gVar != null) {
                            mVar.add(gVar);
                        }
                        i2++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f2719e;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f2720f;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    public void onDraw(Canvas canvas) {
    }

    public void onMeasure(int i2, int i3) {
        setMeasuredDimension(0, 0);
    }

    public void setIds(String str) {
        this.f2719e = str;
        if (str != null) {
            int i2 = 0;
            this.f2716b = 0;
            while (true) {
                int indexOf = str.indexOf(44, i2);
                if (indexOf == -1) {
                    a(str.substring(i2));
                    return;
                } else {
                    a(str.substring(i2, indexOf));
                    i2 = indexOf + 1;
                }
            }
        }
    }

    public void setReferenceTags(String str) {
        this.f2720f = str;
        if (str != null) {
            int i2 = 0;
            this.f2716b = 0;
            while (true) {
                int indexOf = str.indexOf(44, i2);
                if (indexOf == -1) {
                    c(str.substring(i2));
                    return;
                } else {
                    c(str.substring(i2, indexOf));
                    i2 = indexOf + 1;
                }
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f2719e = null;
        this.f2716b = 0;
        for (int b3 : iArr) {
            b(b3);
        }
    }

    public void setTag(int i2, Object obj) {
        super.setTag(i2, obj);
        if (obj == null && this.f2719e == null) {
            b(i2);
        }
    }

    public void updatePostConstraints(ConstraintLayout constraintLayout) {
    }

    public void updatePostLayout(ConstraintLayout constraintLayout) {
    }

    public void updatePostMeasure(ConstraintLayout constraintLayout) {
    }

    public void updatePreDraw(ConstraintLayout constraintLayout) {
    }

    public void updatePreLayout(ConstraintLayout constraintLayout) {
        if (isInEditMode()) {
            setIds(this.f2719e);
        }
        m mVar = this.f2718d;
        if (mVar != null) {
            mVar.removeAllIds();
            for (int i2 = 0; i2 < this.f2716b; i2++) {
                int i3 = this.f2715a[i2];
                View c3 = constraintLayout.c(i3);
                if (c3 == null) {
                    Integer valueOf = Integer.valueOf(i3);
                    HashMap hashMap = this.h;
                    String str = (String) hashMap.get(valueOf);
                    int f2 = f(constraintLayout, str);
                    if (f2 != 0) {
                        this.f2715a[i2] = f2;
                        hashMap.put(Integer.valueOf(f2), str);
                        c3 = constraintLayout.c(f2);
                    }
                }
                if (c3 != null) {
                    this.f2718d.add(constraintLayout.d(c3));
                }
            }
            this.f2718d.updateConstraints(constraintLayout.f2631c);
        }
    }

    public void validateParams() {
        if (this.f2718d != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.a) {
                ((ConstraintLayout.a) layoutParams).f2702q0 = this.f2718d;
            }
        }
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2717c = context;
        h(attributeSet);
    }

    public b(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2717c = context;
        h(attributeSet);
    }

    public void updatePreLayout(z.h hVar, l lVar, SparseArray<z.g> sparseArray) {
        lVar.removeAllIds();
        for (int i2 = 0; i2 < this.f2716b; i2++) {
            lVar.add(sparseArray.get(this.f2715a[i2]));
        }
    }

    public void resolveRtl(z.g gVar, boolean z2) {
    }
}
