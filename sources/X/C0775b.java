package x;

/* renamed from: x.b  reason: case insensitive filesystem */
public class C0775b extends C0777d {

    /* renamed from: a  reason: collision with root package name */
    public final double[] f7477a;

    /* renamed from: b  reason: collision with root package name */
    public final C0774a[] f7478b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f7479c = true;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v1, resolved type: x.a[]} */
    /* JADX WARNING: type inference failed for: r0v0, types: [x.b, x.d] */
    /* JADX WARNING: type inference failed for: r8v2, types: [java.lang.Object, x.a] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0775b(int[] r33, double[] r34, double[][] r35) {
        /*
            r32 = this;
            r0 = r32
            r1 = r34
            r0.<init>()
            r2 = 1
            r0.f7479c = r2
            r0.f7477a = r1
            int r3 = r1.length
            int r3 = r3 - r2
            x.a[] r3 = new x.C0774a[r3]
            r0.f7478b = r3
            r3 = 0
            r4 = 0
            r5 = 1
            r6 = 1
        L_0x0016:
            x.a[] r7 = r0.f7478b
            int r8 = r7.length
            if (r4 >= r8) goto L_0x01b0
            r8 = r33[r4]
            r9 = 5
            r10 = 4
            r11 = 3
            if (r8 == 0) goto L_0x003f
            if (r8 == r2) goto L_0x003c
            r12 = 2
            if (r8 == r12) goto L_0x0039
            if (r8 == r11) goto L_0x0032
            if (r8 == r10) goto L_0x0030
            if (r8 == r9) goto L_0x002e
            goto L_0x0040
        L_0x002e:
            r6 = 5
            goto L_0x0040
        L_0x0030:
            r6 = 4
            goto L_0x0040
        L_0x0032:
            if (r5 != r2) goto L_0x0036
            r5 = 2
            goto L_0x0037
        L_0x0036:
            r5 = 1
        L_0x0037:
            r6 = r5
            goto L_0x0040
        L_0x0039:
            r5 = 2
            r6 = 2
            goto L_0x0040
        L_0x003c:
            r5 = 1
            r6 = 1
            goto L_0x0040
        L_0x003f:
            r6 = 3
        L_0x0040:
            x.a r8 = new x.a
            r12 = r1[r4]
            int r14 = r4 + 1
            r16 = r12
            r11 = r1[r14]
            r13 = r35[r4]
            r9 = r13[r3]
            r20 = 1
            r21 = 0
            r2 = r13[r20]
            r13 = r35[r14]
            r0 = r13[r21]
            r22 = r4
            r23 = r5
            r4 = r13[r20]
            r8.<init>()
            r13 = 0
            r8.f7476r = r13
            r21 = r14
            double r13 = r0 - r9
            r24 = r13
            double r13 = r4 - r2
            r26 = 0
            r15 = 1
            if (r6 == r15) goto L_0x0093
            r15 = 4
            if (r6 == r15) goto L_0x0089
            r15 = 5
            if (r6 == r15) goto L_0x0080
            r15 = 0
            r8.f7475q = r15
        L_0x007a:
            r18 = r13
            r13 = r16
            r15 = 1
            goto L_0x0099
        L_0x0080:
            r15 = 0
            int r18 = (r13 > r26 ? 1 : (r13 == r26 ? 0 : -1))
            if (r18 >= 0) goto L_0x0086
            r15 = 1
        L_0x0086:
            r8.f7475q = r15
            goto L_0x007a
        L_0x0089:
            int r15 = (r13 > r26 ? 1 : (r13 == r26 ? 0 : -1))
            if (r15 <= 0) goto L_0x008f
            r15 = 1
            goto L_0x0090
        L_0x008f:
            r15 = 0
        L_0x0090:
            r8.f7475q = r15
            goto L_0x007a
        L_0x0093:
            r8.f7475q = r15
            r18 = r13
            r13 = r16
        L_0x0099:
            r8.f7462c = r13
            r8.f7463d = r11
            double r11 = r11 - r13
            r13 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r13 = r13 / r11
            r8.f7467i = r13
            r16 = r7
            r7 = 3
            if (r7 != r6) goto L_0x00aa
            r8.f7476r = r15
        L_0x00aa:
            boolean r7 = r8.f7476r
            if (r7 != 0) goto L_0x00c3
            double r28 = java.lang.Math.abs(r24)
            r30 = 4562254508917369340(0x3f50624dd2f1a9fc, double:0.001)
            int r7 = (r28 > r30 ? 1 : (r28 == r30 ? 0 : -1))
            if (r7 < 0) goto L_0x00c3
            double r28 = java.lang.Math.abs(r18)
            int r7 = (r28 > r30 ? 1 : (r28 == r30 ? 0 : -1))
            if (r7 >= 0) goto L_0x00c6
        L_0x00c3:
            r15 = 1
            goto L_0x0182
        L_0x00c6:
            r7 = 101(0x65, float:1.42E-43)
            double[] r7 = new double[r7]
            r8.f7460a = r7
            boolean r7 = r8.f7475q
            if (r7 == 0) goto L_0x00d2
            r12 = -1
            goto L_0x00d3
        L_0x00d2:
            r12 = 1
        L_0x00d3:
            double r12 = (double) r12
            double r13 = r24 * r12
            r8.f7468j = r13
            if (r7 == 0) goto L_0x00dc
            r12 = 1
            goto L_0x00dd
        L_0x00dc:
            r12 = -1
        L_0x00dd:
            double r12 = (double) r12
            double r13 = r18 * r12
            r8.f7469k = r13
            if (r7 == 0) goto L_0x00e5
            r9 = r0
        L_0x00e5:
            r8.f7470l = r9
            if (r7 == 0) goto L_0x00eb
            r0 = r2
            goto L_0x00ec
        L_0x00eb:
            r0 = r4
        L_0x00ec:
            r8.f7471m = r0
            double r2 = r2 - r4
            r4 = r26
            r9 = r4
            r12 = r9
            r0 = 0
        L_0x00f4:
            double[] r1 = x.C0774a.f7459s
            r7 = 91
            r14 = 90
            if (r0 >= r7) goto L_0x0131
            r17 = 4636033603912859648(0x4056800000000000, double:90.0)
            r28 = r12
            double r11 = (double) r0
            double r11 = r11 * r17
            double r13 = (double) r14
            double r11 = r11 / r13
            double r11 = java.lang.Math.toRadians(r11)
            double r13 = java.lang.Math.sin(r11)
            double r11 = java.lang.Math.cos(r11)
            double r13 = r13 * r24
            double r11 = r11 * r2
            if (r0 <= 0) goto L_0x0128
            double r9 = r13 - r9
            r17 = r2
            double r2 = r11 - r28
            double r2 = java.lang.Math.hypot(r9, r2)
            double r4 = r4 + r2
            r1[r0] = r4
            goto L_0x012a
        L_0x0128:
            r17 = r2
        L_0x012a:
            int r0 = r0 + 1
            r9 = r13
            r2 = r17
            r12 = r11
            goto L_0x00f4
        L_0x0131:
            r8.f7461b = r4
            r0 = 0
        L_0x0134:
            if (r0 >= r7) goto L_0x013e
            r2 = r1[r0]
            double r2 = r2 / r4
            r1[r0] = r2
            int r0 = r0 + 1
            goto L_0x0134
        L_0x013e:
            r0 = 0
        L_0x013f:
            double[] r2 = r8.f7460a
            int r3 = r2.length
            if (r0 >= r3) goto L_0x0178
            double r3 = (double) r0
            int r5 = r2.length
            r20 = 1
            int r5 = r5 + -1
            double r9 = (double) r5
            double r3 = r3 / r9
            int r5 = java.util.Arrays.binarySearch(r1, r3)
            if (r5 < 0) goto L_0x0159
            double r3 = (double) r5
            double r9 = (double) r14
            double r3 = r3 / r9
            r2[r0] = r3
            r15 = -1
            goto L_0x0175
        L_0x0159:
            r15 = -1
            if (r5 != r15) goto L_0x015f
            r2[r0] = r26
            goto L_0x0175
        L_0x015f:
            int r5 = -r5
            int r7 = r5 + -2
            r20 = 1
            int r5 = r5 + -1
            double r9 = (double) r7
            r11 = r1[r7]
            double r3 = r3 - r11
            r17 = r1[r5]
            double r17 = r17 - r11
            double r3 = r3 / r17
            double r3 = r3 + r9
            double r9 = (double) r14
            double r3 = r3 / r9
            r2[r0] = r3
        L_0x0175:
            int r0 = r0 + 1
            goto L_0x013f
        L_0x0178:
            double r0 = r8.f7461b
            double r2 = r8.f7467i
            double r0 = r0 * r2
            r8.f7472n = r0
            r15 = 1
            goto L_0x01a2
        L_0x0182:
            r8.f7476r = r15
            r8.f7464e = r9
            r8.f7465f = r0
            r8.f7466g = r2
            r8.h = r4
            r4 = r18
            r0 = r24
            double r2 = java.lang.Math.hypot(r4, r0)
            r8.f7461b = r2
            double r2 = r2 * r13
            r8.f7472n = r2
            double r13 = r0 / r11
            r8.f7470l = r13
            double r13 = r4 / r11
            r8.f7471m = r13
        L_0x01a2:
            r16[r22] = r8
            r0 = r32
            r1 = r34
            r4 = r21
            r5 = r23
            r2 = 1
            r3 = 0
            goto L_0x0016
        L_0x01b0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x.C0775b.<init>(int[], double[], double[][]):void");
    }

    public final double b(double d3) {
        boolean z2 = this.f7479c;
        C0774a[] aVarArr = this.f7478b;
        int i2 = 0;
        if (z2) {
            C0774a aVar = aVarArr[0];
            double d4 = aVar.f7462c;
            if (d3 < d4) {
                double d5 = d3 - d4;
                if (aVar.f7476r) {
                    return (d5 * aVarArr[0].f7470l) + aVar.c(d4);
                }
                aVar.g(d4);
                return (aVarArr[0].a() * d5) + aVarArr[0].e();
            } else if (d3 > aVarArr[aVarArr.length - 1].f7463d) {
                double d6 = aVarArr[aVarArr.length - 1].f7463d;
                double d7 = d3 - d6;
                int length = aVarArr.length - 1;
                return (d7 * aVarArr[length].f7470l) + aVarArr[length].c(d6);
            }
        } else {
            double d8 = aVarArr[0].f7462c;
            if (d3 < d8) {
                d3 = d8;
            } else if (d3 > aVarArr[aVarArr.length - 1].f7463d) {
                d3 = aVarArr[aVarArr.length - 1].f7463d;
            }
        }
        while (i2 < aVarArr.length) {
            C0774a aVar2 = aVarArr[i2];
            if (d3 > aVar2.f7463d) {
                i2++;
            } else if (aVar2.f7476r) {
                return aVar2.c(d3);
            } else {
                aVar2.g(d3);
                return aVarArr[i2].e();
            }
        }
        return Double.NaN;
    }

    public final double c(double d3) {
        C0774a[] aVarArr = this.f7478b;
        int i2 = 0;
        double d4 = aVarArr[0].f7462c;
        if (d3 < d4) {
            d3 = d4;
        }
        if (d3 > aVarArr[aVarArr.length - 1].f7463d) {
            d3 = aVarArr[aVarArr.length - 1].f7463d;
        }
        while (i2 < aVarArr.length) {
            C0774a aVar = aVarArr[i2];
            if (d3 > aVar.f7463d) {
                i2++;
            } else if (aVar.f7476r) {
                return aVar.f7470l;
            } else {
                aVar.g(d3);
                return aVarArr[i2].a();
            }
        }
        return Double.NaN;
    }

    public final double[] d() {
        return this.f7477a;
    }

    public void getPos(double d3, double[] dArr) {
        boolean z2 = this.f7479c;
        C0774a[] aVarArr = this.f7478b;
        if (z2) {
            C0774a aVar = aVarArr[0];
            double d4 = aVar.f7462c;
            if (d3 < d4) {
                double d5 = d3 - d4;
                if (aVar.f7476r) {
                    double c3 = aVar.c(d4);
                    C0774a aVar2 = aVarArr[0];
                    dArr[0] = (aVar2.f7470l * d5) + c3;
                    dArr[1] = (d5 * aVarArr[0].f7471m) + aVar2.d(d4);
                    return;
                }
                aVar.g(d4);
                dArr[0] = (aVarArr[0].a() * d5) + aVarArr[0].e();
                dArr[1] = (aVarArr[0].b() * d5) + aVarArr[0].f();
                return;
            } else if (d3 > aVarArr[aVarArr.length - 1].f7463d) {
                double d6 = aVarArr[aVarArr.length - 1].f7463d;
                double d7 = d3 - d6;
                int length = aVarArr.length - 1;
                C0774a aVar3 = aVarArr[length];
                if (aVar3.f7476r) {
                    double c4 = aVar3.c(d6);
                    C0774a aVar4 = aVarArr[length];
                    dArr[0] = (aVar4.f7470l * d7) + c4;
                    dArr[1] = (d7 * aVarArr[length].f7471m) + aVar4.d(d6);
                    return;
                }
                aVar3.g(d3);
                dArr[0] = (aVarArr[length].a() * d7) + aVarArr[length].e();
                dArr[1] = (aVarArr[length].b() * d7) + aVarArr[length].f();
                return;
            }
        } else {
            double d8 = aVarArr[0].f7462c;
            if (d3 < d8) {
                d3 = d8;
            }
            if (d3 > aVarArr[aVarArr.length - 1].f7463d) {
                d3 = aVarArr[aVarArr.length - 1].f7463d;
            }
        }
        int i2 = 0;
        while (i2 < aVarArr.length) {
            C0774a aVar5 = aVarArr[i2];
            if (d3 > aVar5.f7463d) {
                i2++;
            } else if (aVar5.f7476r) {
                dArr[0] = aVar5.c(d3);
                dArr[1] = aVarArr[i2].d(d3);
                return;
            } else {
                aVar5.g(d3);
                dArr[0] = aVarArr[i2].e();
                dArr[1] = aVarArr[i2].f();
                return;
            }
        }
    }

    public void getSlope(double d3, double[] dArr) {
        C0774a[] aVarArr = this.f7478b;
        double d4 = aVarArr[0].f7462c;
        if (d3 < d4) {
            d3 = d4;
        } else if (d3 > aVarArr[aVarArr.length - 1].f7463d) {
            d3 = aVarArr[aVarArr.length - 1].f7463d;
        }
        int i2 = 0;
        while (i2 < aVarArr.length) {
            C0774a aVar = aVarArr[i2];
            if (d3 > aVar.f7463d) {
                i2++;
            } else if (aVar.f7476r) {
                dArr[0] = aVar.f7470l;
                dArr[1] = aVar.f7471m;
                return;
            } else {
                aVar.g(d3);
                dArr[0] = aVarArr[i2].a();
                dArr[1] = aVarArr[i2].b();
                return;
            }
        }
    }

    public void getPos(double d3, float[] fArr) {
        boolean z2 = this.f7479c;
        C0774a[] aVarArr = this.f7478b;
        if (z2) {
            C0774a aVar = aVarArr[0];
            double d4 = aVar.f7462c;
            if (d3 < d4) {
                double d5 = d3 - d4;
                if (aVar.f7476r) {
                    double c3 = aVar.c(d4);
                    C0774a aVar2 = aVarArr[0];
                    fArr[0] = (float) ((aVar2.f7470l * d5) + c3);
                    fArr[1] = (float) ((d5 * aVarArr[0].f7471m) + aVar2.d(d4));
                    return;
                }
                aVar.g(d4);
                fArr[0] = (float) ((aVarArr[0].a() * d5) + aVarArr[0].e());
                fArr[1] = (float) ((aVarArr[0].b() * d5) + aVarArr[0].f());
                return;
            } else if (d3 > aVarArr[aVarArr.length - 1].f7463d) {
                double d6 = aVarArr[aVarArr.length - 1].f7463d;
                double d7 = d3 - d6;
                int length = aVarArr.length - 1;
                C0774a aVar3 = aVarArr[length];
                if (aVar3.f7476r) {
                    double c4 = aVar3.c(d6);
                    C0774a aVar4 = aVarArr[length];
                    fArr[0] = (float) ((aVar4.f7470l * d7) + c4);
                    fArr[1] = (float) ((d7 * aVarArr[length].f7471m) + aVar4.d(d6));
                    return;
                }
                aVar3.g(d3);
                fArr[0] = (float) aVarArr[length].e();
                fArr[1] = (float) aVarArr[length].f();
                return;
            }
        } else {
            double d8 = aVarArr[0].f7462c;
            if (d3 < d8) {
                d3 = d8;
            } else if (d3 > aVarArr[aVarArr.length - 1].f7463d) {
                d3 = aVarArr[aVarArr.length - 1].f7463d;
            }
        }
        int i2 = 0;
        while (i2 < aVarArr.length) {
            C0774a aVar5 = aVarArr[i2];
            if (d3 > aVar5.f7463d) {
                i2++;
            } else if (aVar5.f7476r) {
                fArr[0] = (float) aVar5.c(d3);
                fArr[1] = (float) aVarArr[i2].d(d3);
                return;
            } else {
                aVar5.g(d3);
                fArr[0] = (float) aVarArr[i2].e();
                fArr[1] = (float) aVarArr[i2].f();
                return;
            }
        }
    }
}
