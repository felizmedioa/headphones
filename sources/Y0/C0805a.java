package y0;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;

/* renamed from: y0.a  reason: case insensitive filesystem */
public final class C0805a implements C0807c {

    /* renamed from: c  reason: collision with root package name */
    public static final String[] f7640c = {"_data"};

    /* renamed from: d  reason: collision with root package name */
    public static final String[] f7641d = {"_data"};

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7642a;

    /* renamed from: b  reason: collision with root package name */
    public final ContentResolver f7643b;

    public /* synthetic */ C0805a(ContentResolver contentResolver, int i2) {
        this.f7642a = i2;
        this.f7643b = contentResolver;
    }

    public final Cursor a(Uri uri) {
        switch (this.f7642a) {
            case 0:
                String lastPathSegment = uri.getLastPathSegment();
                return this.f7643b.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f7640c, "kind = 1 AND image_id = ?", new String[]{lastPathSegment}, (String) null);
            default:
                String lastPathSegment2 = uri.getLastPathSegment();
                return this.f7643b.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f7641d, "kind = 1 AND video_id = ?", new String[]{lastPathSegment2}, (String) null);
        }
    }
}
