package n;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import i.C0477g;
import j.C0484a;
import r0.i;
import r0.t;

/* renamed from: n.c1  reason: case insensitive filesystem */
public final class C0535c1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6129a;

    public /* synthetic */ C0535c1(int i2) {
        this.f6129a = i2;
    }

    public final Drawable a(Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
        switch (this.f6129a) {
            case 0:
                String classAttribute = attributeSet.getClassAttribute();
                if (classAttribute == null) {
                    return null;
                }
                try {
                    Drawable drawable = (Drawable) C0535c1.class.getClassLoader().loadClass(classAttribute).asSubclass(Drawable.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    C0484a.inflate(drawable, context.getResources(), xmlResourceParser, attributeSet, theme);
                    return drawable;
                } catch (Exception e2) {
                    Log.e("DrawableDelegate", "Exception while inflating <drawable>", e2);
                    return null;
                }
            case 1:
                try {
                    return C0477g.h(context, context.getResources(), xmlResourceParser, attributeSet, theme);
                } catch (Exception e3) {
                    Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e3);
                    return null;
                }
            case 2:
                try {
                    Resources resources = context.getResources();
                    i iVar = new i(context);
                    iVar.inflate(resources, xmlResourceParser, attributeSet, theme);
                    return iVar;
                } catch (Exception e4) {
                    Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e4);
                    return null;
                }
            default:
                try {
                    Resources resources2 = context.getResources();
                    t tVar = new t();
                    tVar.inflate(resources2, xmlResourceParser, attributeSet, theme);
                    return tVar;
                } catch (Exception e5) {
                    Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e5);
                    return null;
                }
        }
    }
}
