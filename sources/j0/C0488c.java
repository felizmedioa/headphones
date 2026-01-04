package j0;

import Q1.l;
import R.b;
import android.os.Looper;
import android.util.Log;
import androidx.lifecycle.C0308x;
import androidx.lifecycle.X;
import androidx.lifecycle.Y;
import androidx.lifecycle.a0;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import s.C0710m;

/* renamed from: j0.c  reason: case insensitive filesystem */
public final class C0488c extends C0486a {

    /* renamed from: c  reason: collision with root package name */
    public static boolean f5573c = false;

    /* renamed from: a  reason: collision with root package name */
    public final C0308x f5574a;

    /* renamed from: b  reason: collision with root package name */
    public final C0487b f5575b;

    public C0488c(C0308x xVar, a0 a0Var) {
        this.f5574a = xVar;
        X x2 = new X(a0Var, (Y) C0487b.f5571e);
        Class<C0487b> cls = C0487b.class;
        l.checkNotNullParameter(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            this.f5575b = (C0487b) x2.a(cls, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName));
            return;
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public void destroyLoader(int i2) {
        C0487b bVar = this.f5575b;
        bVar.getClass();
        if (Looper.getMainLooper() == Looper.myLooper()) {
            if (f5573c) {
                Log.v("LoaderManager", "destroyLoader in " + this + " of " + i2);
            }
            if (bVar.f5572d.c(i2, (Integer) null) != null) {
                throw new ClassCastException();
            }
            return;
        }
        throw new IllegalStateException("destroyLoader must be called on the main thread");
    }

    @Deprecated
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f5575b.dump(str, fileDescriptor, printWriter, strArr);
    }

    public void markForRedelivery() {
        C0710m mVar = this.f5575b.f5572d;
        if (mVar.e() > 0) {
            mVar.f(0).getClass();
            throw new ClassCastException();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        b.buildShortClassTag(this.f5574a, sb);
        sb.append("}}");
        return sb.toString();
    }
}
