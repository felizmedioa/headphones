package com.bumptech.glide.load;

import x0.C0787e;

public enum ImageHeaderParser$ImageType {
    GIF(true),
    JPEG(false),
    RAW(false),
    PNG_A(true),
    PNG(false),
    WEBP_A(true),
    WEBP(false),
    ANIMATED_WEBP(true),
    AVIF(true),
    ANIMATED_AVIF(true),
    UNKNOWN(false);
    

    /* renamed from: a  reason: collision with root package name */
    public final boolean f4202a;

    /* access modifiers changed from: public */
    ImageHeaderParser$ImageType(boolean z2) {
        this.f4202a = z2;
    }

    public boolean hasAlpha() {
        return this.f4202a;
    }

    public boolean isWebp() {
        int i2 = C0787e.f7589a[ordinal()];
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            return true;
        }
        return false;
    }
}
