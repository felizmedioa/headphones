package k0;

import I.c;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Map;
import java.util.TreeMap;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

public abstract class j {

    /* renamed from: a  reason: collision with root package name */
    public static final byte[] f5604a = {112, 114, 111, 0};

    /* renamed from: b  reason: collision with root package name */
    public static final byte[] f5605b = {112, 114, 109, 0};

    /* renamed from: c  reason: collision with root package name */
    public static final byte[] f5606c = {48, 49, 53, 0};

    /* renamed from: d  reason: collision with root package name */
    public static final byte[] f5607d = {48, 49, 48, 0};

    /* renamed from: e  reason: collision with root package name */
    public static final byte[] f5608e = {48, 48, 57, 0};

    /* renamed from: f  reason: collision with root package name */
    public static final byte[] f5609f = {48, 48, 53, 0};

    /* renamed from: g  reason: collision with root package name */
    public static final byte[] f5610g = {48, 48, 49, 0};
    public static final byte[] h = {48, 48, 49, 0};

    /* renamed from: i  reason: collision with root package name */
    public static final byte[] f5611i = {48, 48, 50, 0};

    public static byte[] a(byte[] bArr) {
        DeflaterOutputStream deflaterOutputStream;
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            deflaterOutputStream.write(bArr);
            deflaterOutputStream.close();
            deflater.end();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
        throw th;
    }

    public static byte[] b(C0492b[] bVarArr, byte[] bArr) {
        int i2 = 0;
        int i3 = 0;
        for (C0492b bVar : bVarArr) {
            i3 += ((((bVar.f5597g * 2) + 7) & -8) / 8) + (bVar.f5595e * 2) + d(bVar.f5591a, bVar.f5592b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + bVar.f5596f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i3);
        if (Arrays.equals(bArr, f5608e)) {
            int length = bVarArr.length;
            while (i2 < length) {
                C0492b bVar2 = bVarArr[i2];
                p(byteArrayOutputStream, bVar2, d(bVar2.f5591a, bVar2.f5592b, bArr));
                o(byteArrayOutputStream, bVar2);
                i2++;
            }
        } else {
            for (C0492b bVar3 : bVarArr) {
                p(byteArrayOutputStream, bVar3, d(bVar3.f5591a, bVar3.f5592b, bArr));
            }
            int length2 = bVarArr.length;
            while (i2 < length2) {
                o(byteArrayOutputStream, bVarArr[i2]);
                i2++;
            }
        }
        if (byteArrayOutputStream.size() == i3) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i3);
    }

    public static boolean c(File file) {
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                return false;
            }
            boolean z2 = true;
            for (File c3 : listFiles) {
                if (!c(c3) || !z2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            return z2;
        }
        file.delete();
        return true;
    }

    public static String d(String str, String str2, byte[] bArr) {
        String str3;
        byte[] bArr2 = f5610g;
        boolean equals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = f5609f;
        String str4 = "!";
        if (!equals && !Arrays.equals(bArr, bArr3)) {
            str3 = str4;
        } else {
            str3 = ":";
        }
        if (str.length() <= 0) {
            if (str4.equals(str3)) {
                return str2.replace(":", str4);
            }
            if (":".equals(str3)) {
                return str2.replace(str4, ":");
            }
        } else if (str2.equals("classes.dex")) {
            return str;
        } else {
            if (str2.contains(str4) || str2.contains(":")) {
                if (str4.equals(str3)) {
                    return str2.replace(":", str4);
                }
                if (":".equals(str3)) {
                    return str2.replace(str4, ":");
                }
            } else if (!str2.endsWith(".apk")) {
                StringBuilder n2 = c.n(str);
                if (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) {
                    str4 = ":";
                }
                return c.m(n2, str4, str2);
            }
        }
        return str2;
    }

    public static byte[] e(InputStream inputStream, int i2) {
        byte[] bArr = new byte[i2];
        int i3 = 0;
        while (i3 < i2) {
            int read = inputStream.read(bArr, i3, i2 - i3);
            if (read >= 0) {
                i3 += read;
            } else {
                throw new IllegalStateException(c.h(i2, "Not enough bytes to read: "));
            }
        }
        return bArr;
    }

