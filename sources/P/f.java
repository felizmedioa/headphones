package P;

import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.RemoteException;
import android.util.Log;

public final class f implements d {

    /* renamed from: a  reason: collision with root package name */
    public final ContentProviderClient f1350a;

    public f(Context context, Uri uri) {
        this.f1350a = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public final Cursor a(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = this.f1350a;
        if (contentProviderClient == null) {
            return null;
        }
        try {
            return contentProviderClient.query(uri, strArr, "query = ?", strArr2, (String) null, (CancellationSignal) null);
        } catch (RemoteException e2) {
            Log.w("FontsProvider", "Unable to query the content provider", e2);
            return null;
        }
    }

    public void close() {
        ContentProviderClient contentProviderClient = this.f1350a;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }
}
