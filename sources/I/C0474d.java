package i;

import android.animation.ObjectAnimator;
import android.graphics.drawable.AnimationDrawable;

/* renamed from: i.d  reason: case insensitive filesystem */
public final class C0474d extends C0476f {

    /* renamed from: a  reason: collision with root package name */
    public final ObjectAnimator f5487a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f5488b;

    /* JADX WARNING: type inference failed for: r4v0, types: [i.e, android.animation.TimeInterpolator, java.lang.Object] */
    public C0474d(AnimationDrawable animationDrawable, boolean z2, boolean z3) {
        int i2;
        int i3;
        int i4;
        int numberOfFrames = animationDrawable.getNumberOfFrames();
        if (z2) {
            i2 = numberOfFrames - 1;
        } else {
            i2 = 0;
        }
        if (z2) {
            i3 = 0;
        } else {
            i3 = numberOfFrames - 1;
        }
        ? obj = new Object();
        int numberOfFrames2 = animationDrawable.getNumberOfFrames();
        obj.f5490b = numberOfFrames2;
        int[] iArr = obj.f5489a;
        if (iArr == null || iArr.length < numberOfFrames2) {
            obj.f5489a = new int[numberOfFrames2];
        }
        int[] iArr2 = obj.f5489a;
        int i5 = 0;
        for (int i6 = 0; i6 < numberOfFrames2; i6++) {
            if (z2) {
                i4 = (numberOfFrames2 - i6) - 1;
            } else {
                i4 = i6;
            }
            int duration = animationDrawable.getDuration(i4);
            iArr2[i6] = duration;
            i5 += duration;
        }
        obj.f5491c = i5;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", new int[]{i2, i3});
        ofInt.setAutoCancel(true);
        ofInt.setDuration((long) obj.f5491c);
        ofInt.setInterpolator(obj);
        this.f5488b = z3;
        this.f5487a = ofInt;
    }

    public final boolean a() {
        return this.f5488b;
    }

    public void reverse() {
        this.f5487a.reverse();
    }

    public void start() {
        this.f5487a.start();
    }

    public void stop() {
        this.f5487a.cancel();
    }
}
