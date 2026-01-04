package j0;

import androidx.fragment.app.C0273m0;
import androidx.lifecycle.V;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import s.C0710m;

/* renamed from: j0.b  reason: case insensitive filesystem */
public class C0487b extends V {

    /* renamed from: e  reason: collision with root package name */
    public static final C0273m0 f5571e = new C0273m0(1);

    /* renamed from: d  reason: collision with root package name */
    public final C0710m f5572d = new C0710m();

    public final void b() {
        C0710m mVar = this.f5572d;
        if (mVar.e() <= 0) {
            mVar.clear();
        } else {
            mVar.f(0).getClass();
            throw new ClassCastException();
        }
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        C0710m mVar = this.f5572d;
        if (mVar.e() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            if (mVar.e() > 0) {
                if (mVar.f(0) == null) {
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(mVar.d(0));
                    printWriter.print(": ");
                    throw null;
                }
                throw new ClassCastException();
            }
        }
    }
}
