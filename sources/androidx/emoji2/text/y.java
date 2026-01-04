package androidx.emoji2.text;

import P.h;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;

public class y extends C0245j {

    /* renamed from: d  reason: collision with root package name */
    public static final a f3040d = new a();

    public static class a {
        public void registerObserver(Context context, Uri uri, ContentObserver contentObserver) {
            context.getContentResolver().registerContentObserver(uri, false, contentObserver);
        }

        public void unregisterObserver(Context context, ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    public static abstract class b {
        public abstract long a();
    }

    public y(Context context, h hVar) {
        super(new B(context, hVar, f3040d));
    }

    public y(Context context, h hVar, a aVar) {
        super(new B(context, hVar, aVar));
    }
}
