package r0;

import I.c;
import android.animation.TypeEvaluator;

public class j implements TypeEvaluator {

    /* renamed from: a  reason: collision with root package name */
    public static final j f6753a = new j();

    public final Object evaluate(float f2, Object obj, Object obj2) {
        int intValue = ((Integer) obj).intValue();
        float f3 = ((float) ((intValue >> 24) & 255)) / 255.0f;
        int intValue2 = ((Integer) obj2).intValue();
        float pow = (float) Math.pow((double) (((float) ((intValue >> 16) & 255)) / 255.0f), 2.2d);
        float pow2 = (float) Math.pow((double) (((float) ((intValue >> 8) & 255)) / 255.0f), 2.2d);
        float pow3 = (float) Math.pow((double) (((float) (intValue & 255)) / 255.0f), 2.2d);
        float pow4 = (float) Math.pow((double) (((float) ((intValue2 >> 16) & 255)) / 255.0f), 2.2d);
        float g2 = c.g(((float) ((intValue2 >> 24) & 255)) / 255.0f, f3, f2, f3);
        float g3 = c.g(pow4, pow, f2, pow);
        float g4 = c.g((float) Math.pow((double) (((float) ((intValue2 >> 8) & 255)) / 255.0f), 2.2d), pow2, f2, pow2);
        float g5 = c.g((float) Math.pow((double) (((float) (intValue2 & 255)) / 255.0f), 2.2d), pow3, f2, pow3);
        int round = Math.round(((float) Math.pow((double) g3, 0.45454545454545453d)) * 255.0f) << 16;
        return Integer.valueOf(Math.round(((float) Math.pow((double) g5, 0.45454545454545453d)) * 255.0f) | round | (Math.round(g2 * 255.0f) << 24) | (Math.round(((float) Math.pow((double) g4, 0.45454545454545453d)) * 255.0f) << 8));
    }
}
