package c;

import Q1.g;
import Q1.l;
import Y.s;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: c.j  reason: case insensitive filesystem */
public final class C0358j implements Parcelable {
    public static final Parcelable.Creator<C0358j> CREATOR = new s(7);

    /* renamed from: a  reason: collision with root package name */
    public final IntentSender f4050a;

    /* renamed from: b  reason: collision with root package name */
    public final Intent f4051b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4052c;

    /* renamed from: d  reason: collision with root package name */
    public final int f4053d;

    /* renamed from: c.j$a */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final IntentSender f4054a;

        /* renamed from: b  reason: collision with root package name */
        public Intent f4055b;

        /* renamed from: c  reason: collision with root package name */
        public int f4056c;

        /* renamed from: d  reason: collision with root package name */
        public int f4057d;

        public a(IntentSender intentSender) {
            l.checkNotNullParameter(intentSender, "intentSender");
            this.f4054a = intentSender;
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public a(android.app.PendingIntent r2) {
            /*
                r1 = this;
                java.lang.String r0 = "pendingIntent"
                Q1.l.checkNotNullParameter(r2, r0)
                android.content.IntentSender r2 = r2.getIntentSender()
                java.lang.String r0 = "pendingIntent.intentSender"
                Q1.l.checkNotNullExpressionValue(r2, r0)
                r1.<init>((android.content.IntentSender) r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: c.C0358j.a.<init>(android.app.PendingIntent):void");
        }
    }

    static {
        new b((g) null);
    }

    public C0358j(IntentSender intentSender, Intent intent, int i2, int i3) {
        l.checkNotNullParameter(intentSender, "intentSender");
        this.f4050a = intentSender;
        this.f4051b = intent;
        this.f4052c = i2;
        this.f4053d = i3;
    }

    public final int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i2) {
        l.checkNotNullParameter(parcel, "dest");
        parcel.writeParcelable(this.f4050a, i2);
        parcel.writeParcelable(this.f4051b, i2);
        parcel.writeInt(this.f4052c);
        parcel.writeInt(this.f4053d);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0358j(IntentSender intentSender, Intent intent, int i2, int i3, int i4, g gVar) {
        this(intentSender, (i4 & 2) != 0 ? null : intent, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0358j(android.os.Parcel r4) {
        /*
            r3 = this;
            java.lang.String r0 = "parcel"
            Q1.l.checkNotNullParameter(r4, r0)
            java.lang.Class<android.content.IntentSender> r0 = android.content.IntentSender.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            android.os.Parcelable r0 = r4.readParcelable(r0)
            Q1.l.checkNotNull(r0)
            android.content.IntentSender r0 = (android.content.IntentSender) r0
            java.lang.Class<android.content.Intent> r1 = android.content.Intent.class
            java.lang.ClassLoader r1 = r1.getClassLoader()
            android.os.Parcelable r1 = r4.readParcelable(r1)
            android.content.Intent r1 = (android.content.Intent) r1
            int r2 = r4.readInt()
            int r4 = r4.readInt()
            r3.<init>(r0, r1, r2, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c.C0358j.<init>(android.os.Parcel):void");
    }

    /* renamed from: c.j$b */
    public static final class b {
        public b(g gVar) {
        }

        public static /* synthetic */ void getCREATOR$annotations() {
        }
    }
}
