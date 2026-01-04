package E0;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.i;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.e;
import java.io.File;
import java.io.FileNotFoundException;
import x0.C0783a;

public final class F implements e {

    /* renamed from: c  reason: collision with root package name */
    public static final String[] f815c = {"_data"};

    /* renamed from: a  reason: collision with root package name */
    public final Context f816a;

    /* renamed from: b  reason: collision with root package name */
    public final Uri f817b;

    public F(Context context, Uri uri) {
        this.f816a = context;
        this.f817b = uri;
    }

    public final Class a() {
        return File.class;
    }

    public final C0783a b() {
        return C0783a.f7579a;
    }

    public void loadData(i iVar, d dVar) {
        Cursor query = this.f816a.getContentResolver().query(this.f817b, f815c, (String) null, (String[]) null, (String) null);
        String str = null;
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    str = query.getString(query.getColumnIndexOrThrow("_data"));
                }
                query.close();
            } catch (Throwable th) {
                Throwable th2 = th;
                query.close();
                throw th2;
            }
        }
        if (TextUtils.isEmpty(str)) {
            dVar.onLoadFailed(new FileNotFoundException("Failed to find file path for: " + this.f817b));
            return;
        }
        dVar.onDataReady(new File(str));
    }

    public void cancel() {
    }

    public void cleanup() {
    }
}
