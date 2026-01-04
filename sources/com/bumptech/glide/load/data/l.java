package com.bumptech.glide.load.data;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;

public class l extends b {
    public l(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    public final Class a() {
        return AssetFileDescriptor.class;
    }

    public final void c(Object obj) {
        ((AssetFileDescriptor) obj).close();
    }

    public final Object d(AssetManager assetManager, String str) {
        return assetManager.openFd(str);
    }
}
