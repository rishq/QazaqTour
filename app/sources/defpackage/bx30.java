package defpackage;

import com.google.android.gms.internal.ads.zzaz;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bx30 extends fcx {
    public zez n;
    public int o;
    public boolean p;
    public eq20 q;
    public vo30 r;

    @Override // defpackage.fcx
    public final long e(rd50 rd50Var) {
        byte b = rd50Var.a[0];
        if ((b & 1) == 1) {
            return -1L;
        }
        zez zezVar = this.n;
        i150.c(zezVar);
        boolean z = ((eig[]) zezVar.d)[(b >> 1) & (255 >>> (8 - zezVar.c))].c;
        eq20 eq20Var = (eq20) zezVar.e;
        int i = !z ? eq20Var.e : eq20Var.f;
        int i2 = this.p ? (this.o + i) / 4 : 0;
        byte[] bArr = rd50Var.a;
        int length = bArr.length;
        int i3 = rd50Var.c + 4;
        if (length < i3) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i3);
            rd50Var.h(bArrCopyOf.length, bArrCopyOf);
        } else {
            rd50Var.i(i3);
        }
        long j = i2;
        byte[] bArr2 = rd50Var.a;
        int i4 = rd50Var.c;
        bArr2[i4 - 4] = (byte) (j & 255);
        bArr2[i4 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i4 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i4 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override // defpackage.fcx
    public final void f(boolean z) {
        super.f(z);
        if (z) {
            this.n = null;
            this.q = null;
            this.r = null;
        }
        this.o = 0;
        this.p = false;
    }

    /* JADX WARN: Code duplicated, block: B:171:0x03b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:173:0x03b3  */
    @Override // defpackage.fcx
    public final boolean g(rd50 rd50Var, long j, m330 m330Var) throws zzaz {
        zez zezVar;
        int i;
        int iT;
        int i2;
        if (this.n != null) {
            ((r670) m330Var.c).getClass();
            return false;
        }
        eq20 eq20Var = this.q;
        int i3 = 1;
        if (eq20Var != null) {
            int i4 = 4;
            vo30 vo30Var = this.r;
            if (vo30Var == null) {
                this.r = b3j.V(rd50Var, true, true);
            } else {
                int i5 = rd50Var.c;
                byte[] bArr = new byte[i5];
                System.arraycopy(rd50Var.a, 0, bArr, 0, i5);
                short s = eq20Var.a;
                int i6 = 5;
                b3j.W(5, rd50Var, false);
                int iT2 = rd50Var.t() + 1;
                xb4 xb4Var = new xb4(rd50Var.a, (byte) 3);
                int i7 = 8;
                xb4Var.u(rd50Var.b * 8);
                int i8 = 0;
                while (true) {
                    int i9 = 2;
                    int i10 = i7;
                    int i11 = 16;
                    if (i8 >= iT2) {
                        int i12 = i3;
                        int i13 = 6;
                        int iT3 = xb4Var.t(6) + i12;
                        for (int i14 = 0; i14 < iT3; i14++) {
                            if (xb4Var.t(16) != 0) {
                                throw zzaz.a(null, "placeholder of time domain transforms not zeroed out");
                            }
                        }
                        int iT4 = xb4Var.t(6) + i12;
                        int i15 = 0;
                        while (i15 < iT4) {
                            int iT5 = xb4Var.t(i11);
                            if (iT5 == 0) {
                                int i16 = i10;
                                xb4Var.u(i16);
                                xb4Var.u(16);
                                xb4Var.u(16);
                                xb4Var.u(6);
                                xb4Var.u(i16);
                                int iT6 = xb4Var.t(4) + 1;
                                int i17 = 0;
                                while (i17 < iT6) {
                                    xb4Var.u(i16);
                                    i17++;
                                    i16 = 8;
                                }
                            } else {
                                if (iT5 != i12) {
                                    throw zzaz.a(null, "floor type greater than 1 not decodable: " + iT5);
                                }
                                int iT7 = xb4Var.t(5);
                                int[] iArr = new int[iT7];
                                int i18 = -1;
                                for (int i19 = 0; i19 < iT7; i19++) {
                                    int iT8 = xb4Var.t(4);
                                    iArr[i19] = iT8;
                                    if (iT8 > i18) {
                                        i18 = iT8;
                                    }
                                }
                                int i20 = i18 + 1;
                                int[] iArr2 = new int[i20];
                                int i21 = 0;
                                while (i21 < i20) {
                                    iArr2[i21] = xb4Var.t(3) + 1;
                                    int iT9 = xb4Var.t(i9);
                                    if (iT9 > 0) {
                                        i2 = i10;
                                        xb4Var.u(i2);
                                    } else {
                                        i2 = i10;
                                    }
                                    int[] iArr3 = iArr2;
                                    int i22 = 0;
                                    for (int i23 = 1; i22 < (i23 << iT9); i23 = 1) {
                                        xb4Var.u(i2);
                                        i22++;
                                        i2 = 8;
                                    }
                                    i21++;
                                    iArr2 = iArr3;
                                    i10 = 8;
                                    i9 = 2;
                                }
                                int[] iArr4 = iArr2;
                                xb4Var.u(i9);
                                int iT10 = xb4Var.t(4);
                                int i24 = 0;
                                int i25 = 0;
                                for (int i26 = 0; i26 < iT7; i26++) {
                                    i24 += iArr4[iArr[i26]];
                                    while (i25 < i24) {
                                        xb4Var.u(iT10);
                                        i25++;
                                    }
                                }
                            }
                            i15++;
                            i10 = 8;
                            i13 = 6;
                            i9 = 2;
                            i11 = 16;
                            i12 = 1;
                        }
                        int i27 = i13;
                        int i28 = 1;
                        int iT11 = xb4Var.t(i27) + 1;
                        int i29 = 0;
                        while (i29 < iT11) {
                            if (xb4Var.t(16) > 2) {
                                throw zzaz.a(null, "residueType greater than 2 is not decodable");
                            }
                            xb4Var.u(24);
                            xb4Var.u(24);
                            xb4Var.u(24);
                            int iT12 = xb4Var.t(i27) + i28;
                            int i30 = 8;
                            xb4Var.u(8);
                            int[] iArr5 = new int[iT12];
                            for (int i31 = 0; i31 < iT12; i31++) {
                                iArr5[i31] = ((xb4Var.w() ? xb4Var.t(5) : 0) * 8) + xb4Var.t(3);
                            }
                            int i32 = 0;
                            while (i32 < iT12) {
                                int i33 = 0;
                                while (i33 < i30) {
                                    if ((iArr5[i32] & (1 << i33)) != 0) {
                                        xb4Var.u(i30);
                                    }
                                    i33++;
                                    i30 = 8;
                                }
                                i32++;
                                i30 = 8;
                            }
                            i29++;
                            i27 = 6;
                            i28 = 1;
                        }
                        int iT13 = xb4Var.t(i27) + 1;
                        for (int i34 = 0; i34 < iT13; i34++) {
                            int iT14 = xb4Var.t(16);
                            if (iT14 != 0) {
                                uwm.Q("VorbisUtil", "mapping type other than 0 not supported: " + iT14);
                            } else {
                                if (xb4Var.w()) {
                                    i = 1;
                                    iT = xb4Var.t(4) + 1;
                                } else {
                                    i = 1;
                                    iT = 1;
                                }
                                if (xb4Var.w()) {
                                    int iT15 = xb4Var.t(8) + i;
                                    for (int i35 = 0; i35 < iT15; i35++) {
                                        int i36 = s - 1;
                                        int i37 = i36;
                                        int i38 = 0;
                                        while (i37 > 0) {
                                            i37 >>>= 1;
                                            i38++;
                                        }
                                        xb4Var.u(i38);
                                        int i39 = 0;
                                        while (i36 > 0) {
                                            i36 >>>= 1;
                                            i39++;
                                        }
                                        xb4Var.u(i39);
                                    }
                                }
                                if (xb4Var.t(2) != 0) {
                                    throw zzaz.a(null, "to reserved bits must be zero after mapping coupling steps");
                                }
                                if (iT > 1) {
                                    for (int i40 = 0; i40 < s; i40++) {
                                        xb4Var.u(4);
                                    }
                                }
                                for (int i41 = 0; i41 < iT; i41++) {
                                    xb4Var.u(8);
                                    xb4Var.u(8);
                                    xb4Var.u(8);
                                }
                            }
                        }
                        int iT16 = xb4Var.t(6);
                        int i42 = iT16 + 1;
                        eig[] eigVarArr = new eig[i42];
                        for (int i43 = 0; i43 < i42; i43++) {
                            boolean zW = xb4Var.w();
                            xb4Var.t(16);
                            xb4Var.t(16);
                            xb4Var.t(8);
                            eigVarArr[i43] = new eig(zW, (byte) 14);
                        }
                        if (!xb4Var.w()) {
                            throw zzaz.a(null, "framing bit after modes not set as expected");
                        }
                        int i44 = 0;
                        while (iT16 > 0) {
                            iT16 >>>= 1;
                            i44++;
                        }
                        zezVar = new zez(eq20Var, vo30Var, bArr, eigVarArr, i44);
                        break;
                    }
                    if (xb4Var.t(24) != 5653314) {
                        throw zzaz.a(null, "expected code book to start with [0x56, 0x43, 0x42] at " + ((xb4Var.d * 8) + xb4Var.e));
                    }
                    int iT17 = xb4Var.t(16);
                    int iT18 = xb4Var.t(24);
                    if (xb4Var.w()) {
                        xb4Var.u(i6);
                        int iT19 = 0;
                        while (iT19 < iT18) {
                            int i45 = iT18 - iT19;
                            int i46 = 0;
                            while (i45 > 0) {
                                i45 >>>= 1;
                                i46++;
                            }
                            iT19 += xb4Var.t(i46);
                        }
                    } else {
                        boolean zW2 = xb4Var.w();
                        for (int i47 = 0; i47 < iT18; i47++) {
                            if (!zW2) {
                                xb4Var.u(i6);
                            } else if (xb4Var.w()) {
                                xb4Var.u(i6);
                            }
                        }
                    }
                    int i48 = i4;
                    int iT20 = xb4Var.t(i48);
                    if (iT20 > 2) {
                        throw zzaz.a(null, "lookup type greater than 2 not decodable: " + iT20);
                    }
                    if (iT20 != i3) {
                        if (iT20 != 2) {
                            i3 = i3;
                            iT2 = iT2;
                        }
                        i8++;
                        i7 = i10;
                        iT2 = iT2;
                        i3 = i3;
                        i4 = 4;
                        i6 = 5;
                    } else {
                        i9 = iT20;
                    }
                    xb4Var.u(32);
                    xb4Var.u(32);
                    int iT21 = xb4Var.t(i48) + i3;
                    xb4Var.u(i3);
                    xb4Var.u((int) ((i9 == i3 ? iT17 != 0 ? (long) Math.floor(Math.pow(iT18, 1.0d / ((double) iT17))) : 0L : ((long) iT18) * ((long) iT17)) * ((long) iT21)));
                    i8++;
                    i7 = i10;
                    iT2 = iT2;
                    i3 = i3;
                    i4 = 4;
                    i6 = 5;
                }
            }
            this.n = zezVar;
            if (zezVar == null) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            eq20 eq20Var2 = (eq20) zezVar.e;
            arrayList.add(eq20Var2.g);
            arrayList.add((byte[]) zezVar.g);
            f440 f440VarU = b3j.U(o160.u((String[]) ((vo30) zezVar.f).c));
            r570 r570Var = new r570();
            r570Var.a("audio/ogg");
            r570Var.c("audio/vorbis");
            r570Var.g = eq20Var2.d;
            r570Var.h = eq20Var2.c;
            r570Var.B = eq20Var2.a;
            r570Var.C = eq20Var2.b;
            r570Var.o = arrayList;
            r570Var.j = f440VarU;
            m330Var.c = new r670(r570Var);
            return true;
        }
        b3j.W(1, rd50Var, false);
        rd50Var.q();
        int iT22 = rd50Var.t();
        int iQ = rd50Var.q();
        int iP = rd50Var.p();
        int i49 = iP <= 0 ? -1 : iP;
        int iP2 = rd50Var.p();
        int i50 = iP2 <= 0 ? -1 : iP2;
        rd50Var.p();
        int iT23 = rd50Var.t();
        int iPow = (int) Math.pow(2.0d, iT23 & 15);
        int iPow2 = (int) Math.pow(2.0d, (iT23 & 240) >> 4);
        rd50Var.t();
        this.q = new eq20(iT22, iQ, i49, i50, iPow, iPow2, Arrays.copyOf(rd50Var.a, rd50Var.c));
        zezVar = null;
        this.n = zezVar;
        if (zezVar == null) {
            return true;
        }
        ArrayList arrayList2 = new ArrayList();
        eq20 eq20Var3 = (eq20) zezVar.e;
        arrayList2.add(eq20Var3.g);
        arrayList2.add((byte[]) zezVar.g);
        f440 f440VarU2 = b3j.U(o160.u((String[]) ((vo30) zezVar.f).c));
        r570 r570Var2 = new r570();
        r570Var2.a("audio/ogg");
        r570Var2.c("audio/vorbis");
        r570Var2.g = eq20Var3.d;
        r570Var2.h = eq20Var3.c;
        r570Var2.B = eq20Var3.a;
        r570Var2.C = eq20Var3.b;
        r570Var2.o = arrayList2;
        r570Var2.j = f440VarU2;
        m330Var.c = new r670(r570Var2);
        return true;
    }

    @Override // defpackage.fcx
    public final void h(long j) {
        this.c = j;
        this.p = j != 0;
        eq20 eq20Var = this.q;
        this.o = eq20Var != null ? eq20Var.e : 0;
    }
}
