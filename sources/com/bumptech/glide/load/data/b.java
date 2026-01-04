package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import com.bumptech.glide.i;
import java.io.IOException;
import x0.C0783a;

public abstract class b implements e {

    /* renamed from: a  reason: collision with root package name */
    public final String f4205a;

    /* renamed from: b  reason: collision with root package name */
    public final AssetManager f4206b;

    /* renamed from: c  reason: collision with root package name */
    public Object f4207c;

    public b(AssetManager assetManager, String str) {
        this.f4206b = assetManager;
        this.f4205a = str;
    }

    public final C0783a b() {
        return C0783a.f7579a;
    }

    public abstract void c(Object obj);

    public void cancel() {
    }

    public void cleanup() {
        Object obj = this.f4207c;
        if (obj != null) {
            try {
                c(obj);
            } catch (IOException unused) {
            }
        }
    }

    public abstract Object d(AssetManager assetManager, String str);

    public void loadData(i iVar, d dVar) {
        try {
            Object d3 = d(this.f4206b, this.f4205a);
            this.f4207c = d3;
            dVar.onDataReady(d3);
        } catch (IOException e2) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e2);
            }
            dVar.onLoadFailed(e2);
        }
    }
}
