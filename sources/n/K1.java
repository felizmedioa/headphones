package n;

import android.os.Build;
import android.view.View;

public abstract class K1 {
    public static void setTooltipText(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            J1.a(view, charSequence);
        } else {
            M1.setTooltipText(view, charSequence);
        }
    }
}
