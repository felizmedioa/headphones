package H;

import android.content.Intent;
import android.os.Bundle;
import g.C0438l;
import java.util.ArrayList;
import java.util.Iterator;

public final class P implements Iterable {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f997a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public final C0438l f998b;

    public P(C0438l lVar) {
        this.f998b = lVar;
    }

    public final Iterator iterator() {
        return this.f997a.iterator();
    }

    public void startActivities() {
        startActivities((Bundle) null);
    }

    public void startActivities(Bundle bundle) {
        ArrayList arrayList = this.f997a;
        if (!arrayList.isEmpty()) {
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            this.f998b.startActivities(intentArr, bundle);
            return;
        }
        throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
    }
}
