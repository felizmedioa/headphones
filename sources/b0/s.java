package B0;

import U0.c;
import com.bumptech.glide.b;
import com.bumptech.glide.manager.o;
import com.bumptech.glide.manager.q;
import i0.C0483b;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import z0.C0830H;

public class s implements c, C0483b, b, q, o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f283a;

    public /* synthetic */ s(int i2) {
        this.f283a = i2;
    }

    public boolean a(CharSequence charSequence) {
        return false;
    }

    public Object j() {
        switch (this.f283a) {
            case 0:
                try {
                    return new t(MessageDigest.getInstance("SHA-256"));
                } catch (NoSuchAlgorithmException e2) {
                    throw new RuntimeException(e2);
                }
            case 6:
                return new ArrayList();
            default:
                return new C0830H();
        }
    }

    public Set k() {
        return Collections.EMPTY_SET;
    }
}
