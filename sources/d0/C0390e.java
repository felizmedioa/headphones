package d0;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import androidx.emoji2.text.C0247l;
import androidx.emoji2.text.p;
import java.lang.ref.WeakReference;

/* renamed from: d0.e  reason: case insensitive filesystem */
public final class C0390e extends C0247l {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f4981a;

    /* renamed from: b  reason: collision with root package name */
    public final WeakReference f4982b;

    public C0390e(TextView textView, C0391f fVar) {
        this.f4981a = new WeakReference(textView);
        this.f4982b = new WeakReference(fVar);
    }

    public void onInitialized() {
        InputFilter[] filters;
        int i2;
        super.onInitialized();
        TextView textView = (TextView) this.f4981a.get();
        InputFilter inputFilter = (InputFilter) this.f4982b.get();
        if (inputFilter != null && textView != null && (filters = textView.getFilters()) != null) {
            int i3 = 0;
            while (i3 < filters.length) {
                if (filters[i3] != inputFilter) {
                    i3++;
                } else if (textView.isAttachedToWindow()) {
                    CharSequence text = textView.getText();
                    p a3 = p.a();
                    if (text == null) {
                        i2 = 0;
                    } else {
                        a3.getClass();
                        i2 = text.length();
                    }
                    CharSequence d3 = a3.d(0, i2, text, Integer.MAX_VALUE, 0);
                    if (text != d3) {
                        int selectionStart = Selection.getSelectionStart(d3);
                        int selectionEnd = Selection.getSelectionEnd(d3);
                        textView.setText(d3);
                        if (d3 instanceof Spannable) {
                            Spannable spannable = (Spannable) d3;
                            if (selectionStart >= 0 && selectionEnd >= 0) {
                                Selection.setSelection(spannable, selectionStart, selectionEnd);
                                return;
                            } else if (selectionStart >= 0) {
                                Selection.setSelection(spannable, selectionStart);
                                return;
                            } else if (selectionEnd >= 0) {
                                Selection.setSelection(spannable, selectionEnd);
                                return;
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }
}
