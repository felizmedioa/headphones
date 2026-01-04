package C;

import android.content.res.TypedArray;
import android.util.Log;
import android.util.SparseIntArray;

/* renamed from: C.l  reason: case insensitive filesystem */
public abstract class C0049l {

    /* renamed from: a  reason: collision with root package name */
    public static final SparseIntArray f583a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f583a = sparseIntArray;
        sparseIntArray.append(0, 1);
        sparseIntArray.append(9, 2);
        sparseIntArray.append(5, 4);
        sparseIntArray.append(6, 5);
        sparseIntArray.append(7, 6);
        sparseIntArray.append(3, 7);
        sparseIntArray.append(15, 8);
        sparseIntArray.append(14, 9);
        sparseIntArray.append(13, 10);
        sparseIntArray.append(11, 12);
        sparseIntArray.append(10, 13);
        sparseIntArray.append(4, 14);
        sparseIntArray.append(1, 15);
        sparseIntArray.append(2, 16);
        sparseIntArray.append(8, 17);
        sparseIntArray.append(12, 18);
        sparseIntArray.append(18, 20);
        sparseIntArray.append(17, 21);
        sparseIntArray.append(20, 19);
    }

    public static void read(C0050m mVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArray.getIndex(i2);
            SparseIntArray sparseIntArray = f583a;
            switch (sparseIntArray.get(index)) {
                case 1:
                    mVar.f585f = typedArray.getFloat(index, mVar.f585f);
                    break;
                case 2:
                    mVar.f586g = typedArray.getDimension(index, mVar.f586g);
                    break;
                case 4:
                    mVar.h = typedArray.getFloat(index, mVar.h);
                    break;
                case 5:
                    mVar.f587i = typedArray.getFloat(index, mVar.f587i);
                    break;
                case 6:
                    mVar.f588j = typedArray.getFloat(index, mVar.f588j);
                    break;
                case 7:
                    mVar.f590l = typedArray.getFloat(index, mVar.f590l);
                    break;
                case 8:
                    mVar.f589k = typedArray.getFloat(index, mVar.f589k);
                    break;
                case 9:
                    typedArray.getString(index);
                    mVar.getClass();
                    break;
                case 10:
                    if (!H.f320O0) {
                        if (typedArray.peekValue(index).type != 3) {
                            mVar.f533b = typedArray.getResourceId(index, mVar.f533b);
                            break;
                        } else {
                            mVar.f534c = typedArray.getString(index);
                            break;
                        }
                    } else {
                        int resourceId = typedArray.getResourceId(index, mVar.f533b);
                        mVar.f533b = resourceId;
                        if (resourceId != -1) {
                            break;
                        } else {
                            mVar.f534c = typedArray.getString(index);
                            break;
                        }
                    }
                case 12:
                    mVar.f532a = typedArray.getInt(index, mVar.f532a);
                    break;
                case 13:
                    mVar.f584e = typedArray.getInteger(index, mVar.f584e);
                    break;
                case 14:
                    mVar.f591m = typedArray.getFloat(index, mVar.f591m);
                    break;
                case 15:
                    mVar.f592n = typedArray.getDimension(index, mVar.f592n);
                    break;
                case 16:
                    mVar.f593o = typedArray.getDimension(index, mVar.f593o);
                    break;
                case 17:
                    mVar.f594p = typedArray.getDimension(index, mVar.f594p);
                    break;
                case 18:
                    mVar.f595q = typedArray.getFloat(index, mVar.f595q);
                    break;
                case 19:
                    if (typedArray.peekValue(index).type != 3) {
                        mVar.f596r = typedArray.getInt(index, mVar.f596r);
                        break;
                    } else {
                        typedArray.getString(index);
                        mVar.getClass();
                        mVar.f596r = 7;
                        break;
                    }
                case 20:
                    mVar.f597s = typedArray.getFloat(index, mVar.f597s);
                    break;
                case 21:
                    if (typedArray.peekValue(index).type != 5) {
                        mVar.f598t = typedArray.getFloat(index, mVar.f598t);
                        break;
                    } else {
                        mVar.f598t = typedArray.getDimension(index, mVar.f598t);
                        break;
                    }
                default:
                    Log.e("KeyTimeCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                    break;
            }
        }
    }
}
