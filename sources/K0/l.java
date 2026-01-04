package k0;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Objects;

public final class l {

    /* renamed from: a  reason: collision with root package name */
    public final int f5612a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5613b;

    /* renamed from: c  reason: collision with root package name */
    public final long f5614c;

    /* renamed from: d  reason: collision with root package name */
    public final long f5615d;

    public l(int i2, int i3, long j2, long j3) {
        this.f5612a = i2;
        this.f5613b = i3;
        this.f5614c = j2;
        this.f5615d = j3;
    }

    public static l a(File file) {
        Throwable th;
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            l lVar = new l(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return lVar;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    public final void b(File file) {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f5612a);
            dataOutputStream.writeInt(this.f5613b);
            dataOutputStream.writeLong(this.f5614c);
            dataOutputStream.writeLong(this.f5615d);
            dataOutputStream.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof l)) {
            l lVar = (l) obj;
            if (this.f5613b == lVar.f5613b && this.f5614c == lVar.f5614c && this.f5612a == lVar.f5612a && this.f5615d == lVar.f5615d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{Integer.valueOf(this.f5613b), Long.valueOf(this.f5614c), Integer.valueOf(this.f5612a), Long.valueOf(this.f5615d)});
    }
}
