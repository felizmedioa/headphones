package d0;

import Y1.H;
import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

public final class i extends H {

    /* renamed from: m  reason: collision with root package name */
    public final TextView f4987m;

    /* renamed from: n  reason: collision with root package name */
    public final C0391f f4988n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f4989o = true;

    public i(TextView textView) {
        this.f4987m = textView;
        this.f4988n = new C0391f(textView);
    }

    public final void J(boolean z2) {
        if (z2) {
            O();
        }
    }

    public final void K(boolean z2) {
        this.f4989o = z2;
        O();
        TextView textView = this.f4987m;
        textView.setFilters(s(textView.getFilters()));
    }

    public final void O() {
        TextView textView = this.f4987m;
        textView.setTransformationMethod(P(textView.getTransformationMethod()));
    }

    public final TransformationMethod P(TransformationMethod transformationMethod) {
        if (this.f4989o) {
            if (!(transformationMethod instanceof n) && !(transformationMethod instanceof PasswordTransformationMethod)) {
                return new n(transformationMethod);
            }
            return transformationMethod;
        } else if (transformationMethod instanceof n) {
            return ((n) transformationMethod).f4999a;
        } else {
            return transformationMethod;
        }
    }

    public final InputFilter[] s(InputFilter[] inputFilterArr) {
        if (!this.f4989o) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i2 = 0; i2 < inputFilterArr.length; i2++) {
                InputFilter inputFilter = inputFilterArr[i2];
                if (inputFilter instanceof C0391f) {
                    sparseArray.put(i2, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[(inputFilterArr.length - sparseArray.size())];
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                if (sparseArray.indexOfKey(i4) < 0) {
                    inputFilterArr2[i3] = inputFilterArr[i4];
                    i3++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i5 = 0;
        while (true) {
            C0391f fVar = this.f4988n;
            if (i5 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[(inputFilterArr.length + 1)];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = fVar;
                return inputFilterArr3;
            } else if (inputFilterArr[i5] == fVar) {
                return inputFilterArr;
            } else {
                i5++;
            }
        }
    }

    public final boolean z() {
        return this.f4989o;
    }
}
