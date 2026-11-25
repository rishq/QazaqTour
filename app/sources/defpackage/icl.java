package defpackage;

import androidx.media3.common.a;
import java.io.EOFException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class icl implements c7c {
    public final long a;
    public final lop b;
    public final ucl c;
    public final cde d;
    public final kx50 e;
    public final eh9 f;
    public e7c g;
    public jbz h;
    public jbz i;
    public int j;
    public f2l k;
    public f2l l;
    public long m;
    public long n;
    public long o;
    public long p;
    public int q;
    public ibv r;
    public boolean s;
    public boolean t;
    public long u;

    public icl(long j) {
        this.a = j;
        this.b = new lop(10);
        this.c = new ucl();
        this.d = new cde();
        this.m = -9223372036854775807L;
        this.e = new kx50((byte) 29);
        eh9 eh9Var = new eh9();
        this.f = eh9Var;
        this.i = eh9Var;
        this.p = -1L;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x023b  */
    /* JADX WARN: Code duplicated, block: B:101:0x0245  */
    /* JADX WARN: Code duplicated, block: B:104:0x0283  */
    /* JADX WARN: Code duplicated, block: B:107:0x0288 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:111:0x0292  */
    /* JADX WARN: Code duplicated, block: B:112:0x029f  */
    /* JADX WARN: Code duplicated, block: B:115:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:117:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:118:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:11:0x004e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:126:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:129:0x0309  */
    /* JADX WARN: Code duplicated, block: B:12:0x0050  */
    /* JADX WARN: Code duplicated, block: B:131:0x030d  */
    /* JADX WARN: Code duplicated, block: B:133:0x0319  */
    /* JADX WARN: Code duplicated, block: B:135:0x031d  */
    /* JADX WARN: Code duplicated, block: B:139:0x0331  */
    /* JADX WARN: Code duplicated, block: B:13:0x0052  */
    /* JADX WARN: Code duplicated, block: B:142:0x0357  */
    /* JADX WARN: Code duplicated, block: B:143:0x035b  */
    /* JADX WARN: Code duplicated, block: B:145:0x0366  */
    /* JADX WARN: Code duplicated, block: B:147:0x0374  */
    /* JADX WARN: Code duplicated, block: B:14:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:150:0x0381  */
    /* JADX WARN: Code duplicated, block: B:153:0x0386 A[LOOP:0: B:144:0x0364->B:153:0x0386, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:158:0x0390  */
    /* JADX WARN: Code duplicated, block: B:160:0x0398  */
    /* JADX WARN: Code duplicated, block: B:162:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:165:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:168:0x03bf A[LOOP:1: B:159:0x0396->B:168:0x03bf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:16:0x0058  */
    /* JADX WARN: Code duplicated, block: B:172:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:173:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:176:0x03ed A[LOOP:2: B:175:0x03eb->B:176:0x03ed, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:180:0x041e  */
    /* JADX WARN: Code duplicated, block: B:181:0x0429 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:182:0x042b  */
    /* JADX WARN: Code duplicated, block: B:183:0x042f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:184:0x0431  */
    /* JADX WARN: Code duplicated, block: B:185:0x0436  */
    /* JADX WARN: Code duplicated, block: B:189:0x046e  */
    /* JADX WARN: Code duplicated, block: B:192:0x0489 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:193:0x048b  */
    /* JADX WARN: Code duplicated, block: B:197:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:199:0x04df  */
    /* JADX WARN: Code duplicated, block: B:19:0x0070  */
    /* JADX WARN: Code duplicated, block: B:201:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:203:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:206:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:208:0x0507  */
    /* JADX WARN: Code duplicated, block: B:209:0x050e  */
    /* JADX WARN: Code duplicated, block: B:211:0x0526  */
    /* JADX WARN: Code duplicated, block: B:213:0x052d  */
    /* JADX WARN: Code duplicated, block: B:214:0x0534  */
    /* JADX WARN: Code duplicated, block: B:216:0x0542  */
    /* JADX WARN: Code duplicated, block: B:218:0x0554  */
    /* JADX WARN: Code duplicated, block: B:222:0x0578  */
    /* JADX WARN: Code duplicated, block: B:224:0x0585  */
    /* JADX WARN: Code duplicated, block: B:226:0x0591 A[PHI: r22
  0x0591: PHI (r22v4 long) = (r22v3 long), (r22v7 long) binds: [B:232:0x05ad, B:225:0x058b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:227:0x0594  */
    /* JADX WARN: Code duplicated, block: B:230:0x05a5 A[PHI: r22
  0x05a5: PHI (r22v5 long) = (r22v3 long), (r22v10 long) binds: [B:229:0x05a3, B:208:0x0507] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:231:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:234:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:23:0x007c  */
    /* JADX WARN: Code duplicated, block: B:248:0x0609  */
    /* JADX WARN: Code duplicated, block: B:257:0x0389 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x038b A[EDGE_INSN: B:258:0x038b->B:155:0x038b BREAK  A[LOOP:0: B:144:0x0364->B:153:0x0386], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x03c4 A[EDGE_INSN: B:259:0x03c4->B:170:0x03c4 BREAK  A[LOOP:1: B:159:0x0396->B:168:0x03bf], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0082  */
    /* JADX WARN: Code duplicated, block: B:260:0x03c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:0x013d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x0116 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    /* JADX WARN: Code duplicated, block: B:28:0x008d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0097  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:40:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:42:0x010d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0110  */
    /* JADX WARN: Code duplicated, block: B:46:0x0113  */
    /* JADX WARN: Code duplicated, block: B:49:0x011a  */
    /* JADX WARN: Code duplicated, block: B:50:0x011f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0124  */
    /* JADX WARN: Code duplicated, block: B:52:0x0129  */
    /* JADX WARN: Code duplicated, block: B:59:0x015e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0164  */
    /* JADX WARN: Code duplicated, block: B:63:0x0180  */
    /* JADX WARN: Code duplicated, block: B:68:0x019c  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b9 A[LOOP:4: B:77:0x01b7->B:78:0x01b9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:83:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:87:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:89:0x0206 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:93:0x020e  */
    /* JADX WARN: Code duplicated, block: B:96:0x022b  */
    /* JADX WARN: Code duplicated, block: B:9:0x0035  */
    @Override // defpackage.c7c
    public final int a(d7c d7cVar, s5d s5dVar) throws Throwable {
        cde cdeVar;
        Throwable th;
        int i;
        int i2;
        long j;
        long j2;
        long j3;
        long j4;
        int i3;
        ibv ibvVar;
        lop lopVar;
        int i4;
        lop lopVar2;
        long j5;
        long position;
        long j6;
        int iC;
        int i5;
        int iM;
        int i6;
        long j7;
        lop lopVar3;
        int i7;
        int i8;
        int i9;
        int iM2;
        lop lopVar4;
        int iM3;
        int iD;
        long jMin;
        long[] jArr;
        lop lopVar5;
        kcl kclVar;
        int iMax;
        int i10;
        u42 u42Var;
        long j8;
        ucl uclVar;
        f2l f2lVar;
        long position2;
        long length;
        long jA;
        long j9;
        long j10;
        int iX;
        ibv y66Var;
        long length2;
        long jA2;
        String strX;
        float fIntBitsToFloat;
        jcl jclVarA;
        jcl jclVarA2;
        long[] jArr2;
        int i11;
        f2l f2lVar2;
        long position3;
        uyq uyqVar;
        e2l[] e2lVarArr;
        int length3;
        int i12;
        e2l e2lVar;
        u4l u4lVar;
        int[] iArr;
        e2l[] e2lVarArr2;
        int length4;
        int i13;
        e2l e2lVar2;
        zly zlyVar;
        char c;
        long jQ;
        int length5;
        long[] jArr3;
        long[] jArr4;
        long j11;
        int i14;
        v4l v4lVar;
        e2l e2lVar3;
        e2l e2lVar4;
        ibv y66Var2;
        f2l f2lVarB;
        f2l f2lVar3;
        nud nudVar;
        long length6;
        long position4;
        long j12;
        long j13;
        int iM4;
        long jV;
        int iG;
        int iG2;
        int iG3;
        long[] jArr5;
        long[] jArr6;
        long j14;
        int i15;
        long j15;
        long jMax;
        lop lopVar6;
        int iZ;
        this.h.getClass();
        String str = va20.a;
        int i16 = this.j;
        cde cdeVar2 = this.d;
        ucl uclVar2 = this.c;
        if (i16 == 0) {
            try {
                i(d7cVar, false);
                ibvVar = this.r;
                th = null;
                lopVar = this.b;
                j = 1000000;
                i4 = 1;
                if (ibvVar == null) {
                    lopVar3 = new lop(uclVar2.c);
                    j2 = 1;
                    d7cVar.J(lopVar3.a, 0, uclVar2.c);
                    i7 = uclVar2.a & 1;
                    i8 = uclVar2.e;
                    if (i7 != 0) {
                        if (i8 != 1) {
                            i9 = 36;
                        } else {
                            i9 = 21;
                        }
                    } else if (i8 != 1) {
                        i9 = 21;
                    } else {
                        i9 = 13;
                    }
                    j5 = 0;
                    if (lopVar3.c >= i9 + 4) {
                        lopVar3.M(i9);
                        iM2 = lopVar3.m();
                        if (iM2 != 1483304551 && iM2 != 1231971951) {
                            if (lopVar3.c >= 40) {
                                lopVar3.M(36);
                                if (lopVar3.m() == 1447187017) {
                                    iM2 = 1447187017;
                                } else {
                                    iM2 = 0;
                                }
                            } else {
                                iM2 = 0;
                            }
                        }
                    } else if (lopVar3.c >= 40) {
                        lopVar3.M(36);
                        if (lopVar3.m() == 1447187017) {
                            iM2 = 1447187017;
                        } else {
                            iM2 = 0;
                        }
                    } else {
                        iM2 = 0;
                    }
                    if (iM2 == 1231971951) {
                        lopVar4 = lopVar;
                        iM3 = lopVar3.m();
                        if ((iM3 & 1) != 0) {
                            iD = lopVar3.D();
                        } else {
                            iD = -1;
                        }
                        if ((iM3 & 2) != 0) {
                            jMin = lopVar3.B();
                        } else {
                            jMin = -1;
                        }
                        if ((iM3 & 4) == 4) {
                            jArr2 = new long[100];
                            for (i11 = 0; i11 < 100; i11++) {
                                jArr2[i11] = lopVar3.z();
                            }
                            jArr = jArr2;
                        } else {
                            jArr = null;
                        }
                        if ((iM3 & 8) != 0) {
                            lopVar5 = lopVar3;
                            lopVar5.N(4);
                        } else {
                            lopVar5 = lopVar3;
                        }
                        if (lopVar5.a() >= 24) {
                            strX = lopVar5.x(9, StandardCharsets.UTF_8);
                            lopVar5.N(2);
                            fIntBitsToFloat = Float.intBitsToFloat(lopVar5.m());
                            int iG4 = lopVar5.G();
                            int iG5 = lopVar5.G();
                            jclVarA = jcl.a(iG4);
                            jclVarA2 = jcl.a(iG5);
                            if (fIntBitsToFloat > 0.0f && jclVarA == null && jclVarA2 == null) {
                                kclVar = null;
                            } else {
                                kclVar = new kcl(fIntBitsToFloat, jclVarA, jclVarA2);
                            }
                            lopVar5.N(2);
                            int iC2 = lopVar5.C();
                            i10 = (16773120 & iC2) >> 12;
                            iMax = iC2 & 4095;
                            if (strX.startsWith("LAME") || strX.startsWith("Lavf") || strX.startsWith("Lavc")) {
                                i10 += 529;
                                iMax = Math.max(0, iMax - 529);
                            }
                        } else {
                            kclVar = null;
                            iMax = -1;
                            i10 = -1;
                        }
                        j8 = iD;
                        u42Var = new u42();
                        ucl uclVar3 = new ucl();
                        uclVar3.a = uclVar2.a;
                        uclVar3.b = uclVar2.b;
                        uclVar3.c = uclVar2.c;
                        uclVar3.d = uclVar2.d;
                        uclVar3.e = uclVar2.e;
                        uclVar3.f = uclVar2.f;
                        uclVar3.g = uclVar2.g;
                        u42Var.c = uclVar3;
                        u42Var.b = j8;
                        u42Var.a = i10;
                        u42Var.d = iMax;
                        uclVar = (ucl) u42Var.c;
                        cdeVar = cdeVar2;
                        if ((cdeVar.a != -1 || cdeVar.b == -1) && i10 != -1 && iMax != -1) {
                            cdeVar.a = i10;
                            cdeVar.b = iMax;
                        }
                        if (kclVar != null) {
                            f2lVar = new f2l(kclVar);
                        } else {
                            f2lVar = null;
                        }
                        this.l = f2lVar;
                        position2 = d7cVar.getPosition();
                        d7cVar.H(uclVar2.c);
                        if (iM2 == 1483304551) {
                            length2 = d7cVar.getLength();
                            jA2 = u42Var.a();
                            if (jA2 == -9223372036854775807L) {
                                y66Var = null;
                            } else {
                                if (jMin != -1 && length2 != -1 && position2 + jMin != length2) {
                                    long j16 = length2 - position2;
                                    StringBuilder sbP = fbu.p(j16, "Data size mismatch between stream (", ") and Xing frame (");
                                    sbP.append(jMin);
                                    sbP.append("), using smaller value.");
                                    sm30.y("XingSeeker", sbP.toString());
                                    jMin = Math.min(jMin, j16);
                                }
                                y66Var = new nb30(position2, uclVar.c, jA2, jMin, jArr);
                            }
                        } else {
                            length = d7cVar.getLength();
                            jA = u42Var.a();
                            if (jA != -9223372036854775807L) {
                                if (jMin != -1) {
                                    length = position2 + jMin;
                                    j9 = jMin - ((long) uclVar.c);
                                } else if (length != -1) {
                                    j9 = (length - position2) - ((long) uclVar.c);
                                } else {
                                    y66Var = null;
                                }
                                j10 = length;
                                iX = z7j.x(j9, jA);
                                if (iX == -2147483647) {
                                    y66Var = null;
                                } else {
                                    y66Var = new y66(j10, position2 + ((long) uclVar.c), iX, j62.E(tsi.E(j9, j8, RoundingMode.HALF_UP)), false, true, jA);
                                }
                            } else {
                                y66Var = null;
                            }
                        }
                    } else if (iM2 != 1447187017) {
                        length6 = d7cVar.getLength();
                        position4 = d7cVar.getPosition();
                        lopVar3.N(6);
                        int iM5 = lopVar3.m();
                        j12 = position4 + ((long) uclVar2.c);
                        j13 = j12 + ((long) iM5);
                        iM4 = lopVar3.m();
                        if (iM4 <= 0) {
                            jV = va20.V(uclVar2.d, (((long) iM4) * ((long) uclVar2.g)) - 1);
                            iG = lopVar3.G();
                            iG2 = lopVar3.G();
                            iG3 = lopVar3.G();
                            lopVar3.N(2);
                            jArr5 = new long[iG];
                            jArr6 = new long[iG];
                            j14 = position4 + ((long) uclVar2.c);
                            i15 = 0;
                            while (true) {
                                if (i15 < iG) {
                                    lopVar4 = lopVar;
                                    if (length6 != -1 || length6 == j13) {
                                        j15 = j13;
                                    } else {
                                        StringBuilder sbP2 = fbu.p(length6, "VBRI data size mismatch: ", ", ");
                                        j15 = j13;
                                        sbP2.append(j15);
                                        sm30.I("VbriSeeker", sbP2.toString());
                                    }
                                    if (j15 != j14) {
                                        StringBuilder sbP3 = fbu.p(j15, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                        sbP3.append(j14);
                                        sbP3.append("\nSeeking will be inaccurate.");
                                        sm30.I("VbriSeeker", sbP3.toString());
                                        jMax = Math.max(j15, j14);
                                    } else {
                                        jMax = j15;
                                    }
                                    y66Var = new ed20(jArr5, jArr6, jV, j12, jMax);
                                    break;
                                }
                                lopVar6 = lopVar3;
                                lopVar4 = lopVar;
                                jArr5[i15] = (((long) i15) * jV) / ((long) iG);
                                jArr6[i15] = j14;
                                if (iG3 != i4) {
                                    iZ = lopVar6.z();
                                } else if (iG3 != 2) {
                                    iZ = lopVar6.G();
                                } else if (iG3 != 3) {
                                    iZ = lopVar6.C();
                                } else {
                                    if (iG3 != 4) {
                                        y66Var = null;
                                        break;
                                    }
                                    iZ = lopVar6.D();
                                }
                                j14 += ((long) iZ) * ((long) iG2);
                                i15++;
                                lopVar = lopVar4;
                                lopVar3 = lopVar6;
                                iG = iG;
                                i4 = 1;
                            }
                        } else {
                            y66Var = null;
                            lopVar4 = lopVar;
                        }
                        d7cVar.H(uclVar2.c);
                        cdeVar = cdeVar2;
                    } else if (iM2 != 1483304551) {
                        d7cVar.l();
                        y66Var = null;
                        lopVar4 = lopVar;
                        cdeVar = cdeVar2;
                    } else {
                        lopVar4 = lopVar;
                        iM3 = lopVar3.m();
                        if ((iM3 & 1) != 0) {
                            iD = lopVar3.D();
                        } else {
                            iD = -1;
                        }
                        if ((iM3 & 2) != 0) {
                            jMin = lopVar3.B();
                        } else {
                            jMin = -1;
                        }
                        if ((iM3 & 4) == 4) {
                            jArr2 = new long[100];
                            while (i11 < 100) {
                                jArr2[i11] = lopVar3.z();
                            }
                            jArr = jArr2;
                        } else {
                            jArr = null;
                        }
                        if ((iM3 & 8) != 0) {
                            lopVar5 = lopVar3;
                            lopVar5.N(4);
                        } else {
                            lopVar5 = lopVar3;
                        }
                        if (lopVar5.a() >= 24) {
                            strX = lopVar5.x(9, StandardCharsets.UTF_8);
                            lopVar5.N(2);
                            fIntBitsToFloat = Float.intBitsToFloat(lopVar5.m());
                            int iG6 = lopVar5.G();
                            int iG7 = lopVar5.G();
                            jclVarA = jcl.a(iG6);
                            jclVarA2 = jcl.a(iG7);
                            if (fIntBitsToFloat > 0.0f) {
                                kclVar = new kcl(fIntBitsToFloat, jclVarA, jclVarA2);
                            } else {
                                kclVar = new kcl(fIntBitsToFloat, jclVarA, jclVarA2);
                            }
                            lopVar5.N(2);
                            int iC3 = lopVar5.C();
                            i10 = (16773120 & iC3) >> 12;
                            iMax = iC3 & 4095;
                            if (strX.startsWith("LAME")) {
                                i10 += 529;
                                iMax = Math.max(0, iMax - 529);
                            } else {
                                i10 += 529;
                                iMax = Math.max(0, iMax - 529);
                            }
                        } else {
                            kclVar = null;
                            iMax = -1;
                            i10 = -1;
                        }
                        j8 = iD;
                        u42Var = new u42();
                        ucl uclVar4 = new ucl();
                        uclVar4.a = uclVar2.a;
                        uclVar4.b = uclVar2.b;
                        uclVar4.c = uclVar2.c;
                        uclVar4.d = uclVar2.d;
                        uclVar4.e = uclVar2.e;
                        uclVar4.f = uclVar2.f;
                        uclVar4.g = uclVar2.g;
                        u42Var.c = uclVar4;
                        u42Var.b = j8;
                        u42Var.a = i10;
                        u42Var.d = iMax;
                        uclVar = (ucl) u42Var.c;
                        cdeVar = cdeVar2;
                        if (cdeVar.a != -1) {
                            cdeVar.a = i10;
                            cdeVar.b = iMax;
                        } else {
                            cdeVar.a = i10;
                            cdeVar.b = iMax;
                        }
                        if (kclVar != null) {
                            f2lVar = new f2l(kclVar);
                        } else {
                            f2lVar = null;
                        }
                        this.l = f2lVar;
                        position2 = d7cVar.getPosition();
                        d7cVar.H(uclVar2.c);
                        if (iM2 == 1483304551) {
                            length2 = d7cVar.getLength();
                            jA2 = u42Var.a();
                            if (jA2 == -9223372036854775807L) {
                                y66Var = null;
                            } else {
                                if (jMin != -1) {
                                    long j17 = length2 - position2;
                                    StringBuilder sbP4 = fbu.p(j17, "Data size mismatch between stream (", ") and Xing frame (");
                                    sbP4.append(jMin);
                                    sbP4.append("), using smaller value.");
                                    sm30.y("XingSeeker", sbP4.toString());
                                    jMin = Math.min(jMin, j17);
                                }
                                y66Var = new nb30(position2, uclVar.c, jA2, jMin, jArr);
                            }
                        } else {
                            length = d7cVar.getLength();
                            jA = u42Var.a();
                            if (jA != -9223372036854775807L) {
                                if (jMin != -1) {
                                    length = position2 + jMin;
                                    j9 = jMin - ((long) uclVar.c);
                                } else if (length != -1) {
                                    j9 = (length - position2) - ((long) uclVar.c);
                                } else {
                                    y66Var = null;
                                }
                                j10 = length;
                                iX = z7j.x(j9, jA);
                                if (iX == -2147483647) {
                                    y66Var = null;
                                } else {
                                    y66Var = new y66(j10, position2 + ((long) uclVar.c), iX, j62.E(tsi.E(j9, j8, RoundingMode.HALF_UP)), false, true, jA);
                                }
                            } else {
                                y66Var = null;
                            }
                        }
                    }
                    f2lVar2 = this.k;
                    position3 = d7cVar.getPosition();
                    if (f2lVar2 == null) {
                        v4lVar = null;
                    } else {
                        uyqVar = uyq.ALWAYS_TRUE;
                        uyqVar.getClass();
                        e2lVarArr = f2lVar2.a;
                        length3 = e2lVarArr.length;
                        i12 = 0;
                        while (true) {
                            if (i12 < length3) {
                                e2lVar = null;
                                break;
                            }
                            e2lVar4 = e2lVarArr[i12];
                            if (u4l.class.isAssignableFrom(e2lVar4.getClass())) {
                                e2lVar = (e2l) u4l.class.cast(e2lVar4);
                                if (!uyqVar.apply(e2lVar)) {
                                    e2lVar = null;
                                }
                            } else {
                                e2lVar = null;
                            }
                            if (e2lVar != null) {
                                break;
                            }
                            i12++;
                        }
                        u4lVar = (u4l) e2lVar;
                        if (u4lVar == null) {
                            v4lVar = null;
                        } else {
                            iArr = u4lVar.e;
                            e2lVarArr2 = f2lVar2.a;
                            length4 = e2lVarArr2.length;
                            i13 = 0;
                            while (true) {
                                if (i13 < length4) {
                                    e2lVar2 = null;
                                    break;
                                }
                                e2lVar3 = e2lVarArr2[i13];
                                if (zly.class.isAssignableFrom(e2lVar3.getClass())) {
                                    e2lVar2 = (e2l) zly.class.cast(e2lVar3);
                                    if (!((zly) e2lVar2).a.equals("TLEN")) {
                                        e2lVar2 = null;
                                    }
                                } else {
                                    e2lVar2 = null;
                                }
                                if (e2lVar2 != null) {
                                    break;
                                }
                                i13++;
                            }
                            zlyVar = (zly) e2lVar2;
                            if (zlyVar == null) {
                                jQ = -9223372036854775807L;
                                c = 0;
                            } else {
                                c = 0;
                                jQ = va20.Q(Long.parseLong((String) zlyVar.c.get(0)));
                            }
                            length5 = iArr.length;
                            int i17 = length5 + 1;
                            jArr3 = new long[i17];
                            jArr4 = new long[i17];
                            jArr3[c] = position3;
                            jArr4[c] = 0;
                            j11 = 0;
                            i14 = 1;
                            while (i14 <= length5) {
                                int i18 = i14 - 1;
                                long j18 = position3 + ((long) (u4lVar.c + iArr[i18]));
                                j11 += (long) (u4lVar.d + u4lVar.f[i18]);
                                jArr3[i14] = j18;
                                jArr4[i14] = j11;
                                i14++;
                                length5 = length5;
                                position3 = j18;
                            }
                            v4lVar = new v4l(jQ, jArr3, jArr4);
                        }
                    }
                    if (this.s) {
                        y66Var2 = new hbv(-9223372036854775807L);
                        lopVar2 = lopVar4;
                    } else {
                        if (v4lVar != null) {
                            y66Var2 = v4lVar;
                            lopVar2 = lopVar4;
                        } else if (y66Var != null) {
                            lopVar2 = lopVar4;
                            y66Var2 = y66Var;
                        } else {
                            lopVar2 = lopVar4;
                            d7cVar.J(lopVar2.a, 0, 4);
                            lopVar2.M(0);
                            uclVar2.a(lopVar2.m());
                            y66Var2 = new y66(d7cVar.getLength(), d7cVar.getPosition(), uclVar2.f, uclVar2.c, false, true, -9223372036854775807L);
                        }
                        if (!(y66Var2 instanceof y66)) {
                            y66Var2.d();
                        }
                    }
                    this.r = y66Var2;
                    this.h.f(y66Var2.g());
                    this.g.m(this.r);
                    f2lVarB = this.k;
                    f2lVar3 = this.l;
                    if (f2lVarB != null) {
                        if (f2lVar3 != null) {
                            f2lVarB = f2lVarB.b(f2lVar3);
                        }
                        f2lVar3 = f2lVarB;
                    }
                    nudVar = new nud();
                    nudVar.n = b4l.n("audio/mpeg");
                    nudVar.o = b4l.n(uclVar2.b);
                    nudVar.p = 4096;
                    nudVar.I = uclVar2.e;
                    nudVar.K = uclVar2.d;
                    nudVar.M = cdeVar.a;
                    nudVar.N = cdeVar.b;
                    nudVar.l = f2lVar3;
                    if (this.r.f() != -2147483647) {
                        nudVar.i = this.r.f();
                    }
                    this.i.d(new a(nudVar));
                    this.o = d7cVar.getPosition();
                } else {
                    lopVar2 = lopVar;
                    cdeVar = cdeVar2;
                    j2 = 1;
                    j5 = 0;
                    if (this.o != 0) {
                        position = d7cVar.getPosition();
                        j6 = this.o;
                        if (position < j6) {
                            d7cVar.H((int) (j6 - position));
                        }
                    }
                }
                if (this.q == 0) {
                    d7cVar.l();
                    if (h(d7cVar)) {
                        j3 = -9223372036854775807L;
                    } else {
                        lopVar2.M(0);
                        iM = lopVar2.m();
                        if (((-128000) & iM) == (((long) this.j) & (-128000))) {
                            j3 = -9223372036854775807L;
                            i6 = 1;
                        } else if (cb60.B(iM) == -1) {
                            i6 = 1;
                            j3 = -9223372036854775807L;
                        } else {
                            uclVar2.a(iM);
                            j3 = -9223372036854775807L;
                            if (this.m == -9223372036854775807L) {
                                this.m = this.r.e(d7cVar.getPosition());
                                j7 = this.a;
                                if (j7 != -9223372036854775807L) {
                                    this.m = (j7 - this.r.e(j5)) + this.m;
                                }
                            }
                            this.q = uclVar2.c;
                            this.p = d7cVar.getPosition() + ((long) uclVar2.c);
                            if (this.r instanceof jig) {
                                long j19 = ((this.n + ((long) uclVar2.g)) * 1000000) / ((long) uclVar2.d);
                                throw null;
                            }
                        }
                        d7cVar.H(i6);
                        this.j = 0;
                        i = -1;
                        i2 = 0;
                    }
                    i = -1;
                    i2 = -1;
                } else {
                    j3 = -9223372036854775807L;
                }
                iC = this.i.c(d7cVar, this.q, true);
                if (iC == -1) {
                    i = -1;
                    i2 = -1;
                } else {
                    i5 = this.q - iC;
                    this.q = i5;
                    if (i5 > 0) {
                        i = -1;
                        i2 = 0;
                    } else {
                        this.i.a(((this.n * 1000000) / ((long) uclVar2.d)) + this.m, 1, uclVar2.c, 0, null);
                        this.n += (long) uclVar2.g;
                        this.q = 0;
                        i2 = 0;
                        i = -1;
                    }
                }
            } catch (EOFException unused) {
                cdeVar = cdeVar2;
                th = null;
                i = -1;
                i2 = -1;
                j = 1000000;
                j2 = 1;
                j3 = -9223372036854775807L;
            }
        } else {
            ibvVar = this.r;
            th = null;
            lopVar = this.b;
            j = 1000000;
            i4 = 1;
            if (ibvVar == null) {
                lopVar3 = new lop(uclVar2.c);
                j2 = 1;
                d7cVar.J(lopVar3.a, 0, uclVar2.c);
                i7 = uclVar2.a & 1;
                i8 = uclVar2.e;
                if (i7 != 0) {
                    if (i8 != 1) {
                        i9 = 36;
                    } else {
                        i9 = 21;
                    }
                } else if (i8 != 1) {
                    i9 = 21;
                } else {
                    i9 = 13;
                }
                j5 = 0;
                if (lopVar3.c >= i9 + 4) {
                    lopVar3.M(i9);
                    iM2 = lopVar3.m();
                    if (iM2 != 1483304551) {
                        if (lopVar3.c >= 40) {
                            lopVar3.M(36);
                            if (lopVar3.m() == 1447187017) {
                                iM2 = 1447187017;
                            } else {
                                iM2 = 0;
                            }
                        } else {
                            iM2 = 0;
                        }
                    }
                } else if (lopVar3.c >= 40) {
                    lopVar3.M(36);
                    if (lopVar3.m() == 1447187017) {
                        iM2 = 1447187017;
                    } else {
                        iM2 = 0;
                    }
                } else {
                    iM2 = 0;
                }
                if (iM2 == 1231971951) {
                    lopVar4 = lopVar;
                    iM3 = lopVar3.m();
                    if ((iM3 & 1) != 0) {
                        iD = lopVar3.D();
                    } else {
                        iD = -1;
                    }
                    if ((iM3 & 2) != 0) {
                        jMin = lopVar3.B();
                    } else {
                        jMin = -1;
                    }
                    if ((iM3 & 4) == 4) {
                        jArr2 = new long[100];
                        while (i11 < 100) {
                            jArr2[i11] = lopVar3.z();
                        }
                        jArr = jArr2;
                    } else {
                        jArr = null;
                    }
                    if ((iM3 & 8) != 0) {
                        lopVar5 = lopVar3;
                        lopVar5.N(4);
                    } else {
                        lopVar5 = lopVar3;
                    }
                    if (lopVar5.a() >= 24) {
                        strX = lopVar5.x(9, StandardCharsets.UTF_8);
                        lopVar5.N(2);
                        fIntBitsToFloat = Float.intBitsToFloat(lopVar5.m());
                        int iG8 = lopVar5.G();
                        int iG9 = lopVar5.G();
                        jclVarA = jcl.a(iG8);
                        jclVarA2 = jcl.a(iG9);
                        if (fIntBitsToFloat > 0.0f) {
                            kclVar = new kcl(fIntBitsToFloat, jclVarA, jclVarA2);
                        } else {
                            kclVar = new kcl(fIntBitsToFloat, jclVarA, jclVarA2);
                        }
                        lopVar5.N(2);
                        int iC4 = lopVar5.C();
                        i10 = (16773120 & iC4) >> 12;
                        iMax = iC4 & 4095;
                        if (strX.startsWith("LAME")) {
                            i10 += 529;
                            iMax = Math.max(0, iMax - 529);
                        } else {
                            i10 += 529;
                            iMax = Math.max(0, iMax - 529);
                        }
                    } else {
                        kclVar = null;
                        iMax = -1;
                        i10 = -1;
                    }
                    j8 = iD;
                    u42Var = new u42();
                    ucl uclVar5 = new ucl();
                    uclVar5.a = uclVar2.a;
                    uclVar5.b = uclVar2.b;
                    uclVar5.c = uclVar2.c;
                    uclVar5.d = uclVar2.d;
                    uclVar5.e = uclVar2.e;
                    uclVar5.f = uclVar2.f;
                    uclVar5.g = uclVar2.g;
                    u42Var.c = uclVar5;
                    u42Var.b = j8;
                    u42Var.a = i10;
                    u42Var.d = iMax;
                    uclVar = (ucl) u42Var.c;
                    cdeVar = cdeVar2;
                    if (cdeVar.a != -1) {
                        cdeVar.a = i10;
                        cdeVar.b = iMax;
                    } else {
                        cdeVar.a = i10;
                        cdeVar.b = iMax;
                    }
                    if (kclVar != null) {
                        f2lVar = new f2l(kclVar);
                    } else {
                        f2lVar = null;
                    }
                    this.l = f2lVar;
                    position2 = d7cVar.getPosition();
                    d7cVar.H(uclVar2.c);
                    if (iM2 == 1483304551) {
                        length2 = d7cVar.getLength();
                        jA2 = u42Var.a();
                        if (jA2 == -9223372036854775807L) {
                            y66Var = null;
                        } else {
                            if (jMin != -1) {
                                long j110 = length2 - position2;
                                StringBuilder sbP5 = fbu.p(j110, "Data size mismatch between stream (", ") and Xing frame (");
                                sbP5.append(jMin);
                                sbP5.append("), using smaller value.");
                                sm30.y("XingSeeker", sbP5.toString());
                                jMin = Math.min(jMin, j110);
                            }
                            y66Var = new nb30(position2, uclVar.c, jA2, jMin, jArr);
                        }
                    } else {
                        length = d7cVar.getLength();
                        jA = u42Var.a();
                        if (jA != -9223372036854775807L) {
                            if (jMin != -1) {
                                length = position2 + jMin;
                                j9 = jMin - ((long) uclVar.c);
                            } else if (length != -1) {
                                j9 = (length - position2) - ((long) uclVar.c);
                            } else {
                                y66Var = null;
                            }
                            j10 = length;
                            iX = z7j.x(j9, jA);
                            if (iX == -2147483647) {
                                y66Var = null;
                            } else {
                                y66Var = new y66(j10, position2 + ((long) uclVar.c), iX, j62.E(tsi.E(j9, j8, RoundingMode.HALF_UP)), false, true, jA);
                            }
                        } else {
                            y66Var = null;
                        }
                    }
                } else if (iM2 != 1447187017) {
                    length6 = d7cVar.getLength();
                    position4 = d7cVar.getPosition();
                    lopVar3.N(6);
                    int iM6 = lopVar3.m();
                    j12 = position4 + ((long) uclVar2.c);
                    j13 = j12 + ((long) iM6);
                    iM4 = lopVar3.m();
                    if (iM4 <= 0) {
                        jV = va20.V(uclVar2.d, (((long) iM4) * ((long) uclVar2.g)) - 1);
                        iG = lopVar3.G();
                        iG2 = lopVar3.G();
                        iG3 = lopVar3.G();
                        lopVar3.N(2);
                        jArr5 = new long[iG];
                        jArr6 = new long[iG];
                        j14 = position4 + ((long) uclVar2.c);
                        i15 = 0;
                        while (true) {
                            if (i15 < iG) {
                                lopVar4 = lopVar;
                                if (length6 != -1) {
                                    j15 = j13;
                                } else {
                                    j15 = j13;
                                }
                                if (j15 != j14) {
                                    StringBuilder sbP6 = fbu.p(j15, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                    sbP6.append(j14);
                                    sbP6.append("\nSeeking will be inaccurate.");
                                    sm30.I("VbriSeeker", sbP6.toString());
                                    jMax = Math.max(j15, j14);
                                } else {
                                    jMax = j15;
                                }
                                y66Var = new ed20(jArr5, jArr6, jV, j12, jMax);
                                break;
                            }
                            lopVar6 = lopVar3;
                            lopVar4 = lopVar;
                            jArr5[i15] = (((long) i15) * jV) / ((long) iG);
                            jArr6[i15] = j14;
                            if (iG3 != i4) {
                                iZ = lopVar6.z();
                            } else if (iG3 != 2) {
                                iZ = lopVar6.G();
                            } else if (iG3 != 3) {
                                iZ = lopVar6.C();
                            } else {
                                if (iG3 != 4) {
                                    y66Var = null;
                                    break;
                                }
                                iZ = lopVar6.D();
                            }
                            j14 += ((long) iZ) * ((long) iG2);
                            i15++;
                            lopVar = lopVar4;
                            lopVar3 = lopVar6;
                            iG = iG;
                            i4 = 1;
                        }
                    } else {
                        y66Var = null;
                        lopVar4 = lopVar;
                    }
                    d7cVar.H(uclVar2.c);
                    cdeVar = cdeVar2;
                } else if (iM2 != 1483304551) {
                    d7cVar.l();
                    y66Var = null;
                    lopVar4 = lopVar;
                    cdeVar = cdeVar2;
                } else {
                    lopVar4 = lopVar;
                    iM3 = lopVar3.m();
                    if ((iM3 & 1) != 0) {
                        iD = lopVar3.D();
                    } else {
                        iD = -1;
                    }
                    if ((iM3 & 2) != 0) {
                        jMin = lopVar3.B();
                    } else {
                        jMin = -1;
                    }
                    if ((iM3 & 4) == 4) {
                        jArr2 = new long[100];
                        while (i11 < 100) {
                            jArr2[i11] = lopVar3.z();
                        }
                        jArr = jArr2;
                    } else {
                        jArr = null;
                    }
                    if ((iM3 & 8) != 0) {
                        lopVar5 = lopVar3;
                        lopVar5.N(4);
                    } else {
                        lopVar5 = lopVar3;
                    }
                    if (lopVar5.a() >= 24) {
                        strX = lopVar5.x(9, StandardCharsets.UTF_8);
                        lopVar5.N(2);
                        fIntBitsToFloat = Float.intBitsToFloat(lopVar5.m());
                        int iG10 = lopVar5.G();
                        int iG11 = lopVar5.G();
                        jclVarA = jcl.a(iG10);
                        jclVarA2 = jcl.a(iG11);
                        if (fIntBitsToFloat > 0.0f) {
                            kclVar = new kcl(fIntBitsToFloat, jclVarA, jclVarA2);
                        } else {
                            kclVar = new kcl(fIntBitsToFloat, jclVarA, jclVarA2);
                        }
                        lopVar5.N(2);
                        int iC5 = lopVar5.C();
                        i10 = (16773120 & iC5) >> 12;
                        iMax = iC5 & 4095;
                        if (strX.startsWith("LAME")) {
                            i10 += 529;
                            iMax = Math.max(0, iMax - 529);
                        } else {
                            i10 += 529;
                            iMax = Math.max(0, iMax - 529);
                        }
                    } else {
                        kclVar = null;
                        iMax = -1;
                        i10 = -1;
                    }
                    j8 = iD;
                    u42Var = new u42();
                    ucl uclVar6 = new ucl();
                    uclVar6.a = uclVar2.a;
                    uclVar6.b = uclVar2.b;
                    uclVar6.c = uclVar2.c;
                    uclVar6.d = uclVar2.d;
                    uclVar6.e = uclVar2.e;
                    uclVar6.f = uclVar2.f;
                    uclVar6.g = uclVar2.g;
                    u42Var.c = uclVar6;
                    u42Var.b = j8;
                    u42Var.a = i10;
                    u42Var.d = iMax;
                    uclVar = (ucl) u42Var.c;
                    cdeVar = cdeVar2;
                    if (cdeVar.a != -1) {
                        cdeVar.a = i10;
                        cdeVar.b = iMax;
                    } else {
                        cdeVar.a = i10;
                        cdeVar.b = iMax;
                    }
                    if (kclVar != null) {
                        f2lVar = new f2l(kclVar);
                    } else {
                        f2lVar = null;
                    }
                    this.l = f2lVar;
                    position2 = d7cVar.getPosition();
                    d7cVar.H(uclVar2.c);
                    if (iM2 == 1483304551) {
                        length2 = d7cVar.getLength();
                        jA2 = u42Var.a();
                        if (jA2 == -9223372036854775807L) {
                            y66Var = null;
                        } else {
                            if (jMin != -1) {
                                long j111 = length2 - position2;
                                StringBuilder sbP7 = fbu.p(j111, "Data size mismatch between stream (", ") and Xing frame (");
                                sbP7.append(jMin);
                                sbP7.append("), using smaller value.");
                                sm30.y("XingSeeker", sbP7.toString());
                                jMin = Math.min(jMin, j111);
                            }
                            y66Var = new nb30(position2, uclVar.c, jA2, jMin, jArr);
                        }
                    } else {
                        length = d7cVar.getLength();
                        jA = u42Var.a();
                        if (jA != -9223372036854775807L) {
                            if (jMin != -1) {
                                length = position2 + jMin;
                                j9 = jMin - ((long) uclVar.c);
                            } else if (length != -1) {
                                j9 = (length - position2) - ((long) uclVar.c);
                            } else {
                                y66Var = null;
                            }
                            j10 = length;
                            iX = z7j.x(j9, jA);
                            if (iX == -2147483647) {
                                y66Var = null;
                            } else {
                                y66Var = new y66(j10, position2 + ((long) uclVar.c), iX, j62.E(tsi.E(j9, j8, RoundingMode.HALF_UP)), false, true, jA);
                            }
                        } else {
                            y66Var = null;
                        }
                    }
                }
                f2lVar2 = this.k;
                position3 = d7cVar.getPosition();
                if (f2lVar2 == null) {
                    v4lVar = null;
                } else {
                    uyqVar = uyq.ALWAYS_TRUE;
                    uyqVar.getClass();
                    e2lVarArr = f2lVar2.a;
                    length3 = e2lVarArr.length;
                    i12 = 0;
                    while (true) {
                        if (i12 < length3) {
                            e2lVar = null;
                            break;
                        }
                        e2lVar4 = e2lVarArr[i12];
                        if (u4l.class.isAssignableFrom(e2lVar4.getClass())) {
                            e2lVar = (e2l) u4l.class.cast(e2lVar4);
                            if (!uyqVar.apply(e2lVar)) {
                                e2lVar = null;
                            }
                        } else {
                            e2lVar = null;
                        }
                        if (e2lVar != null) {
                            break;
                            break;
                        }
                        i12++;
                    }
                    u4lVar = (u4l) e2lVar;
                    if (u4lVar == null) {
                        v4lVar = null;
                    } else {
                        iArr = u4lVar.e;
                        e2lVarArr2 = f2lVar2.a;
                        length4 = e2lVarArr2.length;
                        i13 = 0;
                        while (true) {
                            if (i13 < length4) {
                                e2lVar2 = null;
                                break;
                            }
                            e2lVar3 = e2lVarArr2[i13];
                            if (zly.class.isAssignableFrom(e2lVar3.getClass())) {
                                e2lVar2 = (e2l) zly.class.cast(e2lVar3);
                                if (!((zly) e2lVar2).a.equals("TLEN")) {
                                    e2lVar2 = null;
                                }
                            } else {
                                e2lVar2 = null;
                            }
                            if (e2lVar2 != null) {
                                break;
                                break;
                            }
                            i13++;
                        }
                        zlyVar = (zly) e2lVar2;
                        if (zlyVar == null) {
                            jQ = -9223372036854775807L;
                            c = 0;
                        } else {
                            c = 0;
                            jQ = va20.Q(Long.parseLong((String) zlyVar.c.get(0)));
                        }
                        length5 = iArr.length;
                        int i19 = length5 + 1;
                        jArr3 = new long[i19];
                        jArr4 = new long[i19];
                        jArr3[c] = position3;
                        jArr4[c] = 0;
                        j11 = 0;
                        i14 = 1;
                        while (i14 <= length5) {
                            int i110 = i14 - 1;
                            long j112 = position3 + ((long) (u4lVar.c + iArr[i110]));
                            j11 += (long) (u4lVar.d + u4lVar.f[i110]);
                            jArr3[i14] = j112;
                            jArr4[i14] = j11;
                            i14++;
                            length5 = length5;
                            position3 = j112;
                        }
                        v4lVar = new v4l(jQ, jArr3, jArr4);
                    }
                }
                if (this.s) {
                    y66Var2 = new hbv(-9223372036854775807L);
                    lopVar2 = lopVar4;
                } else {
                    if (v4lVar != null) {
                        y66Var2 = v4lVar;
                        lopVar2 = lopVar4;
                    } else if (y66Var != null) {
                        lopVar2 = lopVar4;
                        y66Var2 = y66Var;
                    } else {
                        lopVar2 = lopVar4;
                        d7cVar.J(lopVar2.a, 0, 4);
                        lopVar2.M(0);
                        uclVar2.a(lopVar2.m());
                        y66Var2 = new y66(d7cVar.getLength(), d7cVar.getPosition(), uclVar2.f, uclVar2.c, false, true, -9223372036854775807L);
                    }
                    if (!(y66Var2 instanceof y66)) {
                        y66Var2.d();
                    }
                }
                this.r = y66Var2;
                this.h.f(y66Var2.g());
                this.g.m(this.r);
                f2lVarB = this.k;
                f2lVar3 = this.l;
                if (f2lVarB != null) {
                    if (f2lVar3 != null) {
                        f2lVarB = f2lVarB.b(f2lVar3);
                    }
                    f2lVar3 = f2lVarB;
                }
                nudVar = new nud();
                nudVar.n = b4l.n("audio/mpeg");
                nudVar.o = b4l.n(uclVar2.b);
                nudVar.p = 4096;
                nudVar.I = uclVar2.e;
                nudVar.K = uclVar2.d;
                nudVar.M = cdeVar.a;
                nudVar.N = cdeVar.b;
                nudVar.l = f2lVar3;
                if (this.r.f() != -2147483647) {
                    nudVar.i = this.r.f();
                }
                this.i.d(new a(nudVar));
                this.o = d7cVar.getPosition();
            } else {
                lopVar2 = lopVar;
                cdeVar = cdeVar2;
                j2 = 1;
                j5 = 0;
                if (this.o != 0) {
                    position = d7cVar.getPosition();
                    j6 = this.o;
                    if (position < j6) {
                        d7cVar.H((int) (j6 - position));
                    }
                }
            }
            if (this.q == 0) {
                d7cVar.l();
                if (h(d7cVar)) {
                    j3 = -9223372036854775807L;
                } else {
                    lopVar2.M(0);
                    iM = lopVar2.m();
                    if (((-128000) & iM) == (((long) this.j) & (-128000))) {
                        j3 = -9223372036854775807L;
                        i6 = 1;
                    } else if (cb60.B(iM) == -1) {
                        i6 = 1;
                        j3 = -9223372036854775807L;
                    } else {
                        uclVar2.a(iM);
                        j3 = -9223372036854775807L;
                        if (this.m == -9223372036854775807L) {
                            this.m = this.r.e(d7cVar.getPosition());
                            j7 = this.a;
                            if (j7 != -9223372036854775807L) {
                                this.m = (j7 - this.r.e(j5)) + this.m;
                            }
                        }
                        this.q = uclVar2.c;
                        this.p = d7cVar.getPosition() + ((long) uclVar2.c);
                        if (this.r instanceof jig) {
                            long j113 = ((this.n + ((long) uclVar2.g)) * 1000000) / ((long) uclVar2.d);
                            throw null;
                        }
                    }
                    d7cVar.H(i6);
                    this.j = 0;
                    i = -1;
                    i2 = 0;
                }
                i = -1;
                i2 = -1;
            } else {
                j3 = -9223372036854775807L;
            }
            iC = this.i.c(d7cVar, this.q, true);
            if (iC == -1) {
                i = -1;
                i2 = -1;
            } else {
                i5 = this.q - iC;
                this.q = i5;
                if (i5 > 0) {
                    i = -1;
                    i2 = 0;
                } else {
                    this.i.a(((this.n * 1000000) / ((long) uclVar2.d)) + this.m, 1, uclVar2.c, 0, null);
                    this.n += (long) uclVar2.g;
                    this.q = 0;
                    i2 = 0;
                    i = -1;
                }
            }
        }
        if (i2 == i) {
            ibv ibvVar2 = this.r;
            if (ibvVar2 instanceof jig) {
                long j20 = this.n - j2;
                if (j20 < 0) {
                    j4 = j3;
                } else {
                    int i20 = cdeVar.a;
                    if (i20 != i && (i3 = cdeVar.b) != i) {
                        j20 = (j20 - ((long) i20)) - ((long) i3);
                    }
                    if (j20 >= 0) {
                        j4 = ((j20 * j) / ((long) uclVar2.d)) + this.m;
                    } else {
                        j4 = j3;
                    }
                }
                if (ibvVar2.g() != j4) {
                    ((jig) this.r).getClass();
                    throw th;
                }
            }
        }
        return i2;
    }

    @Override // defpackage.c7c
    public final boolean b(d7c d7cVar) {
        return i(d7cVar, true);
    }

    @Override // defpackage.c7c
    public final void c(long j, long j2) {
        this.j = 0;
        this.m = -9223372036854775807L;
        this.n = 0L;
        this.q = 0;
        this.p = -1L;
        this.u = j2;
        if (this.r instanceof jig) {
            throw null;
        }
    }

    @Override // defpackage.c7c
    public final void f(e7c e7cVar) {
        this.g = e7cVar;
        jbz jbzVarI = e7cVar.I(0, 1);
        this.h = jbzVarI;
        this.i = jbzVarI;
        this.g.E();
    }

    public final void g() {
        ibv ibvVar = this.r;
        if ((ibvVar instanceof y66) && ((y66) ibvVar).d()) {
            long j = this.p;
            if (j == -1 || j == this.r.c()) {
                return;
            }
            y66 y66Var = (y66) this.r;
            this.r = new y66(this.p, y66Var.b, y66Var.e, y66Var.c, y66Var.g, false, y66Var.i);
            e7c e7cVar = this.g;
            e7cVar.getClass();
            e7cVar.m(this.r);
            jbz jbzVar = this.h;
            jbzVar.getClass();
            jbzVar.f(this.r.g());
        }
    }

    public final boolean h(d7c d7cVar) {
        ibv ibvVar = this.r;
        if (ibvVar != null) {
            long jC = ibvVar.c();
            if (jC == -1 || d7cVar.q() <= jC - 4) {
            }
            return true;
        }
        try {
            return !d7cVar.g(this.b.a, 0, 4, true);
        } catch (EOFException unused) {
        }
    }

    public final boolean i(d7c d7cVar, boolean z) throws EOFException {
        int iQ;
        int i;
        int iB;
        d7cVar.l();
        if (d7cVar.getPosition() == 0) {
            f2l f2lVarP = this.e.p(d7cVar, null, 131072);
            this.k = f2lVarP;
            if (f2lVarP != null) {
                this.d.b(f2lVarP);
            }
            iQ = (int) d7cVar.q();
            if (!z) {
                d7cVar.H(iQ);
            }
            i = 0;
        } else {
            iQ = 0;
            i = 0;
        }
        int i2 = i;
        int i3 = i2;
        while (true) {
            if (h(d7cVar)) {
                if (i2 > 0) {
                    break;
                }
                g();
                k530.g();
                return false;
            }
            lop lopVar = this.b;
            lopVar.M(0);
            int iM = lopVar.m();
            if ((i == 0 || ((-128000) & iM) == (((long) i) & (-128000))) && (iB = cb60.B(iM)) != -1) {
                i2++;
                if (i2 != 1) {
                    if (i2 == 4) {
                        break;
                    }
                } else {
                    this.c.a(iM);
                    i = iM;
                }
                d7cVar.r(iB - 4);
            } else {
                int i4 = i3 + 1;
                if (i3 == 131072) {
                    if (z) {
                        return false;
                    }
                    g();
                    k530.g();
                    return false;
                }
                if (z) {
                    d7cVar.l();
                    d7cVar.r(iQ + i4);
                } else {
                    d7cVar.H(1);
                }
                i2 = 0;
                i3 = i4;
                i = 0;
            }
        }
        if (z) {
            d7cVar.H(iQ + i3);
        } else {
            d7cVar.l();
        }
        this.j = i;
        return true;
    }

    @Override // defpackage.c7c
    public final void release() {
    }

    public icl(int i) {
        this(-9223372036854775807L);
    }
}
