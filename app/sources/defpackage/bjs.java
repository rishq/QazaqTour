package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bjs {
    public final a41 a;
    public final t040 b;
    public final xzi c;
    public final ygl d;
    public boolean e;
    public boolean f;
    public boolean g;
    public k31 h;
    public long i;
    public final dcs j;
    public final mhl k;

    public bjs(a41 a41Var) {
        this.a = a41Var;
        t040 t040Var = new t040((byte) 7, false);
        t040Var.c = new long[192];
        t040Var.e = new long[192];
        this.b = t040Var;
        this.c = new xzi();
        this.d = new ygl();
        this.i = -1L;
        this.j = new dcs((Object) this, (byte) 2);
        this.k = new mhl();
    }

    public static boolean c(w4n w4nVar) {
        zqo zqoVar = w4nVar.M;
        return (zqoVar == null || cn1.V(((p4f) zqoVar).d())) ? false : true;
    }

    public static long f(bvh bvhVar) {
        xs2 xs2Var = bvhVar.G;
        w4n w4nVar = (w4n) xs2Var.e;
        long jD = 0;
        for (w4n w4nVar2 = (smg) xs2Var.d; w4nVar2 != null && w4nVar2 != w4nVar; w4nVar2 = w4nVar2.r) {
            if (c(w4nVar2)) {
                return 9223372034707292159L;
            }
            jD = mug.d(jD, w4nVar2.A);
        }
        return jD;
    }

    public static void j(bvh bvhVar) {
        if (!bvhVar.d || c((w4n) bvhVar.G.e)) {
            return;
        }
        bvhVar.d = false;
        if (bvhVar.f) {
            bvhVar.e = f(bvhVar);
            bvhVar.f = false;
        }
        if (mug.b(bvhVar.e, 9223372034707292159L)) {
            return;
        }
        cil cilVarA = bvhVar.A();
        Object[] objArr = cilVarA.b;
        int i = cilVarA.d;
        for (int i2 = 0; i2 < i; i2++) {
            j((bvh) objArr[i2]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x027e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x0280 A[LOOP:9: B:91:0x0250->B:103:0x0280, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x0289 A[ADDED_TO_REGION, LOOP:12: B:106:0x0289->B:107:0x028b, LOOP_START, PHI: r2
  0x0289: PHI (r2v10 asy) = (r2v8 asy), (r2v11 asy) binds: [B:105:0x0287, B:107:0x028b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:107:0x028b A[LOOP:12: B:106:0x0289->B:107:0x028b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:111:0x0296  */
    /* JADX WARN: Code duplicated, block: B:131:0x0232 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x0283 A[EDGE_INSN: B:132:0x0283->B:104:0x0283 BREAK  A[LOOP:9: B:91:0x0250->B:103:0x0280], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x0283 A[EDGE_INSN: B:133:0x0283->B:104:0x0283 BREAK  A[LOOP:9: B:91:0x0250->B:103:0x0280], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x0278 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b4 A[ADDED_TO_REGION, LOOP:7: B:70:0x01b4->B:71:0x01b6, LOOP_START, PHI: r2 r3
  0x01b4: PHI (r2v17 asy) = (r2v16 asy), (r2v18 asy) binds: [B:69:0x01b2, B:71:0x01b6] A[DONT_GENERATE, DONT_INLINE]
  0x01b4: PHI (r3v5 long) = (r3v4 long), (r3v12 long) binds: [B:69:0x01b2, B:71:0x01b6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:71:0x01b6 A[LOOP:7: B:70:0x01b4->B:71:0x01b6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:82:0x021e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0242  */
    /* JADX WARN: Code duplicated, block: B:90:0x024f  */
    /* JADX WARN: Code duplicated, block: B:93:0x025c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0266  */
    /* JADX WARN: Code duplicated, block: B:97:0x026c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0275 A[LOOP:11: B:98:0x0273->B:99:0x0275, LOOP_END] */
    public final void a() {
        boolean z;
        long j;
        int i;
        long j2;
        long j3;
        long j4;
        Object[] objArr;
        long[] jArr;
        int length;
        asy asyVar;
        int i2;
        long j5;
        int i3;
        int i4;
        asy asyVar2;
        long[] jArr2;
        long[] jArr3;
        int i5;
        int i6;
        int i7;
        long j6;
        long j7;
        float[] fArr;
        asy asyVar3;
        int i8;
        Object[] objArr2;
        long j8;
        long j9;
        i();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = this.e;
        boolean z3 = z2 || this.f;
        t040 t040Var = this.b;
        xzi xziVar = this.c;
        if (z2) {
            this.e = false;
            ygl yglVar = this.d;
            Object[] objArr3 = yglVar.a;
            int i9 = yglVar.b;
            for (int i10 = 0; i10 < i9; i10++) {
                ((Function0) objArr3[i10]).invoke();
            }
            long[] jArr4 = (long[]) t040Var.c;
            int i11 = t040Var.d;
            int i12 = 0;
            while (i12 < jArr4.length - 2 && i12 < i11) {
                long j10 = jArr4[i12 + 2];
                long[] jArr5 = jArr4;
                if ((((int) (j10 >> 60)) & 1) != 0) {
                    long j11 = jArr5[i12];
                    long j12 = jArr5[i12 + 1];
                    asy asyVar4 = (asy) ((jgl) xziVar.e).b(((int) j10) & 33554431);
                    while (asyVar4 != null) {
                        asy asyVar5 = asyVar4.d;
                        boolean z4 = z3;
                        long j13 = asyVar4.g;
                        boolean z5 = jCurrentTimeMillis - j13 >= 0 || j13 == Long.MIN_VALUE;
                        asyVar4.e = j11;
                        asyVar4.f = j12;
                        if (z5) {
                            asyVar4.g = jCurrentTimeMillis;
                            j8 = j11;
                            j9 = j12;
                            asyVar4.a(j8, j9, xziVar.b, xziVar.c, (float[]) xziVar.g);
                        } else {
                            j8 = j11;
                            j9 = j12;
                        }
                        asyVar4 = asyVar5;
                        j11 = j8;
                        j12 = j9;
                        z3 = z4;
                    }
                }
                i12 += 3;
                jArr4 = jArr5;
                z3 = z3;
            }
            z = z3;
            j = 0;
            long[] jArr6 = (long[]) t040Var.c;
            int i13 = t040Var.d;
            for (int i14 = 0; i14 < jArr6.length - 2 && i14 < i13; i14 += 3) {
                int i15 = i14 + 2;
                jArr6[i15] = jArr6[i15] & (-1152921504606846977L);
            }
        } else {
            z = z3;
            j = 0;
        }
        if (this.f) {
            this.f = false;
            long j14 = xziVar.b;
            long j15 = xziVar.c;
            float[] fArr2 = (float[]) xziVar.g;
            int i16 = 8;
            jgl jglVar = (jgl) xziVar.e;
            j2 = 128;
            Object[] objArr4 = jglVar.c;
            long[] jArr7 = jglVar.a;
            int length2 = jArr7.length - 2;
            if (length2 >= 0) {
                int i17 = length2;
                int i18 = 0;
                j3 = 255;
                while (true) {
                    xzi xziVar2 = xziVar;
                    long j16 = jArr7[i18];
                    long j17 = j14;
                    if ((((~j16) << 7) & j16 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i19 = 8 - ((~(i18 - i17)) >>> 31);
                        long j18 = j16;
                        int i20 = 0;
                        while (i20 < i19) {
                            if ((j18 & 255) < 128) {
                                asy asyVar6 = (asy) objArr4[(i18 << 3) + i20];
                                while (asyVar6 != null) {
                                    int i21 = i17;
                                    int i22 = i20;
                                    xzi xziVar3 = xziVar2;
                                    int i23 = i19;
                                    long j19 = j17;
                                    xziVar3.a(asyVar6, j19, j15, fArr2, jCurrentTimeMillis);
                                    asyVar6 = asyVar6.d;
                                    xziVar2 = xziVar3;
                                    i20 = i22;
                                    i17 = i21;
                                    i16 = i16;
                                    objArr4 = objArr4;
                                    j17 = j19;
                                    i19 = i23;
                                }
                            }
                            int i24 = i19;
                            long j20 = j17;
                            Object[] objArr5 = objArr4;
                            int i25 = i16;
                            j18 >>= i25;
                            i16 = i25;
                            i17 = i17;
                            objArr4 = objArr5;
                            xziVar2 = xziVar2;
                            i20++;
                            j17 = j20;
                            i19 = i24;
                        }
                        int i26 = i19;
                        xziVar = xziVar2;
                        i8 = i17;
                        j14 = j17;
                        objArr2 = objArr4;
                        i = i16;
                        if (i26 != i) {
                            break;
                        }
                    } else {
                        xziVar = xziVar2;
                        i8 = i17;
                        j14 = j17;
                        objArr2 = objArr4;
                        i = i16;
                    }
                    if (i18 == i8) {
                        break;
                    }
                    i18++;
                    i16 = i;
                    i17 = i8;
                    objArr4 = objArr2;
                }
            } else {
                i = 8;
            }
            if (z) {
                j6 = xziVar.b;
                j7 = xziVar.c;
                fArr = (float[]) xziVar.g;
                asyVar3 = (asy) xziVar.f;
                if (asyVar3 != null) {
                    while (asyVar3 != null) {
                        bvh bvhVarY0 = ln1.y0(asyVar3.b);
                        long jB = ((a41) evh.a(bvhVarY0)).getRectManager().b(bvhVarY0);
                        asyVar3.e = jB;
                        lok lokVar = bvhVarY0.H.p;
                        asyVar3.f = (((long) (lokVar.c + ((int) (jB & 4294967295L)))) & 4294967295L) | (((long) (lokVar.b + ((int) (jB >> 32)))) << 32);
                        j6 = j6;
                        xziVar.a(asyVar3, j6, j7, fArr, jCurrentTimeMillis);
                        asyVar3 = asyVar3.d;
                    }
                }
            }
            if (this.g) {
                this.g = false;
                jArr2 = (long[]) t040Var.c;
                int i27 = t040Var.d;
                jArr3 = (long[]) t040Var.e;
                i6 = 0;
                for (i5 = 0; i5 < jArr2.length - 2 && i6 < jArr3.length - 2 && i5 < i27; i5 += 3) {
                    i7 = i5 + 2;
                    if (jArr2[i7] != ajs.c) {
                        jArr3[i6] = jArr2[i5];
                        jArr3[i6 + 1] = jArr2[i5 + 1];
                        jArr3[i6 + 2] = jArr2[i7];
                        i6 += 3;
                    }
                }
                t040Var.d = i6;
                t040Var.c = jArr3;
                t040Var.e = jArr2;
            }
            j4 = xziVar.a;
            if (j4 <= jCurrentTimeMillis) {
                jgl jglVar2 = (jgl) xziVar.e;
                objArr = jglVar2.c;
                jArr = jglVar2.a;
                length = jArr.length - 2;
                if (length >= 0) {
                    i2 = 0;
                    while (true) {
                        j5 = jArr[i2];
                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                            if (i2 != length) {
                                break;
                                break;
                            }
                            i2++;
                        } else {
                            i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (i4 = 0; i4 < i3; i4++) {
                                if ((j5 & j3) < j2) {
                                    for (asyVar2 = (asy) objArr[(i2 << 3) + i4]; asyVar2 != null; asyVar2 = asyVar2.d) {
                                    }
                                }
                                j5 >>= i;
                            }
                            if (i3 == i) {
                                break;
                            } else if (i2 != length) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                    }
                }
                asyVar = (asy) xziVar.f;
                if (asyVar != null) {
                    while (asyVar != null) {
                        asyVar = asyVar.d;
                    }
                }
                j4 = -1;
                xziVar.a = -1L;
            }
            if (j4 > j) {
                l();
            }
        }
        i = 8;
        j2 = 128;
        j3 = 255;
        if (z) {
            j6 = xziVar.b;
            j7 = xziVar.c;
            fArr = (float[]) xziVar.g;
            asyVar3 = (asy) xziVar.f;
            if (asyVar3 != null) {
                while (asyVar3 != null) {
                    bvh bvhVarY1 = ln1.y0(asyVar3.b);
                    long jB2 = ((a41) evh.a(bvhVarY1)).getRectManager().b(bvhVarY1);
                    asyVar3.e = jB2;
                    lok lokVar2 = bvhVarY1.H.p;
                    asyVar3.f = (((long) (lokVar2.c + ((int) (jB2 & 4294967295L)))) & 4294967295L) | (((long) (lokVar2.b + ((int) (jB2 >> 32)))) << 32);
                    j6 = j6;
                    xziVar.a(asyVar3, j6, j7, fArr, jCurrentTimeMillis);
                    asyVar3 = asyVar3.d;
                }
            }
        }
        if (this.g) {
            this.g = false;
            jArr2 = (long[]) t040Var.c;
            int i28 = t040Var.d;
            jArr3 = (long[]) t040Var.e;
            i6 = 0;
            while (i5 < jArr2.length - 2) {
                i7 = i5 + 2;
                if (jArr2[i7] != ajs.c) {
                    jArr3[i6] = jArr2[i5];
                    jArr3[i6 + 1] = jArr2[i5 + 1];
                    jArr3[i6 + 2] = jArr2[i7];
                    i6 += 3;
                }
            }
            t040Var.d = i6;
            t040Var.c = jArr3;
            t040Var.e = jArr2;
        }
        j4 = xziVar.a;
        if (j4 <= jCurrentTimeMillis) {
            jgl jglVar3 = (jgl) xziVar.e;
            objArr = jglVar3.c;
            jArr = jglVar3.a;
            length = jArr.length - 2;
            if (length >= 0) {
                i2 = 0;
                while (true) {
                    j5 = jArr[i2];
                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                        if (i2 != length) {
                            break;
                            break;
                        }
                        i2++;
                    } else {
                        i3 = 8 - ((~(i2 - length)) >>> 31);
                        while (i4 < i3) {
                            if ((j5 & j3) < j2) {
                                while (asyVar2 != null) {
                                }
                            }
                            j5 >>= i;
                        }
                        if (i3 == i) {
                            break;
                            break;
                        } else {
                            if (i2 != length) {
                                break;
                                break;
                            }
                            i2++;
                        }
                    }
                }
            }
            asyVar = (asy) xziVar.f;
            if (asyVar != null) {
                while (asyVar != null) {
                    asyVar = asyVar.d;
                }
            }
            j4 = -1;
            xziVar.a = -1L;
        }
        if (j4 > j) {
            l();
        }
    }

    public final long b(bvh bvhVar) {
        long j;
        int i = bvhVar.c & 33554431;
        t040 t040Var = this.b;
        long[] jArr = (long[]) t040Var.c;
        int i2 = t040Var.d;
        int i3 = 0;
        while (true) {
            if (i3 >= jArr.length - 2 || i3 >= i2) {
                j = Long.MAX_VALUE;
                break;
            }
            if ((((int) jArr[i3 + 2]) & 33554431) == i) {
                j = jArr[i3];
                break;
            }
            i3 += 3;
        }
        if (j == Long.MAX_VALUE) {
            return 9223372034707292159L;
        }
        return (((long) ((int) j)) & 4294967295L) | (((long) ((int) (j >> 32))) << 32);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0102  */
    /* JADX WARN: Code duplicated, block: B:33:0x0106  */
    public final void d(bvh bvhVar) {
        boolean z;
        bvh bvhVarW;
        int i;
        boolean z2 = true;
        bvhVar.d = true;
        xs2 xs2Var = bvhVar.G;
        lok lokVar = bvhVar.H.p;
        int iB0 = lokVar.b0();
        float fA0 = lokVar.a0();
        mhl mhlVar = this.k;
        mhlVar.a = 0.0f;
        mhlVar.b = 0.0f;
        mhlVar.c = iB0;
        mhlVar.d = fA0;
        for (w4n w4nVar = (w4n) xs2Var.e; w4nVar != null; w4nVar = w4nVar.r) {
            bvh bvhVar2 = w4nVar.p;
            if (w4nVar == ((w4n) bvhVar2.G.e) && !bvhVar2.d) {
                long jB = b(bvhVar2);
                if (!mug.b(jB, 9223372034707292159L)) {
                    mhlVar.c((((long) Float.floatToRawIntBits((int) (jB >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jB & 4294967295L))) & 4294967295L));
                    break;
                }
            }
            zqo zqoVar = w4nVar.M;
            if (zqoVar != null) {
                float[] fArrD = ((p4f) zqoVar).d();
                if (!cn1.V(fArrD)) {
                    hmk.c(fArrD, mhlVar);
                }
            }
            long j = w4nVar.A;
            mhlVar.c((4294967295L & ((long) Float.floatToRawIntBits((int) (j & 4294967295L)))) | (Float.floatToRawIntBits((int) (j >> 32)) << 32));
        }
        int i2 = (int) mhlVar.a;
        int i3 = (int) mhlVar.b;
        int i4 = (int) mhlVar.c;
        int i5 = (int) mhlVar.d;
        int i6 = bvhVar.c;
        boolean z3 = bvhVar.h;
        bvhVar.h = true;
        t040 t040Var = this.b;
        if (z3) {
            int i7 = i6 & 33554431;
            long[] jArr = (long[]) t040Var.c;
            int i8 = t040Var.d;
            int i9 = 0;
            while (true) {
                if (i9 >= jArr.length - 2 || i9 >= i8) {
                    z = z2;
                    bvhVarW = bvhVar.w();
                    if (bvhVarW != null) {
                        i = bvhVarW.c;
                    } else {
                        i = -1;
                    }
                    t040Var.o(i6, i2, i3, i4, i5, (512 & 32) != 0 ? -1 : i, xs2Var.e(1024), xs2Var.e(16), ((jgl) this.c.e).a(i6), -1);
                } else {
                    int i10 = i9 + 2;
                    long j2 = jArr[i10];
                    z = z2;
                    if ((((int) j2) & 33554431) == i7) {
                        jArr[i9] = (((long) i2) << 32) | (((long) i3) & 4294967295L);
                        jArr[i9 + 1] = (((long) i4) << 32) | (((long) i5) & 4294967295L);
                        jArr[i10] = (((j2 >> 63) & 1) << 60) | j2;
                    } else {
                        i9 += 3;
                        z2 = z;
                    }
                }
            }
        } else {
            z = z2;
            bvhVarW = bvhVar.w();
            if (bvhVarW != null) {
                i = bvhVarW.c;
            } else {
                i = -1;
            }
            t040Var.o(i6, i2, i3, i4, i5, (512 & 32) != 0 ? -1 : i, xs2Var.e(1024), xs2Var.e(16), ((jgl) this.c.e).a(i6), -1);
        }
        bvhVar.g = false;
        this.e = z;
        cil cilVarA = bvhVar.A();
        Object[] objArr = cilVarA.b;
        int i11 = cilVarA.d;
        for (int i12 = 0; i12 < i11; i12++) {
            bvh bvhVar3 = (bvh) objArr[i12];
            if (bvhVar3.J()) {
                d(bvhVar3);
            }
        }
    }

    public final void e(bvh bvhVar) {
        if (bvhVar.h) {
            this.e = true;
            int i = bvhVar.c & 33554431;
            t040 t040Var = this.b;
            long[] jArr = (long[]) t040Var.c;
            int i2 = t040Var.d;
            for (int i3 = 0; i3 < jArr.length - 2 && i3 < i2; i3 += 3) {
                int i4 = i3 + 2;
                long j = jArr[i4];
                if ((((int) j) & 33554431) == i) {
                    jArr[i4] = (((j >> 63) & 1) << 60) | j;
                    break;
                }
            }
        }
        l();
    }

    public final void g(bvh bvhVar) {
        long j;
        boolean zJ = bvhVar.J();
        xs2 xs2Var = bvhVar.G;
        if (zJ && bvhVar.g) {
            bvh bvhVarW = bvhVar.w();
            if (bvhVarW == null || bvhVarW.d) {
                j = bvhVarW == null ? 0L : 9223372034707292159L;
            } else {
                if (bvhVarW.f) {
                    bvhVarW.f = false;
                    bvhVarW.e = f(bvhVarW);
                }
                j = bvhVarW.e;
            }
            w4n w4nVar = (w4n) xs2Var.e;
            if (mug.b(j, 9223372034707292159L) || c(w4nVar)) {
                d(bvhVar);
            } else if (bvhVar.d) {
                d(bvhVar);
                j(bvhVar);
            } else {
                long jD = mug.d(j, w4nVar.A);
                lok lokVar = bvhVar.H.p;
                int iB0 = lokVar.b0();
                int iA0 = lokVar.a0();
                int i = bvhVar.c;
                boolean z = bvhVar.h;
                t040 t040Var = this.b;
                long j2 = 4294967295L;
                if (!z) {
                    bvhVar.h = true;
                    boolean zE = xs2Var.e(1024);
                    boolean zE2 = xs2Var.e(16);
                    boolean zA = ((jgl) this.c.e).a(i);
                    if (bvhVarW != null) {
                        int i2 = bvhVarW.c;
                        int i3 = (int) (jD >> 32);
                        int i4 = (int) (jD & 4294967295L);
                        int i5 = i & 33554431;
                        long[] jArr = (long[]) t040Var.c;
                        for (int i6 = t040Var.d - 3; i6 >= 0; i6 -= 3) {
                            if ((((int) jArr[i6 + 2]) & 33554431) == i2) {
                                long j3 = jArr[i6];
                                int i7 = ((int) (j3 >> 32)) + i3;
                                int i8 = ((int) j3) + i4;
                                t040Var.o(i5, i7, i8, i7 + iB0, i8 + iA0, i2, zE, zE2, zA, i6);
                                break;
                            }
                        }
                    } else {
                        int i9 = (int) (jD >> 32);
                        int i10 = (int) (jD & 4294967295L);
                        t040Var.o(i, i9, i10, i9 + iB0, i10 + iA0, (512 & 32) != 0 ? -1 : 0, zE, zE2, zA, -1);
                    }
                } else if (bvhVarW != null) {
                    int i11 = bvhVarW.c;
                    int i12 = (int) (jD >> 32);
                    int i13 = (int) (jD & 4294967295L);
                    int i14 = i & 33554431;
                    long[] jArr2 = (long[]) t040Var.c;
                    int i15 = t040Var.d;
                    int i16 = 0;
                    loop0: while (i16 < jArr2.length - 2 && i16 < i15) {
                        long j4 = j2;
                        if ((((int) jArr2[i16 + 2]) & 33554431) == i11) {
                            long j5 = jArr2[i16];
                            int i17 = ((int) (j5 >> 32)) + i12;
                            int i18 = ((int) j5) + i13;
                            int i19 = i17 + iB0;
                            int i20 = i18 + iA0;
                            i16 += 3;
                            while (i16 < jArr2.length - 2 && i16 < i15) {
                                int i21 = i16 + 2;
                                int i22 = i11;
                                int i23 = i12;
                                long j6 = jArr2[i21];
                                int i24 = i13;
                                if ((((int) j6) & 33554431) == i14) {
                                    long j7 = jArr2[i16];
                                    long[] jArr3 = jArr2;
                                    int i25 = i17 - ((int) (j7 >> 32));
                                    int i26 = i18 - ((int) j7);
                                    jArr3[i16] = (((long) i18) & j4) | (((long) i17) << 32);
                                    jArr3[i16 + 1] = (((long) i19) << 32) | (((long) i20) & j4);
                                    jArr3[i21] = j6 | (((j6 >> 63) & 1) << 60);
                                    if (i25 != 0 || i26 != 0) {
                                        t040Var.u(i25, i26, (j6 & ajs.b) | (((long) ((i16 + 3) & 33554431)) << 25));
                                        break loop0;
                                    }
                                    break loop0;
                                }
                                i16 += 3;
                                i11 = i22;
                                i12 = i23;
                                i13 = i24;
                            }
                        }
                        i16 += 3;
                        jArr2 = jArr2;
                        j2 = j4;
                        i11 = i11;
                        i12 = i12;
                        i13 = i13;
                    }
                } else {
                    int i27 = (int) (jD >> 32);
                    int i28 = (int) (jD & 4294967295L);
                    int i29 = iB0 + i27;
                    int i30 = i28 + iA0;
                    int i31 = i & 33554431;
                    long[] jArr4 = (long[]) t040Var.c;
                    int i32 = t040Var.d;
                    for (int i33 = 0; i33 < jArr4.length - 2 && i33 < i32; i33 += 3) {
                        int i34 = i33 + 2;
                        long j8 = jArr4[i34];
                        if ((((int) j8) & 33554431) == i31) {
                            long j9 = jArr4[i33];
                            int i35 = i33;
                            jArr4[i35] = (((long) i27) << 32) | (((long) i28) & 4294967295L);
                            jArr4[i35 + 1] = (((long) i29) << 32) | (((long) i30) & 4294967295L);
                            jArr4[i34] = (((j8 >> 63) & 1) << 60) | j8;
                            int i36 = i27 - ((int) (j9 >> 32));
                            int i37 = i28 - ((int) j9);
                            if (!(i36 != 0) && !(i37 != 0)) {
                                break;
                            }
                            t040Var.u(i36, i37, (ajs.b & j8) | (((long) ((i35 + 3) & 33554431)) << 25));
                            break;
                        }
                    }
                }
            }
            bvhVar.g = false;
            this.e = true;
            l();
        }
    }

    public final void h(bvh bvhVar) {
        if (bvhVar.h) {
            int i = bvhVar.c & 33554431;
            t040 t040Var = this.b;
            long[] jArr = (long[]) t040Var.c;
            int i2 = t040Var.d;
            for (int i3 = 0; i3 < jArr.length - 2 && i3 < i2; i3 += 3) {
                int i4 = i3 + 2;
                if ((((int) jArr[i4]) & 33554431) == i) {
                    jArr[i3] = -1;
                    jArr[i3 + 1] = -1;
                    jArr[i4] = ajs.c;
                    break;
                }
            }
            bvhVar.h = false;
            bvhVar.g = true;
            this.e = true;
            this.g = true;
        }
    }

    public final void i() {
        k31 k31Var = this.h;
        if (k31Var != null) {
            this.a.removeCallbacks(k31Var);
            this.h = null;
        }
    }

    public final void k() {
        this.f = this.c.b(0L, 0L, 0, null, 0);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void l() {
        k31 k31Var = this.h;
        boolean z = k31Var != null;
        long j = this.c.a;
        if (j >= 0 || !z) {
            if (this.i == j && z) {
                return;
            }
            a41 a41Var = this.a;
            if (k31Var != null) {
                a41Var.removeCallbacks(k31Var);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jMax = Math.max(j, 16 + jCurrentTimeMillis);
            this.i = jMax;
            k31 k31Var2 = new k31(this.j, (byte) 0);
            a41Var.postDelayed(k31Var2, jMax - jCurrentTimeMillis);
            this.h = k31Var2;
        }
    }

    public final void m(bvh bvhVar, boolean z, boolean z2) {
        if (bvhVar.I()) {
            int i = bvhVar.c & 33554431;
            t040 t040Var = this.b;
            long[] jArr = (long[]) t040Var.c;
            int i2 = t040Var.d;
            for (int i3 = 0; i3 < jArr.length - 2 && i3 < i2; i3 += 3) {
                int i4 = i3 + 2;
                long j = jArr[i4];
                if ((((int) j) & 33554431) == i) {
                    jArr[i4] = ((-6917529027641081857L) & j) | ((z ? 1L : 0L) * 2305843009213693952L) | ((z2 ? 1L : 0L) * 4611686018427387904L);
                    return;
                }
            }
        }
    }

    public final void n(long j, long j2, int i, float[] fArr, int i2) {
        int i3;
        float[] fArr2 = fArr;
        boolean z = true;
        if (fArr2.length < 16) {
            i3 = 0;
        } else {
            i3 = (((fArr2[0] == 1.0f && fArr2[1] == 0.0f && fArr2[2] == 0.0f && fArr2[4] == 0.0f && fArr2[5] == 1.0f && fArr2[6] == 0.0f && fArr2[8] == 0.0f && fArr2[9] == 0.0f && fArr2[10] == 1.0f) ? 1 : 0) << 1) | ((fArr2[12] == 0.0f && fArr2[13] == 0.0f && fArr2[14] == 0.0f && fArr2[15] == 1.0f) ? 1 : 0);
        }
        if ((i3 & 2) != 0) {
            fArr2 = null;
        }
        if (!this.c.b(j, j2, i, fArr2, i2) && !this.f) {
            z = false;
        }
        this.f = z;
    }
}
