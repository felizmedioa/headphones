package z0;

import com.bumptech.glide.load.data.e;
import x0.C0783a;
import x0.C0789g;

/* renamed from: z0.h  reason: case insensitive filesystem */
public interface C0840h {
    void onDataFetcherFailed(C0789g gVar, Exception exc, e eVar, C0783a aVar);

    void onDataFetcherReady(C0789g gVar, Object obj, e eVar, C0783a aVar, C0789g gVar2);

    void reschedule();
}
