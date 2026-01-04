package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.i;
import java.io.FileNotFoundException;
import java.io.IOException;
import x0.C0783a;

public abstract class p implements e {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f4226a;

    /* renamed from: b  reason: collision with root package name */
    public final ContentResolver f4227b;

    /* renamed from: c  reason: collision with root package name */
    public Object f4228c;

    public p(ContentResolver contentResolver, Uri uri) {
        this.f4227b = contentResolver;
        this.f4226a = uri;
    }

    public final C0783a b() {
        return C0783a.f7579a;
    }

    public abstract void c(Object obj);

    public void cancel() {
    }

    public void cleanup() {
        Object obj = this.f4228c;
        if (obj != null) {
            try {
                c(obj);
            } catch (IOException unused) {
            }
        }
    }

    public abstract Object d(ContentResolver contentResolver, Uri uri);

    public final void loadData(i iVar, d dVar) {
        try {
            Object d3 = d(this.f4227b, this.f4226a);
            this.f4228c = d3;
            dVar.onDataReady(d3);
        } catch (FileNotFoundException e2) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e2);
            }
            dVar.onLoadFailed(e2);
        }
    }
}
