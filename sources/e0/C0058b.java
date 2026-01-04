package E0;

import S0.d;
import android.content.res.AssetManager;
import android.net.Uri;
import com.bumptech.glide.load.data.e;
import com.bumptech.glide.load.data.l;
import com.bumptech.glide.load.data.q;
import x0.k;

/* renamed from: E0.b  reason: case insensitive filesystem */
public class C0058b implements K {

    /* renamed from: a  reason: collision with root package name */
    public final AssetManager f863a;

    /* renamed from: b  reason: collision with root package name */
    public final C0057a f864b;

    public C0058b(AssetManager assetManager, C0057a aVar) {
        this.f863a = assetManager;
        this.f864b = aVar;
    }

    public final boolean a(Object obj) {
        Uri uri = (Uri) obj;
        if (!"file".equals(uri.getScheme()) || uri.getPathSegments().isEmpty() || !"android_asset".equals(uri.getPathSegments().get(0))) {
            return false;
        }
        return true;
    }

    public final J b(Object obj, int i2, int i3, k kVar) {
        Uri uri = (Uri) obj;
        return new J(new d(uri), this.f864b.a(this.f863a, uri.toString().substring(22)));
    }

    /* renamed from: E0.b$a */
    public static class a implements L, C0057a {

        /* renamed from: a  reason: collision with root package name */
        public final AssetManager f865a;

        public a(AssetManager assetManager) {
            this.f865a = assetManager;
        }

        public final e a(AssetManager assetManager, String str) {
            return new l(assetManager, str);
        }

        public final K b(S s2) {
            return new C0058b(this.f865a, this);
        }

        public void teardown() {
        }
    }

    /* renamed from: E0.b$b  reason: collision with other inner class name */
    public static class C0001b implements L, C0057a {

        /* renamed from: a  reason: collision with root package name */
        public final AssetManager f866a;

        public C0001b(AssetManager assetManager) {
            this.f866a = assetManager;
        }

        public final e a(AssetManager assetManager, String str) {
            return new q(assetManager, str);
        }

        public final K b(S s2) {
            return new C0058b(this.f866a, this);
        }

        public void teardown() {
        }
    }
}
