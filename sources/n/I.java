package n;

import B0.g;
import L.f;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import d0.C0386a;
import d0.C0389d;
import d0.h;
import f.C0412a;

public class I {

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f5974d = {16843067, 16843068};

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5975a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final View f5976b;

    /* renamed from: c  reason: collision with root package name */
    public Object f5977c;

    public I(AbsSeekBar absSeekBar) {
        this.f5976b = absSeekBar;
    }

    public KeyListener a(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((C0386a) this.f5977c).f4975a.getClass();
        if (keyListener instanceof h) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        return new h(keyListener);
    }

    /* JADX INFO: finally extract failed */
    public void b(AttributeSet attributeSet, int i2) {
        switch (this.f5975a) {
            case 0:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.f5976b;
                A1 e2 = A1.e(absSeekBar.getContext(), attributeSet, f5974d, i2, 0);
                Drawable c3 = e2.c(0);
                if (c3 != null) {
                    if (c3 instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) c3;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i3 = 0; i3 < numberOfFrames; i3++) {
                            Drawable d3 = d(animationDrawable.getFrame(i3), true);
                            d3.setLevel(10000);
                            animationDrawable2.addFrame(d3, animationDrawable.getDuration(i3));
                        }
                        animationDrawable2.setLevel(10000);
                        c3 = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(c3);
                }
                Drawable c4 = e2.c(1);
                if (c4 != null) {
                    absSeekBar.setProgressDrawable(d(c4, false));
                }
                e2.recycle();
                return;
            default:
                TypedArray obtainStyledAttributes = ((EditText) this.f5976b).getContext().obtainStyledAttributes(attributeSet, C0412a.f5162i, i2, 0);
                try {
                    boolean z2 = true;
                    if (obtainStyledAttributes.hasValue(14)) {
                        z2 = obtainStyledAttributes.getBoolean(14, true);
                    }
                    obtainStyledAttributes.recycle();
                    ((C0386a) this.f5977c).setEnabled(z2);
                    return;
                } catch (Throwable th) {
                    obtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    public C0389d c(InputConnection inputConnection, EditorInfo editorInfo) {
        C0386a aVar = (C0386a) this.f5977c;
        if (inputConnection == null) {
            aVar.getClass();
            inputConnection = null;
        } else {
            g gVar = aVar.f4975a;
            gVar.getClass();
            if (!(inputConnection instanceof C0389d)) {
                inputConnection = new C0389d((EditText) gVar.f262b, inputConnection, editorInfo);
            }
        }
        return (C0389d) inputConnection;
    }

    public Drawable d(Drawable drawable, boolean z2) {
        boolean z3;
        if (drawable instanceof f) {
            L.g gVar = (L.g) ((f) drawable);
            Drawable drawable2 = gVar.f1243f;
            if (drawable2 != null) {
                gVar.setWrappedDrawable(d(drawable2, z2));
                return drawable;
            }
        } else if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            Drawable[] drawableArr = new Drawable[numberOfLayers];
            for (int i2 = 0; i2 < numberOfLayers; i2++) {
                int id = layerDrawable.getId(i2);
                Drawable drawable3 = layerDrawable.getDrawable(i2);
                if (id == 16908301 || id == 16908303) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                drawableArr[i2] = d(drawable3, z3);
            }
            LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
            for (int i3 = 0; i3 < numberOfLayers; i3++) {
                layerDrawable2.setId(i3, layerDrawable.getId(i3));
                if (Build.VERSION.SDK_INT >= 23) {
                    H.transferLayerProperties(layerDrawable, layerDrawable2, i3);
                }
            }
            return layerDrawable2;
        } else if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (((Bitmap) this.f5977c) == null) {
                this.f5977c = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, (RectF) null, (float[]) null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            if (z2) {
                return new ClipDrawable(shapeDrawable, 3, 1);
            }
            return shapeDrawable;
        }
        return drawable;
    }

    public I(EditText editText) {
        this.f5976b = editText;
        this.f5977c = new C0386a(editText, false);
    }
}
