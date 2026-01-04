package n1;

import W0.a;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.Property;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

/* renamed from: n1.b  reason: case insensitive filesystem */
public final class C0602b extends Property {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f6278a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0602b(c cVar) {
        super(Float.class, "LABEL_OPACITY_PROPERTY");
        this.f6278a = cVar;
    }

    public final Object get(Object obj) {
        ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) obj;
        return Float.valueOf(a.a(0.0f, 1.0f, (((float) Color.alpha(extendedFloatingActionButton.getCurrentTextColor())) / 255.0f) / ((float) Color.alpha(extendedFloatingActionButton.f4654F.getColorForState(extendedFloatingActionButton.getDrawableState(), this.f6278a.f6280b.f4654F.getDefaultColor())))));
    }

    public void set(ExtendedFloatingActionButton extendedFloatingActionButton, Float f2) {
        int colorForState = extendedFloatingActionButton.f4654F.getColorForState(extendedFloatingActionButton.getDrawableState(), this.f6278a.f6280b.f4654F.getDefaultColor());
        ColorStateList valueOf = ColorStateList.valueOf(Color.argb((int) (a.a(0.0f, ((float) Color.alpha(colorForState)) / 255.0f, f2.floatValue()) * 255.0f), Color.red(colorForState), Color.green(colorForState), Color.blue(colorForState)));
        if (f2.floatValue() == 1.0f) {
            extendedFloatingActionButton.f(extendedFloatingActionButton.f4654F);
        } else {
            extendedFloatingActionButton.f(valueOf);
        }
    }
}
