package com.google.android.material.button;

import C1.a;
import S.C0167x0;
import S.C0170z;
import T.l;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.ToggleButton;
import b1.b;
import b1.d;
import b1.e;
import b1.f;
import b1.g;
import b1.h;
import com.google.android.material.timepicker.k;
import com.syrstore.buds3prosamsung.R;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import o1.F;
import o1.M;
import w1.C0754a;
import w1.C0756c;
import w1.C0765l;

public class MaterialButtonToggleGroup extends LinearLayout {

    /* renamed from: k  reason: collision with root package name */
    public static final /* synthetic */ int f4503k = 0;

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f4504a;

    /* renamed from: b  reason: collision with root package name */
    public final h f4505b;

    /* renamed from: c  reason: collision with root package name */
    public final LinkedHashSet f4506c;

    /* renamed from: d  reason: collision with root package name */
    public final d f4507d;

    /* renamed from: e  reason: collision with root package name */
    public Integer[] f4508e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f4509f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f4510g;
    public boolean h;

    /* renamed from: i  reason: collision with root package name */
    public final int f4511i;

    /* renamed from: j  reason: collision with root package name */
    public HashSet f4512j;

    public MaterialButtonToggleGroup(Context context) {
        this(context, (AttributeSet) null);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            if (c(i2)) {
                return i2;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (c(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i2 = 0;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            if ((getChildAt(i3) instanceof MaterialButton) && c(i3)) {
                i2++;
            }
        }
        return i2;
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            Method method = C0167x0.f1675a;
            materialButton.setId(View.generateViewId());
        }
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setOnPressedChangeListenerInternal(this.f4505b);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    public final void a() {
        LinearLayout.LayoutParams layoutParams;
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex != -1) {
            for (int i2 = firstVisibleChildIndex + 1; i2 < getChildCount(); i2++) {
                MaterialButton materialButton = (MaterialButton) getChildAt(i2);
                int min = Math.min(materialButton.getStrokeWidth(), ((MaterialButton) getChildAt(i2 - 1)).getStrokeWidth());
                ViewGroup.LayoutParams layoutParams2 = materialButton.getLayoutParams();
                if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                    layoutParams = (LinearLayout.LayoutParams) layoutParams2;
                } else {
                    layoutParams = new LinearLayout.LayoutParams(layoutParams2.width, layoutParams2.height);
                }
                if (getOrientation() == 0) {
                    C0170z.setMarginEnd(layoutParams, 0);
                    C0170z.setMarginStart(layoutParams, -min);
                    layoutParams.topMargin = 0;
                } else {
                    layoutParams.bottomMargin = 0;
                    layoutParams.topMargin = -min;
                    C0170z.setMarginStart(layoutParams, 0);
                }
                materialButton.setLayoutParams(layoutParams);
            }
            if (getChildCount() != 0 && firstVisibleChildIndex != -1) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) ((MaterialButton) getChildAt(firstVisibleChildIndex)).getLayoutParams();
                if (getOrientation() == 1) {
                    layoutParams3.topMargin = 0;
                    layoutParams3.bottomMargin = 0;
                    return;
                }
                C0170z.setMarginEnd(layoutParams3, 0);
                C0170z.setMarginStart(layoutParams3, 0);
                layoutParams3.leftMargin = 0;
                layoutParams3.rightMargin = 0;
            }
        }
    }

    public void addOnButtonCheckedListener(g gVar) {
        this.f4506c.add(gVar);
    }

    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MButtonToggleGroup", "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i2, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        b(materialButton.getId(), materialButton.f4499o);
        C0765l shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f4504a.add(new f(shapeAppearanceModel.f7368e, shapeAppearanceModel.h, shapeAppearanceModel.f7369f, shapeAppearanceModel.f7370g));
        materialButton.setEnabled(isEnabled());
        C0167x0.setAccessibilityDelegate(materialButton, new e(this));
    }

    public final void b(int i2, boolean z2) {
        if (i2 == -1) {
            Log.e("MButtonToggleGroup", "Button ID is not valid: " + i2);
            return;
        }
        HashSet hashSet = new HashSet(this.f4512j);
        if (z2 && !hashSet.contains(Integer.valueOf(i2))) {
            if (this.f4510g && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i2));
        } else if (!z2 && hashSet.contains(Integer.valueOf(i2))) {
            if (!this.h || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i2));
            }
        } else {
            return;
        }
        d(hashSet);
    }

    public final boolean c(int i2) {
        if (getChildAt(i2).getVisibility() != 8) {
            return true;
        }
        return false;
    }

    public void check(int i2) {
        b(i2, true);
    }

    public void clearChecked() {
        d(new HashSet());
    }

    public void clearOnButtonCheckedListeners() {
        this.f4506c.clear();
    }

    public final void d(Set set) {
        HashSet hashSet = this.f4512j;
        this.f4512j = new HashSet(set);
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            int id = ((MaterialButton) getChildAt(i2)).getId();
            boolean contains = set.contains(Integer.valueOf(id));
            View findViewById = findViewById(id);
            if (findViewById instanceof MaterialButton) {
                this.f4509f = true;
                ((MaterialButton) findViewById).setChecked(contains);
                this.f4509f = false;
            }
            if (hashSet.contains(Integer.valueOf(id)) != set.contains(Integer.valueOf(id))) {
                boolean contains2 = set.contains(Integer.valueOf(id));
                Iterator it = this.f4506c.iterator();
                while (it.hasNext()) {
                    ((k) ((g) it.next())).onButtonChecked(this, id, contains2);
                }
            }
        }
        invalidate();
    }

    public final void dispatchDraw(Canvas canvas) {
        TreeMap treeMap = new TreeMap(this.f4507d);
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            treeMap.put((MaterialButton) getChildAt(i2), Integer.valueOf(i2));
        }
        this.f4508e = (Integer[]) treeMap.values().toArray(new Integer[0]);
        super.dispatchDraw(canvas);
    }

    public final void e() {
        boolean z2;
        f fVar;
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i2 = 0; i2 < childCount; i2++) {
            MaterialButton materialButton = (MaterialButton) getChildAt(i2);
            if (materialButton.getVisibility() != 8) {
                C0765l shapeAppearanceModel = materialButton.getShapeAppearanceModel();
                shapeAppearanceModel.getClass();
                C0765l.a aVar = new C0765l.a(shapeAppearanceModel);
                f fVar2 = (f) this.f4504a.get(i2);
                if (firstVisibleChildIndex != lastVisibleChildIndex) {
                    if (getOrientation() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i2 == firstVisibleChildIndex) {
                        if (z2) {
                            C0754a aVar2 = f.f4019e;
                            if (M.c(this)) {
                                C0756c cVar = fVar2.f4021b;
                                C0756c cVar2 = fVar2.f4022c;
                                C0754a aVar3 = f.f4019e;
                                fVar = new f(aVar3, aVar3, cVar, cVar2);
                            } else {
                                C0756c cVar3 = fVar2.f4020a;
                                C0754a aVar4 = f.f4019e;
                                fVar = new f(cVar3, fVar2.f4023d, aVar4, aVar4);
                            }
                        } else {
                            C0756c cVar4 = fVar2.f4020a;
                            C0754a aVar5 = f.f4019e;
                            fVar = new f(cVar4, aVar5, fVar2.f4021b, aVar5);
                        }
                    } else if (i2 != lastVisibleChildIndex) {
                        fVar2 = null;
                    } else if (z2) {
                        C0754a aVar6 = f.f4019e;
                        if (M.c(this)) {
                            C0756c cVar5 = fVar2.f4020a;
                            C0754a aVar7 = f.f4019e;
                            fVar = new f(cVar5, fVar2.f4023d, aVar7, aVar7);
                        } else {
                            C0756c cVar6 = fVar2.f4021b;
                            C0756c cVar7 = fVar2.f4022c;
                            C0754a aVar8 = f.f4019e;
                            fVar = new f(aVar8, aVar8, cVar6, cVar7);
                        }
                    } else {
                        C0754a aVar9 = f.f4019e;
                        fVar = new f(aVar9, fVar2.f4023d, aVar9, fVar2.f4022c);
                    }
                    fVar2 = fVar;
                }
                if (fVar2 == null) {
                    aVar.e(0.0f);
                    aVar.f(0.0f);
                    aVar.d(0.0f);
                    aVar.c(0.0f);
                } else {
                    aVar.f7379e = fVar2.f4020a;
                    aVar.h = fVar2.f4023d;
                    aVar.f7380f = fVar2.f4021b;
                    aVar.f7381g = fVar2.f4022c;
                }
                materialButton.setShapeAppearanceModel(aVar.a());
            }
        }
    }

    public int getCheckedButtonId() {
        if (!this.f4510g || this.f4512j.isEmpty()) {
            return -1;
        }
        return ((Integer) this.f4512j.iterator().next()).intValue();
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            int id = ((MaterialButton) getChildAt(i2)).getId();
            if (this.f4512j.contains(Integer.valueOf(id))) {
                arrayList.add(Integer.valueOf(id));
            }
        }
        return arrayList;
    }

    public final int getChildDrawingOrder(int i2, int i3) {
        Integer[] numArr = this.f4508e;
        if (numArr != null && i3 < numArr.length) {
            return numArr[i3].intValue();
        }
        Log.w("MButtonToggleGroup", "Child order wasn't updated");
        return i3;
    }

    public final void onFinishInflate() {
        super.onFinishInflate();
        int i2 = this.f4511i;
        if (i2 != -1) {
            d(Collections.singleton(Integer.valueOf(i2)));
        }
    }

    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i2;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        T.h hVar = new T.h(accessibilityNodeInfo);
        int visibleButtonCount = getVisibleButtonCount();
        if (this.f4510g) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        hVar.setCollectionInfo(new l(AccessibilityNodeInfo.CollectionInfo.obtain(1, visibleButtonCount, false, i2)));
    }

    public final void onMeasure(int i2, int i3) {
        e();
        a();
        super.onMeasure(i2, i3);
    }

    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal((b) null);
        }
        int indexOfChild = indexOfChild(view);
        if (indexOfChild >= 0) {
            this.f4504a.remove(indexOfChild);
        }
        e();
        a();
    }

    public void removeOnButtonCheckedListener(g gVar) {
        this.f4506c.remove(gVar);
    }

    public void setEnabled(boolean z2) {
        super.setEnabled(z2);
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            ((MaterialButton) getChildAt(i2)).setEnabled(z2);
        }
    }

    public void setSelectionRequired(boolean z2) {
        this.h = z2;
    }

    public void setSingleSelection(boolean z2) {
        if (this.f4510g != z2) {
            this.f4510g = z2;
            clearChecked();
        }
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            ((MaterialButton) getChildAt(i2)).setA11yClassName((this.f4510g ? RadioButton.class : ToggleButton.class).getName());
        }
    }

    public void uncheck(int i2) {
        b(i2, false);
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialButtonToggleGroupStyle);
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet, int i2) {
        super(a.a(context, attributeSet, i2, 2131821602), attributeSet, i2);
        this.f4504a = new ArrayList();
        this.f4505b = new h(this);
        this.f4506c = new LinkedHashSet();
        this.f4507d = new d(this);
        this.f4509f = false;
        this.f4512j = new HashSet();
        TypedArray d3 = F.d(getContext(), attributeSet, V0.a.f1795t, i2, 2131821602, new int[0]);
        setSingleSelection(d3.getBoolean(3, false));
        this.f4511i = d3.getResourceId(1, -1);
        this.h = d3.getBoolean(2, false);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(d3.getBoolean(0, true));
        d3.recycle();
        C0167x0.setImportantForAccessibility(this, 1);
    }

    public void setSingleSelection(int i2) {
        setSingleSelection(getResources().getBoolean(i2));
    }
}
