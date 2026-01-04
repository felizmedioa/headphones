package X;

import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f1837a = new String[0];

    public static void a(EditorInfo editorInfo, CharSequence charSequence, int i2, int i3) {
        SpannableStringBuilder spannableStringBuilder;
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        if (charSequence != null) {
            spannableStringBuilder = new SpannableStringBuilder(charSequence);
        } else {
            spannableStringBuilder = null;
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", spannableStringBuilder);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i2);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i3);
    }

    public static void setContentMimeTypes(EditorInfo editorInfo, String[] strArr) {
        if (Build.VERSION.SDK_INT >= 25) {
            editorInfo.contentMimeTypes = strArr;
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", strArr);
        editorInfo.extras.putStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", strArr);
    }

    public static void setInitialSurroundingSubText(EditorInfo editorInfo, CharSequence charSequence, int i2) {
        int i3;
        int i4;
        int i5;
        CharSequence charSequence2;
        charSequence.getClass();
        if (Build.VERSION.SDK_INT >= 30) {
            b.a(editorInfo, charSequence, i2);
            return;
        }
        int i6 = editorInfo.initialSelStart;
        int i7 = editorInfo.initialSelEnd;
        if (i6 > i7) {
            i3 = i7 - i2;
        } else {
            i3 = i6 - i2;
        }
        if (i6 > i7) {
            i4 = i6 - i2;
        } else {
            i4 = i7 - i2;
        }
        int length = charSequence.length();
        if (i2 < 0 || i3 < 0 || i4 > length) {
            a(editorInfo, (CharSequence) null, 0, 0);
            return;
        }
        int i8 = editorInfo.inputType & 4095;
        if (i8 == 129 || i8 == 225 || i8 == 18) {
            a(editorInfo, (CharSequence) null, 0, 0);
        } else if (length <= 2048) {
            a(editorInfo, charSequence, i3, i4);
        } else {
            int i9 = i4 - i3;
            if (i9 > 1024) {
                i5 = 0;
            } else {
                i5 = i9;
            }
            int i10 = 2048 - i5;
            int min = Math.min(charSequence.length() - i4, i10 - Math.min(i3, (int) (((double) i10) * 0.8d)));
            int min2 = Math.min(i3, i10 - min);
            int i11 = i3 - min2;
            if (Character.isLowSurrogate(charSequence.charAt(i11))) {
                i11++;
                min2--;
            }
            if (Character.isHighSurrogate(charSequence.charAt((i4 + min) - 1))) {
                min--;
            }
            int i12 = min2 + i5;
            int i13 = i12 + min;
            if (i5 != i9) {
                charSequence2 = TextUtils.concat(new CharSequence[]{charSequence.subSequence(i11, i11 + min2), charSequence.subSequence(i4, min + i4)});
            } else {
                charSequence2 = charSequence.subSequence(i11, i13 + i11);
            }
            a(editorInfo, charSequence2, min2, i12);
        }
    }

    public static void setInitialSurroundingText(EditorInfo editorInfo, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            b.a(editorInfo, charSequence, 0);
        } else {
            setInitialSurroundingSubText(editorInfo, charSequence, 0);
        }
    }

    public static void setStylusHandwritingEnabled(EditorInfo editorInfo, boolean z2) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", z2);
    }
}
