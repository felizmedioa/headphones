package n;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: n.s0  reason: case insensitive filesystem */
public final class C0581s0 {

    /* renamed from: l  reason: collision with root package name */
    public static final RectF f6185l = new RectF();

    /* renamed from: m  reason: collision with root package name */
    public static final ConcurrentHashMap f6186m = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with root package name */
    public int f6187a = 0;

    /* renamed from: b  reason: collision with root package name */
    public boolean f6188b = false;

    /* renamed from: c  reason: collision with root package name */
    public float f6189c = -1.0f;

    /* renamed from: d  reason: collision with root package name */
    public float f6190d = -1.0f;

    /* renamed from: e  reason: collision with root package name */
    public float f6191e = -1.0f;

    /* renamed from: f  reason: collision with root package name */
    public int[] f6192f = new int[0];

    /* renamed from: g  reason: collision with root package name */
    public boolean f6193g = false;
    public TextPaint h;

    /* renamed from: i  reason: collision with root package name */
    public final TextView f6194i;

    /* renamed from: j  reason: collision with root package name */
    public final Context f6195j;

    /* renamed from: k  reason: collision with root package name */
    public final C0578r0 f6196k;

    public C0581s0(TextView textView) {
        this.f6194i = textView;
        this.f6195j = textView.getContext();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            this.f6196k = new C0576q0();
        } else if (i2 >= 23) {
            this.f6196k = new C0570o0();
        } else {
            this.f6196k = new C0578r0();
        }
    }

    public static int[] b(int[] iArr) {
        if (r0 != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i2 : iArr) {
                if (i2 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i2)) < 0) {
                    arrayList.add(Integer.valueOf(i2));
                }
            }
            if (r0 != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i3 = 0; i3 < size; i3++) {
                    iArr2[i3] = ((Integer) arrayList.get(i3)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    public static Method d(String str) {
        try {
            ConcurrentHashMap concurrentHashMap = f6186m;
            Method method = (Method) concurrentHashMap.get(str);
            if (method != null || (method = TextView.class.getDeclaredMethod(str, new Class[0])) == null) {
                return method;
            }
            method.setAccessible(true);
            concurrentHashMap.put(str, method);
            return method;
        } catch (Exception e2) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e2);
            return null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000c, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0010, code lost:
        android.util.Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + r3 + "() method", r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0028, code lost:
        return r4;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object e(android.widget.TextView r2, java.lang.String r3, java.lang.Object r4) {
        /*
            java.lang.reflect.Method r0 = d(r3)     // Catch:{ Exception -> 0x000c, all -> 0x000e }
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch:{ Exception -> 0x000c, all -> 0x000e }
            java.lang.Object r2 = r0.invoke(r2, r1)     // Catch:{ Exception -> 0x000c, all -> 0x000e }
            return r2
        L_0x000c:
            r2 = move-exception
            goto L_0x0010
        L_0x000e:
            r2 = move-exception
            throw r2
        L_0x0010:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Failed to invoke TextView#"
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = "() method"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.String r0 = "ACTVAutoSizeHelper"
            android.util.Log.w(r0, r3, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: n.C0581s0.e(android.widget.TextView, java.lang.String, java.lang.Object):java.lang.Object");
    }

    public final void a() {
        int i2;
        if (f()) {
            if (this.f6188b) {
                if (this.f6194i.getMeasuredHeight() > 0 && this.f6194i.getMeasuredWidth() > 0) {
                    if (this.f6196k.b(this.f6194i)) {
                        i2 = 1048576;
                    } else {
                        i2 = (this.f6194i.getMeasuredWidth() - this.f6194i.getTotalPaddingLeft()) - this.f6194i.getTotalPaddingRight();
                    }
                    int height = (this.f6194i.getHeight() - this.f6194i.getCompoundPaddingBottom()) - this.f6194i.getCompoundPaddingTop();
                    if (i2 > 0 && height > 0) {
                        RectF rectF = f6185l;
                        synchronized (rectF) {
                            try {
                                rectF.setEmpty();
                                rectF.right = (float) i2;
                                rectF.bottom = (float) height;
                                float c3 = (float) c(rectF);
                                if (c3 != this.f6194i.getTextSize()) {
                                    g(0, c3);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f6188b = true;
        }
    }

    public final int c(RectF rectF) {
        StaticLayout staticLayout;
        CharSequence transformation;
        RectF rectF2 = rectF;
        int length = this.f6192f.length;
        if (length != 0) {
            int i2 = length - 1;
            int i3 = 1;
            int i4 = 0;
            while (i3 <= i2) {
                int i5 = (i3 + i2) / 2;
                int i6 = this.f6192f[i5];
                TextView textView = this.f6194i;
                CharSequence text = textView.getText();
                TransformationMethod transformationMethod = textView.getTransformationMethod();
                if (!(transformationMethod == null || (transformation = transformationMethod.getTransformation(text, textView)) == null)) {
                    text = transformation;
                }
                int maxLines = textView.getMaxLines();
                TextPaint textPaint = this.h;
                if (textPaint == null) {
                    this.h = new TextPaint();
                } else {
                    textPaint.reset();
                }
                this.h.set(textView.getPaint());
                this.h.setTextSize((float) i6);
                Layout.Alignment alignment = (Layout.Alignment) e(textView, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL);
                int round = Math.round(rectF2.right);
                if (Build.VERSION.SDK_INT >= 23) {
                    staticLayout = C0567n0.a(text, alignment, round, maxLines, textView, this.h, this.f6196k);
                } else {
                    staticLayout = new StaticLayout(text, this.h, round, alignment, textView.getLineSpacingMultiplier(), textView.getLineSpacingExtra(), textView.getIncludeFontPadding());
                }
                if ((maxLines == -1 || (staticLayout.getLineCount() <= maxLines && staticLayout.getLineEnd(staticLayout.getLineCount() - 1) == text.length())) && ((float) staticLayout.getHeight()) <= rectF2.bottom) {
                    int i7 = i5 + 1;
                    i4 = i3;
                    i3 = i7;
                } else {
                    i4 = i5 - 1;
                    i2 = i4;
                }
            }
            return this.f6192f[i4];
        }
        throw new IllegalStateException("No available text sizes to choose from.");
    }

    public final boolean f() {
        if (!j() || this.f6187a == 0) {
            return false;
        }
        return true;
    }

    public final void g(int i2, float f2) {
        Resources resources;
        Context context = this.f6195j;
        if (context == null) {
            resources = Resources.getSystem();
        } else {
            resources = context.getResources();
        }
        float applyDimension = TypedValue.applyDimension(i2, f2, resources.getDisplayMetrics());
        TextView textView = this.f6194i;
        if (applyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(applyDimension);
            boolean isInLayout = textView.isInLayout();
            if (textView.getLayout() != null) {
                this.f6188b = false;
                try {
                    Method d3 = d("nullLayouts");
                    if (d3 != null) {
                        d3.invoke(textView, new Object[0]);
                    }
                } catch (Exception e2) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e2);
                }
                if (!isInLayout) {
                    textView.requestLayout();
                } else {
                    textView.forceLayout();
                }
                textView.invalidate();
            }
        }
    }

    public final boolean h() {
        if (!j() || this.f6187a != 1) {
            this.f6188b = false;
        } else {
            if (!this.f6193g || this.f6192f.length == 0) {
                int floor = ((int) Math.floor((double) ((this.f6191e - this.f6190d) / this.f6189c))) + 1;
                int[] iArr = new int[floor];
                for (int i2 = 0; i2 < floor; i2++) {
                    iArr[i2] = Math.round((((float) i2) * this.f6189c) + this.f6190d);
                }
                this.f6192f = b(iArr);
            }
            this.f6188b = true;
        }
        return this.f6188b;
    }

    public final boolean i() {
        boolean z2;
        int[] iArr = this.f6192f;
        int length = iArr.length;
        if (length > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f6193g = z2;
        if (z2) {
            this.f6187a = 1;
            this.f6190d = (float) iArr[0];
            this.f6191e = (float) iArr[length - 1];
            this.f6189c = -1.0f;
        }
        return z2;
    }

    public final boolean j() {
        return !(this.f6194i instanceof A);
    }

    public final void k(float f2, float f3, float f4) {
        if (f2 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f2 + "px) is less or equal to (0px)");
        } else if (f3 <= f2) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f3 + "px) is less or equal to minimum auto-size text size (" + f2 + "px)");
        } else if (f4 > 0.0f) {
            this.f6187a = 1;
            this.f6190d = f2;
            this.f6191e = f3;
            this.f6189c = f4;
            this.f6193g = false;
        } else {
            throw new IllegalArgumentException("The auto-size step granularity (" + f4 + "px) is less or equal to (0px)");
        }
    }
}
