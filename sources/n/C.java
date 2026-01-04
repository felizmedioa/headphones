package n;

import S.C0126c0;
import Y.H;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.syrstore.buds3prosamsung.R;

public class C extends ImageButton implements C0126c0, H {

    /* renamed from: a  reason: collision with root package name */
    public final C0582t f5941a;

    /* renamed from: b  reason: collision with root package name */
    public final D f5942b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f5943c;

    public C(Context context) {
        this(context, (AttributeSet) null);
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0582t tVar = this.f5941a;
        if (tVar != null) {
            tVar.a();
        }
        D d3 = this.f5942b;
        if (d3 != null) {
            d3.a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0582t tVar = this.f5941a;
        if (tVar != null) {
            return tVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0582t tVar = this.f5941a;
        if (tVar != null) {
            return tVar.c();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        y1 y1Var;
        D d3 = this.f5942b;
        if (d3 == null || (y1Var = d3.f5946b) == null) {
            return null;
        }
        return y1Var.f6264a;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        y1 y1Var;
        D d3 = this.f5942b;
        if (d3 == null || (y1Var = d3.f5946b) == null) {
            return null;
        }
        return y1Var.f6265b;
    }

    public final boolean hasOverlappingRendering() {
        if ((this.f5942b.f5945a.getBackground() instanceof RippleDrawable) || !super.hasOverlappingRendering()) {
            return false;
        }
        return true;
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0582t tVar = this.f5941a;
        if (tVar != null) {
            tVar.e();
        }
    }

    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        C0582t tVar = this.f5941a;
        if (tVar != null) {
            tVar.f(i2);
        }
    }

    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        D d3 = this.f5942b;
        if (d3 != null) {
            d3.a();
        }
    }

    public void setImageDrawable(Drawable drawable) {
        D d3 = this.f5942b;
        if (!(d3 == null || drawable == null || this.f5943c)) {
            d3.f5948d = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (d3 != null) {
            d3.a();
            if (!this.f5943c) {
                ImageView imageView = d3.f5945a;
                if (imageView.getDrawable() != null) {
                    imageView.getDrawable().setLevel(d3.f5948d);
                }
            }
        }
    }

    public void setImageLevel(int i2) {
        super.setImageLevel(i2);
        this.f5943c = true;
    }

    public void setImageResource(int i2) {
        this.f5942b.setImageResource(i2);
    }

    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        D d3 = this.f5942b;
        if (d3 != null) {
            d3.a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0582t tVar = this.f5941a;
        if (tVar != null) {
            tVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0582t tVar = this.f5941a;
        if (tVar != null) {
            tVar.i(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        D d3 = this.f5942b;
        if (d3 != null) {
            if (d3.f5946b == null) {
                d3.f5946b = new y1();
            }
            y1 y1Var = d3.f5946b;
            y1Var.f6264a = colorStateList;
            y1Var.f6267d = true;
            d3.a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        D d3 = this.f5942b;
        if (d3 != null) {
            if (d3.f5946b == null) {
                d3.f5946b = new y1();
            }
            y1 y1Var = d3.f5946b;
            y1Var.f6265b = mode;
            y1Var.f6266c = true;
            d3.a();
        }
    }

    public C(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.imageButtonStyle);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        x1.a(context);
        this.f5943c = false;
        w1.checkAppCompatTheme(this, getContext());
        C0582t tVar = new C0582t(this);
        this.f5941a = tVar;
        tVar.d(attributeSet, i2);
        D d3 = new D(this);
        this.f5942b = d3;
        d3.loadFromAttributes(attributeSet, i2);
    }
}
