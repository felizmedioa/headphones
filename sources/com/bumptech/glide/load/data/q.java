package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import java.io.InputStream;

public class q extends b {
    public q(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    public final Class a() {
        return InputStream.class;
    }

    public final void c(Object obj) {
        ((InputStream) obj).close();
    }

    public final Object d(AssetManager assetManager, String str) {
        return assetManager.open(str);
    }
}
