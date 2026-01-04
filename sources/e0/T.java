package E0;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import java.io.InputStream;
import x0.k;

public class T implements K {

    /* renamed from: a  reason: collision with root package name */
    public final K f846a;

    /* renamed from: b  reason: collision with root package name */
    public final Resources f847b;

    public T(Resources resources, K k2) {
        this.f847b = resources;
        this.f846a = k2;
    }

    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        Integer num = (Integer) obj;
        return true;
    }

    public final J b(Object obj, int i2, int i3, k kVar) {
        Uri uri;
        Integer num = (Integer) obj;
        Resources resources = this.f847b;
        try {
            uri = Uri.parse("android.resource://" + resources.getResourcePackageName(num.intValue()) + '/' + resources.getResourceTypeName(num.intValue()) + '/' + resources.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e2) {
            if (Log.isLoggable("ResourceLoader", 5)) {
                Log.w("ResourceLoader", "Received invalid resource id: " + num, e2);
            }
            uri = null;
        }
        if (uri == null) {
            return null;
        }
        return this.f846a.b(uri, i2, i3, kVar);
    }

    public static final class a implements L {

        /* renamed from: a  reason: collision with root package name */
        public final Resources f848a;

        public a(Resources resources) {
            this.f848a = resources;
        }

        public final K b(S s2) {
            return new T(this.f848a, s2.c(Uri.class, AssetFileDescriptor.class));
        }

        public void teardown() {
        }
    }

    public static class b implements L {

        /* renamed from: a  reason: collision with root package name */
        public final Resources f849a;

        public b(Resources resources) {
            this.f849a = resources;
        }

        public final K b(S s2) {
            return new T(this.f849a, s2.c(Uri.class, InputStream.class));
        }

        public void teardown() {
        }
    }

    public static class c implements L {

        /* renamed from: a  reason: collision with root package name */
        public final Resources f850a;

        public c(Resources resources) {
            this.f850a = resources;
        }

        public final K b(S s2) {
            return new T(this.f850a, Y.f855a);
        }

        public void teardown() {
        }
    }
}
