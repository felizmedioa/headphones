package C;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.SparseIntArray;

/* renamed from: C.n  reason: case insensitive filesystem */
public abstract class C0051n {

    /* renamed from: a  reason: collision with root package name */
    public static final SparseIntArray f599a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f599a = sparseIntArray;
        sparseIntArray.append(0, 8);
        sparseIntArray.append(4, 4);
        sparseIntArray.append(5, 1);
        sparseIntArray.append(6, 2);
        sparseIntArray.append(1, 7);
        sparseIntArray.append(7, 6);
        sparseIntArray.append(9, 5);
        sparseIntArray.append(3, 9);
        sparseIntArray.append(2, 10);
        sparseIntArray.append(8, 11);
        sparseIntArray.append(10, 12);
        sparseIntArray.append(11, 13);
        sparseIntArray.append(12, 14);
    }

    public static void read(C0052o oVar, TypedArray typedArray, Context context) {
        int indexCount = typedArray.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArray.getIndex(i2);
            SparseIntArray sparseIntArray = f599a;
            switch (sparseIntArray.get(index)) {
                case 1:
                    oVar.f608n = typedArray.getString(index);
                    break;
                case 2:
                    oVar.f609o = typedArray.getString(index);
                    break;
                case 4:
                    oVar.f606l = typedArray.getString(index);
                    break;
                case 5:
                    oVar.f600e = typedArray.getFloat(index, oVar.f600e);
                    break;
                case 6:
                    oVar.f610p = typedArray.getResourceId(index, oVar.f610p);
                    break;
                case 7:
                    if (!H.f320O0) {
                        if (typedArray.peekValue(index).type != 3) {
                            oVar.f533b = typedArray.getResourceId(index, oVar.f533b);
                            break;
                        } else {
                            oVar.f534c = typedArray.getString(index);
                            break;
                        }
                    } else {
                        int resourceId = typedArray.getResourceId(index, oVar.f533b);
                        oVar.f533b = resourceId;
                        if (resourceId != -1) {
                            break;
                        } else {
                            oVar.f534c = typedArray.getString(index);
                            break;
                        }
                    }
                case 8:
                    int integer = typedArray.getInteger(index, oVar.f532a);
                    oVar.f532a = integer;
                    oVar.f616v = (((float) integer) + 0.5f) / 100.0f;
                    break;
                case 9:
                    oVar.f611q = typedArray.getResourceId(index, oVar.f611q);
                    break;
                case 10:
                    oVar.f618x = typedArray.getBoolean(index, oVar.f618x);
                    break;
                case 11:
                    oVar.f607m = typedArray.getResourceId(index, oVar.f607m);
                    break;
                case 12:
                    oVar.h = typedArray.getResourceId(index, oVar.h);
                    break;
                case 13:
                    oVar.f601f = typedArray.getResourceId(index, oVar.f601f);
                    break;
                case 14:
                    oVar.f602g = typedArray.getResourceId(index, oVar.f602g);
                    break;
                default:
                    Log.e("KeyTrigger", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                    break;
            }
        }
    }
}