    public static int[] f(ByteArrayInputStream byteArrayInputStream, int i2) {
        int[] iArr = new int[i2];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 += (int) l(byteArrayInputStream, 2);
            iArr[i4] = i3;
        }
        return iArr;
    }

    public static byte[] g(FileInputStream fileInputStream, int i2, int i3) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i3];
            byte[] bArr2 = new byte[2048];
            int i4 = 0;
            int i5 = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i4 < i2) {
                int read = fileInputStream.read(bArr2);
                if (read >= 0) {
                    inflater.setInput(bArr2, 0, read);
                    i5 += inflater.inflate(bArr, i5, i3 - i5);
                    i4 += read;
                } else {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i2 + " bytes");
                }
            }
            if (i4 != i2) {
                throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i2 + " actual=" + i4);
            } else if (inflater.finished()) {
                inflater.end();
                return bArr;
            } else {
                throw new IllegalStateException("Inflater did not finish");
            }
        } catch (DataFormatException e2) {
            throw new IllegalStateException(e2.getMessage());
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    public static C0492b[] h(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, C0492b[] bVarArr) {
        byte[] bArr3 = h;
        if (Arrays.equals(bArr, bArr3)) {
            if (Arrays.equals(f5606c, bArr2)) {
                throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            } else if (Arrays.equals(bArr, bArr3)) {
                int l2 = (int) l(fileInputStream, 1);
                byte[] g2 = g(fileInputStream, (int) l(fileInputStream, 4), (int) l(fileInputStream, 4));
                if (fileInputStream.read() <= 0) {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(g2);
                    try {
                        C0492b[] i2 = i(byteArrayInputStream, l2, bVarArr);
                        byteArrayInputStream.close();
                        return i2;
                    } catch (Throwable th) {
                        th.addSuppressed(th);
                    }
                } else {
                    throw new IllegalStateException("Content found after the end of file");
                }
            } else {
                throw new IllegalStateException("Unsupported meta version");
            }
        } else if (Arrays.equals(bArr, f5611i)) {
            int l3 = (int) l(fileInputStream, 2);
            byte[] g3 = g(fileInputStream, (int) l(fileInputStream, 4), (int) l(fileInputStream, 4));
            if (fileInputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(g3);
                try {
                    C0492b[] j2 = j(byteArrayInputStream2, bArr2, l3, bVarArr);
                    byteArrayInputStream2.close();
                    return j2;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            } else {
                throw new IllegalStateException("Content found after the end of file");
            }
        } else {
            throw new IllegalStateException("Unsupported meta version");
        }
        throw th;
        throw th;
    }

    public static C0492b[] i(ByteArrayInputStream byteArrayInputStream, int i2, C0492b[] bVarArr) {
        int i3 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new C0492b[0];
        }
        if (i2 == bVarArr.length) {
            String[] strArr = new String[i2];
            int[] iArr = new int[i2];
            for (int i4 = 0; i4 < i2; i4++) {
                int l2 = (int) l(byteArrayInputStream, 2);
                iArr[i4] = (int) l(byteArrayInputStream, 2);
                strArr[i4] = new String(e(byteArrayInputStream, l2), StandardCharsets.UTF_8);
            }
            while (i3 < i2) {
                C0492b bVar = bVarArr[i3];
                if (bVar.f5592b.equals(strArr[i3])) {
                    int i5 = iArr[i3];
                    bVar.f5595e = i5;
                    bVar.h = f(byteArrayInputStream, i5);
                    i3++;
                } else {
                    throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
                }
            }
            return bVarArr;
        }
        throw new IllegalStateException("Mismatched number of dex files found in metadata");
    }

    public static C0492b[] j(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i2, C0492b[] bVarArr) {
        String str;
        if (byteArrayInputStream.available() == 0) {
            return new C0492b[0];
        }
        if (i2 == bVarArr.length) {
            int i3 = 0;
            while (i3 < i2) {
                l(byteArrayInputStream, 2);
                String str2 = new String(e(byteArrayInputStream, (int) l(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
                long l2 = l(byteArrayInputStream, 4);
                int l3 = (int) l(byteArrayInputStream, 2);
                C0492b bVar = null;
                if (bVarArr.length > 0) {
                    int indexOf = str2.indexOf("!");
                    if (indexOf < 0) {
                        indexOf = str2.indexOf(":");
                    }
                    if (indexOf > 0) {
                        str = str2.substring(indexOf + 1);
                    } else {
                        str = str2;
                    }
                    int i4 = 0;
                    while (true) {
                        if (i4 >= bVarArr.length) {
                            break;
                        } else if (bVarArr[i4].f5592b.equals(str)) {
                            bVar = bVarArr[i4];
                            break;
                        } else {
                            i4++;
                        }
                    }
                }
                if (bVar != null) {
                    bVar.f5594d = l2;
                    int[] f2 = f(byteArrayInputStream, l3);
                    if (Arrays.equals(bArr, f5610g)) {
                        bVar.f5595e = l3;
                        bVar.h = f2;
                    }
                    i3++;
                } else {
                    throw new IllegalStateException("Missing profile key: ".concat(str2));
                }
            }
            return bVarArr;
        }
        throw new IllegalStateException("Mismatched number of dex files found in metadata");
    }

    public static C0492b[] k(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (Arrays.equals(bArr, f5607d)) {
            int l2 = (int) l(fileInputStream, 1);
            byte[] g2 = g(fileInputStream, (int) l(fileInputStream, 4), (int) l(fileInputStream, 4));
            if (fileInputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(g2);
                try {
                    C0492b[] m2 = m(byteArrayInputStream, str, l2);
                    byteArrayInputStream.close();
                    return m2;
                } catch (Throwable th) {
                    th.addSuppressed(th);
                }
            } else {
                throw new IllegalStateException("Content found after the end of file");
            }
        } else {
            throw new IllegalStateException("Unsupported version");
        }
        throw th;
    }

    public static long l(InputStream inputStream, int i2) {
        byte[] e2 = e(inputStream, i2);
        long j2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j2 += ((long) (e2[i3] & 255)) << (i3 * 8);
        }
        return j2;
    }

    public static C0492b[] m(ByteArrayInputStream byteArrayInputStream, String str, int i2) {
        TreeMap treeMap;
        int i3;
        ByteArrayInputStream byteArrayInputStream2 = byteArrayInputStream;
        int i4 = i2;
        if (byteArrayInputStream2.available() == 0) {
            return new C0492b[0];
        }
        C0492b[] bVarArr = new C0492b[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            int l2 = (int) l(byteArrayInputStream2, 2);
            long l3 = l(byteArrayInputStream2, 4);
            String str2 = str;
            int i6 = (int) l3;
            bVarArr[i5] = new C0492b(str2, new String(e(byteArrayInputStream2, (int) l(byteArrayInputStream2, 2)), StandardCharsets.UTF_8), l(byteArrayInputStream2, 4), l2, i6, (int) l(byteArrayInputStream2, 4), new int[l2], new TreeMap());
        }
        int i7 = 0;
        while (i7 < i4) {
            C0492b bVar = bVarArr[i7];
            int available = byteArrayInputStream2.available() - bVar.f5596f;
            int i8 = 0;
            while (true) {
                int available2 = byteArrayInputStream2.available();
                treeMap = bVar.f5598i;
                if (available2 <= available) {
                    break;
                }
                i8 += (int) l(byteArrayInputStream2, 2);
                treeMap.put(Integer.valueOf(i8), 1);
                for (int l4 = (int) l(byteArrayInputStream2, 2); l4 > 0; l4--) {
                    l(byteArrayInputStream2, 2);
                    int l5 = (int) l(byteArrayInputStream2, 1);
                    if (!(l5 == 6 || l5 == 7)) {
                        while (l5 > 0) {
                            l(byteArrayInputStream2, 1);
                            for (int l6 = (int) l(byteArrayInputStream2, 1); l6 > 0; l6--) {
                                l(byteArrayInputStream2, 2);
                            }
                            l5--;
                        }
                    }
                }
            }
            if (byteArrayInputStream2.available() == available) {
                bVar.h = f(byteArrayInputStream2, bVar.f5595e);
                int i9 = bVar.f5597g;
                BitSet valueOf = BitSet.valueOf(e(byteArrayInputStream2, (((i9 * 2) + 7) & -8) / 8));
                for (int i10 = 0; i10 < i9; i10++) {
                    if (valueOf.get(i10)) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                    if (valueOf.get(i10 + i9)) {
                        i3 |= 4;
                    }
                    if (i3 != 0) {
                        Integer num = (Integer) treeMap.get(Integer.valueOf(i10));
                        if (num == null) {
                            num = 0;
                        }
                        treeMap.put(Integer.valueOf(i10), Integer.valueOf(i3 | num.intValue()));
                    }
                }
                i7++;
            } else {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
        }
        return bVarArr;
    }

    public static boolean n(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, C0492b[] bVarArr) {
        Throwable th;
        Throwable th2;
        Throwable th3;
        long j2;
        ArrayList arrayList;
        int length;
        ByteArrayOutputStream byteArrayOutputStream2;
        Throwable th4;
        ByteArrayOutputStream byteArrayOutputStream3;
        Throwable th5;
        ByteArrayOutputStream byteArrayOutputStream4 = byteArrayOutputStream;
        byte[] bArr2 = bArr;
        C0492b[] bVarArr2 = bVarArr;
        byte[] bArr3 = f5606c;
        if (Arrays.equals(bArr2, bArr3)) {
            ArrayList arrayList2 = new ArrayList(3);
            ArrayList arrayList3 = new ArrayList(3);
            ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
            try {
                t(byteArrayOutputStream5, bVarArr2.length);
                int i2 = 2;
                for (C0492b bVar : bVarArr2) {
                    s(byteArrayOutputStream5, bVar.f5593c, 4);
                    s(byteArrayOutputStream5, bVar.f5594d, 4);
                    s(byteArrayOutputStream5, (long) bVar.f5597g, 4);
                    String d3 = d(bVar.f5591a, bVar.f5592b, bArr3);
                    Charset charset = StandardCharsets.UTF_8;
                    int length2 = d3.getBytes(charset).length;
                    t(byteArrayOutputStream5, length2);
                    i2 = i2 + 14 + length2;
                    byteArrayOutputStream5.write(d3.getBytes(charset));
                }
                byte[] byteArray = byteArrayOutputStream5.toByteArray();
                if (i2 == byteArray.length) {
                    n nVar = new n(1, byteArray, false);
                    byteArrayOutputStream5.close();
                    arrayList2.add(nVar);
                    ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                    int i3 = 0;
                    int i4 = 0;
                    while (i3 < bVarArr2.length) {
                        try {
                            C0492b bVar2 = bVarArr2[i3];
                            t(byteArrayOutputStream6, i3);
                            t(byteArrayOutputStream6, bVar2.f5595e);
                            i4 = i4 + 4 + (bVar2.f5595e * 2);
                            int[] iArr = bVar2.h;
                            int length3 = iArr.length;
                            int i5 = 0;
                            int i6 = 0;
                            while (i5 < length3) {
                                int i7 = iArr[i5];
                                t(byteArrayOutputStream6, i7 - i6);
                                i5++;
                                i6 = i7;
                            }
                            i3++;
                        } catch (Throwable th6) {
                            th2.addSuppressed(th6);
                        }
                    }
                    byte[] byteArray2 = byteArrayOutputStream6.toByteArray();
                    if (i4 == byteArray2.length) {
                        n nVar2 = new n(3, byteArray2, true);
                        byteArrayOutputStream6.close();
                        arrayList2.add(nVar2);
                        ByteArrayOutputStream byteArrayOutputStream7 = new ByteArrayOutputStream();
                        int i8 = 0;
                        int i9 = 0;
                        while (i8 < bVarArr2.length) {
                            try {
                                C0492b bVar3 = bVarArr2[i8];
                                int i10 = 0;
                                for (Map.Entry value : bVar3.f5598i.entrySet()) {
                                    i10 |= ((Integer) value.getValue()).intValue();
                                }
                                byteArrayOutputStream2 = new ByteArrayOutputStream();
                                q(byteArrayOutputStream2, i10, bVar3);
                                byte[] byteArray3 = byteArrayOutputStream2.toByteArray();
                                byteArrayOutputStream2.close();
                                byteArrayOutputStream3 = new ByteArrayOutputStream();
                                r(byteArrayOutputStream3, bVar3);
                                byte[] byteArray4 = byteArrayOutputStream3.toByteArray();
                                byteArrayOutputStream3.close();
                                t(byteArrayOutputStream7, i8);
                                int length4 = byteArray3.length + 2 + byteArray4.length;
                                int i11 = i9 + 6;
                                ArrayList arrayList4 = arrayList3;
                                s(byteArrayOutputStream7, (long) length4, 4);
                                t(byteArrayOutputStream7, i10);
                                byteArrayOutputStream7.write(byteArray3);
                                byteArrayOutputStream7.write(byteArray4);
                                i9 = i11 + length4;
                                i8++;
                                arrayList3 = arrayList4;
                            } catch (Throwable th7) {
                                th3.addSuppressed(th7);
                            }
                        }
                        ArrayList arrayList5 = arrayList3;
                        byte[] byteArray5 = byteArrayOutputStream7.toByteArray();
                        if (i9 == byteArray5.length) {
                            n nVar3 = new n(4, byteArray5, true);
                            byteArrayOutputStream7.close();
                            arrayList2.add(nVar3);
                            long j3 = (long) 4;
                            long size = j3 + j3 + 4 + ((long) (arrayList2.size() * 16));
                            s(byteArrayOutputStream4, (long) arrayList2.size(), 4);
                            int i12 = 0;
                            while (i12 < arrayList2.size()) {
                                n nVar4 = (n) arrayList2.get(i12);
                                int i13 = nVar4.f5619a;
                                if (i13 == 1) {
                                    j2 = 0;
                                } else if (i13 == 2) {
                                    j2 = 1;
                                } else if (i13 == 3) {
                                    j2 = 2;
                                } else if (i13 == 4) {
                                    j2 = 3;
                                } else if (i13 == 5) {
                                    j2 = 4;
                                } else {
                                    throw null;
                                }
                                s(byteArrayOutputStream4, j2, 4);
                                s(byteArrayOutputStream4, size, 4);
                                byte[] bArr4 = nVar4.f5620b;
                                if (nVar4.f5621c) {
                                    long length5 = (long) bArr4.length;
                                    byte[] a3 = a(bArr4);
                                    arrayList = arrayList5;
                                    arrayList.add(a3);
                                    s(byteArrayOutputStream4, (long) a3.length, 4);
                                    s(byteArrayOutputStream4, length5, 4);
                                    length = a3.length;
                                } else {
                                    arrayList = arrayList5;
                                    arrayList.add(bArr4);
                                    s(byteArrayOutputStream4, (long) bArr4.length, 4);
                                    s(byteArrayOutputStream4, 0, 4);
                                    length = bArr4.length;
                                }
                                size += (long) length;
                                i12++;
                                arrayList5 = arrayList;
                            }
                            ArrayList arrayList6 = arrayList5;
                            for (int i14 = 0; i14 < arrayList6.size(); i14++) {
                                byteArrayOutputStream4.write((byte[]) arrayList6.get(i14));
                            }
                            return true;
                        }
                        throw new IllegalStateException("Expected size " + i9 + ", does not match actual size " + byteArray5.length);
                    }
                    throw new IllegalStateException("Expected size " + i4 + ", does not match actual size " + byteArray2.length);
                }
                throw new IllegalStateException("Expected size " + i2 + ", does not match actual size " + byteArray.length);
            } catch (Throwable th8) {
                th.addSuppressed(th8);
            }
        } else {
            byte[] bArr5 = f5607d;
            if (Arrays.equals(bArr2, bArr5)) {
                byte[] b3 = b(bVarArr2, bArr5);
                s(byteArrayOutputStream4, (long) bVarArr2.length, 1);
                s(byteArrayOutputStream4, (long) b3.length, 4);
                byte[] a4 = a(b3);
                s(byteArrayOutputStream4, (long) a4.length, 4);
                byteArrayOutputStream4.write(a4);
                return true;
            }
            byte[] bArr6 = f5609f;
            if (Arrays.equals(bArr2, bArr6)) {
                s(byteArrayOutputStream4, (long) bVarArr2.length, 1);
                for (C0492b bVar4 : bVarArr2) {
                    String d4 = d(bVar4.f5591a, bVar4.f5592b, bArr6);
                    Charset charset2 = StandardCharsets.UTF_8;
                    t(byteArrayOutputStream4, d4.getBytes(charset2).length);
                    t(byteArrayOutputStream4, bVar4.h.length);
                    s(byteArrayOutputStream4, (long) (bVar4.f5598i.size() * 4), 4);
                    s(byteArrayOutputStream4, bVar4.f5593c, 4);
                    byteArrayOutputStream4.write(d4.getBytes(charset2));
                    for (Integer intValue : bVar4.f5598i.keySet()) {
                        t(byteArrayOutputStream4, intValue.intValue());
                        t(byteArrayOutputStream4, 0);
                    }
                    for (int t2 : bVar4.h) {
                        t(byteArrayOutputStream4, t2);
                    }
                }
                return true;
            }
            byte[] bArr7 = f5608e;
            if (Arrays.equals(bArr2, bArr7)) {
                byte[] b4 = b(bVarArr2, bArr7);
                s(byteArrayOutputStream4, (long) bVarArr2.length, 1);
                s(byteArrayOutputStream4, (long) b4.length, 4);
                byte[] a5 = a(b4);
                s(byteArrayOutputStream4, (long) a5.length, 4);
                byteArrayOutputStream4.write(a5);
                return true;
            }
            byte[] bArr8 = f5610g;
            if (!Arrays.equals(bArr2, bArr8)) {
                return false;
            }
            t(byteArrayOutputStream4, bVarArr2.length);
            for (C0492b bVar5 : bVarArr2) {
                String d5 = d(bVar5.f5591a, bVar5.f5592b, bArr8);
                Charset charset3 = StandardCharsets.UTF_8;
                t(byteArrayOutputStream4, d5.getBytes(charset3).length);
                TreeMap treeMap = bVar5.f5598i;
                t(byteArrayOutputStream4, treeMap.size());
                t(byteArrayOutputStream4, bVar5.h.length);
                s(byteArrayOutputStream4, bVar5.f5593c, 4);
                byteArrayOutputStream4.write(d5.getBytes(charset3));
                for (Integer intValue2 : treeMap.keySet()) {
                    t(byteArrayOutputStream4, intValue2.intValue());
                }
                for (int t3 : bVar5.h) {
                    t(byteArrayOutputStream4, t3);
                }
            }
            return true;
        }
        throw th2;
        throw th5;
        throw th;
        throw th3;
        throw th4;
    }

    public static void o(ByteArrayOutputStream byteArrayOutputStream, C0492b bVar) {
        r(byteArrayOutputStream, bVar);
        int[] iArr = bVar.h;
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = iArr[i2];
            t(byteArrayOutputStream, i4 - i3);
            i2++;
            i3 = i4;
        }
        int i5 = bVar.f5597g;
        byte[] bArr = new byte[((((i5 * 2) + 7) & -8) / 8)];
        for (Map.Entry entry : bVar.f5598i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                int i6 = intValue / 8;
                bArr[i6] = (byte) (bArr[i6] | (1 << (intValue % 8)));
            }
            if ((intValue2 & 4) != 0) {
                int i7 = intValue + i5;
                int i8 = i7 / 8;
                bArr[i8] = (byte) ((1 << (i7 % 8)) | bArr[i8]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void p(ByteArrayOutputStream byteArrayOutputStream, C0492b bVar, String str) {
        Charset charset = StandardCharsets.UTF_8;
        t(byteArrayOutputStream, str.getBytes(charset).length);
        t(byteArrayOutputStream, bVar.f5595e);
        s(byteArrayOutputStream, (long) bVar.f5596f, 4);
        s(byteArrayOutputStream, bVar.f5593c, 4);
        s(byteArrayOutputStream, (long) bVar.f5597g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void q(ByteArrayOutputStream byteArrayOutputStream, int i2, C0492b bVar) {
        int bitCount = Integer.bitCount(i2 & -2);
        int i3 = bVar.f5597g;
        byte[] bArr = new byte[((((bitCount * i3) + 7) & -8) / 8)];
        for (Map.Entry entry : bVar.f5598i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            int i4 = 0;
            for (int i5 = 1; i5 <= 4; i5 <<= 1) {
                if (!(i5 == 1 || (i5 & i2) == 0)) {
                    if ((i5 & intValue2) == i5) {
                        int i6 = (i4 * i3) + intValue;
                        int i7 = i6 / 8;
                        bArr[i7] = (byte) ((1 << (i6 % 8)) | bArr[i7]);
                    }
                    i4++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void r(ByteArrayOutputStream byteArrayOutputStream, C0492b bVar) {
        int i2 = 0;
        for (Map.Entry entry : bVar.f5598i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                t(byteArrayOutputStream, intValue - i2);
                t(byteArrayOutputStream, 0);
                i2 = intValue;
            }
        }
    }

    public static void s(ByteArrayOutputStream byteArrayOutputStream, long j2, int i2) {
        byte[] bArr = new byte[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bArr[i3] = (byte) ((int) ((j2 >> (i3 * 8)) & 255));
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void t(ByteArrayOutputStream byteArrayOutputStream, int i2) {
        s(byteArrayOutputStream, (long) i2, 2);
    }
}
