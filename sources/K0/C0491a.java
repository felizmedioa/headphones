package k0;

import android.content.res.AssetManager;
import android.os.Build;
import androidx.activity.j;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* renamed from: k0.a  reason: case insensitive filesystem */
public class C0491a {

    /* renamed from: a  reason: collision with root package name */
    public final AssetManager f5581a;

    /* renamed from: b  reason: collision with root package name */
    public final Executor f5582b;

    /* renamed from: c  reason: collision with root package name */
    public final g f5583c;

    /* renamed from: d  reason: collision with root package name */
    public final byte[] f5584d;

    /* renamed from: e  reason: collision with root package name */
    public final File f5585e;

    /* renamed from: f  reason: collision with root package name */
    public final String f5586f;

    /* renamed from: g  reason: collision with root package name */
    public final String f5587g;
    public final String h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f5588i = false;

    /* renamed from: j  reason: collision with root package name */
    public C0492b[] f5589j;

    /* renamed from: k  reason: collision with root package name */
    public byte[] f5590k;

    public C0491a(AssetManager assetManager, Executor executor, g gVar, String str, String str2, String str3, File file) {
        this.f5581a = assetManager;
        this.f5582b = executor;
        this.f5583c = gVar;
        this.f5586f = str;
        this.f5587g = str2;
        this.h = str3;
        this.f5585e = file;
        int i2 = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i2 >= 24) {
            if (i2 < 31) {
                switch (i2) {
                    case 24:
                    case 25:
                        bArr = j.f5610g;
                        break;
                    case 26:
                        bArr = j.f5609f;
                        break;
                    case 27:
                        bArr = j.f5608e;
                        break;
                    case 28:
                    case 29:
                    case 30:
                        bArr = j.f5607d;
                        break;
                }
            } else {
                bArr = j.f5606c;
            }
        }
        this.f5584d = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e2) {
            String message = e2.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f5583c.onDiagnosticReceived(5, (Object) null);
            }
            return null;
        }
    }

    public final void b(Serializable serializable, int i2) {
        this.f5582b.execute(new j(this, i2, 2, serializable));
    }
}
