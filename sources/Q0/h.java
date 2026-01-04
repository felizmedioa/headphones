package Q0;

import R0.b;
import R0.c;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

public abstract class h extends m implements b {

    /* renamed from: f  reason: collision with root package name */
    public Animatable f1483f;

    public h(ImageView imageView) {
        super(imageView);
    }

    public abstract void b(Object obj);

    public void onLoadCleared(Drawable drawable) {
        super.onLoadCleared(drawable);
        Animatable animatable = this.f1483f;
        if (animatable != null) {
            animatable.stop();
        }
        b((Object) null);
        this.f1483f = null;
        setDrawable(drawable);
    }

    public void onLoadFailed(Drawable drawable) {
        super.onLoadFailed(drawable);
        b((Object) null);
        this.f1483f = null;
        setDrawable(drawable);
    }

    public void onLoadStarted(Drawable drawable) {
        super.onLoadStarted(drawable);
        b((Object) null);
        this.f1483f = null;
        setDrawable(drawable);
    }

    public void onResourceReady(Object obj, c cVar) {
        b(obj);
        if (obj instanceof Animatable) {
            Animatable animatable = (Animatable) obj;
            this.f1483f = animatable;
            animatable.start();
            return;
        }
        this.f1483f = null;
    }

    public void onStart() {
        Animatable animatable = this.f1483f;
        if (animatable != null) {
            animatable.start();
        }
    }

    public void onStop() {
        Animatable animatable = this.f1483f;
        if (animatable != null) {
            animatable.stop();
        }
    }

    public void setDrawable(Drawable drawable) {
        ((ImageView) this.f1491b).setImageDrawable(drawable);
    }

    @Deprecated
    public h(ImageView imageView, boolean z2) {
        super(imageView, z2);
    }
}
