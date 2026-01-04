package l;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;

/* renamed from: l.d  reason: case insensitive filesystem */
public class C0499d extends ContextWrapper {

    /* renamed from: f  reason: collision with root package name */
    public static Configuration f5624f;

    /* renamed from: a  reason: collision with root package name */
    public int f5625a;

    /* renamed from: b  reason: collision with root package name */
    public Resources.Theme f5626b;

    /* renamed from: c  reason: collision with root package name */
    public LayoutInflater f5627c;

    /* renamed from: d  reason: collision with root package name */
    public Configuration f5628d;

    /* renamed from: e  reason: collision with root package name */
    public Resources f5629e;

    public C0499d() {
        super((Context) null);
    }

    public final void a() {
        if (this.f5626b == null) {
            this.f5626b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f5626b.setTo(theme);
            }
        }
        this.f5626b.applyStyle(this.f5625a, true);
    }

    public void applyOverrideConfiguration(Configuration configuration) {
        if (this.f5629e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        } else if (this.f5628d == null) {
            this.f5628d = new Configuration(configuration);
        } else {
            throw new IllegalStateException("Override configuration has already been set");
        }
    }

    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0022, code lost:
        if (r0.equals(f5624f) != false) goto L_0x0032;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.content.res.Resources getResources() {
        /*
            r3 = this;
            android.content.res.Resources r0 = r3.f5629e
            if (r0 != 0) goto L_0x0038
            android.content.res.Configuration r0 = r3.f5628d
            if (r0 == 0) goto L_0x0032
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 26
            if (r1 < r2) goto L_0x0025
            android.content.res.Configuration r1 = f5624f
            if (r1 != 0) goto L_0x001c
            android.content.res.Configuration r1 = new android.content.res.Configuration
            r1.<init>()
            r2 = 0
            r1.fontScale = r2
            f5624f = r1
        L_0x001c:
            android.content.res.Configuration r1 = f5624f
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            goto L_0x0032
        L_0x0025:
            android.content.res.Configuration r0 = r3.f5628d
            android.content.Context r0 = r3.createConfigurationContext(r0)
            android.content.res.Resources r0 = r0.getResources()
            r3.f5629e = r0
            goto L_0x0038
        L_0x0032:
            android.content.res.Resources r0 = super.getResources()
            r3.f5629e = r0
        L_0x0038:
            android.content.res.Resources r0 = r3.f5629e
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: l.C0499d.getResources():android.content.res.Resources");
    }

    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f5627c == null) {
            this.f5627c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f5627c;
    }

    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.f5626b;
        if (theme != null) {
            return theme;
        }
        if (this.f5625a == 0) {
            this.f5625a = 2131821084;
        }
        a();
        return this.f5626b;
    }

    public void setTheme(int i2) {
        if (this.f5625a != i2) {
            this.f5625a = i2;
            a();
        }
    }

    public C0499d(Context context, int i2) {
        super(context);
        this.f5625a = i2;
    }

    public C0499d(Context context, Resources.Theme theme) {
        super(context);
        this.f5626b = theme;
    }
}
