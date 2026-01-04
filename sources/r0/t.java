package r0;

import J.b;
import L.a;
import L.c;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import s.C0699b;

public final class t extends k {

    /* renamed from: j  reason: collision with root package name */
    public static final PorterDuff.Mode f6805j = PorterDuff.Mode.SRC_IN;

    /* renamed from: b  reason: collision with root package name */
    public r f6806b;

    /* renamed from: c  reason: collision with root package name */
    public PorterDuffColorFilter f6807c;

    /* renamed from: d  reason: collision with root package name */
    public ColorFilter f6808d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f6809e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f6810f;

    /* renamed from: g  reason: collision with root package name */
    public final float[] f6811g;
    public final Matrix h;

    /* renamed from: i  reason: collision with root package name */
    public final Rect f6812i;

    public t() {
        this.f6810f = true;
        this.f6811g = new float[9];
        this.h = new Matrix();
        this.f6812i = new Rect();
        this.f6806b = new r();
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    public final boolean canApplyTheme() {
        Drawable drawable = this.f6754a;
        if (drawable == null) {
            return false;
        }
        a.b(drawable);
        return false;
    }

    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    public void draw(Canvas canvas) {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.f6812i;
        copyBounds(rect);
        if (rect.width() > 0 && rect.height() > 0) {
            ColorFilter colorFilter = this.f6808d;
            if (colorFilter == null) {
                colorFilter = this.f6807c;
            }
            Matrix matrix = this.h;
            canvas.getMatrix(matrix);
            float[] fArr = this.f6811g;
            matrix.getValues(fArr);
            float abs = Math.abs(fArr[0]);
            float abs2 = Math.abs(fArr[4]);
            float abs3 = Math.abs(fArr[1]);
            float abs4 = Math.abs(fArr[3]);
            if (!(abs3 == 0.0f && abs4 == 0.0f)) {
                abs = 1.0f;
                abs2 = 1.0f;
            }
            int min = Math.min(2048, (int) (((float) rect.width()) * abs));
            int min2 = Math.min(2048, (int) (((float) rect.height()) * abs2));
            if (min > 0 && min2 > 0) {
                int save = canvas.save();
                canvas.translate((float) rect.left, (float) rect.top);
                if (isAutoMirrored() && c.a(this) == 1) {
                    canvas.translate((float) rect.width(), 0.0f);
                    canvas.scale(-1.0f, 1.0f);
                }
                rect.offsetTo(0, 0);
                this.f6806b.createCachedBitmapIfNeeded(min, min2);
                if (!this.f6810f) {
                    this.f6806b.updateCachedBitmap(min, min2);
                } else {
                    r rVar = this.f6806b;
                    if (!(!rVar.f6802k && rVar.f6799g == rVar.f6795c && rVar.h == rVar.f6796d && rVar.f6801j == rVar.f6797e && rVar.f6800i == rVar.f6794b.getRootAlpha())) {
                        this.f6806b.updateCachedBitmap(min, min2);
                        this.f6806b.updateCacheStates();
                    }
                }
                this.f6806b.drawCachedBitmapWithRootAlpha(canvas, colorFilter, rect);
                canvas.restoreToCount(save);
            }
        }
    }

    public final int getAlpha() {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            return drawable.getAlpha();
        }
        return this.f6806b.f6794b.getRootAlpha();
    }

