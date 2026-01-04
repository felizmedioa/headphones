package q0;

import android.os.Build;
import android.view.ViewGroup;

/* renamed from: q0.y  reason: case insensitive filesystem */
public abstract class C0673y {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f6684a = {16843073, 16843160, 16843746, 16843855};

    /* renamed from: b  reason: collision with root package name */
    public static final int[] f6685b = {16843983};

    /* renamed from: c  reason: collision with root package name */
    public static final int[] f6686c = {16843900};

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f6687d = {16843745};

    /* renamed from: e  reason: collision with root package name */
    public static final int[] f6688e = {16843744};

    /* renamed from: f  reason: collision with root package name */
    public static boolean f6689f = true;

    public static void a(ViewGroup viewGroup, boolean z2) {
        if (Build.VERSION.SDK_INT >= 29) {
            T.b(viewGroup, z2);
        } else if (f6689f) {
            try {
                T.b(viewGroup, z2);
            } catch (NoSuchMethodError unused) {
                f6689f = false;
            }
        }
    }
}
