package r;

import android.content.Context;
import android.content.res.ColorStateList;

/* renamed from: r.d  reason: case insensitive filesystem */
public interface C0691d {
    void initStatic();

    void initialize(C0690c cVar, Context context, ColorStateList colorStateList, float f2, float f3, float f4);

    void onCompatPaddingChanged(C0690c cVar);

    void onPreventCornerOverlapChanged(C0690c cVar);

    void setBackgroundColor(C0690c cVar, ColorStateList colorStateList);

    void setElevation(C0690c cVar, float f2);

    void setMaxElevation(C0690c cVar, float f2);

    void setRadius(C0690c cVar, float f2);

    void updatePadding(C0690c cVar);
}
