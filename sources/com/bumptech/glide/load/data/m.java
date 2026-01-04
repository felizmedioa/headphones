package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.FileNotFoundException;

public class m extends p {
    public m(ContentResolver contentResolver, Uri uri) {
        super(contentResolver, uri);
    }

    public final Class a() {
        return ParcelFileDescriptor.class;
    }

    public final void c(Object obj) {
        ((ParcelFileDescriptor) obj).close();
    }

    public final Object d(ContentResolver contentResolver, Uri uri) {
        AssetFileDescriptor openAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
        if (openAssetFileDescriptor != null) {
            return openAssetFileDescriptor.getParcelFileDescriptor();
        }
        throw new FileNotFoundException("FileDescriptor is null for: " + uri);
    }
}
