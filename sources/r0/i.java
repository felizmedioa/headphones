package r0;

import L.a;
import L.c;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;

public final class i extends k implements d {

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ int f6747g = 0;

    /* renamed from: b  reason: collision with root package name */
    public final g f6748b;

    /* renamed from: c  reason: collision with root package name */
    public final Context f6749c;

    /* renamed from: d  reason: collision with root package name */
    public f f6750d = null;

    /* renamed from: e  reason: collision with root package name */
    public ArrayList f6751e = null;

    /* renamed from: f  reason: collision with root package name */
    public final e f6752f;

    public i(Context context) {
        e eVar = new e(this);
        this.f6752f = eVar;
        this.f6749c = context;
        this.f6748b = new g(context, (g) null, eVar, (Resources) null);
    }

    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            c.applyTheme(drawable, theme);
        }
    }

    public final boolean canApplyTheme() {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            return a.b(drawable);
        }
        return false;
    }

    public void clearAnimationCallbacks() {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).clearAnimationCallbacks();
            return;
        }
        f fVar = this.f6750d;
        if (fVar != null) {
            this.f6748b.f6743b.removeListener(fVar);
            this.f6750d = null;
        }
        ArrayList arrayList = this.f6751e;
        if (arrayList != null) {
            arrayList.clear();
        }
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
        g gVar = this.f6748b;
        gVar.f6742a.draw(canvas);
        if (gVar.f6743b.isStarted()) {
            invalidateSelf();
        }
    }

    public final int getAlpha() {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            return drawable.getAlpha();
        }
        return this.f6748b.f6742a.getAlpha();
    }

    public final int getChangingConfigurations() {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.f6748b.getClass();
        return changingConfigurations;
    }

    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            return a.c(drawable);
        }
        return this.f6748b.f6742a.getColorFilter();
    }

    public final Drawable.ConstantState getConstantState() {
        if (this.f6754a == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new h(this.f6754a.getConstantState());
    }

    public final int getIntrinsicHeight() {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return this.f6748b.f6742a.getIntrinsicHeight();
    }

    public final int getIntrinsicWidth() {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return this.f6748b.f6742a.getIntrinsicWidth();
    }

    public final int getOpacity() {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return this.f6748b.f6742a.getOpacity();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v0, resolved type: android.content.Context} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v10, resolved type: android.content.res.XmlResourceParser} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v12, resolved type: android.content.Context} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v13, resolved type: android.content.Context} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v14, resolved type: android.content.Context} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v15, resolved type: android.content.res.XmlResourceParser} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v0, resolved type: android.content.res.XmlResourceParser} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v17, resolved type: android.content.Context} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v18, resolved type: android.content.res.XmlResourceParser} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v25, resolved type: android.content.res.XmlResourceParser} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v26, resolved type: android.content.Context} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x007f A[Catch:{ XmlPullParserException -> 0x0092, IOException -> 0x0090 }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0171  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0088 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void inflate(android.content.res.Resources r24, org.xmlpull.v1.XmlPullParser r25, android.util.AttributeSet r26, android.content.res.Resources.Theme r27) {
        /*
            r23 = this;
            r1 = r23
            r2 = r24
            r3 = r26
            r4 = r27
            android.graphics.drawable.Drawable r0 = r1.f6754a
            if (r0 == 0) goto L_0x0012
            r5 = r25
            L.c.inflate(r0, r2, r5, r3, r4)
            return
        L_0x0012:
            r5 = r25
            int r0 = r5.getEventType()
            int r6 = r5.getDepth()
            r7 = 1
            int r6 = r6 + r7
        L_0x001e:
            r0.g r8 = r1.f6748b
            if (r0 == r7) goto L_0x0189
            int r9 = r5.getDepth()
            if (r9 >= r6) goto L_0x002b
            r9 = 3
            if (r0 == r9) goto L_0x0189
        L_0x002b:
            r9 = 2
            if (r0 != r9) goto L_0x0183
            java.lang.String r0 = r5.getName()
            java.lang.String r10 = "animated-vector"
            boolean r10 = r10.equals(r0)
            r12 = 24
            r13 = 0
            if (r10 == 0) goto L_0x00b2
            int[] r0 = r0.C0694a.f6732e
            android.content.res.TypedArray r10 = J.b.h(r2, r4, r3, r0)
            int r0 = r10.getResourceId(r13, r13)
            if (r0 == 0) goto L_0x00ad
            android.graphics.PorterDuff$Mode r14 = r0.t.f6805j
            java.lang.String r14 = "parser error"
            java.lang.String r15 = "VectorDrawableCompat"
            int r11 = android.os.Build.VERSION.SDK_INT
            if (r11 < r12) goto L_0x006c
            r0.t r9 = new r0.t
            r9.<init>()
            java.lang.ThreadLocal r11 = J.r.f1163a
            android.graphics.drawable.Drawable r0 = J.j.a(r2, r0, r4)
            r9.f6754a = r0
            r0.s r0 = new r0.s
            android.graphics.drawable.Drawable r11 = r9.f6754a
            android.graphics.drawable.Drawable$ConstantState r11 = r11.getConstantState()
            r0.<init>(r11)
            goto L_0x009c
        L_0x006c:
            android.content.res.XmlResourceParser r0 = r2.getXml(r0)     // Catch:{ XmlPullParserException -> 0x0092, IOException -> 0x0090 }
            android.util.AttributeSet r11 = android.util.Xml.asAttributeSet(r0)     // Catch:{ XmlPullParserException -> 0x0092, IOException -> 0x0090 }
        L_0x0074:
            int r12 = r0.next()     // Catch:{ XmlPullParserException -> 0x0092, IOException -> 0x0090 }
            if (r12 == r9) goto L_0x007d
            if (r12 == r7) goto L_0x007d
            goto L_0x0074
        L_0x007d:
            if (r12 != r9) goto L_0x0088
            r0.t r9 = new r0.t     // Catch:{ XmlPullParserException -> 0x0092, IOException -> 0x0090 }
            r9.<init>()     // Catch:{ XmlPullParserException -> 0x0092, IOException -> 0x0090 }
            r9.inflate(r2, r0, r11, r4)     // Catch:{ XmlPullParserException -> 0x0092, IOException -> 0x0090 }
            goto L_0x009c
        L_0x0088:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException     // Catch:{ XmlPullParserException -> 0x0092, IOException -> 0x0090 }
            java.lang.String r9 = "No start tag found"
            r0.<init>(r9)     // Catch:{ XmlPullParserException -> 0x0092, IOException -> 0x0090 }
            throw r0     // Catch:{ XmlPullParserException -> 0x0092, IOException -> 0x0090 }
        L_0x0090:
            r0 = move-exception
            goto L_0x0094
        L_0x0092:
            r0 = move-exception
            goto L_0x0098
        L_0x0094:
            android.util.Log.e(r15, r14, r0)
            goto L_0x009b
        L_0x0098:
            android.util.Log.e(r15, r14, r0)
        L_0x009b:
            r9 = 0
        L_0x009c:
            r9.f6810f = r13
            r0.e r0 = r1.f6752f
            r9.setCallback(r0)
            r0.t r0 = r8.f6742a
            if (r0 == 0) goto L_0x00ab
            r11 = 0
            r0.setCallback(r11)
        L_0x00ab:
            r8.f6742a = r9
        L_0x00ad:
            r10.recycle()
            goto L_0x0183
        L_0x00b2:
            java.lang.String r9 = "target"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L_0x0183
            int[] r0 = r0.C0694a.f6733f
            android.content.res.TypedArray r0 = r2.obtainAttributes(r3, r0)
            java.lang.String r9 = r0.getString(r13)
            int r10 = r0.getResourceId(r7, r13)
            if (r10 == 0) goto L_0x0180
            android.content.Context r11 = r1.f6749c
            if (r11 == 0) goto L_0x0175
            int r13 = android.os.Build.VERSION.SDK_INT
            if (r13 < r12) goto L_0x00d7
            android.animation.Animator r10 = android.animation.AnimatorInflater.loadAnimator(r11, r10)
            goto L_0x00f8
        L_0x00d7:
            android.content.res.Resources r12 = r11.getResources()
            android.content.res.Resources$Theme r18 = r11.getTheme()
            java.lang.String r13 = "Can't load animation resource ID #0x"
            android.content.res.XmlResourceParser r19 = r12.getAnimation(r10)     // Catch:{ XmlPullParserException -> 0x0153, IOException -> 0x0135, all -> 0x0131 }
            android.util.AttributeSet r20 = android.util.Xml.asAttributeSet(r19)     // Catch:{ XmlPullParserException -> 0x012d, IOException -> 0x0129, all -> 0x0125 }
            r21 = 0
            r22 = 0
            r16 = r11
            r17 = r12
            android.animation.Animator r10 = r0.C0694a.a(r16, r17, r18, r19, r20, r21, r22)     // Catch:{ XmlPullParserException -> 0x012d, IOException -> 0x0129, all -> 0x0125 }
            r19.close()
        L_0x00f8:
            r0.t r11 = r8.f6742a
            r0.r r11 = r11.f6806b
            r0.q r11 = r11.f6794b
            s.b r11 = r11.f6792o
            r12 = 0
            java.lang.Object r11 = r11.getOrDefault(r9, r12)
            r10.setTarget(r11)
            java.util.ArrayList r11 = r8.f6744c
            if (r11 != 0) goto L_0x011a
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            r8.f6744c = r11
            s.b r11 = new s.b
            r11.<init>()
            r8.f6745d = r11
        L_0x011a:
            java.util.ArrayList r11 = r8.f6744c
            r11.add(r10)
            s.b r8 = r8.f6745d
            r8.put(r10, r9)
            goto L_0x0180
        L_0x0125:
            r0 = move-exception
            r11 = r19
            goto L_0x016f
        L_0x0129:
            r0 = move-exception
            r11 = r19
            goto L_0x0138
        L_0x012d:
            r0 = move-exception
            r11 = r19
            goto L_0x0156
        L_0x0131:
            r0 = move-exception
            r12 = 0
            r11 = r12
            goto L_0x016f
        L_0x0135:
            r0 = move-exception
            r12 = 0
            r11 = r12
        L_0x0138:
            android.content.res.Resources$NotFoundException r2 = new android.content.res.Resources$NotFoundException     // Catch:{ all -> 0x0151 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0151 }
            r3.<init>(r13)     // Catch:{ all -> 0x0151 }
            java.lang.String r4 = java.lang.Integer.toHexString(r10)     // Catch:{ all -> 0x0151 }
            r3.append(r4)     // Catch:{ all -> 0x0151 }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x0151 }
            r2.<init>(r3)     // Catch:{ all -> 0x0151 }
            r2.initCause(r0)     // Catch:{ all -> 0x0151 }
            throw r2     // Catch:{ all -> 0x0151 }
        L_0x0151:
            r0 = move-exception
            goto L_0x016f
        L_0x0153:
            r0 = move-exception
            r12 = 0
            r11 = r12
        L_0x0156:
            android.content.res.Resources$NotFoundException r2 = new android.content.res.Resources$NotFoundException     // Catch:{ all -> 0x0151 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0151 }
            r3.<init>(r13)     // Catch:{ all -> 0x0151 }
            java.lang.String r4 = java.lang.Integer.toHexString(r10)     // Catch:{ all -> 0x0151 }
            r3.append(r4)     // Catch:{ all -> 0x0151 }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x0151 }
            r2.<init>(r3)     // Catch:{ all -> 0x0151 }
            r2.initCause(r0)     // Catch:{ all -> 0x0151 }
            throw r2     // Catch:{ all -> 0x0151 }
        L_0x016f:
            if (r11 == 0) goto L_0x0174
            r11.close()
        L_0x0174:
            throw r0
        L_0x0175:
            r0.recycle()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "Context can't be null when inflating animators"
            r0.<init>(r2)
            throw r0
        L_0x0180:
            r0.recycle()
        L_0x0183:
            int r0 = r5.next()
            goto L_0x001e
        L_0x0189:
            r8.setupAnimatorSet()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r0.i.inflate(android.content.res.Resources, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.content.res.Resources$Theme):void");
    }

    public final boolean isAutoMirrored() {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            return drawable.isAutoMirrored();
        }
        return this.f6748b.f6742a.isAutoMirrored();
    }

    public final boolean isRunning() {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            return ((AnimatedVectorDrawable) drawable).isRunning();
        }
        return this.f6748b.f6743b.isRunning();
    }

    public final boolean isStateful() {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        return this.f6748b.f6742a.isStateful();
    }

    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    public final Drawable mutate() {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f6748b.f6742a.setBounds(rect);
        }
    }

    public final boolean onLevelChange(int i2) {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            return drawable.setLevel(i2);
        }
        return this.f6748b.f6742a.setLevel(i2);
    }

    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        return this.f6748b.f6742a.setState(iArr);
    }

    public void registerAnimationCallback(C0696c cVar) {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
            if (cVar.f6739a == null) {
                cVar.f6739a = new C0695b(cVar);
            }
            animatedVectorDrawable.registerAnimationCallback(cVar.f6739a);
        } else if (cVar != null) {
            if (this.f6751e == null) {
                this.f6751e = new ArrayList();
            }
            if (!this.f6751e.contains(cVar)) {
                this.f6751e.add(cVar);
                if (this.f6750d == null) {
                    this.f6750d = new f(this);
                }
                this.f6748b.f6743b.addListener(this.f6750d);
            }
        }
    }

    public void setAlpha(int i2) {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            drawable.setAlpha(i2);
        } else {
            this.f6748b.f6742a.setAlpha(i2);
        }
    }

    public void setAutoMirrored(boolean z2) {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            c.setAutoMirrored(drawable, z2);
        } else {
            this.f6748b.f6742a.setAutoMirrored(z2);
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
            this.f6748b.f6742a.setTint(i2);
        }
    }

    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            c.setTintList(drawable, colorStateList);
        } else {
            this.f6748b.f6742a.setTintList(colorStateList);
        }
    }

    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            c.setTintMode(drawable, mode);
        } else {
            this.f6748b.f6742a.setTintMode(mode);
        }
    }

    public final boolean setVisible(boolean z2, boolean z3) {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            return drawable.setVisible(z2, z3);
        }
        this.f6748b.f6742a.setVisible(z2, z3);
        return super.setVisible(z2, z3);
    }

    public void start() {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
            return;
        }
        g gVar = this.f6748b;
        if (!gVar.f6743b.isStarted()) {
            gVar.f6743b.start();
            invalidateSelf();
        }
    }

    public void stop() {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f6748b.f6743b.end();
        }
    }

    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f6754a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f6748b.f6742a.setColorFilter(colorFilter);
        }
    }

    public static void clearAnimationCallbacks(Drawable drawable) {
        if (drawable instanceof Animatable) {
            if (Build.VERSION.SDK_INT >= 24) {
                ((AnimatedVectorDrawable) drawable).clearAnimationCallbacks();
            } else {
                ((i) drawable).clearAnimationCallbacks();
            }
        }
    }

    public static void registerAnimationCallback(Drawable drawable, C0696c cVar) {
        if (drawable != null && cVar != null && (drawable instanceof Animatable)) {
            if (Build.VERSION.SDK_INT >= 24) {
                AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
                if (cVar.f6739a == null) {
                    cVar.f6739a = new C0695b(cVar);
                }
                animatedVectorDrawable.registerAnimationCallback(cVar.f6739a);
                return;
            }
            ((i) drawable).registerAnimationCallback(cVar);
        }
    }

    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        inflate(resources, xmlPullParser, attributeSet, (Resources.Theme) null);
    }
}
