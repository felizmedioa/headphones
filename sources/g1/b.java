package G1;

import Q1.g;

public final class b {
    public b(g gVar) {
    }

    public final void checkBoundsIndexes$kotlin_stdlib(int i2, int i3, int i4) {
        if (i2 < 0 || i3 > i4) {
            throw new IndexOutOfBoundsException("startIndex: " + i2 + ", endIndex: " + i3 + ", size: " + i4);
        } else if (i2 > i3) {
            throw new IllegalArgumentException("startIndex: " + i2 + " > endIndex: " + i3);
        }
    }

    public final void checkElementIndex$kotlin_stdlib(int i2, int i3) {
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException("index: " + i2 + ", size: " + i3);
        }
    }

    public final void checkPositionIndex$kotlin_stdlib(int i2, int i3) {
        if (i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException("index: " + i2 + ", size: " + i3);
        }
    }

    public final void checkRangeIndexes$kotlin_stdlib(int i2, int i3, int i4) {
        if (i2 < 0 || i3 > i4) {
            throw new IndexOutOfBoundsException("fromIndex: " + i2 + ", toIndex: " + i3 + ", size: " + i4);
        } else if (i2 > i3) {
            throw new IllegalArgumentException("fromIndex: " + i2 + " > toIndex: " + i3);
        }
    }
}
