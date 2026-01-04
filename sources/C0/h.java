package c0;

import java.nio.ByteBuffer;

public final class h extends C0364f {
    public void encodeUtf8(CharSequence charSequence, ByteBuffer byteBuffer) {
        int i2;
        int i3;
        char charAt;
        CharSequence charSequence2 = charSequence;
        ByteBuffer byteBuffer2 = byteBuffer;
        char c3 = 57343;
        char c4 = 2048;
        int i4 = 0;
        if (byteBuffer2.hasArray()) {
            int arrayOffset = byteBuffer2.arrayOffset();
            byte[] array = byteBuffer2.array();
            int position = byteBuffer2.position() + arrayOffset;
            int remaining = byteBuffer2.remaining();
            int length = charSequence2.length();
            int i5 = remaining + position;
            while (i4 < length) {
                int i6 = i4 + position;
                if (i6 >= i5 || (charAt = charSequence2.charAt(i4)) >= 128) {
                    break;
                }
                array[i6] = (byte) charAt;
                i4++;
            }
            if (i4 == length) {
                i2 = position + length;
            } else {
                i2 = position + i4;
                while (i4 < length) {
                    char charAt2 = charSequence2.charAt(i4);
                    if (charAt2 < 128 && i2 < i5) {
                        array[i2] = (byte) charAt2;
                        i2++;
                    } else if (charAt2 < c4 && i2 <= i5 - 2) {
                        int i7 = i2 + 1;
                        array[i2] = (byte) ((charAt2 >>> 6) | 960);
                        i2 += 2;
                        array[i7] = (byte) ((charAt2 & '?') | 128);
                    } else if ((charAt2 < 55296 || c3 < charAt2) && i2 <= i5 - 3) {
                        array[i2] = (byte) ((charAt2 >>> 12) | 480);
                        int i8 = i2 + 2;
                        array[i2 + 1] = (byte) (((charAt2 >>> 6) & 63) | 128);
                        i2 += 3;
                        array[i8] = (byte) ((charAt2 & '?') | 128);
                    } else if (i2 <= i5 - 4) {
                        int i9 = i4 + 1;
                        if (i9 != charSequence2.length()) {
                            char charAt3 = charSequence2.charAt(i9);
                            if (Character.isSurrogatePair(charAt2, charAt3)) {
                                int codePoint = Character.toCodePoint(charAt2, charAt3);
                                array[i2] = (byte) ((codePoint >>> 18) | 240);
                                array[i2 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                int i10 = i2 + 3;
                                array[i2 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                i2 += 4;
                                array[i10] = (byte) ((codePoint & 63) | 128);
                                i4 = i9;
                            } else {
                                i4 = i9;
                            }
                        }
                        throw new C0365g(i4 - 1, length);
                    } else if (55296 > charAt2 || charAt2 > 57343 || ((i3 = i4 + 1) != charSequence2.length() && Character.isSurrogatePair(charAt2, charSequence2.charAt(i3)))) {
                        throw new ArrayIndexOutOfBoundsException("Failed writing " + charAt2 + " at index " + i2);
                    } else {
                        throw new C0365g(i4, length);
                    }
                    i4++;
                    c3 = 57343;
                    c4 = 2048;
                }
            }
            byteBuffer2.position(i2 - arrayOffset);
            return;
        }
        int length2 = charSequence2.length();
        int position2 = byteBuffer2.position();
        while (i4 < length2) {
            try {
                char charAt4 = charSequence2.charAt(i4);
                if (charAt4 >= 128) {
                    break;
                }
                byteBuffer2.put(position2 + i4, (byte) charAt4);
                i4++;
            } catch (IndexOutOfBoundsException unused) {
                int position3 = byteBuffer2.position();
                throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence2.charAt(i4) + " at index " + (Math.max(i4, (position2 - byteBuffer2.position()) + 1) + position3));
            }
        }
        if (i4 == length2) {
            byteBuffer2.position(position2 + i4);
            return;
        }
        position2 += i4;
        while (i4 < length2) {
            char charAt5 = charSequence2.charAt(i4);
            if (charAt5 < 128) {
                byteBuffer2.put(position2, (byte) charAt5);
            } else if (charAt5 < 2048) {
                int i11 = position2 + 1;
                try {
                    byteBuffer2.put(position2, (byte) ((charAt5 >>> 6) | 192));
                    byteBuffer2.put(i11, (byte) ((charAt5 & '?') | 128));
                    position2 = i11;
                } catch (IndexOutOfBoundsException unused2) {
                    position2 = i11;
                    int position32 = byteBuffer2.position();
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence2.charAt(i4) + " at index " + (Math.max(i4, (position2 - byteBuffer2.position()) + 1) + position32));
                }
            } else if (charAt5 < 55296 || 57343 < charAt5) {
                int i12 = position2 + 1;
                try {
                    byteBuffer2.put(position2, (byte) ((charAt5 >>> 12) | 224));
                    position2 += 2;
                    byteBuffer2.put(i12, (byte) (((charAt5 >>> 6) & 63) | 128));
                    byteBuffer2.put(position2, (byte) ((charAt5 & '?') | 128));
                    i4++;
                    position2++;
                } catch (IndexOutOfBoundsException unused3) {
                    position2 = i12;
                    int position322 = byteBuffer2.position();
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence2.charAt(i4) + " at index " + (Math.max(i4, (position2 - byteBuffer2.position()) + 1) + position322));
                }
            } else {
                int i13 = i4 + 1;
                if (i13 != length2) {
                    try {
                        char charAt6 = charSequence2.charAt(i13);
                        if (Character.isSurrogatePair(charAt5, charAt6)) {
                            int codePoint2 = Character.toCodePoint(charAt5, charAt6);
                            int i14 = position2 + 1;
                            try {
                                byteBuffer2.put(position2, (byte) ((codePoint2 >>> 18) | 240));
                                int i15 = position2 + 2;
                                try {
                                    byteBuffer2.put(i14, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                    position2 += 3;
                                    byteBuffer2.put(i15, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                    byteBuffer2.put(position2, (byte) ((codePoint2 & 63) | 128));
                                    i4 = i13;
                                    i4++;
                                    position2++;
                                } catch (IndexOutOfBoundsException unused4) {
                                    i4 = i13;
                                    position2 = i15;
                                    int position3222 = byteBuffer2.position();
                                    throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence2.charAt(i4) + " at index " + (Math.max(i4, (position2 - byteBuffer2.position()) + 1) + position3222));
                                }
                            } catch (IndexOutOfBoundsException unused5) {
                                position2 = i14;
                                i4 = i13;
                                int position32222 = byteBuffer2.position();
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence2.charAt(i4) + " at index " + (Math.max(i4, (position2 - byteBuffer2.position()) + 1) + position32222));
                            }
                        } else {
                            i4 = i13;
                        }
                    } catch (IndexOutOfBoundsException unused6) {
                        i4 = i13;
                        int position322222 = byteBuffer2.position();
                        throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence2.charAt(i4) + " at index " + (Math.max(i4, (position2 - byteBuffer2.position()) + 1) + position322222));
                    }
                }
                throw new C0365g(i4, length2);
            }
            i4++;
            position2++;
        }
        byteBuffer2.position(position2);
    }
}
