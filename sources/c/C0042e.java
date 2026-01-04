package C;

import android.content.res.TypedArray;
import android.util.Log;
import android.util.SparseIntArray;

/* renamed from: C.e  reason: case insensitive filesystem */
public abstract class C0042e {

    /* renamed from: a  reason: collision with root package name */
    public static final SparseIntArray f536a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f536a = sparseIntArray;
        sparseIntArray.append(0, 1);
        sparseIntArray.append(11, 2);
        sparseIntArray.append(7, 4);
        sparseIntArray.append(8, 5);
        sparseIntArray.append(9, 6);
        sparseIntArray.append(1, 19);
        sparseIntArray.append(2, 20);
        sparseIntArray.append(5, 7);
        sparseIntArray.append(18, 8);
        sparseIntArray.append(17, 9);
        sparseIntArray.append(15, 10);
        sparseIntArray.append(13, 12);
        sparseIntArray.append(12, 13);
        sparseIntArray.append(6, 14);
        sparseIntArray.append(3, 15);
        sparseIntArray.append(4, 16);
        sparseIntArray.append(10, 17);
        sparseIntArray.append(14, 18);
    }

    public static void read(C0043f fVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArray.getIndex(i2);
            SparseIntArray sparseIntArray = f536a;
            switch (sparseIntArray.get(index)) {
                case 1:
                    fVar.f538f = typedArray.getFloat(index, fVar.f538f);
                    break;
                case 2:
                    fVar.f539g = typedArray.getDimension(index, fVar.f539g);
                    break;
                case 4:
                    fVar.h = typedArray.getFloat(index, fVar.h);
                    break;
                case 5:
                    fVar.f540i = typedArray.getFloat(index, fVar.f540i);
                    break;
                case 6:
                    fVar.f541j = typedArray.getFloat(index, fVar.f541j);
                    break;
                case 7:
                    fVar.f545n = typedArray.getFloat(index, fVar.f545n);
                    break;
                case 8:
                    fVar.f544m = typedArray.getFloat(index, fVar.f544m);
                    break;
                case 9:
                    typedArray.getString(index);
                    fVar.getClass();
                    break;
                case 10:
                    if (!H.f320O0) {
                        if (typedArray.peekValue(index).type != 3) {
                            fVar.f533b = typedArray.getResourceId(index, fVar.f533b);
                            break;
                        } else {
                            fVar.f534c = typedArray.getString(index);
                            break;
                        }
                    } else {
                        int resourceId = typedArray.getResourceId(index, fVar.f533b);
                        fVar.f533b = resourceId;
                        if (resourceId != -1) {
                            break;
                        } else {
                            fVar.f534c = typedArray.getString(index);
                            break;
                        }
                    }
                case 12:
                    fVar.f532a = typedArray.getInt(index, fVar.f532a);
                    break;
                case 13:
                    fVar.f537e = typedArray.getInteger(index, fVar.f537e);
                    break;
                case 14:
                    fVar.f546o = typedArray.getFloat(index, fVar.f546o);
                    break;
                case 15:
                    fVar.f547p = typedArray.getDimension(index, fVar.f547p);
                    break;
                case 16:
                    fVar.f548q = typedArray.getDimension(index, fVar.f548q);
                    break;
                case 17:
                    fVar.f549r = typedArray.getDimension(index, fVar.f549r);
                    break;
                case 18:
                    fVar.f550s = typedArray.getFloat(index, fVar.f550s);
                    break;
                case 19:
                    fVar.f542k = typedArray.getDimension(index, fVar.f542k);
                    break;
                case 20:
                    fVar.f543l = typedArray.getDimension(index, fVar.f543l);
                    break;
                default:
                    Log.e("KeyAttribute", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                    break;
            }
        }
    }
}
