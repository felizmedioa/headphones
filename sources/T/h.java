package T;

import A1.F;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.syrstore.buds3prosamsung.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class h {

    /* renamed from: d  reason: collision with root package name */
    public static int f1697d;

    /* renamed from: a  reason: collision with root package name */
    public final AccessibilityNodeInfo f1698a;

    /* renamed from: b  reason: collision with root package name */
    public int f1699b = -1;

    /* renamed from: c  reason: collision with root package name */
    public int f1700c = -1;

    public static class a {

        /* renamed from: e  reason: collision with root package name */
        public static final a f1701e = new a(16, (CharSequence) null);

        /* renamed from: f  reason: collision with root package name */
        public static final a f1702f = new a(4096, (CharSequence) null);

        /* renamed from: g  reason: collision with root package name */
        public static final a f1703g = new a(8192, (CharSequence) null);
        public static final a h = new a(262144, (CharSequence) null);

        /* renamed from: i  reason: collision with root package name */
        public static final a f1704i = new a(524288, (CharSequence) null);

        /* renamed from: j  reason: collision with root package name */
        public static final a f1705j = new a(1048576, (CharSequence) null);

        /* renamed from: k  reason: collision with root package name */
        public static final a f1706k;

        /* renamed from: l  reason: collision with root package name */
        public static final a f1707l;

        /* renamed from: a  reason: collision with root package name */
        public final Object f1708a;

        /* renamed from: b  reason: collision with root package name */
        public final int f1709b;

        /* renamed from: c  reason: collision with root package name */
        public final Class f1710c;

        /* renamed from: d  reason: collision with root package name */
        public final z f1711d;

        static {
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction2;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction3;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction4;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction5;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction6;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction7;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction8;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction9;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction10;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction11;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction12;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction13;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction14;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction15;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction16;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction17;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction18;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction19;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction20;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction21;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction22 = null;
            new a(1, (CharSequence) null);
            new a(2, (CharSequence) null);
            new a(4, (CharSequence) null);
            new a(8, (CharSequence) null);
            new a(32, (CharSequence) null);
            new a(64, (CharSequence) null);
            new a(128, (CharSequence) null);
            Class<s> cls = s.class;
            new a(256, (Class) cls);
            new a(512, (Class) cls);
            Class<t> cls2 = t.class;
            new a(1024, (Class) cls2);
            new a(2048, (Class) cls2);
            new a(16384, (CharSequence) null);
            new a(32768, (CharSequence) null);
            new a(65536, (CharSequence) null);
            new a(131072, x.class);
            new a(2097152, y.class);
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 23) {
                accessibilityAction = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN;
            } else {
                accessibilityAction = null;
            }
            new a(accessibilityAction, 16908342, (CharSequence) null, (z) null, (Class) null);
            if (i2 >= 23) {
                accessibilityAction2 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION;
            } else {
                accessibilityAction2 = null;
            }
            new a(accessibilityAction2, 16908343, (CharSequence) null, (z) null, v.class);
            if (i2 >= 23) {
                accessibilityAction3 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP;
            } else {
                accessibilityAction3 = null;
            }
            f1706k = new a(accessibilityAction3, 16908344, (CharSequence) null, (z) null, (Class) null);
            if (i2 >= 23) {
                accessibilityAction4 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT;
            } else {
                accessibilityAction4 = null;
            }
            new a(accessibilityAction4, 16908345, (CharSequence) null, (z) null, (Class) null);
            if (i2 >= 23) {
                accessibilityAction5 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN;
            } else {
                accessibilityAction5 = null;
            }
            f1707l = new a(accessibilityAction5, 16908346, (CharSequence) null, (z) null, (Class) null);
            if (i2 >= 23) {
                accessibilityAction6 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT;
            } else {
                accessibilityAction6 = null;
            }
            new a(accessibilityAction6, 16908347, (CharSequence) null, (z) null, (Class) null);
            if (i2 >= 29) {
                accessibilityAction7 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP;
            } else {
                accessibilityAction7 = null;
            }
            new a(accessibilityAction7, 16908358, (CharSequence) null, (z) null, (Class) null);
            if (i2 >= 29) {
                accessibilityAction8 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN;
            } else {
                accessibilityAction8 = null;
            }
            new a(accessibilityAction8, 16908359, (CharSequence) null, (z) null, (Class) null);
            if (i2 >= 29) {
                accessibilityAction9 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT;
            } else {
                accessibilityAction9 = null;
            }
            new a(accessibilityAction9, 16908360, (CharSequence) null, (z) null, (Class) null);
            if (i2 >= 29) {
                accessibilityAction10 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT;
            } else {
                accessibilityAction10 = null;
            }
            new a(accessibilityAction10, 16908361, (CharSequence) null, (z) null, (Class) null);
            if (i2 >= 23) {
                accessibilityAction11 = AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK;
            } else {
                accessibilityAction11 = null;
            }
            new a(accessibilityAction11, 16908348, (CharSequence) null, (z) null, (Class) null);
            if (i2 >= 24) {
                accessibilityAction12 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS;
            } else {
                accessibilityAction12 = null;
            }
            new a(accessibilityAction12, 16908349, (CharSequence) null, (z) null, w.class);
            if (i2 >= 26) {
                accessibilityAction13 = AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW;
            } else {
                accessibilityAction13 = null;
            }
            new a(accessibilityAction13, 16908354, (CharSequence) null, (z) null, u.class);
            if (i2 >= 28) {
                accessibilityAction14 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP;
            } else {
                accessibilityAction14 = null;
            }
            new a(accessibilityAction14, 16908356, (CharSequence) null, (z) null, (Class) null);
            if (i2 >= 28) {
                accessibilityAction15 = AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP;
            } else {
                accessibilityAction15 = null;
            }
            new a(accessibilityAction15, 16908357, (CharSequence) null, (z) null, (Class) null);
            if (i2 >= 30) {
                accessibilityAction16 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD;
            } else {
                accessibilityAction16 = null;
            }
            new a(accessibilityAction16, 16908362, (CharSequence) null, (z) null, (Class) null);
            if (i2 >= 30) {
                accessibilityAction17 = AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER;
            } else {
                accessibilityAction17 = null;
            }
            new a(accessibilityAction17, 16908372, (CharSequence) null, (z) null, (Class) null);
            if (i2 >= 32) {
                accessibilityAction18 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START;
            } else {
                accessibilityAction18 = null;
            }
            new a(accessibilityAction18, 16908373, (CharSequence) null, (z) null, (Class) null);
            if (i2 >= 32) {
                accessibilityAction19 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP;
            } else {
                accessibilityAction19 = null;
            }
            new a(accessibilityAction19, 16908374, (CharSequence) null, (z) null, (Class) null);
            if (i2 >= 32) {
                accessibilityAction20 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL;
            } else {
                accessibilityAction20 = null;
            }
            new a(accessibilityAction20, 16908375, (CharSequence) null, (z) null, (Class) null);
            if (i2 >= 33) {
                accessibilityAction21 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS;
            } else {
                accessibilityAction21 = null;
            }
            new a(accessibilityAction21, 16908376, (CharSequence) null, (z) null, (Class) null);
            if (i2 >= 34) {
                accessibilityAction22 = k.a();
            }
            new a(accessibilityAction22, 16908382, (CharSequence) null, (z) null, (Class) null);
        }

        public a(int i2, CharSequence charSequence) {
            this((Object) null, i2, charSequence, (z) null, (Class) null);
        }

        public final int a() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f1708a).getId();
        }

        public final boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            Object obj2 = ((a) obj).f1708a;
            Object obj3 = this.f1708a;
            if (obj3 == null) {
                if (obj2 != null) {
                    return false;
                }
                return true;
            } else if (!obj3.equals(obj2)) {
                return false;
            } else {
                return true;
            }
        }

        public final int hashCode() {
            Object obj = this.f1708a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
            String b3 = h.b(this.f1709b);
            if (b3.equals("ACTION_UNKNOWN")) {
                Object obj = this.f1708a;
                if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                    b3 = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
                }
            }
            sb.append(b3);
            return sb.toString();
        }

        public a(int i2, CharSequence charSequence, z zVar) {
            this((Object) null, i2, charSequence, zVar, (Class) null);
        }

        public a(int i2, Class cls) {
            this((Object) null, i2, (CharSequence) null, (z) null, cls);
        }

        public a(Object obj, int i2, CharSequence charSequence, z zVar, Class cls) {
            this.f1709b = i2;
            this.f1711d = zVar;
            if (obj == null) {
                this.f1708a = new AccessibilityNodeInfo.AccessibilityAction(i2, charSequence);
            } else {
                this.f1708a = obj;
            }
            this.f1710c = cls;
        }
    }

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final Object f1712a;

        public b(int i2, float f2, float f3, float f4) {
            if (Build.VERSION.SDK_INT >= 30) {
                this.f1712a = i.a(i2, f2, f3, f4);
            } else {
                this.f1712a = AccessibilityNodeInfo.RangeInfo.obtain(i2, f2, f3, f4);
            }
        }
    }

    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final AccessibilityNodeInfo.TouchDelegateInfo f1713a;

        public c(Map<Region, View> map) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f1713a = F.l(map);
            } else {
                this.f1713a = null;
            }
        }
    }

    @Deprecated
    public h(Object obj) {
        this.f1698a = (AccessibilityNodeInfo) obj;
    }

    public static String b(int i2) {
        if (i2 == 1) {
            return "ACTION_FOCUS";
        }
        if (i2 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i2) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case 16908354:
                return "ACTION_MOVE_WINDOW";
            case 16908382:
                return "ACTION_SCROLL_IN_DIRECTION";
            default:
                switch (i2) {
                    case 16908342:
                        return "ACTION_SHOW_ON_SCREEN";
                    case 16908343:
                        return "ACTION_SCROLL_TO_POSITION";
                    case 16908344:
                        return "ACTION_SCROLL_UP";
                    case 16908345:
                        return "ACTION_SCROLL_LEFT";
                    case 16908346:
                        return "ACTION_SCROLL_DOWN";
                    case 16908347:
                        return "ACTION_SCROLL_RIGHT";
                    case 16908348:
                        return "ACTION_CONTEXT_CLICK";
                    case 16908349:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i2) {
                            case 16908356:
                                return "ACTION_SHOW_TOOLTIP";
                            case 16908357:
                                return "ACTION_HIDE_TOOLTIP";
                            case 16908358:
                                return "ACTION_PAGE_UP";
                            case 16908359:
                                return "ACTION_PAGE_DOWN";
                            case 16908360:
                                return "ACTION_PAGE_LEFT";
                            case 16908361:
                                return "ACTION_PAGE_RIGHT";
                            case 16908362:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i2) {
                                    case 16908372:
                                        return "ACTION_IME_ENTER";
                                    case 16908373:
                                        return "ACTION_DRAG_START";
                                    case 16908374:
                                        return "ACTION_DRAG_DROP";
                                    case 16908375:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    public final ArrayList a(String str) {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f1698a;
        ArrayList<Integer> integerArrayList = accessibilityNodeInfo.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList arrayList = new ArrayList();
        accessibilityNodeInfo.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    public void addAction(int i2) {
        this.f1698a.addAction(i2);
    }

    public void addChild(View view) {
        this.f1698a.addChild(view);
    }

    public void addSpansToExtras(CharSequence charSequence, View view) {
        ClickableSpan[] clickableSpanArr;
        int i2;
        if (Build.VERSION.SDK_INT < 26) {
            AccessibilityNodeInfo accessibilityNodeInfo = this.f1698a;
            accessibilityNodeInfo.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
            accessibilityNodeInfo.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
            accessibilityNodeInfo.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
            accessibilityNodeInfo.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
            SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
            if (sparseArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                    if (((WeakReference) sparseArray.valueAt(i3)).get() == null) {
                        arrayList.add(Integer.valueOf(i3));
                    }
                }
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    sparseArray.remove(((Integer) arrayList.get(i4)).intValue());
                }
            }
            if (charSequence instanceof Spanned) {
                clickableSpanArr = (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
            } else {
                clickableSpanArr = null;
            }
            if (clickableSpanArr != null && clickableSpanArr.length > 0) {
                accessibilityNodeInfo.getExtras().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", R.id.accessibility_action_clickable_span);
                SparseArray sparseArray2 = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    view.setTag(R.id.tag_accessibility_clickable_spans, sparseArray2);
                }
                for (int i5 = 0; i5 < clickableSpanArr.length; i5++) {
                    ClickableSpan clickableSpan = clickableSpanArr[i5];
                    int i6 = 0;
                    while (true) {
                        if (i6 >= sparseArray2.size()) {
                            i2 = f1697d;
                            f1697d = i2 + 1;
                            break;
                        } else if (clickableSpan.equals((ClickableSpan) ((WeakReference) sparseArray2.valueAt(i6)).get())) {
                            i2 = sparseArray2.keyAt(i6);
                            break;
                        } else {
                            i6++;
                        }
                    }
                    sparseArray2.put(i2, new WeakReference(clickableSpanArr[i5]));
                    ClickableSpan clickableSpan2 = clickableSpanArr[i5];
                    Spanned spanned = (Spanned) charSequence;
                    a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan2)));
                    a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan2)));
                    a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan2)));
                    a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i2));
                }
            }
        }
    }

    public final boolean c(int i2) {
        Bundle extras = this.f1698a.getExtras();
        if (extras != null && (extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i2) == i2) {
            return true;
        }
        return false;
    }

    public final CharSequence d() {
        boolean isEmpty = a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
        AccessibilityNodeInfo accessibilityNodeInfo = this.f1698a;
        if (isEmpty) {
            return accessibilityNodeInfo.getText();
        }
        ArrayList a3 = a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        ArrayList a4 = a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        ArrayList a5 = a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        ArrayList a6 = a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(accessibilityNodeInfo.getText(), 0, accessibilityNodeInfo.getText().length()));
        for (int i2 = 0; i2 < a3.size(); i2++) {
            spannableString.setSpan(new a(((Integer) a6.get(i2)).intValue(), this, accessibilityNodeInfo.getExtras().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), ((Integer) a3.get(i2)).intValue(), ((Integer) a4.get(i2)).intValue(), ((Integer) a5.get(i2)).intValue());
        }
        return spannableString;
    }

    public final void e(int i2, boolean z2) {
        Bundle extras = this.f1698a.getExtras();
        if (extras != null) {
            int i3 = extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i2);
            if (!z2) {
                i2 = 0;
            }
            extras.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i2 | i3);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = hVar.f1698a;
        AccessibilityNodeInfo accessibilityNodeInfo2 = this.f1698a;
        if (accessibilityNodeInfo2 == null) {
            if (accessibilityNodeInfo != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo2.equals(accessibilityNodeInfo)) {
            return false;
        }
        if (this.f1700c == hVar.f1700c && this.f1699b == hVar.f1699b) {
            return true;
        }
        return false;
    }

    @Deprecated
    public void getBoundsInParent(Rect rect) {
        this.f1698a.getBoundsInParent(rect);
    }

    public void getBoundsInScreen(Rect rect) {
        this.f1698a.getBoundsInScreen(rect);
    }

    public void getBoundsInWindow(Rect rect) {
        int i2 = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f1698a;
        if (i2 >= 34) {
            k.getBoundsInWindow(accessibilityNodeInfo, rect);
            return;
        }
        Rect rect2 = (Rect) accessibilityNodeInfo.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
        if (rect2 != null) {
            rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    public final int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f1698a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public void setAccessibilityDataSensitive(boolean z2) {
        if (Build.VERSION.SDK_INT >= 34) {
            k.setAccessibilityDataSensitive(this.f1698a, z2);
        } else {
            e(64, z2);
        }
    }

    public void setAccessibilityFocused(boolean z2) {
        this.f1698a.setAccessibilityFocused(z2);
    }

    public void setAvailableExtraData(List<String> list) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f1698a.setAvailableExtraData(list);
        }
    }

    @Deprecated
    public void setBoundsInParent(Rect rect) {
        this.f1698a.setBoundsInParent(rect);
    }

    public void setBoundsInScreen(Rect rect) {
        this.f1698a.setBoundsInScreen(rect);
    }

    public void setBoundsInWindow(Rect rect) {
        int i2 = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f1698a;
        if (i2 >= 34) {
            k.setBoundsInWindow(accessibilityNodeInfo, rect);
        } else {
            accessibilityNodeInfo.getExtras().putParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY", rect);
        }
    }

    public void setCanOpenPopup(boolean z2) {
        this.f1698a.setCanOpenPopup(z2);
    }

    public void setCheckable(boolean z2) {
        this.f1698a.setCheckable(z2);
    }

    public void setChecked(boolean z2) {
        this.f1698a.setChecked(z2);
    }

    public void setClassName(CharSequence charSequence) {
        this.f1698a.setClassName(charSequence);
    }

    public void setClickable(boolean z2) {
        this.f1698a.setClickable(z2);
    }

    public void setCollectionInfo(Object obj) {
        AccessibilityNodeInfo.CollectionInfo collectionInfo;
        if (obj == null) {
            collectionInfo = null;
        } else {
            collectionInfo = ((l) obj).f1714a;
        }
        this.f1698a.setCollectionInfo(collectionInfo);
    }

    public void setCollectionItemInfo(Object obj) {
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo;
        if (obj == null) {
            collectionItemInfo = null;
        } else {
            collectionItemInfo = ((m) obj).f1715a;
        }
        this.f1698a.setCollectionItemInfo(collectionItemInfo);
    }

    public void setContainerTitle(CharSequence charSequence) {
        int i2 = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f1698a;
        if (i2 >= 34) {
            k.setContainerTitle(accessibilityNodeInfo, charSequence);
        } else {
            accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY", charSequence);
        }
    }

    public void setContentDescription(CharSequence charSequence) {
        this.f1698a.setContentDescription(charSequence);
    }

    public void setContentInvalid(boolean z2) {
        this.f1698a.setContentInvalid(z2);
    }

    public void setContextClickable(boolean z2) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.f1698a.setContextClickable(z2);
        }
    }

    public void setDismissable(boolean z2) {
        this.f1698a.setDismissable(z2);
    }

    public void setDrawingOrder(int i2) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f1698a.setDrawingOrder(i2);
        }
    }

    public void setEditable(boolean z2) {
        this.f1698a.setEditable(z2);
    }

    public void setEnabled(boolean z2) {
        this.f1698a.setEnabled(z2);
    }

    public void setError(CharSequence charSequence) {
        this.f1698a.setError(charSequence);
    }

    public void setFocusable(boolean z2) {
        this.f1698a.setFocusable(z2);
    }

    public void setFocused(boolean z2) {
        this.f1698a.setFocused(z2);
    }

    public void setGranularScrollingSupported(boolean z2) {
        e(67108864, z2);
    }

    public void setHeading(boolean z2) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f1698a.setHeading(z2);
        } else {
            e(2, z2);
        }
    }

    public void setHintText(CharSequence charSequence) {
        int i2 = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f1698a;
        if (i2 >= 26) {
            accessibilityNodeInfo.setHintText(charSequence);
        } else {
            accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", charSequence);
        }
    }

    public void setImportantForAccessibility(boolean z2) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f1698a.setImportantForAccessibility(z2);
        }
    }

    public void setInputType(int i2) {
        this.f1698a.setInputType(i2);
    }

    public void setLabelFor(View view) {
        this.f1698a.setLabelFor(view);
    }

    public void setLabeledBy(View view) {
        this.f1698a.setLabeledBy(view);
    }

    public void setLiveRegion(int i2) {
        this.f1698a.setLiveRegion(i2);
    }

    public void setLongClickable(boolean z2) {
        this.f1698a.setLongClickable(z2);
    }

    public void setMaxTextLength(int i2) {
        this.f1698a.setMaxTextLength(i2);
    }

    public void setMinDurationBetweenContentChangesMillis(long j2) {
        int i2 = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f1698a;
        if (i2 >= 34) {
            k.setMinDurationBetweenContentChangeMillis(accessibilityNodeInfo, j2);
        } else {
            accessibilityNodeInfo.getExtras().putLong("androidx.view.accessibility.AccessibilityNodeInfoCompat.MIN_DURATION_BETWEEN_CONTENT_CHANGES_KEY", j2);
        }
    }

    public void setMovementGranularities(int i2) {
        this.f1698a.setMovementGranularities(i2);
    }

    public void setMultiLine(boolean z2) {
        this.f1698a.setMultiLine(z2);
    }

    public void setPackageName(CharSequence charSequence) {
        this.f1698a.setPackageName(charSequence);
    }

    public void setPaneTitle(CharSequence charSequence) {
        int i2 = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f1698a;
        if (i2 >= 28) {
            accessibilityNodeInfo.setPaneTitle(charSequence);
        } else {
            accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    public void setParent(View view) {
        this.f1699b = -1;
        this.f1698a.setParent(view);
    }

    public void setPassword(boolean z2) {
        this.f1698a.setPassword(z2);
    }

    public void setQueryFromAppProcessEnabled(View view, boolean z2) {
        if (Build.VERSION.SDK_INT >= 34) {
            k.setQueryFromAppProcessEnabled(this.f1698a, view, z2);
        }
    }

    public void setRangeInfo(b bVar) {
        this.f1698a.setRangeInfo((AccessibilityNodeInfo.RangeInfo) bVar.f1712a);
    }

    @SuppressLint({"GetterSetterNames"})
    public void setRequestInitialAccessibilityFocus(boolean z2) {
        if (Build.VERSION.SDK_INT >= 34) {
            k.setRequestInitialAccessibilityFocus(this.f1698a, z2);
        } else {
            e(32, z2);
        }
    }

    public void setRoleDescription(CharSequence charSequence) {
        this.f1698a.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
    }

    public void setScreenReaderFocusable(boolean z2) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f1698a.setScreenReaderFocusable(z2);
        } else {
            e(1, z2);
        }
    }

    public void setScrollable(boolean z2) {
        this.f1698a.setScrollable(z2);
    }

    public void setSelected(boolean z2) {
        this.f1698a.setSelected(z2);
    }

    public void setShowingHintText(boolean z2) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f1698a.setShowingHintText(z2);
        } else {
            e(4, z2);
        }
    }

    public void setSource(View view) {
        this.f1700c = -1;
        this.f1698a.setSource(view);
    }

    public void setStateDescription(CharSequence charSequence) {
        int i2 = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f1698a;
        if (i2 >= 30) {
            i.setStateDescription(accessibilityNodeInfo, charSequence);
        } else {
            accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    public void setText(CharSequence charSequence) {
        this.f1698a.setText(charSequence);
    }

    public void setTextEntryKey(boolean z2) {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f1698a.setTextEntryKey(z2);
        } else {
            e(8, z2);
        }
    }

    public void setTextSelectable(boolean z2) {
        if (Build.VERSION.SDK_INT >= 33) {
            j.setTextSelectable(this.f1698a, z2);
        } else {
            e(8388608, z2);
        }
    }

    public void setTextSelection(int i2, int i3) {
        this.f1698a.setTextSelection(i2, i3);
    }

    public void setTooltipText(CharSequence charSequence) {
        int i2 = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f1698a;
        if (i2 >= 28) {
            accessibilityNodeInfo.setTooltipText(charSequence);
        } else {
            accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY", charSequence);
        }
    }

    public void setTouchDelegateInfo(c cVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f1698a.setTouchDelegateInfo(cVar.f1713a);
        }
    }

    public void setTraversalAfter(View view) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f1698a.setTraversalAfter(view);
        }
    }

    public void setTraversalBefore(View view) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f1698a.setTraversalBefore(view);
        }
    }

    public void setUniqueId(String str) {
        int i2 = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f1698a;
        if (i2 >= 33) {
            j.setUniqueId(accessibilityNodeInfo, str);
        } else {
            accessibilityNodeInfo.getExtras().putString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY", str);
        }
    }

    public void setViewIdResourceName(String str) {
        this.f1698a.setViewIdResourceName(str);
    }

    public void setVisibleToUser(boolean z2) {
        this.f1698a.setVisibleToUser(z2);
    }

    public final String toString() {
        CharSequence charSequence;
        CharSequence charSequence2;
        String str;
        boolean z2;
        CharSequence charSequence3;
        boolean z3;
        boolean z4;
        boolean z5;
        ArrayList arrayList;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        getBoundsInParent(rect);
        sb.append("; boundsInParent: " + rect);
        getBoundsInScreen(rect);
        sb.append("; boundsInScreen: " + rect);
        getBoundsInWindow(rect);
        sb.append("; boundsInWindow: " + rect);
        sb.append("; packageName: ");
        AccessibilityNodeInfo accessibilityNodeInfo = this.f1698a;
        sb.append(accessibilityNodeInfo.getPackageName());
        sb.append("; className: ");
        sb.append(accessibilityNodeInfo.getClassName());
        sb.append("; text: ");
        sb.append(d());
        sb.append("; error: ");
        sb.append(accessibilityNodeInfo.getError());
        sb.append("; maxTextLength: ");
        sb.append(accessibilityNodeInfo.getMaxTextLength());
        sb.append("; stateDescription: ");
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            charSequence = i.b(accessibilityNodeInfo);
        } else {
            charSequence = accessibilityNodeInfo.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
        }
        sb.append(charSequence);
        sb.append("; contentDescription: ");
        sb.append(accessibilityNodeInfo.getContentDescription());
        sb.append("; tooltipText: ");
        if (i2 >= 28) {
            charSequence2 = accessibilityNodeInfo.getTooltipText();
        } else {
            charSequence2 = accessibilityNodeInfo.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY");
        }
        sb.append(charSequence2);
        sb.append("; viewIdResName: ");
        sb.append(accessibilityNodeInfo.getViewIdResourceName());
        sb.append("; uniqueId: ");
        if (i2 >= 33) {
            str = j.g(accessibilityNodeInfo);
        } else {
            str = accessibilityNodeInfo.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
        }
        sb.append(str);
        sb.append("; checkable: ");
        sb.append(accessibilityNodeInfo.isCheckable());
        sb.append("; checked: ");
        sb.append(accessibilityNodeInfo.isChecked());
        sb.append("; focusable: ");
        sb.append(accessibilityNodeInfo.isFocusable());
        sb.append("; focused: ");
        sb.append(accessibilityNodeInfo.isFocused());
        sb.append("; selected: ");
        sb.append(accessibilityNodeInfo.isSelected());
        sb.append("; clickable: ");
        sb.append(accessibilityNodeInfo.isClickable());
        sb.append("; longClickable: ");
        sb.append(accessibilityNodeInfo.isLongClickable());
        sb.append("; contextClickable: ");
        if (i2 >= 23) {
            z2 = accessibilityNodeInfo.isContextClickable();
        } else {
            z2 = false;
        }
        sb.append(z2);
        sb.append("; enabled: ");
        sb.append(accessibilityNodeInfo.isEnabled());
        sb.append("; password: ");
        sb.append(accessibilityNodeInfo.isPassword());
        sb.append("; scrollable: " + accessibilityNodeInfo.isScrollable());
        sb.append("; containerTitle: ");
        if (i2 >= 34) {
            charSequence3 = k.b(accessibilityNodeInfo);
        } else {
            charSequence3 = accessibilityNodeInfo.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY");
        }
        sb.append(charSequence3);
        sb.append("; granularScrollingSupported: ");
        sb.append(c(67108864));
        sb.append("; importantForAccessibility: ");
        if (i2 >= 24) {
            z3 = accessibilityNodeInfo.isImportantForAccessibility();
        } else {
            z3 = true;
        }
        sb.append(z3);
        sb.append("; visible: ");
        sb.append(accessibilityNodeInfo.isVisibleToUser());
        sb.append("; isTextSelectable: ");
        if (i2 >= 33) {
            z4 = j.h(accessibilityNodeInfo);
        } else {
            z4 = c(8388608);
        }
        sb.append(z4);
        sb.append("; accessibilityDataSensitive: ");
        if (i2 >= 34) {
            z5 = k.e(accessibilityNodeInfo);
        } else {
            z5 = c(64);
        }
        sb.append(z5);
        sb.append("; [");
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = accessibilityNodeInfo.getActionList();
        if (actionList != null) {
            ArrayList arrayList2 = new ArrayList();
            int size = actionList.size();
            for (int i3 = 0; i3 < size; i3++) {
                arrayList2.add(new a(actionList.get(i3), 0, (CharSequence) null, (z) null, (Class) null));
            }
            arrayList = arrayList2;
        } else {
            arrayList = Collections.EMPTY_LIST;
        }
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            a aVar = (a) arrayList.get(i4);
            String b3 = b(aVar.a());
            if (b3.equals("ACTION_UNKNOWN")) {
                Object obj = aVar.f1708a;
                if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                    b3 = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
                }
            }
            sb.append(b3);
            if (i4 != arrayList.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void addAction(a aVar) {
        this.f1698a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f1708a);
    }

    public void addChild(View view, int i2) {
        this.f1698a.addChild(view, i2);
    }

    public void setLabelFor(View view, int i2) {
        this.f1698a.setLabelFor(view, i2);
    }

    public void setLabeledBy(View view, int i2) {
        this.f1698a.setLabeledBy(view, i2);
    }

    public void setParent(View view, int i2) {
        this.f1699b = i2;
        this.f1698a.setParent(view, i2);
    }

    public void setSource(View view, int i2) {
        this.f1700c = i2;
        this.f1698a.setSource(view, i2);
    }

    public void setTraversalAfter(View view, int i2) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f1698a.setTraversalAfter(view, i2);
        }
    }

    public void setTraversalBefore(View view, int i2) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f1698a.setTraversalBefore(view, i2);
        }
    }

    public h(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f1698a = accessibilityNodeInfo;
    }

    @Deprecated
    public void recycle() {
    }
}
