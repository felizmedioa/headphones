package B0;

import android.content.Context;

public final class l extends j {
    public l(Context context) {
        this(context, "image_manager_disk_cache", 262144000);
    }

    public l(Context context, long j2) {
        this(context, "image_manager_disk_cache", j2);
    }

    public l(Context context, String str, long j2) {
        super((i) new g(2, (Object) context, (Object) str), j2);
    }
}
