package com.bumptech.glide.load.data;

import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.io.IOException;

public final class ParcelFileDescriptorRewinder implements g {

    /* renamed from: a  reason: collision with root package name */
    public final InternalRewinder f4203a;

    public static final class InternalRewinder {

        /* renamed from: a  reason: collision with root package name */
        public final ParcelFileDescriptor f4204a;

        public InternalRewinder(ParcelFileDescriptor parcelFileDescriptor) {
            this.f4204a = parcelFileDescriptor;
        }

        public ParcelFileDescriptor rewind() {
            ParcelFileDescriptor parcelFileDescriptor = this.f4204a;
            try {
                Os.lseek(parcelFileDescriptor.getFileDescriptor(), 0, OsConstants.SEEK_SET);
                return parcelFileDescriptor;
            } catch (ErrnoException e2) {
                throw new IOException(e2);
            }
        }
    }

    public static final class a implements f {
        public final Class a() {
            return ParcelFileDescriptor.class;
        }

        public final g b(Object obj) {
            return new ParcelFileDescriptorRewinder((ParcelFileDescriptor) obj);
        }
    }

    public ParcelFileDescriptorRewinder(ParcelFileDescriptor parcelFileDescriptor) {
        this.f4203a = new InternalRewinder(parcelFileDescriptor);
    }

    public final Object a() {
        return this.f4203a.rewind();
    }

    public final ParcelFileDescriptor b() {
        return this.f4203a.rewind();
    }

    public void cleanup() {
    }
}
