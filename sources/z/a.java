package Z;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;

public final class a extends ContentObserver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f2026a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(c cVar) {
        super(new Handler());
        this.f2026a = cVar;
    }

    public final boolean deliverSelfNotifications() {
        return true;
    }

    public void onChange(boolean z2) {
        Cursor cursor;
        c cVar = this.f2026a;
        if (cVar.f2029b && (cursor = cVar.f2030c) != null && !cursor.isClosed()) {
            cVar.f2028a = cVar.f2030c.requery();
        }
    }
}
