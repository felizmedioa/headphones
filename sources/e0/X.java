package E0;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import java.io.File;
import java.io.InputStream;
import x0.k;

public class X implements K {

    /* renamed from: a  reason: collision with root package name */
    public final K f854a;

    public X(K k2) {
        this.f854a = k2;
    }

    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        String str = (String) obj;
        return true;
    }

    public final J b(Object obj, int i2, int i3, k kVar) {
        Uri uri;
        String str = (String) obj;
        if (TextUtils.isEmpty(str)) {
            uri = null;
        } else if (str.charAt(0) == '/') {
            uri = Uri.fromFile(new File(str));
        } else {
            Uri parse = Uri.parse(str);
            if (parse.getScheme() == null) {
                uri = Uri.fromFile(new File(str));
            } else {
                uri = parse;
            }
        }
        if (uri != null) {
            K k2 = this.f854a;
            if (k2.a(uri)) {
                return k2.b(uri, i2, i3, kVar);
            }
        }
        return null;
    }

    public static final class a implements L {
        public final K b(S s2) {
            return new X(s2.c(Uri.class, AssetFileDescriptor.class));
        }

        public void teardown() {
        }
    }

    public static class b implements L {
        public final K b(S s2) {
            return new X(s2.c(Uri.class, ParcelFileDescriptor.class));
        }

        public void teardown() {
        }
    }

    public static class c implements L {
        public final K b(S s2) {
            return new X(s2.c(Uri.class, InputStream.class));
        }

        public void teardown() {
        }
    }
}
