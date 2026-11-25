package defpackage;

import androidx.media3.common.ParserException;
import androidx.media3.common.a;
import com.google.android.gms.internal.ads.zzaz;
import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tq20 implements uq20, uz30 {
    public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public static final int[] o = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] p = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public final int a;
    public final byte[] b;
    public final int c;
    public int d;
    public long e;
    public int f;
    public long g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final Object k;
    public final Object l;

    public tq20(e7c e7cVar, jbz jbzVar, xq20 xq20Var) throws ParserException {
        this.h = e7cVar;
        this.i = jbzVar;
        this.j = xq20Var;
        int i = xq20Var.b;
        int iMax = Math.max(1, i / 10);
        this.c = iMax;
        lop lopVar = new lop((byte[]) xq20Var.f);
        lopVar.s();
        int iS = lopVar.s();
        this.a = iS;
        int i2 = xq20Var.a;
        int i3 = xq20Var.c;
        int i4 = (((i3 - (i2 * 4)) * 8) / (xq20Var.d * i2)) + 1;
        if (iS != i4) {
            throw ParserException.a("Expected frames per block: " + i4 + "; got: " + iS, null);
        }
        int iG = va20.g(iMax, iS);
        this.b = new byte[iG * i3];
        this.k = new lop(iS * 2 * i2 * iG);
        int i5 = ((i3 * i) * 8) / iS;
        nud nudVar = new nud();
        nudVar.o = b4l.n("audio/raw");
        nudVar.i = i5;
        nudVar.j = i5;
        nudVar.p = iMax * 2 * i2;
        nudVar.I = i2;
        int i6 = xq20Var.e;
        nudVar.J = i6 == 0 ? -1 : i6 << 2;
        nudVar.K = i;
        nudVar.L = 2;
        this.l = new a(nudVar);
    }

    @Override // defpackage.uz30
    public void a(long j) {
        this.d = 0;
        this.e = j;
        this.f = 0;
        this.g = 0L;
    }

    @Override // defpackage.uq20
    public void b(int i, long j) {
        yq20 yq20Var = new yq20((xq20) this.j, this.a, i, j);
        ((e7c) this.h).m(yq20Var);
        jbz jbzVar = (jbz) this.i;
        jbzVar.d((a) this.l);
        jbzVar.f(yq20Var.e);
    }

    @Override // defpackage.uq20
    public void c(long j) {
        this.d = 0;
        this.e = j;
        this.f = 0;
        this.g = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0050  */
    /* JADX WARN: Code duplicated, block: B:18:0x0053  */
    /* JADX WARN: Code duplicated, block: B:21:0x0058  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:26:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:36:0x013b  */
    /* JADX WARN: Code duplicated, block: B:42:0x004b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x002d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0042 -> B:4:0x0026). Please report as a decompilation issue!!! */
    @Override // defpackage.uq20
    public boolean d(d7c d7cVar, long j) {
        byte[] bArr;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        byte[] bArr2;
        int i7;
        int i8;
        int iJ;
        int iMin;
        int[] iArr;
        int i9;
        int i10;
        int i11;
        byte b;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        lop lopVar = (lop) this.k;
        int i18 = this.f;
        xq20 xq20Var = (xq20) this.j;
        int i19 = i18 / (xq20Var.a * 2);
        int i20 = this.c;
        int i21 = this.a;
        int iG = va20.g(i20 - i19, i21);
        int i22 = xq20Var.c;
        int i23 = iG * i22;
        boolean z = j == 0;
        while (true) {
            bArr = this.b;
            if (z && (i16 = this.d) < i23) {
                i17 = d7cVar.read(bArr, this.d, (int) Math.min(i23 - i16, j));
                if (i17 == -1) {
                    break;
                }
                this.d += i17;
                bArr = this.b;
                if (z) {
                }
            }
            i = this.d / i22;
            if (i > 0) {
                i3 = 0;
                while (i3 < i) {
                    i5 = 0;
                    while (true) {
                        i6 = xq20Var.a;
                        if (i5 < i6) {
                            bArr2 = lopVar.a;
                            int i24 = (i5 * 4) + (i3 * i22);
                            i7 = (i6 * 4) + i24;
                            i8 = (i22 / i6) - 4;
                            iJ = (short) ((bArr[i24] & 255) | ((bArr[i24 + 1] & 255) << 8));
                            int i25 = i;
                            iMin = Math.min(bArr[i24 + 2] & 255, 88);
                            iArr = n;
                            i9 = iArr[iMin];
                            i10 = ((i3 * i21 * i6) + i5) * 2;
                            bArr2[i10] = (byte) (iJ & 255);
                            bArr2[i10 + 1] = (byte) (iJ >> 8);
                            int i26 = i3;
                            i11 = 0;
                            while (i11 < i8 * 2) {
                                b = bArr[((i11 / 8) * i6 * 4) + i7 + ((i11 / 2) % 4)];
                                i12 = i11;
                                i13 = b & 255;
                                if (i12 % 2 == 0) {
                                    i14 = b & 15;
                                } else {
                                    i14 = i13 >> 4;
                                }
                                i15 = ((((i14 & 7) * 2) + 1) * i9) >> 3;
                                if ((i14 & 8) != 0) {
                                    i15 = -i15;
                                }
                                iJ = va20.j(iJ + i15, -32768, 32767);
                                i10 = (i6 * 2) + i10;
                                bArr2[i10] = (byte) (iJ & 255);
                                bArr2[i10 + 1] = (byte) (iJ >> 8);
                                iMin = va20.j(iMin + m[i14], 0, 88);
                                i9 = iArr[iMin];
                                i11 = i12 + 1;
                            }
                            i5++;
                            i = i25;
                            i3 = i26;
                        }
                    }
                    i3++;
                }
                int i27 = i;
                int i28 = i21 * i27 * 2 * xq20Var.a;
                lopVar.M(0);
                lopVar.L(i28);
                this.d -= i27 * i22;
                int i29 = lopVar.c;
                ((jbz) this.i).g(i29, lopVar);
                i4 = this.f + i29;
                this.f = i4;
                if (i4 / (xq20Var.a * 2) >= i20) {
                    g(i20);
                }
            }
            if (z && (i2 = this.f / (xq20Var.a * 2)) > 0) {
                g(i2);
            }
            return z;
        }
        while (true) {
            bArr = this.b;
            if (z) {
            }
            i = this.d / i22;
            if (i > 0) {
                i3 = 0;
                while (i3 < i) {
                    i5 = 0;
                    while (true) {
                        i6 = xq20Var.a;
                        if (i5 < i6) {
                            bArr2 = lopVar.a;
                            int i210 = (i5 * 4) + (i3 * i22);
                            i7 = (i6 * 4) + i210;
                            i8 = (i22 / i6) - 4;
                            iJ = (short) ((bArr[i210] & 255) | ((bArr[i210 + 1] & 255) << 8));
                            int i211 = i;
                            iMin = Math.min(bArr[i210 + 2] & 255, 88);
                            iArr = n;
                            i9 = iArr[iMin];
                            i10 = ((i3 * i21 * i6) + i5) * 2;
                            bArr2[i10] = (byte) (iJ & 255);
                            bArr2[i10 + 1] = (byte) (iJ >> 8);
                            int i212 = i3;
                            i11 = 0;
                            while (i11 < i8 * 2) {
                                b = bArr[((i11 / 8) * i6 * 4) + i7 + ((i11 / 2) % 4)];
                                i12 = i11;
                                i13 = b & 255;
                                if (i12 % 2 == 0) {
                                    i14 = b & 15;
                                } else {
                                    i14 = i13 >> 4;
                                }
                                i15 = ((((i14 & 7) * 2) + 1) * i9) >> 3;
                                if ((i14 & 8) != 0) {
                                    i15 = -i15;
                                }
                                iJ = va20.j(iJ + i15, -32768, 32767);
                                i10 = (i6 * 2) + i10;
                                bArr2[i10] = (byte) (iJ & 255);
                                bArr2[i10 + 1] = (byte) (iJ >> 8);
                                iMin = va20.j(iMin + m[i14], 0, 88);
                                i9 = iArr[iMin];
                                i11 = i12 + 1;
                            }
                            i5++;
                            i = i211;
                            i3 = i212;
                        }
                    }
                    i3++;
                }
                int i213 = i;
                int i214 = i21 * i213 * 2 * xq20Var.a;
                lopVar.M(0);
                lopVar.L(i214);
                this.d -= i213 * i22;
                int i215 = lopVar.c;
                ((jbz) this.i).g(i215, lopVar);
                i4 = this.f + i215;
                this.f = i4;
                if (i4 / (xq20Var.a * 2) >= i20) {
                    g(i20);
                }
            }
            if (z) {
                g(i2);
            }
            return z;
            this.d += i17;
        }
    }

    @Override // defpackage.uz30
    public void e(int i, long j) {
        ((es30) this.h).w(new wz30((mop) this.j, this.a, i, j));
        ((xs30) this.i).f((r670) this.l);
    }

    @Override // defpackage.uz30
    public boolean f(ds30 ds30Var, long j) {
        byte[] bArr;
        int i;
        rd50 rd50Var = (rd50) this.k;
        int i2 = this.f;
        mop mopVar = (mop) this.j;
        int i3 = mopVar.a;
        int i4 = i2 / (i3 + i3);
        int i5 = this.c;
        int i6 = vi50.a;
        int i7 = this.a;
        int i8 = mopVar.c;
        int i9 = ((((i5 - i4) + i7) - 1) / i7) * i8;
        boolean z = j == 0;
        while (true) {
            bArr = this.b;
            if (z || (i = this.d) >= i9) {
                break;
            }
            int iS = ds30Var.s(bArr, this.d, (int) Math.min(i9 - i, j));
            if (iS == -1) {
                z = true;
            } else {
                this.d += iS;
            }
        }
        int i10 = this.d / i8;
        if (i10 > 0) {
            int i11 = 0;
            while (i11 < i10) {
                int i12 = 0;
                while (true) {
                    int i13 = mopVar.a;
                    if (i12 < i13) {
                        byte[] bArr2 = rd50Var.a;
                        int i14 = (i8 / i13) - 4;
                        int i15 = (i12 * 4) + (i11 * i8);
                        int i16 = bArr[i15 + 1] & 255;
                        int i17 = bArr[i15] & 255;
                        int i18 = i10;
                        int i19 = i11;
                        int iMin = Math.min(bArr[i15 + 2] & 255, 88);
                        int[] iArr = p;
                        int i20 = iArr[iMin];
                        int i21 = (i19 * i7 * i13) + i12;
                        int iMax = (short) (i17 | (i16 << 8));
                        int i22 = i21 + i21;
                        bArr2[i22] = (byte) (iMax & 255);
                        bArr2[i22 + 1] = (byte) (iMax >> 8);
                        for (int i23 = 0; i23 < i14 + i14; i23++) {
                            byte b = bArr[((i23 / 8) * i13 * 4) + (i13 * 4) + i15 + ((i23 / 2) % 4)];
                            int i24 = iMin;
                            int i25 = i23 % 2 == 0 ? b & 15 : (b & 255) >> 4;
                            int i26 = i25 & 7;
                            int i27 = (((i26 + i26) + 1) * i20) >> 3;
                            if ((i25 & 8) != 0) {
                                i27 = -i27;
                            }
                            iMax = Math.max(-32768, Math.min(iMax + i27, 32767));
                            i22 = i13 + i13 + i22;
                            bArr2[i22] = (byte) (iMax & 255);
                            bArr2[i22 + 1] = (byte) (iMax >> 8);
                            iMin = Math.max(0, Math.min(i24 + o[i25], 88));
                            i20 = iArr[iMin];
                        }
                        i12++;
                        i10 = i18;
                        i11 = i19;
                    }
                }
                i11++;
            }
            int i28 = i10;
            int i29 = i7 * i28;
            int i30 = (i29 + i29) * mopVar.a;
            rd50Var.j(0);
            rd50Var.i(i30);
            this.d -= i28 * i8;
            xs30 xs30Var = (xs30) this.i;
            int i31 = rd50Var.c;
            xs30Var.b(i31, rd50Var);
            int i32 = this.f + i31;
            this.f = i32;
            int i33 = mopVar.a;
            if (i32 / (i33 + i33) >= i5) {
                h(i5);
            }
        }
        if (z) {
            int i34 = this.f;
            int i35 = mopVar.a;
            int i36 = i34 / (i35 + i35);
            if (i36 > 0) {
                h(i36);
            }
        }
        return z;
    }

    public void g(int i) {
        long j = this.e;
        long j2 = this.g;
        xq20 xq20Var = (xq20) this.j;
        long j3 = xq20Var.b;
        String str = va20.a;
        long jX = j + va20.X(j2, 1000000L, j3, RoundingMode.DOWN);
        int i2 = i * 2 * xq20Var.a;
        ((jbz) this.i).a(jX, 1, i2, this.f - i2, null);
        this.g += (long) i;
        this.f -= i2;
    }

    public void h(int i) {
        mop mopVar = (mop) this.j;
        long jV = this.e + vi50.v(this.g, 1000000L, mopVar.b, RoundingMode.DOWN);
        int i2 = (i + i) * mopVar.a;
        ((xs30) this.i).c(jV, 1, i2, this.f - i2, null);
        this.g += (long) i;
        this.f -= i2;
    }

    public tq20(es30 es30Var, xs30 xs30Var, mop mopVar) throws zzaz {
        this.h = es30Var;
        this.i = xs30Var;
        this.j = mopVar;
        int i = mopVar.b;
        int iMax = Math.max(1, i / 10);
        this.c = iMax;
        rd50 rd50Var = new rd50(mopVar.e);
        rd50Var.r();
        int iR = rd50Var.r();
        this.a = iR;
        int i2 = mopVar.a;
        int i3 = mopVar.c;
        int iD = d6e.D(i3 - (i2 * 4), 8, mopVar.d * i2, 1);
        if (iR == iD) {
            int i4 = vi50.a;
            int i5 = ((iMax + iR) - 1) / iR;
            this.b = new byte[i5 * i3];
            this.k = new rd50((iR + iR) * i2 * i5);
            int i6 = ((i3 * i) * 8) / iR;
            r570 r570Var = new r570();
            r570Var.c("audio/raw");
            r570Var.g = i6;
            r570Var.h = i6;
            r570Var.m = (iMax + iMax) * i2;
            r570Var.B = i2;
            r570Var.C = i;
            r570Var.D = 2;
            this.l = new r670(r570Var);
            return;
        }
        throw zzaz.a(null, "Expected frames per block: " + iD + "; got: " + iR);
    }
}
