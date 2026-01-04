package J;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

public final class l {

    /* renamed from: a  reason: collision with root package name */
    public final ColorStateList f1155a;

    /* renamed from: b  reason: collision with root package name */
    public final Configuration f1156b;

    /* renamed from: c  reason: collision with root package name */
    public final int f1157c;

    public l(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        int i2;
        this.f1155a = colorStateList;
        this.f1156b = configuration;
        if (theme == null) {
            i2 = 0;
        } else {
            i2 = theme.hashCode();
        }
        this.f1157c = i2;
    }
}
