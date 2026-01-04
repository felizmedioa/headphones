package r0;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import s.C0699b;

public class g extends Drawable.ConstantState {

    /* renamed from: a  reason: collision with root package name */
    public t f6742a;

    /* renamed from: b  reason: collision with root package name */
    public AnimatorSet f6743b;

    /* renamed from: c  reason: collision with root package name */
    public ArrayList f6744c;

    /* renamed from: d  reason: collision with root package name */
    public C0699b f6745d;

    public g(Context context, g gVar, Drawable.Callback callback, Resources resources) {
        if (gVar != null) {
            t tVar = gVar.f6742a;
            if (tVar != null) {
                Drawable.ConstantState constantState = tVar.getConstantState();
                if (resources != null) {
                    this.f6742a = (t) constantState.newDrawable(resources);
                } else {
                    this.f6742a = (t) constantState.newDrawable();
                }
                t tVar2 = this.f6742a;
                tVar2.mutate();
                this.f6742a = tVar2;
                tVar2.setCallback(callback);
                this.f6742a.setBounds(gVar.f6742a.getBounds());
                this.f6742a.f6810f = false;
            }
            ArrayList arrayList = gVar.f6744c;
            if (arrayList != null) {
                int size = arrayList.size();
                this.f6744c = new ArrayList(size);
                this.f6745d = new C0699b(size);
                for (int i2 = 0; i2 < size; i2++) {
                    Animator animator = (Animator) gVar.f6744c.get(i2);
                    Animator clone = animator.clone();
                    String str = (String) gVar.f6745d.getOrDefault(animator, (Object) null);
                    clone.setTarget(this.f6742a.f6806b.f6794b.f6792o.getOrDefault(str, (Object) null));
                    this.f6744c.add(clone);
                    this.f6745d.put(clone, str);
                }
                setupAnimatorSet();
            }
        }
    }

    public final int getChangingConfigurations() {
        return 0;
    }

    public final Drawable newDrawable() {
        throw new IllegalStateException("No constant state support for SDK < 24.");
    }

    public void setupAnimatorSet() {
        if (this.f6743b == null) {
            this.f6743b = new AnimatorSet();
        }
        this.f6743b.playTogether(this.f6744c);
    }

    public final Drawable newDrawable(Resources resources) {
        throw new IllegalStateException("No constant state support for SDK < 24.");
    }
}
