package z;

/* renamed from: z.b  reason: case insensitive filesystem */
public class C0818b {
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v0, resolved type: u.m} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: u.m} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v7, resolved type: u.m} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v1, resolved type: u.m} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v2, resolved type: z.g} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v0, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v10, resolved type: z.g} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v3, resolved type: u.m} */
    /* JADX WARNING: type inference failed for: r0v10, types: [u.m] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x01d3  */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x0207  */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x030b A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:186:0x0373 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:241:0x043b  */
    /* JADX WARNING: Removed duplicated region for block: B:250:0x044f  */
    /* JADX WARNING: Removed duplicated region for block: B:251:0x0452  */
    /* JADX WARNING: Removed duplicated region for block: B:254:0x0458  */
    /* JADX WARNING: Removed duplicated region for block: B:295:0x050f  */
    /* JADX WARNING: Removed duplicated region for block: B:309:0x0555  */
    /* JADX WARNING: Removed duplicated region for block: B:310:0x0557  */
    /* JADX WARNING: Removed duplicated region for block: B:313:0x0562  */
    /* JADX WARNING: Removed duplicated region for block: B:314:0x0565  */
    /* JADX WARNING: Removed duplicated region for block: B:317:0x056b  */
    /* JADX WARNING: Removed duplicated region for block: B:318:0x056e  */
    /* JADX WARNING: Removed duplicated region for block: B:320:0x0572  */
    /* JADX WARNING: Removed duplicated region for block: B:325:0x0582  */
    /* JADX WARNING: Removed duplicated region for block: B:347:0x043d A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void applyChainConstraints(z.h r36, u.f r37, java.util.ArrayList<z.g> r38, int r39) {
        /*
            r0 = r36
            r1 = r37
            r10 = r38
            if (r39 != 0) goto L_0x0010
            int r2 = r0.f7791J0
            z.c[] r3 = r0.f7794M0
            r15 = 0
        L_0x000d:
            r13 = r2
            r14 = r3
            goto L_0x0016
        L_0x0010:
            int r2 = r0.f7792K0
            z.c[] r3 = r0.f7793L0
            r15 = 2
            goto L_0x000d
        L_0x0016:
            r2 = 0
        L_0x0017:
            if (r2 >= r13) goto L_0x05ae
            r3 = r14[r2]
            r3.define()
            z.g r4 = r3.f7670a
            if (r10 == 0) goto L_0x0035
            boolean r5 = r10.contains(r4)
            if (r5 == 0) goto L_0x0029
            goto L_0x0035
        L_0x0029:
            r18 = r2
            r30 = r13
            r31 = r14
            r16 = 0
            r17 = 2
            goto L_0x05a0
        L_0x0035:
            z.g r5 = r3.f7672c
            z.g r6 = r3.f7671b
            z.g r7 = r3.f7673d
            z.g r8 = r3.f7674e
            float r9 = r3.f7679k
            z.f[] r12 = r0.f7728W
            r12 = r12[r39]
            z.f r11 = z.C0822f.f7703b
            r18 = r2
            r2 = 1
            if (r12 != r11) goto L_0x004c
            r11 = 1
            goto L_0x004d
        L_0x004c:
            r11 = 0
        L_0x004d:
            if (r39 != 0) goto L_0x0070
            int r12 = r8.f7764q0
            if (r12 != 0) goto L_0x0056
            r19 = 1
            goto L_0x0058
        L_0x0056:
            r19 = 0
        L_0x0058:
            if (r12 != r2) goto L_0x0060
            r17 = 1
        L_0x005c:
            r20 = r9
            r9 = 2
            goto L_0x0063
        L_0x0060:
            r17 = 0
            goto L_0x005c
        L_0x0063:
            if (r12 != r9) goto L_0x0067
            r12 = 1
            goto L_0x0068
        L_0x0067:
            r12 = 0
        L_0x0068:
            r9 = r4
            r21 = r19
            r19 = r17
        L_0x006d:
            r17 = 0
            goto L_0x008c
        L_0x0070:
            r20 = r9
            r9 = 2
            int r12 = r8.f7766r0
            if (r12 != 0) goto L_0x007a
            r17 = 1
            goto L_0x007c
        L_0x007a:
            r17 = 0
        L_0x007c:
            if (r12 != r2) goto L_0x0081
            r19 = 1
            goto L_0x0083
        L_0x0081:
            r19 = 0
        L_0x0083:
            if (r12 != r9) goto L_0x0087
            r12 = 1
            goto L_0x0088
        L_0x0087:
            r12 = 0
        L_0x0088:
            r9 = r4
            r21 = r17
            goto L_0x006d
        L_0x008c:
            z.f r2 = z.C0822f.f7704c
            z.e[] r10 = r0.f7725T
            r23 = r10
            r26 = 0
            if (r17 != 0) goto L_0x016c
            z.e[] r10 = r9.f7725T
            r10 = r10[r15]
            if (r12 == 0) goto L_0x009f
            r25 = 1
            goto L_0x00a1
        L_0x009f:
            r25 = 4
        L_0x00a1:
            int r27 = r10.d()
            r28 = r11
            z.f[] r11 = r9.f7728W
            r11 = r11[r39]
            if (r11 != r2) goto L_0x00b6
            int[] r11 = r9.f7773v
            r11 = r11[r39]
            if (r11 != 0) goto L_0x00b6
            r29 = 1
            goto L_0x00b8
        L_0x00b6:
            r29 = 0
        L_0x00b8:
            z.e r11 = r10.f7699f
            if (r11 == 0) goto L_0x00c4
            if (r9 == r4) goto L_0x00c4
            int r11 = r11.d()
            int r27 = r11 + r27
        L_0x00c4:
            r11 = r27
            if (r12 == 0) goto L_0x00ce
            if (r9 == r4) goto L_0x00ce
            if (r9 == r6) goto L_0x00ce
            r25 = 8
        L_0x00ce:
            r27 = r12
            z.e r12 = r10.f7699f
            if (r12 == 0) goto L_0x010e
            if (r9 != r6) goto L_0x00e3
            r30 = r13
            u.m r13 = r10.f7701i
            u.m r12 = r12.f7701i
            r31 = r14
            r14 = 6
            r1.addGreaterThan(r13, r12, r11, r14)
            goto L_0x00f0
        L_0x00e3:
            r30 = r13
            r31 = r14
            u.m r13 = r10.f7701i
            u.m r12 = r12.f7701i
            r14 = 8
            r1.addGreaterThan(r13, r12, r11, r14)
        L_0x00f0:
            if (r29 == 0) goto L_0x00f6
            if (r27 != 0) goto L_0x00f6
            r25 = 5
        L_0x00f6:
            if (r9 != r6) goto L_0x0102
            if (r27 == 0) goto L_0x0102
            boolean[] r12 = r9.f7727V
            boolean r12 = r12[r39]
            if (r12 == 0) goto L_0x0102
            r12 = 5
            goto L_0x0104
        L_0x0102:
            r12 = r25
        L_0x0104:
            u.m r13 = r10.f7701i
            z.e r10 = r10.f7699f
            u.m r10 = r10.f7701i
            r1.b(r13, r10, r11, r12)
            goto L_0x0112
        L_0x010e:
            r30 = r13
            r31 = r14
        L_0x0112:
            z.e[] r10 = r9.f7725T
            if (r28 == 0) goto L_0x0140
            int r11 = r9.f7756m0
            r14 = 8
            if (r11 == r14) goto L_0x0132
            z.f[] r11 = r9.f7728W
            r11 = r11[r39]
            if (r11 != r2) goto L_0x0132
            int r2 = r15 + 1
            r2 = r10[r2]
            u.m r2 = r2.f7701i
            r11 = r10[r15]
            u.m r11 = r11.f7701i
            r12 = 0
            r13 = 5
            r1.addGreaterThan(r2, r11, r12, r13)
            goto L_0x0133
        L_0x0132:
            r12 = 0
        L_0x0133:
            r2 = r10[r15]
            u.m r2 = r2.f7701i
            r11 = r23[r15]
            u.m r11 = r11.f7701i
            r14 = 8
            r1.addGreaterThan(r2, r11, r12, r14)
        L_0x0140:
            int r2 = r15 + 1
            r2 = r10[r2]
            z.e r2 = r2.f7699f
            if (r2 == 0) goto L_0x0159
            z.g r2 = r2.f7697d
            z.e[] r10 = r2.f7725T
            r10 = r10[r15]
            z.e r10 = r10.f7699f
            if (r10 == 0) goto L_0x0159
            z.g r10 = r10.f7697d
            if (r10 == r9) goto L_0x0157
            goto L_0x0159
        L_0x0157:
            r26 = r2
        L_0x0159:
            if (r26 == 0) goto L_0x015e
            r9 = r26
            goto L_0x0160
        L_0x015e:
            r17 = 1
        L_0x0160:
            r10 = r38
            r12 = r27
            r11 = r28
            r13 = r30
            r14 = r31
            goto L_0x008c
        L_0x016c:
            r28 = r11
            r27 = r12
            r30 = r13
            r31 = r14
            if (r7 == 0) goto L_0x01d0
            z.e[] r9 = r5.f7725T
            int r10 = r15 + 1
            r9 = r9[r10]
            z.e r9 = r9.f7699f
            if (r9 == 0) goto L_0x01d0
            z.e[] r9 = r7.f7725T
            r9 = r9[r10]
            z.f[] r11 = r7.f7728W
            r11 = r11[r39]
            if (r11 != r2) goto L_0x01a6
            int[] r2 = r7.f7773v
            r2 = r2[r39]
            if (r2 != 0) goto L_0x01a6
            if (r27 != 0) goto L_0x01a6
            z.e r2 = r9.f7699f
            z.g r11 = r2.f7697d
            if (r11 != r0) goto L_0x01a6
            u.m r11 = r9.f7701i
            u.m r2 = r2.f7701i
            int r12 = r9.d()
            int r12 = -r12
            r13 = 5
            r1.b(r11, r2, r12, r13)
            goto L_0x01bc
        L_0x01a6:
            r13 = 5
            if (r27 == 0) goto L_0x01bc
            z.e r2 = r9.f7699f
            z.g r11 = r2.f7697d
            if (r11 != r0) goto L_0x01bc
            u.m r11 = r9.f7701i
            u.m r2 = r2.f7701i
            int r12 = r9.d()
            int r12 = -r12
            r14 = 4
            r1.b(r11, r2, r12, r14)
        L_0x01bc:
            u.m r2 = r9.f7701i
            z.e[] r11 = r5.f7725T
            r10 = r11[r10]
            z.e r10 = r10.f7699f
            u.m r10 = r10.f7701i
            int r9 = r9.d()
            int r9 = -r9
            r14 = 6
            r1.addLowerThan(r2, r10, r9, r14)
            goto L_0x01d1
        L_0x01d0:
            r13 = 5
        L_0x01d1:
            if (r28 == 0) goto L_0x01e8
            int r2 = r15 + 1
            r9 = r23[r2]
            u.m r9 = r9.f7701i
            z.e[] r10 = r5.f7725T
            r2 = r10[r2]
            u.m r10 = r2.f7701i
            int r2 = r2.d()
            r14 = 8
            r1.addGreaterThan(r9, r10, r2, r14)
        L_0x01e8:
            java.util.ArrayList r2 = r3.h
            if (r2 == 0) goto L_0x0305
            int r9 = r2.size()
            r10 = 1
            if (r9 <= r10) goto L_0x0305
            boolean r11 = r3.f7682n
            if (r11 == 0) goto L_0x0200
            boolean r11 = r3.f7684p
            if (r11 != 0) goto L_0x0200
            int r11 = r3.f7678j
            float r11 = (float) r11
            r20 = r11
        L_0x0200:
            r14 = r26
            r12 = 0
            r17 = 0
        L_0x0205:
            if (r12 >= r9) goto L_0x0305
            java.lang.Object r22 = r2.get(r12)
            r10 = r22
            z.g r10 = (z.g) r10
            float[] r13 = r10.f7768s0
            r13 = r13[r39]
            r22 = 0
            z.e[] r11 = r10.f7725T
            int r24 = (r13 > r22 ? 1 : (r13 == r22 ? 0 : -1))
            if (r24 >= 0) goto L_0x0233
            boolean r13 = r3.f7684p
            if (r13 == 0) goto L_0x0231
            int r0 = r15 + 1
            r0 = r11[r0]
            u.m r0 = r0.f7701i
            r10 = r11[r15]
            u.m r10 = r10.f7701i
            r11 = 0
            r13 = 4
            r1.b(r0, r10, r11, r13)
            r25 = 4
            goto L_0x0249
        L_0x0231:
            r13 = 1065353216(0x3f800000, float:1.0)
        L_0x0233:
            r25 = 4
            int r24 = (r13 > r22 ? 1 : (r13 == r22 ? 0 : -1))
            if (r24 != 0) goto L_0x0253
            int r0 = r15 + 1
            r0 = r11[r0]
            u.m r0 = r0.f7701i
            r10 = r11[r15]
            u.m r10 = r10.f7701i
            r11 = 0
            r13 = 8
            r1.b(r0, r10, r11, r13)
        L_0x0249:
            r32 = r2
            r29 = r9
            r28 = r12
            r16 = 0
            goto L_0x02f9
        L_0x0253:
            r16 = 0
            if (r14 == 0) goto L_0x02ed
            z.e[] r14 = r14.f7725T
            r0 = r14[r15]
            u.m r0 = r0.f7701i
            int r29 = r15 + 1
            r14 = r14[r29]
            u.m r14 = r14.f7701i
            r32 = r2
            r2 = r11[r15]
            u.m r2 = r2.f7701i
            r11 = r11[r29]
            u.m r11 = r11.f7701i
            r29 = r9
            u.c r9 = r1.g()
            r33 = r10
            r10 = 0
            r9.f6938b = r10
            r22 = 0
            r10 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r34 = (r20 > r22 ? 1 : (r20 == r22 ? 0 : -1))
            if (r34 == 0) goto L_0x0284
            int r34 = (r17 > r13 ? 1 : (r17 == r13 ? 0 : -1))
            if (r34 != 0) goto L_0x028d
        L_0x0284:
            r28 = r12
            r17 = r13
            r10 = 1065353216(0x3f800000, float:1.0)
            r13 = -1082130432(0xffffffffbf800000, float:-1.0)
            goto L_0x02d5
        L_0x028d:
            int r34 = (r17 > r22 ? 1 : (r17 == r22 ? 0 : -1))
            if (r34 != 0) goto L_0x02a2
            u.b r2 = r9.f6940d
            r11 = 1065353216(0x3f800000, float:1.0)
            r2.put(r0, r11)
            u.b r0 = r9.f6940d
            r0.put(r14, r10)
        L_0x029d:
            r28 = r12
            r17 = r13
            goto L_0x02e9
        L_0x02a2:
            r10 = 1065353216(0x3f800000, float:1.0)
            if (r24 != 0) goto L_0x02b3
            u.b r0 = r9.f6940d
            r0.put(r2, r10)
            u.b r0 = r9.f6940d
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0.put(r11, r2)
            goto L_0x029d
        L_0x02b3:
            float r17 = r17 / r20
            float r24 = r13 / r20
            r28 = r12
            float r12 = r17 / r24
            r17 = r13
            u.b r13 = r9.f6940d
            r13.put(r0, r10)
            u.b r0 = r9.f6940d
            r13 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0.put(r14, r13)
            u.b r0 = r9.f6940d
            r0.put(r11, r12)
            u.b r0 = r9.f6940d
            float r10 = -r12
            r0.put(r2, r10)
            goto L_0x02e9
        L_0x02d5:
            u.b r12 = r9.f6940d
            r12.put(r0, r10)
            u.b r0 = r9.f6940d
            r0.put(r14, r13)
            u.b r0 = r9.f6940d
            r0.put(r11, r10)
            u.b r0 = r9.f6940d
            r0.put(r2, r13)
        L_0x02e9:
            r1.addConstraint(r9)
            goto L_0x02f7
        L_0x02ed:
            r32 = r2
            r29 = r9
            r33 = r10
            r28 = r12
            r17 = r13
        L_0x02f7:
            r14 = r33
        L_0x02f9:
            int r12 = r28 + 1
            r9 = r29
            r2 = r32
            r10 = 1
            r13 = 5
            r0 = r36
            goto L_0x0205
        L_0x0305:
            r16 = 0
            r25 = 4
            if (r6 == 0) goto L_0x0310
            if (r6 == r7) goto L_0x0317
            if (r27 == 0) goto L_0x0310
            goto L_0x0317
        L_0x0310:
            r0 = r5
            r10 = r6
            r11 = r7
            r17 = 2
            goto L_0x0371
        L_0x0317:
            z.e[] r0 = r4.f7725T
            r0 = r0[r15]
            z.e[] r2 = r5.f7725T
            int r3 = r15 + 1
            r2 = r2[r3]
            z.e r0 = r0.f7699f
            if (r0 == 0) goto L_0x0328
            u.m r0 = r0.f7701i
            goto L_0x032a
        L_0x0328:
            r0 = r26
        L_0x032a:
            z.e r4 = r2.f7699f
            if (r4 == 0) goto L_0x0331
            u.m r4 = r4.f7701i
            goto L_0x0333
        L_0x0331:
            r4 = r26
        L_0x0333:
            z.e[] r9 = r6.f7725T
            r9 = r9[r15]
            if (r7 == 0) goto L_0x033d
            z.e[] r2 = r7.f7725T
            r2 = r2[r3]
        L_0x033d:
            if (r0 == 0) goto L_0x0368
            if (r4 == 0) goto L_0x0368
            if (r39 != 0) goto L_0x0348
            float r3 = r8.f7750j0
        L_0x0345:
            r8 = r6
            r6 = r4
            goto L_0x034b
        L_0x0348:
            float r3 = r8.f7752k0
            goto L_0x0345
        L_0x034b:
            int r4 = r9.d()
            r10 = r8
            int r8 = r2.d()
            u.m r9 = r9.f7701i
            u.m r2 = r2.f7701i
            r11 = r7
            r7 = r2
            r2 = r9
            r9 = 7
            r17 = r3
            r3 = r0
            r0 = r5
            r5 = r17
            r17 = 2
            r1.addCentering(r2, r3, r4, r5, r6, r7, r8, r9)
            goto L_0x036d
        L_0x0368:
            r0 = r5
            r10 = r6
            r11 = r7
            r17 = 2
        L_0x036d:
            r1 = r37
            goto L_0x0547
        L_0x0371:
            if (r21 == 0) goto L_0x0442
            if (r10 == 0) goto L_0x0442
            int r1 = r3.f7678j
            if (r1 <= 0) goto L_0x0380
            int r2 = r3.f7677i
            if (r2 != r1) goto L_0x0380
            r23 = 1
            goto L_0x0382
        L_0x0380:
            r23 = 0
        L_0x0382:
            r12 = r10
            r13 = r12
        L_0x0384:
            if (r12 == 0) goto L_0x036d
            z.g[] r1 = r12.f7772u0
            r1 = r1[r39]
            r14 = r1
        L_0x038b:
            if (r14 == 0) goto L_0x0398
            int r1 = r14.f7756m0
            r2 = 8
            if (r1 != r2) goto L_0x0398
            z.g[] r1 = r14.f7772u0
            r14 = r1[r39]
            goto L_0x038b
        L_0x0398:
            if (r14 != 0) goto L_0x03a2
            if (r12 != r11) goto L_0x039d
            goto L_0x03a2
        L_0x039d:
            r20 = r13
            r13 = r4
            goto L_0x0434
        L_0x03a2:
            z.e[] r1 = r12.f7725T
            r2 = r1[r15]
            u.m r3 = r2.f7701i
            z.e r5 = r2.f7699f
            if (r5 == 0) goto L_0x03af
            u.m r5 = r5.f7701i
            goto L_0x03b1
        L_0x03af:
            r5 = r26
        L_0x03b1:
            if (r13 == r12) goto L_0x03bc
            z.e[] r5 = r13.f7725T
            int r6 = r15 + 1
            r5 = r5[r6]
            u.m r5 = r5.f7701i
            goto L_0x03cb
        L_0x03bc:
            if (r12 != r10) goto L_0x03cb
            z.e[] r5 = r4.f7725T
            r5 = r5[r15]
            z.e r5 = r5.f7699f
            if (r5 == 0) goto L_0x03c9
            u.m r5 = r5.f7701i
            goto L_0x03cb
        L_0x03c9:
            r5 = r26
        L_0x03cb:
            int r2 = r2.d()
            int r6 = r15 + 1
            r7 = r1[r6]
            int r7 = r7.d()
            if (r14 == 0) goto L_0x03e0
            z.e[] r8 = r14.f7725T
            r8 = r8[r15]
            u.m r9 = r8.f7701i
            goto L_0x03ed
        L_0x03e0:
            z.e[] r8 = r0.f7725T
            r8 = r8[r6]
            z.e r8 = r8.f7699f
            if (r8 == 0) goto L_0x03eb
            u.m r9 = r8.f7701i
            goto L_0x03ed
        L_0x03eb:
            r9 = r26
        L_0x03ed:
            r1 = r1[r6]
            u.m r1 = r1.f7701i
            if (r8 == 0) goto L_0x03f8
            int r8 = r8.d()
            int r7 = r7 + r8
        L_0x03f8:
            z.e[] r8 = r13.f7725T
            r8 = r8[r6]
            int r8 = r8.d()
            int r8 = r8 + r2
            if (r3 == 0) goto L_0x039d
            if (r5 == 0) goto L_0x039d
            if (r9 == 0) goto L_0x039d
            if (r1 == 0) goto L_0x039d
            if (r12 != r10) goto L_0x0413
            z.e[] r2 = r10.f7725T
            r2 = r2[r15]
            int r8 = r2.d()
        L_0x0413:
            if (r12 != r11) goto L_0x041d
            z.e[] r2 = r11.f7725T
            r2 = r2[r6]
            int r7 = r2.d()
        L_0x041d:
            r6 = r9
            if (r23 == 0) goto L_0x0425
            r9 = 8
        L_0x0422:
            r2 = r3
            r3 = r5
            goto L_0x0427
        L_0x0425:
            r9 = 5
            goto L_0x0422
        L_0x0427:
            r5 = 1056964608(0x3f000000, float:0.5)
            r20 = r13
            r13 = r4
            r4 = r8
            r8 = r7
            r7 = r1
            r1 = r37
            r1.addCentering(r2, r3, r4, r5, r6, r7, r8, r9)
        L_0x0434:
            int r1 = r12.f7756m0
            r2 = 8
            if (r1 == r2) goto L_0x043b
            goto L_0x043d
        L_0x043b:
            r12 = r20
        L_0x043d:
            r4 = r13
            r13 = r12
            r12 = r14
            goto L_0x0384
        L_0x0442:
            r13 = r4
            if (r19 == 0) goto L_0x036d
            if (r10 == 0) goto L_0x036d
            int r1 = r3.f7678j
            if (r1 <= 0) goto L_0x0452
            int r2 = r3.f7677i
            if (r2 != r1) goto L_0x0452
            r23 = 1
            goto L_0x0454
        L_0x0452:
            r23 = 0
        L_0x0454:
            r12 = r10
            r14 = r12
        L_0x0456:
            if (r12 == 0) goto L_0x04f4
            z.g[] r1 = r12.f7772u0
            r1 = r1[r39]
        L_0x045c:
            if (r1 == 0) goto L_0x0469
            int r2 = r1.f7756m0
            r3 = 8
            if (r2 != r3) goto L_0x0469
            z.g[] r1 = r1.f7772u0
            r1 = r1[r39]
            goto L_0x045c
        L_0x0469:
            if (r12 == r10) goto L_0x04e7
            if (r12 == r11) goto L_0x04e7
            if (r1 == 0) goto L_0x04e7
            if (r1 != r11) goto L_0x0473
            r1 = r26
        L_0x0473:
            z.e[] r2 = r12.f7725T
            r3 = r2[r15]
            r4 = r2
            u.m r2 = r3.f7701i
            z.e[] r5 = r14.f7725T
            int r6 = r15 + 1
            r5 = r5[r6]
            u.m r5 = r5.f7701i
            int r3 = r3.d()
            r7 = r4[r6]
            int r7 = r7.d()
            if (r1 == 0) goto L_0x049e
            z.e[] r4 = r1.f7725T
            r4 = r4[r15]
            u.m r8 = r4.f7701i
            z.e r9 = r4.f7699f
            if (r9 == 0) goto L_0x049b
            u.m r9 = r9.f7701i
            goto L_0x04b3
        L_0x049b:
            r9 = r26
            goto L_0x04b3
        L_0x049e:
            z.e[] r8 = r11.f7725T
            r8 = r8[r15]
            if (r8 == 0) goto L_0x04a7
            u.m r9 = r8.f7701i
            goto L_0x04a9
        L_0x04a7:
            r9 = r26
        L_0x04a9:
            r4 = r4[r6]
            u.m r4 = r4.f7701i
            r35 = r9
            r9 = r4
            r4 = r8
            r8 = r35
        L_0x04b3:
            if (r4 == 0) goto L_0x04ba
            int r4 = r4.d()
            int r7 = r7 + r4
        L_0x04ba:
            z.e[] r4 = r14.f7725T
            r4 = r4[r6]
            int r4 = r4.d()
            int r4 = r4 + r3
            r6 = r8
            r8 = r7
            r7 = r9
            if (r23 == 0) goto L_0x04cb
            r9 = 8
            goto L_0x04cc
        L_0x04cb:
            r9 = 4
        L_0x04cc:
            if (r2 == 0) goto L_0x04e0
            if (r5 == 0) goto L_0x04e0
            if (r6 == 0) goto L_0x04e0
            if (r7 == 0) goto L_0x04e0
            r3 = r5
            r5 = 1056964608(0x3f000000, float:0.5)
            r20 = r1
            r1 = r37
            r1.addCentering(r2, r3, r4, r5, r6, r7, r8, r9)
            r2 = r1
            goto L_0x04e4
        L_0x04e0:
            r2 = r37
            r20 = r1
        L_0x04e4:
            r6 = r20
            goto L_0x04ea
        L_0x04e7:
            r2 = r37
            r6 = r1
        L_0x04ea:
            int r1 = r12.f7756m0
            r3 = 8
            if (r1 == r3) goto L_0x04f1
            r14 = r12
        L_0x04f1:
            r12 = r6
            goto L_0x0456
        L_0x04f4:
            r2 = r37
            z.e[] r1 = r10.f7725T
            r1 = r1[r15]
            z.e[] r3 = r13.f7725T
            r3 = r3[r15]
            z.e r3 = r3.f7699f
            z.e[] r4 = r11.f7725T
            int r5 = r15 + 1
            r12 = r4[r5]
            z.e[] r4 = r0.f7725T
            r4 = r4[r5]
            z.e r13 = r4.f7699f
            r9 = 5
            if (r3 == 0) goto L_0x051c
            if (r10 == r11) goto L_0x051e
            u.m r4 = r1.f7701i
            u.m r3 = r3.f7701i
            int r1 = r1.d()
            r2.b(r4, r3, r1, r9)
        L_0x051c:
            r1 = r2
            goto L_0x0537
        L_0x051e:
            if (r13 == 0) goto L_0x051c
            u.m r2 = r1.f7701i
            u.m r3 = r3.f7701i
            int r4 = r1.d()
            u.m r6 = r12.f7701i
            u.m r7 = r13.f7701i
            int r8 = r12.d()
            r5 = 1056964608(0x3f000000, float:0.5)
            r1 = r37
            r1.addCentering(r2, r3, r4, r5, r6, r7, r8, r9)
        L_0x0537:
            if (r13 == 0) goto L_0x0547
            if (r10 == r11) goto L_0x0547
            u.m r2 = r12.f7701i
            u.m r3 = r13.f7701i
            int r4 = r12.d()
            int r4 = -r4
            r1.b(r2, r3, r4, r9)
        L_0x0547:
            if (r21 != 0) goto L_0x054b
            if (r19 == 0) goto L_0x05a0
        L_0x054b:
            if (r10 == 0) goto L_0x05a0
            if (r10 == r11) goto L_0x05a0
            z.e[] r2 = r10.f7725T
            r3 = r2[r15]
            if (r11 != 0) goto L_0x0557
            r6 = r10
            goto L_0x0558
        L_0x0557:
            r6 = r11
        L_0x0558:
            int r4 = r15 + 1
            z.e[] r5 = r6.f7725T
            r7 = r5[r4]
            z.e r8 = r3.f7699f
            if (r8 == 0) goto L_0x0565
            u.m r8 = r8.f7701i
            goto L_0x0567
        L_0x0565:
            r8 = r26
        L_0x0567:
            z.e r9 = r7.f7699f
            if (r9 == 0) goto L_0x056e
            u.m r9 = r9.f7701i
            goto L_0x0570
        L_0x056e:
            r9 = r26
        L_0x0570:
            if (r0 == r6) goto L_0x0580
            z.e[] r0 = r0.f7725T
            r0 = r0[r4]
            z.e r0 = r0.f7699f
            if (r0 == 0) goto L_0x057e
            u.m r0 = r0.f7701i
            r26 = r0
        L_0x057e:
            r9 = r26
        L_0x0580:
            if (r10 != r6) goto L_0x0584
            r7 = r2[r4]
        L_0x0584:
            if (r8 == 0) goto L_0x05a0
            if (r9 == 0) goto L_0x05a0
            r0 = r4
            int r4 = r3.d()
            r0 = r5[r0]
            int r0 = r0.d()
            u.m r2 = r3.f7701i
            u.m r7 = r7.f7701i
            r6 = r9
            r9 = 5
            r5 = 1056964608(0x3f000000, float:0.5)
            r3 = r8
            r8 = r0
            r1.addCentering(r2, r3, r4, r5, r6, r7, r8, r9)
        L_0x05a0:
            int r2 = r18 + 1
            r0 = r36
            r1 = r37
            r10 = r38
            r13 = r30
            r14 = r31
            goto L_0x0017
        L_0x05ae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z.C0818b.applyChainConstraints(z.h, u.f, java.util.ArrayList, int):void");
    }
}
