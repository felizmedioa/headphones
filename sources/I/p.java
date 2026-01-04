package i;

import J.b;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import j.C0484a;
import j.C0485b;
import n.C0532b1;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class p extends l {

    /* renamed from: n  reason: collision with root package name */
    public o f5558n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f5559o;

    public p() {
        this((o) null, (Resources) null);
    }

    public static int[] g(AttributeSet attributeSet) {
        int attributeCount = attributeSet.getAttributeCount();
        int[] iArr = new int[attributeCount];
        int i2 = 0;
        for (int i3 = 0; i3 < attributeCount; i3++) {
            int attributeNameResource = attributeSet.getAttributeNameResource(i3);
            if (!(attributeNameResource == 0 || attributeNameResource == 16842960 || attributeNameResource == 16843161)) {
                int i4 = i2 + 1;
                if (!attributeSet.getAttributeBooleanValue(i3, false)) {
                    attributeNameResource = -attributeNameResource;
                }
                iArr[i2] = attributeNameResource;
                i2 = i4;
            }
        }
        return StateSet.trimStateSet(iArr, i2);
    }

    public void addState(int[] iArr, Drawable drawable) {
        if (drawable != null) {
            o oVar = this.f5558n;
            oVar.f5557I[oVar.a(drawable)] = iArr;
            onStateChange(getState());
        }
    }

    public void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    public void e(C0481k kVar) {
        super.e(kVar);
        if (kVar instanceof o) {
            this.f5558n = (o) kVar;
        }
    }

    /* renamed from: f */
    public o b() {
        return new o(this.f5558n, this, (Resources) null);
    }

    public void inflate(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth;
        Drawable drawable;
        int next;
        TypedArray h = b.h(resources, theme, attributeSet, C0485b.f5569d);
        setVisible(h.getBoolean(1, true), true);
        o oVar = this.f5558n;
        oVar.f5510d |= C0484a.b(h);
        oVar.f5514i = h.getBoolean(2, oVar.f5514i);
        oVar.f5517l = h.getBoolean(3, oVar.f5517l);
        oVar.f5531z = h.getInt(4, oVar.f5531z);
        oVar.f5499A = h.getInt(5, oVar.f5499A);
        oVar.f5529x = h.getBoolean(0, oVar.f5529x);
        C0481k kVar = this.f5533a;
        if (resources != null) {
            kVar.f5508b = resources;
            int i2 = resources.getDisplayMetrics().densityDpi;
            if (i2 == 0) {
                i2 = 160;
            }
            int i3 = kVar.f5509c;
            kVar.f5509c = i2;
            if (i3 != i2) {
                kVar.f5518m = false;
                kVar.f5515j = false;
            }
        } else {
            kVar.getClass();
        }
        h.recycle();
        o oVar2 = this.f5558n;
        int depth2 = xmlPullParser.getDepth() + 1;
        while (true) {
            int next2 = xmlPullParser.next();
            if (next2 == 1 || ((depth = xmlPullParser.getDepth()) < depth2 && next2 == 3)) {
                onStateChange(getState());
            } else if (next2 == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray h2 = b.h(resources, theme, attributeSet, C0485b.f5570e);
                int resourceId = h2.getResourceId(0, -1);
                if (resourceId > 0) {
                    drawable = C0532b1.d().f(context, resourceId);
                } else {
                    drawable = null;
                }
                h2.recycle();
                int[] g2 = g(attributeSet);
                if (drawable == null) {
                    do {
                        next = xmlPullParser.next();
                    } while (next == 4);
                    if (next == 2) {
                        drawable = C0484a.a(resources, xmlPullParser, attributeSet, theme);
                    } else {
                        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
                    }
                }
                oVar2.f5557I[oVar2.a(drawable)] = g2;
            }
        }
        onStateChange(getState());
    }

    public boolean isStateful() {
        return true;
    }

    public Drawable mutate() {
        if (!this.f5559o) {
            super.mutate();
            this.f5558n.e();
            this.f5559o = true;
        }
        return this;
    }

    public boolean onStateChange(int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        int f2 = this.f5558n.f(iArr);
        if (f2 < 0) {
            f2 = this.f5558n.f(StateSet.WILD_CARD);
        }
        if (d(f2) || onStateChange) {
            return true;
        }
        return false;
    }

    public p(o oVar, Resources resources) {
        e(new o(oVar, this, resources));
        onStateChange(getState());
    }
}
