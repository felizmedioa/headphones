package C;

import android.util.Log;
import android.util.Pair;
import android.view.View;
import androidx.constraintlayout.widget.g;
import java.io.PrintStream;
import java.util.HashMap;
import java.util.Objects;

/* renamed from: C.c  reason: case insensitive filesystem */
public class C0040c {

    /* renamed from: c  reason: collision with root package name */
    public static final HashMap f528c;

    /* renamed from: d  reason: collision with root package name */
    public static final HashMap f529d;

    /* renamed from: a  reason: collision with root package name */
    public final H f530a;

    /* renamed from: b  reason: collision with root package name */
    public String f531b = null;

    static {
        HashMap hashMap = new HashMap();
        f528c = hashMap;
        HashMap hashMap2 = new HashMap();
        f529d = hashMap2;
        hashMap.put(Pair.create(4, 4), "layout_constraintBottom_toBottomOf");
        hashMap.put(Pair.create(4, 3), "layout_constraintBottom_toTopOf");
        hashMap.put(Pair.create(3, 4), "layout_constraintTop_toBottomOf");
        hashMap.put(Pair.create(3, 3), "layout_constraintTop_toTopOf");
        hashMap.put(Pair.create(6, 6), "layout_constraintStart_toStartOf");
        hashMap.put(Pair.create(6, 7), "layout_constraintStart_toEndOf");
        hashMap.put(Pair.create(7, 6), "layout_constraintEnd_toStartOf");
        hashMap.put(Pair.create(7, 7), "layout_constraintEnd_toEndOf");
        hashMap.put(Pair.create(1, 1), "layout_constraintLeft_toLeftOf");
        hashMap.put(Pair.create(1, 2), "layout_constraintLeft_toRightOf");
        hashMap.put(Pair.create(2, 2), "layout_constraintRight_toRightOf");
        hashMap.put(Pair.create(2, 1), "layout_constraintRight_toLeftOf");
        hashMap.put(Pair.create(5, 5), "layout_constraintBaseline_toBaselineOf");
        hashMap2.put("layout_constraintBottom_toBottomOf", "layout_marginBottom");
        hashMap2.put("layout_constraintBottom_toTopOf", "layout_marginBottom");
        hashMap2.put("layout_constraintTop_toBottomOf", "layout_marginTop");
        hashMap2.put("layout_constraintTop_toTopOf", "layout_marginTop");
        hashMap2.put("layout_constraintStart_toStartOf", "layout_marginStart");
        hashMap2.put("layout_constraintStart_toEndOf", "layout_marginStart");
        hashMap2.put("layout_constraintEnd_toStartOf", "layout_marginEnd");
        hashMap2.put("layout_constraintEnd_toEndOf", "layout_marginEnd");
        hashMap2.put("layout_constraintLeft_toLeftOf", "layout_marginLeft");
        hashMap2.put("layout_constraintLeft_toRightOf", "layout_marginLeft");
        hashMap2.put("layout_constraintRight_toRightOf", "layout_marginRight");
        hashMap2.put("layout_constraintRight_toLeftOf", "layout_marginRight");
    }

    public C0040c(H h) {
        this.f530a = h;
    }

    public static void a(int i2, g gVar, View view, HashMap hashMap, int i3, int i4) {
        int i5;
        String str = (String) f528c.get(Pair.create(Integer.valueOf(i3), Integer.valueOf(i4)));
        String str2 = (String) hashMap.get(str);
        if (str2 != null) {
            String str3 = (String) f529d.get(str);
            if (str3 != null) {
                i5 = b(i2, (String) hashMap.get(str3));
            } else {
                i5 = 0;
            }
            g gVar2 = gVar;
            gVar2.connect(view.getId(), i3, Integer.parseInt(str2), i4, i5);
        }
    }

    public static int b(int i2, String str) {
        int indexOf;
        if (str == null || (indexOf = str.indexOf(100)) == -1) {
            return 0;
        }
        return (int) (((float) (Integer.valueOf(str.substring(0, indexOf)).intValue() * i2)) / 160.0f);
    }

    public static void c(g gVar, View view, HashMap hashMap, int i2) {
        String str;
        if (i2 == 1) {
            str = "layout_constraintVertical_bias";
        } else {
            str = "layout_constraintHorizontal_bias";
        }
        String str2 = (String) hashMap.get(str);
        if (str2 == null) {
            return;
        }
        if (i2 == 0) {
            gVar.setHorizontalBias(view.getId(), Float.parseFloat(str2));
        } else if (i2 == 1) {
            gVar.setVerticalBias(view.getId(), Float.parseFloat(str2));
        }
    }

    public static void d(int i2, g gVar, View view, HashMap hashMap, int i3) {
        String str;
        int i4;
        if (i3 == 1) {
            str = "layout_height";
        } else {
            str = "layout_width";
        }
        String str2 = (String) hashMap.get(str);
        if (str2 != null) {
            if (!str2.equalsIgnoreCase("wrap_content")) {
                i4 = b(i2, str2);
            } else {
                i4 = -2;
            }
            if (i3 == 0) {
                gVar.constrainWidth(view.getId(), i4);
            } else {
                gVar.constrainHeight(view.getId(), i4);
            }
        }
    }

