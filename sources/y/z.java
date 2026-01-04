package Y;

import android.icu.text.DecimalFormatSymbols;
import android.text.PrecomputedText;
import android.widget.TextView;

public abstract class z {
    public static String[] b(DecimalFormatSymbols decimalFormatSymbols) {
        return decimalFormatSymbols.getDigitStrings();
    }

    public static PrecomputedText.Params c(TextView textView) {
        return textView.getTextMetricsParams();
    }

    public static void d(TextView textView, int i2) {
        textView.setFirstBaselineToTopHeight(i2);
    }

    public static CharSequence a(PrecomputedText precomputedText) {
        return precomputedText;
    }
}
