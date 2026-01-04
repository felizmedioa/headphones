package l;

import S.C0129e;
import S.G;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import f.C0412a;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import m.l;
import m.p;
import m.u;
import n.A1;
import n.C0595z0;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: l.g  reason: case insensitive filesystem */
public class C0502g extends MenuInflater {

    /* renamed from: e  reason: collision with root package name */
    public static final Class[] f5641e;

    /* renamed from: f  reason: collision with root package name */
    public static final Class[] f5642f;

    /* renamed from: a  reason: collision with root package name */
    public final Object[] f5643a;

    /* renamed from: b  reason: collision with root package name */
    public final Object[] f5644b;

    /* renamed from: c  reason: collision with root package name */
    public final Context f5645c;

    /* renamed from: d  reason: collision with root package name */
    public Object f5646d;

    /* renamed from: l.g$a */
    public static class a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: c  reason: collision with root package name */
        public static final Class[] f5647c = {MenuItem.class};

        /* renamed from: a  reason: collision with root package name */
        public final Object f5648a;

        /* renamed from: b  reason: collision with root package name */
        public final Method f5649b;

        public a(Object obj, String str) {
            this.f5648a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f5649b = cls.getMethod(str, f5647c);
            } catch (Exception e2) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e2);
                throw inflateException;
            }
        }

        public final boolean onMenuItemClick(MenuItem menuItem) {
            Method method = this.f5649b;
            try {
                Class<?> returnType = method.getReturnType();
                Class<?> cls = Boolean.TYPE;
                Object obj = this.f5648a;
                if (returnType == cls) {
                    return ((Boolean) method.invoke(obj, new Object[]{menuItem})).booleanValue();
                }
                method.invoke(obj, new Object[]{menuItem});
                return true;
            } catch (Exception e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    /* renamed from: l.g$b */
    public class b {

        /* renamed from: A  reason: collision with root package name */
        public CharSequence f5650A;

        /* renamed from: B  reason: collision with root package name */
        public CharSequence f5651B;

        /* renamed from: C  reason: collision with root package name */
        public ColorStateList f5652C = null;

        /* renamed from: D  reason: collision with root package name */
        public PorterDuff.Mode f5653D = null;

        /* renamed from: a  reason: collision with root package name */
        public final Menu f5655a;

        /* renamed from: b  reason: collision with root package name */
        public int f5656b;

        /* renamed from: c  reason: collision with root package name */
        public int f5657c;

        /* renamed from: d  reason: collision with root package name */
        public int f5658d;

        /* renamed from: e  reason: collision with root package name */
        public int f5659e;

        /* renamed from: f  reason: collision with root package name */
        public boolean f5660f;

        /* renamed from: g  reason: collision with root package name */
        public boolean f5661g;
        public boolean h;

        /* renamed from: i  reason: collision with root package name */
        public int f5662i;

        /* renamed from: j  reason: collision with root package name */
        public int f5663j;

        /* renamed from: k  reason: collision with root package name */
        public CharSequence f5664k;

        /* renamed from: l  reason: collision with root package name */
        public CharSequence f5665l;

        /* renamed from: m  reason: collision with root package name */
        public int f5666m;

        /* renamed from: n  reason: collision with root package name */
        public char f5667n;

        /* renamed from: o  reason: collision with root package name */
        public int f5668o;

        /* renamed from: p  reason: collision with root package name */
        public char f5669p;

        /* renamed from: q  reason: collision with root package name */
        public int f5670q;

        /* renamed from: r  reason: collision with root package name */
        public int f5671r;

        /* renamed from: s  reason: collision with root package name */
        public boolean f5672s;

        /* renamed from: t  reason: collision with root package name */
        public boolean f5673t;

        /* renamed from: u  reason: collision with root package name */
        public boolean f5674u;

        /* renamed from: v  reason: collision with root package name */
        public int f5675v;

        /* renamed from: w  reason: collision with root package name */
        public int f5676w;

        /* renamed from: x  reason: collision with root package name */
        public String f5677x;

        /* renamed from: y  reason: collision with root package name */
        public String f5678y;

        /* renamed from: z  reason: collision with root package name */
        public C0129e f5679z;

        public b(Menu menu) {
            this.f5655a = menu;
            resetGroup();
        }

        public final Object a(String str, Class[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, C0502g.this.f5645c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return constructor.newInstance(objArr);
            } catch (Exception e2) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e2);
                return null;
            }
        }

        public void addItem() {
            this.h = true;
            b(this.f5655a.add(this.f5656b, this.f5662i, this.f5663j, this.f5664k));
        }

        public final void b(MenuItem menuItem) {
            boolean z2;
            MenuItem enabled = menuItem.setChecked(this.f5672s).setVisible(this.f5673t).setEnabled(this.f5674u);
            boolean z3 = false;
            if (this.f5671r >= 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            enabled.setCheckable(z2).setTitleCondensed(this.f5665l).setIcon(this.f5666m);
            int i2 = this.f5675v;
            if (i2 >= 0) {
                menuItem.setShowAsAction(i2);
            }
            String str = this.f5678y;
            C0502g gVar = C0502g.this;
            if (str != null) {
                if (!gVar.f5645c.isRestricted()) {
                    if (gVar.f5646d == null) {
                        gVar.f5646d = C0502g.a(gVar.f5645c);
                    }
                    menuItem.setOnMenuItemClickListener(new a(gVar.f5646d, this.f5678y));
                } else {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
            }
            if (this.f5671r >= 2) {
                if (menuItem instanceof p) {
                    ((p) menuItem).setExclusiveCheckable(true);
                } else if (menuItem instanceof u) {
                    ((u) menuItem).setExclusiveCheckable(true);
                }
            }
            String str2 = this.f5677x;
            if (str2 != null) {
                menuItem.setActionView((View) a(str2, C0502g.f5641e, gVar.f5643a));
                z3 = true;
            }
            int i3 = this.f5676w;
            if (i3 > 0) {
                if (!z3) {
                    menuItem.setActionView(i3);
                } else {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                }
            }
            C0129e eVar = this.f5679z;
            if (eVar != null) {
                if (menuItem instanceof M.b) {
                    ((M.b) menuItem).a(eVar);
                } else {
                    Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
                }
            }
            G.setContentDescription(menuItem, this.f5650A);
            G.setTooltipText(menuItem, this.f5651B);
            G.setAlphabeticShortcut(menuItem, this.f5667n, this.f5668o);
            G.setNumericShortcut(menuItem, this.f5669p, this.f5670q);
            PorterDuff.Mode mode = this.f5653D;
            if (mode != null) {
                G.setIconTintMode(menuItem, mode);
            }
            ColorStateList colorStateList = this.f5652C;
            if (colorStateList != null) {
                G.setIconTintList(menuItem, colorStateList);
            }
        }

        public void readGroup(AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = C0502g.this.f5645c.obtainStyledAttributes(attributeSet, C0412a.f5170q);
            this.f5656b = obtainStyledAttributes.getResourceId(1, 0);
            this.f5657c = obtainStyledAttributes.getInt(3, 0);
            this.f5658d = obtainStyledAttributes.getInt(4, 0);
            this.f5659e = obtainStyledAttributes.getInt(5, 0);
            this.f5660f = obtainStyledAttributes.getBoolean(2, true);
            this.f5661g = obtainStyledAttributes.getBoolean(0, true);
            obtainStyledAttributes.recycle();
        }

        public void readItem(AttributeSet attributeSet) {
            char c3;
            char c4;
            C0502g gVar = C0502g.this;
            Context context = gVar.f5645c;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0412a.f5171r);
            A1 a12 = new A1(context, obtainStyledAttributes);
            this.f5662i = obtainStyledAttributes.getResourceId(2, 0);
            this.f5663j = (obtainStyledAttributes.getInt(5, this.f5657c) & -65536) | (obtainStyledAttributes.getInt(6, this.f5658d) & 65535);
            this.f5664k = obtainStyledAttributes.getText(7);
            this.f5665l = obtainStyledAttributes.getText(8);
            this.f5666m = obtainStyledAttributes.getResourceId(0, 0);
            String string = obtainStyledAttributes.getString(9);
            if (string == null) {
                c3 = 0;
            } else {
                c3 = string.charAt(0);
            }
            this.f5667n = c3;
            this.f5668o = obtainStyledAttributes.getInt(16, 4096);
            String string2 = obtainStyledAttributes.getString(10);
            if (string2 == null) {
                c4 = 0;
            } else {
                c4 = string2.charAt(0);
            }
            this.f5669p = c4;
            this.f5670q = obtainStyledAttributes.getInt(20, 4096);
            if (obtainStyledAttributes.hasValue(11)) {
                this.f5671r = obtainStyledAttributes.getBoolean(11, false) ? 1 : 0;
            } else {
                this.f5671r = this.f5659e;
            }
            this.f5672s = obtainStyledAttributes.getBoolean(3, false);
            this.f5673t = obtainStyledAttributes.getBoolean(4, this.f5660f);
            boolean z2 = true;
            this.f5674u = obtainStyledAttributes.getBoolean(1, this.f5661g);
            this.f5675v = obtainStyledAttributes.getInt(21, -1);
            this.f5678y = obtainStyledAttributes.getString(12);
            this.f5676w = obtainStyledAttributes.getResourceId(13, 0);
            this.f5677x = obtainStyledAttributes.getString(15);
            String string3 = obtainStyledAttributes.getString(14);
            if (string3 == null) {
                z2 = false;
            }
            if (z2 && this.f5676w == 0 && this.f5677x == null) {
                this.f5679z = (C0129e) a(string3, C0502g.f5642f, gVar.f5644b);
            } else {
                if (z2) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.f5679z = null;
            }
            this.f5650A = obtainStyledAttributes.getText(17);
            this.f5651B = obtainStyledAttributes.getText(22);
            if (obtainStyledAttributes.hasValue(19)) {
                this.f5653D = C0595z0.c(obtainStyledAttributes.getInt(19, -1), this.f5653D);
            } else {
                this.f5653D = null;
            }
            if (obtainStyledAttributes.hasValue(18)) {
                this.f5652C = a12.a(18);
            } else {
                this.f5652C = null;
            }
            a12.recycle();
            this.h = false;
        }

        public void resetGroup() {
            this.f5656b = 0;
            this.f5657c = 0;
            this.f5658d = 0;
            this.f5659e = 0;
            this.f5660f = true;
            this.f5661g = true;
        }
    }

    static {
        Class[] clsArr = {Context.class};
        f5641e = clsArr;
        f5642f = clsArr;
    }

    public C0502g(Context context) {
        super(context);
        this.f5645c = context;
        Object[] objArr = {context};
        this.f5643a = objArr;
        this.f5644b = objArr;
    }

    public static Object a(Object obj) {
        if (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) {
            return a(((ContextWrapper) obj).getBaseContext());
        }
        return obj;
    }

    public final void b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) {
        XmlResourceParser xmlResourceParser2;
        AttributeSet attributeSet2 = attributeSet;
        b bVar = new b(menu);
        int eventType = xmlResourceParser.getEventType();
        while (true) {
            if (eventType == 2) {
                String name = xmlResourceParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlResourceParser.next();
                } else {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
            } else {
                eventType = xmlResourceParser.next();
                if (eventType == 1) {
                    break;
                }
                XmlResourceParser xmlResourceParser3 = xmlResourceParser;
            }
        }
        String str = null;
        boolean z2 = false;
        boolean z3 = false;
        while (!z2) {
            if (eventType != 1) {
                if (eventType != 2) {
                    if (eventType == 3) {
                        String name2 = xmlResourceParser.getName();
                        if (z3 && name2.equals(str)) {
                            xmlResourceParser2 = xmlResourceParser;
                            str = null;
                            z3 = false;
                            eventType = xmlResourceParser2.next();
                        } else if (name2.equals("group")) {
                            bVar.resetGroup();
                        } else if (name2.equals("item")) {
                            if (!bVar.h) {
                                C0129e eVar = bVar.f5679z;
                                if (eVar == null || !eVar.a()) {
                                    bVar.addItem();
                                } else {
                                    bVar.h = true;
                                    bVar.b(bVar.f5655a.addSubMenu(bVar.f5656b, bVar.f5662i, bVar.f5663j, bVar.f5664k).getItem());
                                }
                            }
                        } else if (name2.equals("menu")) {
                            xmlResourceParser2 = xmlResourceParser;
                            z2 = true;
                            eventType = xmlResourceParser2.next();
                        }
                    }
                } else if (!z3) {
                    String name3 = xmlResourceParser.getName();
                    if (name3.equals("group")) {
                        bVar.readGroup(attributeSet2);
                    } else if (name3.equals("item")) {
                        bVar.readItem(attributeSet2);
                    } else {
                        if (name3.equals("menu")) {
                            bVar.h = true;
                            SubMenu addSubMenu = bVar.f5655a.addSubMenu(bVar.f5656b, bVar.f5662i, bVar.f5663j, bVar.f5664k);
                            bVar.b(addSubMenu.getItem());
                            xmlResourceParser2 = xmlResourceParser;
                            b(xmlResourceParser2, attributeSet2, addSubMenu);
                        } else {
                            xmlResourceParser2 = xmlResourceParser;
                            str = name3;
                            z3 = true;
                        }
                        eventType = xmlResourceParser2.next();
                    }
                }
                xmlResourceParser2 = xmlResourceParser;
                eventType = xmlResourceParser2.next();
            } else {
                throw new RuntimeException("Unexpected end of document");
            }
        }
    }

    public void inflate(int i2, Menu menu) {
        if (!(menu instanceof M.a)) {
            super.inflate(i2, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        boolean z2 = false;
        try {
            XmlResourceParser layout = this.f5645c.getResources().getLayout(i2);
            AttributeSet asAttributeSet = Xml.asAttributeSet(layout);
            if (menu instanceof l) {
                l lVar = (l) menu;
                if (!lVar.f5815q) {
                    lVar.stopDispatchingItemsChanged();
                    z2 = true;
                }
            }
            b(layout, asAttributeSet, menu);
            if (z2) {
                ((l) menu).startDispatchingItemsChanged();
            }
            layout.close();
        } catch (XmlPullParserException e2) {
            throw new InflateException("Error inflating menu XML", e2);
        } catch (IOException e3) {
            throw new InflateException("Error inflating menu XML", e3);
        } catch (Throwable th) {
            if (0 != 0) {
                ((l) menu).startDispatchingItemsChanged();
            }
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
            throw th;
        }
    }
}