    public void disableAutoTransition(boolean z2) {
        J j2 = this.f530a.f375s;
        if (j2 != null) {
            j2.disableAutoTransition(z2);
        }
    }

    public void dumpConstraintSet(String str) {
        H h = this.f530a;
        if (h.f375s == null) {
            h.f375s = null;
        }
        int u2 = h.u(str);
        PrintStream printStream = System.out;
        printStream.println(" dumping  " + str + " (" + u2 + ")");
        try {
            h.f375s.b(u2).dump(h.f375s, new int[0]);
        } catch (Exception e2) {
            Log.e("DesignTool", "Error while dumping: " + str + " (" + u2 + ")", e2);
        }
    }

    public void getAnimationRectangles(Object obj, float[] fArr) {
        H h = this.f530a;
        J j2 = h.f375s;
        if (j2 != null) {
            int c3 = j2.c() / 16;
            r rVar = (r) h.f325C.get(obj);
            if (rVar != null) {
                float f2 = 1.0f / ((float) (c3 - 1));
                for (int i2 = 0; i2 < c3; i2++) {
                    rVar.f653j[0].getPos((double) rVar.a(((float) i2) * f2, (float[]) null), rVar.f659p);
                    rVar.f650f.c(rVar.f658o, rVar.f659p, fArr, i2 * 8);
                }
            }
        }
    }

    public void setAttributes(int i2, String str, Object obj, Object obj2) {
        HashMap hashMap;
        View view = (View) obj;
        if (obj2 instanceof HashMap) {
            hashMap = (HashMap) obj2;
        } else {
            hashMap = new HashMap();
        }
        HashMap hashMap2 = hashMap;
        H h = this.f530a;
        int u2 = h.u(str);
        g b3 = h.f375s.b(u2);
        if (b3 != null) {
            b3.clear(view.getId());
            d(i2, b3, view, hashMap2, 0);
            d(i2, b3, view, hashMap2, 1);
            int i3 = i2;
            a(i3, b3, view, hashMap2, 6, 6);
            a(i3, b3, view, hashMap2, 6, 7);
            a(i3, b3, view, hashMap2, 7, 7);
            a(i3, b3, view, hashMap2, 7, 6);
            a(i3, b3, view, hashMap2, 1, 1);
            a(i3, b3, view, hashMap2, 1, 2);
            a(i3, b3, view, hashMap2, 2, 2);
            a(i3, b3, view, hashMap2, 2, 1);
            a(i3, b3, view, hashMap2, 3, 3);
            a(i3, b3, view, hashMap2, 3, 4);
            a(i3, b3, view, hashMap2, 4, 3);
            a(i3, b3, view, hashMap2, 4, 4);
            a(i3, b3, view, hashMap2, 5, 5);
            c(b3, view, hashMap2, 0);
            c(b3, view, hashMap2, 1);
            String str2 = (String) hashMap2.get("layout_editor_absoluteX");
            if (str2 != null) {
                b3.setEditorAbsoluteX(view.getId(), b(i3, str2));
            }
            String str3 = (String) hashMap2.get("layout_editor_absoluteY");
            if (str3 != null) {
                b3.setEditorAbsoluteY(view.getId(), b(i3, str3));
            }
            h.updateState(u2, b3);
            h.requestLayout();
        }
    }

    public void setKeyFrame(Object obj, int i2, String str, Object obj2) {
        H h = this.f530a;
        J j2 = h.f375s;
        if (j2 != null) {
            j2.setKeyframe((View) obj, i2, str, obj2);
            h.f337I = ((float) i2) / 100.0f;
            h.f333G = 0.0f;
            h.rebuildScene();
            h.n(true);
        }
    }

    public void setKeyframe(Object obj, String str, Object obj2) {
        if (obj instanceof C0041d) {
            ((C0041d) obj).setValue(str, obj2);
            H h = this.f530a;
            h.rebuildScene();
            h.f341K = true;
        }
    }

    public void setState(String str) {
        if (str == null) {
            str = "motion_base";
        }
        if (!Objects.equals(this.f531b, str)) {
            this.f531b = str;
            H h = this.f530a;
            if (h.f375s == null) {
                h.f375s = null;
            }
            int u2 = h.u(str);
            if (u2 != 0) {
                if (u2 == h.getStartState()) {
                    h.setProgress(0.0f);
                } else if (u2 == h.getEndState()) {
                    h.setProgress(1.0f);
                } else {
                    h.transitionToState(u2);
                    h.setProgress(1.0f);
                }
            }
            h.requestLayout();
        }
    }

    public void setToolPosition(float f2) {
        H h = this.f530a;
        if (h.f375s == null) {
            h.f375s = null;
        }
        h.setProgress(f2);
        h.n(true);
        h.requestLayout();
        h.invalidate();
    }

    public void setTransition(String str, String str2) {
        H h = this.f530a;
        if (h.f375s == null) {
            h.f375s = null;
        }
        h.setTransition(h.u(str), h.u(str2));
        this.f531b = str;
    }

    public void setViewDebug(Object obj, int i2) {
        if (obj instanceof View) {
            H h = this.f530a;
            r rVar = (r) h.f325C.get(obj);
            if (rVar != null) {
                rVar.setDrawPath(i2);
                h.invalidate();
            }
        }
    }
}
