package Q;

import android.text.SpannableStringBuilder;

public final class c {

    /* renamed from: d  reason: collision with root package name */
    public static final j f1449d;

    /* renamed from: e  reason: collision with root package name */
    public static final String f1450e = Character.toString(8206);

    /* renamed from: f  reason: collision with root package name */
    public static final String f1451f = Character.toString(8207);

    /* renamed from: g  reason: collision with root package name */
    public static final c f1452g;
    public static final c h;

    /* renamed from: a  reason: collision with root package name */
    public final boolean f1453a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1454b;

    /* renamed from: c  reason: collision with root package name */
    public final j f1455c;

    static {
        j jVar = k.f1469c;
        f1449d = jVar;
        f1452g = new c(false, 2, jVar);
        h = new c(true, 2, jVar);
    }

    public c(boolean z2, int i2, j jVar) {
        this.f1453a = z2;
        this.f1454b = i2;
        this.f1455c = jVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0085, code lost:
        return 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0086, code lost:
        r3 = r3 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x008c, code lost:
        return 0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int a(java.lang.CharSequence r9) {
        /*
            Q.b r0 = new Q.b
            r0.<init>(r9)
            r9 = 0
            r0.f1447c = r9
            r1 = 0
            r2 = 0
            r3 = 0
        L_0x000b:
            int r4 = r0.f1447c
            int r5 = r0.f1446b
            r6 = 1
            r7 = -1
            if (r4 >= r5) goto L_0x006e
            if (r1 != 0) goto L_0x006e
            java.lang.CharSequence r5 = r0.f1445a
            char r4 = r5.charAt(r4)
            r0.f1448d = r4
            boolean r4 = java.lang.Character.isHighSurrogate(r4)
            if (r4 == 0) goto L_0x0037
            int r4 = r0.f1447c
            int r4 = java.lang.Character.codePointAt(r5, r4)
            int r5 = r0.f1447c
            int r8 = java.lang.Character.charCount(r4)
            int r8 = r8 + r5
            r0.f1447c = r8
            byte r4 = java.lang.Character.getDirectionality(r4)
            goto L_0x004b
        L_0x0037:
            int r4 = r0.f1447c
            int r4 = r4 + r6
            r0.f1447c = r4
            char r4 = r0.f1448d
            r5 = 1792(0x700, float:2.511E-42)
            if (r4 >= r5) goto L_0x0047
            byte[] r5 = Q.b.f1444e
            byte r4 = r5[r4]
            goto L_0x004b
        L_0x0047:
            byte r4 = java.lang.Character.getDirectionality(r4)
        L_0x004b:
            if (r4 == 0) goto L_0x0069
            if (r4 == r6) goto L_0x0066
            r5 = 2
            if (r4 == r5) goto L_0x0066
            r5 = 9
            if (r4 == r5) goto L_0x000b
            switch(r4) {
                case 14: goto L_0x0062;
                case 15: goto L_0x0062;
                case 16: goto L_0x005e;
                case 17: goto L_0x005e;
                case 18: goto L_0x005a;
                default: goto L_0x0059;
            }
        L_0x0059:
            goto L_0x006c
        L_0x005a:
            int r3 = r3 + -1
            r2 = 0
            goto L_0x000b
        L_0x005e:
            int r3 = r3 + 1
            r2 = 1
            goto L_0x000b
        L_0x0062:
            int r3 = r3 + 1
            r2 = -1
            goto L_0x000b
        L_0x0066:
            if (r3 != 0) goto L_0x006c
            goto L_0x0085
        L_0x0069:
            if (r3 != 0) goto L_0x006c
            goto L_0x008b
        L_0x006c:
            r1 = r3
            goto L_0x000b
        L_0x006e:
            if (r1 != 0) goto L_0x0071
            goto L_0x008c
        L_0x0071:
            if (r2 == 0) goto L_0x0074
            return r2
        L_0x0074:
            int r2 = r0.f1447c
            if (r2 <= 0) goto L_0x008c
            byte r2 = r0.a()
            switch(r2) {
                case 14: goto L_0x0089;
                case 15: goto L_0x0089;
                case 16: goto L_0x0083;
                case 17: goto L_0x0083;
                case 18: goto L_0x0080;
                default: goto L_0x007f;
            }
        L_0x007f:
            goto L_0x0074
        L_0x0080:
            int r3 = r3 + 1
            goto L_0x0074
        L_0x0083:
            if (r1 != r3) goto L_0x0086
        L_0x0085:
            return r6
        L_0x0086:
            int r3 = r3 + -1
            goto L_0x0074
        L_0x0089:
            if (r1 != r3) goto L_0x0086
        L_0x008b:
            return r7
        L_0x008c:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: Q.c.a(java.lang.CharSequence):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002c, code lost:
        r1 = r1 - 1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int b(java.lang.CharSequence r6) {
        /*
            Q.b r0 = new Q.b
            r0.<init>(r6)
            int r6 = r0.f1446b
            r0.f1447c = r6
            r6 = 0
            r1 = 0
            r2 = 0
        L_0x000c:
            int r3 = r0.f1447c
            if (r3 <= 0) goto L_0x0040
            byte r3 = r0.a()
            if (r3 == 0) goto L_0x0038
            r4 = 1
            if (r3 == r4) goto L_0x0032
            r5 = 2
            if (r3 == r5) goto L_0x0032
            r5 = 9
            if (r3 == r5) goto L_0x000c
            switch(r3) {
                case 14: goto L_0x002f;
                case 15: goto L_0x002f;
                case 16: goto L_0x0029;
                case 17: goto L_0x0029;
                case 18: goto L_0x0026;
                default: goto L_0x0023;
            }
        L_0x0023:
            if (r2 != 0) goto L_0x000c
            goto L_0x003e
        L_0x0026:
            int r1 = r1 + 1
            goto L_0x000c
        L_0x0029:
            if (r2 != r1) goto L_0x002c
            goto L_0x0034
        L_0x002c:
            int r1 = r1 + -1
            goto L_0x000c
        L_0x002f:
            if (r2 != r1) goto L_0x002c
            goto L_0x003a
        L_0x0032:
            if (r1 != 0) goto L_0x0035
        L_0x0034:
            return r4
        L_0x0035:
            if (r2 != 0) goto L_0x000c
            goto L_0x003e
        L_0x0038:
            if (r1 != 0) goto L_0x003c
        L_0x003a:
            r6 = -1
            return r6
        L_0x003c:
            if (r2 != 0) goto L_0x000c
        L_0x003e:
            r2 = r1
            goto L_0x000c
        L_0x0040:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Q.c.b(java.lang.CharSequence):int");
    }

    public static c c() {
        a aVar = new a();
        int i2 = aVar.f1442b;
        if (i2 != 2 || aVar.f1443c != f1449d) {
            return new c(aVar.f1441a, i2, aVar.f1443c);
        }
        if (aVar.f1441a) {
            return h;
        }
        return f1452g;
    }

    public final SpannableStringBuilder d(CharSequence charSequence, j jVar) {
        j jVar2;
        char c3;
        j jVar3;
        String str;
        if (charSequence == null) {
            return null;
        }
        boolean b3 = jVar.b(charSequence, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i2 = this.f1454b & 2;
        String str2 = "";
        String str3 = f1451f;
        String str4 = f1450e;
        boolean z2 = this.f1453a;
        if (i2 != 0) {
            if (b3) {
                jVar3 = k.f1468b;
            } else {
                jVar3 = k.f1467a;
            }
            boolean b4 = jVar3.b(charSequence, charSequence.length());
            if (!z2 && (b4 || a(charSequence) == 1)) {
                str = str4;
            } else if (!z2 || (b4 && a(charSequence) != -1)) {
                str = str2;
            } else {
                str = str3;
            }
            spannableStringBuilder.append(str);
        }
        if (b3 != z2) {
            if (b3) {
                c3 = 8235;
            } else {
                c3 = 8234;
            }
            spannableStringBuilder.append(c3);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append(8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (b3) {
            jVar2 = k.f1468b;
        } else {
            jVar2 = k.f1467a;
        }
        boolean b5 = jVar2.b(charSequence, charSequence.length());
        if (!z2 && (b5 || b(charSequence) == 1)) {
            str2 = str4;
        } else if (z2 && (!b5 || b(charSequence) == -1)) {
            str2 = str3;
        }
        spannableStringBuilder.append(str2);
        return spannableStringBuilder;
    }
}
