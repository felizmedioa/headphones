package W0;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.Property;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import s.C0709l;

public class h {

    /* renamed from: a  reason: collision with root package name */
    public final C0709l f1815a = new C0709l();

    /* renamed from: b  reason: collision with root package name */
    public final C0709l f1816b = new C0709l();

    public static h a(Context context, TypedArray typedArray, int i2) {
        int resourceId;
        if (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0) {
            return null;
        }
        return b(context, resourceId);
    }

    public static h b(Context context, int i2) {
        try {
            Animator loadAnimator = AnimatorInflater.loadAnimator(context, i2);
            if (loadAnimator instanceof AnimatorSet) {
                return c(((AnimatorSet) loadAnimator).getChildAnimations());
            }
            if (loadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(loadAnimator);
            return c(arrayList);
        } catch (Exception e2) {
            Log.w("MotionSpec", "Can't load animation resource ID #0x" + Integer.toHexString(i2), e2);
            return null;
        }
    }

    public static h c(ArrayList arrayList) {
        h hVar = new h();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Animator animator = (Animator) arrayList.get(i2);
            if (animator instanceof ObjectAnimator) {
                ObjectAnimator objectAnimator = (ObjectAnimator) animator;
                hVar.setPropertyValues(objectAnimator.getPropertyName(), objectAnimator.getValues());
                String propertyName = objectAnimator.getPropertyName();
                long startDelay = objectAnimator.getStartDelay();
                long duration = objectAnimator.getDuration();
                TimeInterpolator interpolator = objectAnimator.getInterpolator();
                if ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) {
                    interpolator = a.f1804b;
                } else if (interpolator instanceof AccelerateInterpolator) {
                    interpolator = a.f1805c;
                } else if (interpolator instanceof DecelerateInterpolator) {
                    interpolator = a.f1806d;
                }
                i iVar = new i(startDelay, duration, interpolator);
                iVar.f1820d = objectAnimator.getRepeatCount();
                iVar.f1821e = objectAnimator.getRepeatMode();
                hVar.setTiming(propertyName, iVar);
                i2++;
            } else {
                throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
            }
        }
        return hVar;
    }

    public final ObjectAnimator d(String str, Object obj, Property property) {
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(obj, e(str));
        ofPropertyValuesHolder.setProperty(property);
        f(str).apply(ofPropertyValuesHolder);
        return ofPropertyValuesHolder;
    }

    public final PropertyValuesHolder[] e(String str) {
        if (g(str)) {
            PropertyValuesHolder[] propertyValuesHolderArr = (PropertyValuesHolder[]) this.f1816b.getOrDefault(str, (Object) null);
            PropertyValuesHolder[] propertyValuesHolderArr2 = new PropertyValuesHolder[propertyValuesHolderArr.length];
            for (int i2 = 0; i2 < propertyValuesHolderArr.length; i2++) {
                propertyValuesHolderArr2[i2] = propertyValuesHolderArr[i2].clone();
            }
            return propertyValuesHolderArr2;
        }
        throw new IllegalArgumentException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        return this.f1815a.equals(((h) obj).f1815a);
    }

    public final i f(String str) {
        C0709l lVar = this.f1815a;
        if (lVar.getOrDefault(str, (Object) null) != null) {
            return (i) lVar.getOrDefault(str, (Object) null);
        }
        throw new IllegalArgumentException();
    }

    public final boolean g(String str) {
        if (this.f1816b.getOrDefault(str, (Object) null) != null) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1815a.hashCode();
    }

    public void setPropertyValues(String str, PropertyValuesHolder[] propertyValuesHolderArr) {
        this.f1816b.put(str, propertyValuesHolderArr);
    }

    public void setTiming(String str, i iVar) {
        this.f1815a.put(str, iVar);
    }

    public final String toString() {
        return "\n" + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f1815a + "}\n";
    }
}
