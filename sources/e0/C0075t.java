package E0;

import J0.e;
import R.d;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import x0.C0789g;
import x0.k;

/* renamed from: E0.t  reason: case insensitive filesystem */
public final class C0075t implements K {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f886a = 2;

    /* renamed from: b  reason: collision with root package name */
    public final Object f887b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f888c;

    public C0075t(ArrayList arrayList, d dVar) {
        this.f887b = arrayList;
        this.f888c = dVar;
    }

    public final boolean a(Object obj) {
        switch (this.f886a) {
            case 0:
                Integer num = (Integer) obj;
                return true;
            case 1:
                Iterator it = ((ArrayList) this.f887b).iterator();
                while (it.hasNext()) {
                    if (((K) it.next()).a(obj)) {
                        return true;
                    }
                }
                return false;
            default:
                Uri uri = (Uri) obj;
                if (!"android.resource".equals(uri.getScheme()) || !((Context) this.f887b).getPackageName().equals(uri.getAuthority())) {
                    return false;
                }
                return true;
        }
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [E0.s, java.lang.Object] */
    public final J b(Object obj, int i2, int i3, k kVar) {
        Resources resources;
        J b3;
        switch (this.f886a) {
            case 0:
                Integer num = (Integer) obj;
                Resources.Theme theme = (Resources.Theme) kVar.b(e.f1180b);
                if (theme != null) {
                    resources = theme.getResources();
                } else {
                    resources = ((Context) this.f887b).getResources();
                }
                return new J(new S0.d(num), new r(theme, resources, this.f888c, num.intValue()));
            case 1:
                ArrayList arrayList = (ArrayList) this.f887b;
                int size = arrayList.size();
                ArrayList arrayList2 = new ArrayList(size);
                C0789g gVar = null;
                for (int i4 = 0; i4 < size; i4++) {
                    K k2 = (K) arrayList.get(i4);
                    if (k2.a(obj) && (b3 = k2.b(obj, i2, i3, kVar)) != null) {
                        arrayList2.add(b3.f825c);
                        gVar = b3.f823a;
                    }
                }
                if (arrayList2.isEmpty() || gVar == null) {
                    return null;
                }
                return new J(gVar, new P(arrayList2, (d) this.f888c));
            default:
                Uri uri = (Uri) obj;
                List<String> pathSegments = uri.getPathSegments();
                int size2 = pathSegments.size();
                K k3 = (K) this.f888c;
                if (size2 == 1) {
                    try {
                        int parseInt = Integer.parseInt(uri.getPathSegments().get(0));
                        if (parseInt != 0) {
                            return k3.b(Integer.valueOf(parseInt), i2, i3, kVar);
                        }
                        if (!Log.isLoggable("ResourceUriLoader", 5)) {
                            return null;
                        }
                        Log.w("ResourceUriLoader", "Failed to parse a valid non-0 resource id from: " + uri);
                        return null;
                    } catch (NumberFormatException e2) {
                        if (!Log.isLoggable("ResourceUriLoader", 5)) {
                            return null;
                        }
                        Log.w("ResourceUriLoader", "Failed to parse resource id from: " + uri, e2);
                        return null;
                    }
                } else if (pathSegments.size() == 2) {
                    List<String> pathSegments2 = uri.getPathSegments();
                    String str = pathSegments2.get(1);
                    Context context = (Context) this.f887b;
                    int identifier = context.getResources().getIdentifier(str, pathSegments2.get(0), context.getPackageName());
                    if (identifier != 0) {
                        return k3.b(Integer.valueOf(identifier), i2, i3, kVar);
                    }
                    if (!Log.isLoggable("ResourceUriLoader", 5)) {
                        return null;
                    }
                    Log.w("ResourceUriLoader", "Failed to find resource id for: " + uri);
                    return null;
                } else if (!Log.isLoggable("ResourceUriLoader", 5)) {
                    return null;
                } else {
                    Log.w("ResourceUriLoader", "Failed to parse resource uri: " + uri);
                    return null;
                }
        }
    }

    public String toString() {
        switch (this.f886a) {
            case 1:
                return "MultiModelLoader{modelLoaders=" + Arrays.toString(((ArrayList) this.f887b).toArray()) + '}';
            default:
                return super.toString();
        }
    }

    public C0075t(Context context, C0074s sVar) {
        this.f887b = context.getApplicationContext();
        this.f888c = sVar;
    }

    public C0075t(Context context, K k2) {
        this.f887b = context.getApplicationContext();
        this.f888c = k2;
    }
}