    public final int getChangingConfigurations() {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.f6806b.getChangingConfigurations();
    }

    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            return a.c(drawable);
        }
        return this.f6808d;
    }

    public final Drawable.ConstantState getConstantState() {
        if (this.f6754a != null && Build.VERSION.SDK_INT >= 24) {
            return new s(this.f6754a.getConstantState());
        }
        this.f6806b.f6793a = getChangingConfigurations();
        return this.f6806b;
    }

    public final int getIntrinsicHeight() {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return (int) this.f6806b.f6794b.f6786i;
    }

    public final int getIntrinsicWidth() {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return (int) this.f6806b.f6794b.h;
    }

    public final int getOpacity() {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, (Resources.Theme) null);
        }
    }

    public void invalidateSelf() {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    public final boolean isAutoMirrored() {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            return drawable.isAutoMirrored();
        }
        return this.f6806b.f6797e;
    }

    public final boolean isStateful() {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        r rVar = this.f6806b;
        if (rVar == null) {
            return false;
        }
        q qVar = rVar.f6794b;
        if (qVar.f6791n == null) {
            qVar.f6791n = Boolean.valueOf(qVar.f6785g.a());
        }
        if (qVar.f6791n.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.f6806b.f6795c;
        if (colorStateList == null || !colorStateList.isStateful()) {
            return false;
        }
        return true;
    }

    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    public final Drawable mutate() {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f6809e && super.mutate() == this) {
            this.f6806b = new r(this.f6806b);
            this.f6809e = true;
        }
        return this;
    }

    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    public final boolean onStateChange(int[] iArr) {
        boolean z2;
        PorterDuff.Mode mode;
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        r rVar = this.f6806b;
        ColorStateList colorStateList = rVar.f6795c;
        if (colorStateList == null || (mode = rVar.f6796d) == null) {
            z2 = false;
        } else {
            this.f6807c = a(colorStateList, mode);
            invalidateSelf();
            z2 = true;
        }
        q qVar = rVar.f6794b;
        if (qVar.f6791n == null) {
            qVar.f6791n = Boolean.valueOf(qVar.f6785g.a());
        }
        if (qVar.f6791n.booleanValue()) {
            boolean b3 = rVar.f6794b.f6785g.b(iArr);
            rVar.f6802k |= b3;
            if (b3) {
                invalidateSelf();
                return true;
            }
        }
        return z2;
    }

    public void scheduleSelf(Runnable runnable, long j2) {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j2);
        } else {
            super.scheduleSelf(runnable, j2);
        }
    }

    public void setAlpha(int i2) {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            drawable.setAlpha(i2);
        } else if (this.f6806b.f6794b.getRootAlpha() != i2) {
            this.f6806b.f6794b.setRootAlpha(i2);
            invalidateSelf();
        }
    }

    public void setAutoMirrored(boolean z2) {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            c.setAutoMirrored(drawable, z2);
        } else {
            this.f6806b.f6797e = z2;
        }
    }

    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i2) {
        super.setChangingConfigurations(i2);
    }

    public /* bridge */ /* synthetic */ void setColorFilter(int i2, PorterDuff.Mode mode) {
        super.setColorFilter(i2, mode);
    }

    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z2) {
        super.setFilterBitmap(z2);
    }

    public /* bridge */ /* synthetic */ void setHotspot(float f2, float f3) {
        super.setHotspot(f2, f3);
    }

    public /* bridge */ /* synthetic */ void setHotspotBounds(int i2, int i3, int i4, int i5) {
        super.setHotspotBounds(i2, i3, i4, i5);
    }

    public void setTint(int i2) {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            c.setTint(drawable, i2);
        } else {
            setTintList(ColorStateList.valueOf(i2));
        }
    }

    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            c.setTintList(drawable, colorStateList);
            return;
        }
        r rVar = this.f6806b;
        if (rVar.f6795c != colorStateList) {
            rVar.f6795c = colorStateList;
            this.f6807c = a(colorStateList, rVar.f6796d);
            invalidateSelf();
        }
    }

    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            c.setTintMode(drawable, mode);
            return;
        }
        r rVar = this.f6806b;
        if (rVar.f6796d != mode) {
            rVar.f6796d = mode;
            this.f6807c = a(rVar.f6795c, mode);
            invalidateSelf();
        }
    }

    public final boolean setVisible(boolean z2, boolean z3) {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            return drawable.setVisible(z2, z3);
        }
        return super.setVisible(z2, z3);
    }

    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
            return;
        }
        this.f6808d = colorFilter;
        invalidateSelf();
    }

    /* JADX WARNING: type inference failed for: r9v11, types: [r0.p, r0.l, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r9v13, types: [r0.p, r0.m, java.lang.Object] */
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        Resources resources2 = resources;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        AttributeSet attributeSet2 = attributeSet;
        Resources.Theme theme2 = theme;
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            c.inflate(drawable, resources2, xmlPullParser2, attributeSet2, theme2);
            return;
        }
        r rVar = this.f6806b;
        rVar.f6794b = new q();
        TypedArray h2 = b.h(resources2, theme2, attributeSet2, C0694a.f6728a);
        r rVar2 = this.f6806b;
        q qVar = rVar2.f6794b;
        int b3 = b.b(h2, xmlPullParser2, "tintMode", 6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (b3 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (b3 != 5) {
            if (b3 != 9) {
                switch (b3) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        rVar2.f6796d = mode;
        ColorStateList colorStateList = null;
        if (xmlPullParser2.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") != null) {
            TypedValue typedValue = new TypedValue();
            h2.getValue(1, typedValue);
            int i2 = typedValue.type;
            if (i2 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            } else if (i2 < 28 || i2 > 31) {
                Resources resources3 = h2.getResources();
                int resourceId = h2.getResourceId(1, 0);
                ThreadLocal threadLocal = J.c.f1140a;
                try {
                    colorStateList = J.c.a(resources3, resources3.getXml(resourceId), theme2);
                } catch (Exception e2) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e2);
                }
            } else {
                colorStateList = ColorStateList.valueOf(typedValue.data);
            }
        }
        ColorStateList colorStateList2 = colorStateList;
        if (colorStateList2 != null) {
            rVar2.f6795c = colorStateList2;
        }
        boolean z2 = rVar2.f6797e;
        if (xmlPullParser2.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z2 = h2.getBoolean(5, z2);
        }
        rVar2.f6797e = z2;
        float f2 = qVar.f6787j;
        if (xmlPullParser2.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f2 = h2.getFloat(7, f2);
        }
        qVar.f6787j = f2;
        float f3 = qVar.f6788k;
        if (xmlPullParser2.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f3 = h2.getFloat(8, f3);
        }
        qVar.f6788k = f3;
        if (qVar.f6787j <= 0.0f) {
            throw new XmlPullParserException(h2.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        } else if (f3 > 0.0f) {
            qVar.h = h2.getDimension(3, qVar.h);
            float dimension = h2.getDimension(2, qVar.f6786i);
            qVar.f6786i = dimension;
            if (qVar.h <= 0.0f) {
                throw new XmlPullParserException(h2.getPositionDescription() + "<vector> tag requires width > 0");
            } else if (dimension > 0.0f) {
                float alpha = qVar.getAlpha();
                if (xmlPullParser2.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                    alpha = h2.getFloat(4, alpha);
                }
                qVar.setAlpha(alpha);
                String string = h2.getString(0);
                if (string != null) {
                    qVar.f6790m = string;
                    qVar.f6792o.put(string, qVar);
                }
                h2.recycle();
                rVar.f6793a = getChangingConfigurations();
                rVar.f6802k = true;
                r rVar3 = this.f6806b;
                q qVar2 = rVar3.f6794b;
                ArrayDeque arrayDeque = new ArrayDeque();
                arrayDeque.push(qVar2.f6785g);
                int eventType = xmlPullParser2.getEventType();
                int depth = xmlPullParser2.getDepth() + 1;
                boolean z3 = true;
                for (int i3 = 1; eventType != i3 && (xmlPullParser2.getDepth() >= depth || eventType != 3); i3 = 1) {
                    if (eventType == 2) {
                        String name = xmlPullParser2.getName();
                        n nVar = (n) arrayDeque.peek();
                        boolean equals = "path".equals(name);
                        C0699b bVar = qVar2.f6792o;
                        if (equals) {
                            ? pVar = new p();
                            pVar.f6756e = 0.0f;
                            pVar.f6758g = 1.0f;
                            pVar.h = 1.0f;
                            pVar.f6759i = 0.0f;
                            pVar.f6760j = 1.0f;
                            pVar.f6761k = 0.0f;
                            pVar.f6762l = Paint.Cap.BUTT;
                            pVar.f6763m = Paint.Join.MITER;
                            pVar.f6764n = 4.0f;
                            pVar.inflate(resources2, attributeSet2, theme2, xmlPullParser2);
                            nVar.f6766b.add(pVar);
                            if (pVar.getPathName() != null) {
                                bVar.put(pVar.getPathName(), pVar);
                            }
                            rVar3.f6793a = rVar3.f6793a;
                            z3 = false;
                        } else if ("clip-path".equals(name)) {
                            ? pVar2 = new p();
                            pVar2.inflate(resources2, attributeSet2, theme2, xmlPullParser2);
                            nVar.f6766b.add(pVar2);
                            if (pVar2.getPathName() != null) {
                                bVar.put(pVar2.getPathName(), pVar2);
                            }
                            rVar3.f6793a = rVar3.f6793a;
                        } else if ("group".equals(name)) {
                            n nVar2 = new n();
                            nVar2.inflate(resources2, attributeSet2, theme2, xmlPullParser2);
                            nVar.f6766b.add(nVar2);
                            arrayDeque.push(nVar2);
                            if (nVar2.getGroupName() != null) {
                                bVar.put(nVar2.getGroupName(), nVar2);
                            }
                            rVar3.f6793a = rVar3.f6793a;
                        }
                    } else if (eventType == 3 && "group".equals(xmlPullParser2.getName())) {
                        arrayDeque.pop();
                    }
                    eventType = xmlPullParser2.next();
                }
                if (!z3) {
                    this.f6807c = a(rVar.f6795c, rVar.f6796d);
                    return;
                }
                throw new XmlPullParserException("no path defined");
            } else {
                throw new XmlPullParserException(h2.getPositionDescription() + "<vector> tag requires height > 0");
            }
        } else {
            throw new XmlPullParserException(h2.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
    }

    public t(r rVar) {
        this.f6810f = true;
        this.f6811g = new float[9];
        this.h = new Matrix();
        this.f6812i = new Rect();
        this.f6806b = rVar;
        this.f6807c = a(rVar.f6795c, rVar.f6796d);
    }
}
