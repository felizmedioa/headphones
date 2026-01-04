package n;

import android.text.StaticLayout;
import android.widget.TextView;

/* renamed from: n.q0  reason: case insensitive filesystem */
public final class C0576q0 extends C0570o0 {
    public void a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    public boolean b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
