package E0;

import S0.d;
import android.content.ContentResolver;
import android.net.Uri;
import com.bumptech.glide.load.data.e;
import com.bumptech.glide.load.data.m;
import com.bumptech.glide.load.data.r;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import x0.k;

public class a0 implements K {

    /* renamed from: b  reason: collision with root package name */
    public static final Set f858b = Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{"file", "content", "android.resource"})));

    /* renamed from: a  reason: collision with root package name */
    public final b0 f859a;

    public a0(b0 b0Var) {
        this.f859a = b0Var;
    }

    public final boolean a(Object obj) {
        return f858b.contains(((Uri) obj).getScheme());
    }

    public final J b(Object obj, int i2, int i3, k kVar) {
        Uri uri = (Uri) obj;
        return new J(new d(uri), this.f859a.a(uri));
    }

    public static final class a implements L, b0 {

        /* renamed from: a  reason: collision with root package name */
        public final ContentResolver f860a;

        public a(ContentResolver contentResolver) {
            this.f860a = contentResolver;
        }

        public final e a(Uri uri) {
            return new com.bumptech.glide.load.data.a(this.f860a, uri);
        }

        public final K b(S s2) {
            return new a0(this);
        }

        public void teardown() {
        }
    }

    public static class b implements L, b0 {

        /* renamed from: a  reason: collision with root package name */
        public final ContentResolver f861a;

        public b(ContentResolver contentResolver) {
            this.f861a = contentResolver;
        }

        public final e a(Uri uri) {
            return new m(this.f861a, uri);
        }

        public final K b(S s2) {
            return new a0(this);
        }

        public void teardown() {
        }
    }

    public static class c implements L, b0 {

        /* renamed from: a  reason: collision with root package name */
        public final ContentResolver f862a;

        public c(ContentResolver contentResolver) {
            this.f862a = contentResolver;
        }

        public final e a(Uri uri) {
            return new r(this.f862a, uri);
        }

        public final K b(S s2) {
            return new a0(this);
        }

        public void teardown() {
        }
    }
}
