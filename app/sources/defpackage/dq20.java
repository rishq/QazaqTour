package defpackage;

import androidx.media3.common.ParserException;
import androidx.media3.common.a;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dq20 extends fcx {
    public euw n;
    public int o;
    public boolean p;
    public eq20 q;
    public gfz r;

    @Override // defpackage.fcx
    public final void a(long j) {
        this.c = j;
        this.p = j != 0;
        eq20 eq20Var = this.q;
        this.o = eq20Var != null ? eq20Var.e : 0;
    }

    @Override // defpackage.fcx
    public final long b(lop lopVar) {
        if ((lopVar.a[0] & 1) == 1) {
            return -1L;
        }
        euw euwVar = this.n;
        euwVar.getClass();
        byte b = lopVar.a[0];
        eq20 eq20Var = (eq20) euwVar.c;
        eig[] eigVarArr = (eig[]) euwVar.f;
        int i = eigVarArr[(b >> 1) & (255 >>> (8 - uhj.A(eigVarArr.length - 1)))].c ? eq20Var.f : eq20Var.e;
        long j = this.p ? (this.o + i) / 4 : 0;
        byte[] bArr = lopVar.a;
        int length = bArr.length;
        int i2 = lopVar.c + 4;
        if (length < i2) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i2);
            lopVar.K(bArrCopyOf.length, bArrCopyOf);
        } else {
            lopVar.L(i2);
        }
        byte[] bArr2 = lopVar.a;
        int i3 = lopVar.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:157:0x0398 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:159:0x039b  */
    @Override // defpackage.fcx
    public final boolean c(lop lopVar, long j, dgn dgnVar) throws ParserException {
        euw euwVar;
        if (this.n != null) {
            ((a) dgnVar.c).getClass();
            return false;
        }
        eq20 eq20Var = this.q;
        int i = 4;
        if (eq20Var != null) {
            gfz gfzVar = this.r;
            if (gfzVar == null) {
                this.r = uhj.G(lopVar, true, true);
            } else {
                int i2 = lopVar.c;
                byte[] bArr = new byte[i2];
                System.arraycopy(lopVar.a, 0, bArr, 0, i2);
                short s = eq20Var.a;
                int i3 = 5;
                uhj.S(5, lopVar, false);
                int iZ = lopVar.z() + 1;
                int i4 = 2;
                xb4 xb4Var = new xb4(lopVar.a, (byte) 2);
                int i5 = 8;
                xb4Var.o(lopVar.b * 8);
                int i6 = 0;
                while (true) {
                    int i7 = i5;
                    int i8 = 16;
                    if (i6 >= iZ) {
                        eq20 eq20Var2 = eq20Var;
                        int i9 = 6;
                        int iG = xb4Var.g(6) + 1;
                        for (int i10 = 0; i10 < iG; i10++) {
                            if (xb4Var.g(16) != 0) {
                                throw ParserException.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i11 = 1;
                        int iG2 = xb4Var.g(6) + 1;
                        int i12 = 0;
                        while (true) {
                            int i13 = 3;
                            if (i12 >= iG2) {
                                int iG3 = xb4Var.g(i9) + 1;
                                int i14 = 0;
                                while (i14 < iG3) {
                                    if (xb4Var.g(16) > 2) {
                                        throw ParserException.a("residueType greater than 2 is not decodable", null);
                                    }
                                    xb4Var.o(24);
                                    xb4Var.o(24);
                                    xb4Var.o(24);
                                    int iG4 = xb4Var.g(i9) + 1;
                                    int i15 = 8;
                                    xb4Var.o(8);
                                    int[] iArr = new int[iG4];
                                    for (int i16 = 0; i16 < iG4; i16++) {
                                        iArr[i16] = ((xb4Var.f() ? xb4Var.g(5) : 0) * 8) + xb4Var.g(3);
                                    }
                                    int i17 = 0;
                                    while (i17 < iG4) {
                                        int i18 = 0;
                                        while (i18 < i15) {
                                            if ((iArr[i17] & (1 << i18)) != 0) {
                                                xb4Var.o(i15);
                                            }
                                            i18++;
                                            i15 = 8;
                                        }
                                        i17++;
                                        i15 = 8;
                                    }
                                    i14++;
                                    i9 = 6;
                                }
                                int iG5 = xb4Var.g(i9) + 1;
                                for (int i19 = 0; i19 < iG5; i19++) {
                                    int iG6 = xb4Var.g(16);
                                    if (iG6 != 0) {
                                        sm30.t("VorbisUtil", "mapping type other than 0 not supported: " + iG6);
                                    } else {
                                        int iG7 = xb4Var.f() ? xb4Var.g(4) + 1 : 1;
                                        if (xb4Var.f()) {
                                            int iG8 = xb4Var.g(8) + 1;
                                            for (int i20 = 0; i20 < iG8; i20++) {
                                                int i21 = s - 1;
                                                xb4Var.o(uhj.A(i21));
                                                xb4Var.o(uhj.A(i21));
                                            }
                                        }
                                        if (xb4Var.g(2) != 0) {
                                            throw ParserException.a("to reserved bits must be zero after mapping coupling steps", null);
                                        }
                                        if (iG7 > 1) {
                                            for (int i22 = 0; i22 < s; i22++) {
                                                xb4Var.o(4);
                                            }
                                        }
                                        for (int i23 = 0; i23 < iG7; i23++) {
                                            xb4Var.o(8);
                                            xb4Var.o(8);
                                            xb4Var.o(8);
                                        }
                                    }
                                }
                                int iG9 = xb4Var.g(6) + 1;
                                eig[] eigVarArr = new eig[iG9];
                                for (int i24 = 0; i24 < iG9; i24++) {
                                    boolean zF = xb4Var.f();
                                    xb4Var.g(16);
                                    xb4Var.g(16);
                                    xb4Var.g(8);
                                    eigVarArr[i24] = new eig(zF, (byte) 12);
                                }
                                if (!xb4Var.f()) {
                                    throw ParserException.a("framing bit after modes not set as expected", null);
                                }
                                euwVar = new euw(eq20Var2, gfzVar, bArr, eigVarArr, (byte) 22);
                                break;
                            }
                            int iG10 = xb4Var.g(i8);
                            if (iG10 == 0) {
                                int i25 = i7;
                                xb4Var.o(i25);
                                xb4Var.o(16);
                                xb4Var.o(16);
                                xb4Var.o(6);
                                xb4Var.o(i25);
                                int iG11 = xb4Var.g(4) + 1;
                                int i26 = 0;
                                while (i26 < iG11) {
                                    xb4Var.o(i25);
                                    i26++;
                                    i25 = 8;
                                }
                            } else {
                                if (iG10 != i11) {
                                    throw ParserException.a("floor type greater than 1 not decodable: " + iG10, null);
                                }
                                int iG12 = xb4Var.g(i3);
                                int[] iArr2 = new int[iG12];
                                int i27 = -1;
                                for (int i28 = 0; i28 < iG12; i28++) {
                                    int iG13 = xb4Var.g(4);
                                    iArr2[i28] = iG13;
                                    if (iG13 > i27) {
                                        i27 = iG13;
                                    }
                                }
                                int i29 = i27 + 1;
                                int[] iArr3 = new int[i29];
                                int i30 = 0;
                                while (i30 < i29) {
                                    iArr3[i30] = xb4Var.g(i13) + 1;
                                    int iG14 = xb4Var.g(2);
                                    int i31 = i7;
                                    if (iG14 > 0) {
                                        xb4Var.o(i31);
                                    }
                                    int i32 = 0;
                                    for (int i33 = 1; i32 < (i33 << iG14); i33 = 1) {
                                        xb4Var.o(i31);
                                        i32++;
                                        i31 = 8;
                                    }
                                    i30++;
                                    i7 = 8;
                                    i13 = 3;
                                }
                                xb4Var.o(2);
                                int iG15 = xb4Var.g(4);
                                int i34 = 0;
                                int i35 = 0;
                                for (int i36 = 0; i36 < iG12; i36++) {
                                    i34 += iArr3[iArr2[i36]];
                                    while (i35 < i34) {
                                        xb4Var.o(iG15);
                                        i35++;
                                    }
                                }
                            }
                            i12++;
                            i7 = 8;
                            i9 = 6;
                            i11 = 1;
                            i3 = 5;
                            i8 = 16;
                        }
                    } else {
                        if (xb4Var.g(24) != 5653314) {
                            throw ParserException.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((xb4Var.d * 8) + xb4Var.e), null);
                        }
                        int iG16 = xb4Var.g(16);
                        int iG17 = xb4Var.g(24);
                        if (xb4Var.f()) {
                            xb4Var.o(5);
                            for (int iG18 = 0; iG18 < iG17; iG18 += xb4Var.g(uhj.A(iG17 - iG18))) {
                            }
                        } else {
                            boolean zF2 = xb4Var.f();
                            for (int i37 = 0; i37 < iG17; i37++) {
                                if (!zF2) {
                                    xb4Var.o(5);
                                } else if (xb4Var.f()) {
                                    xb4Var.o(5);
                                }
                            }
                        }
                        int iG19 = xb4Var.g(i);
                        if (iG19 > i4) {
                            throw ParserException.a("lookup type greater than 2 not decodable: " + iG19, null);
                        }
                        if (iG19 == 1 || iG19 == i4) {
                            xb4Var.o(32);
                            xb4Var.o(32);
                            int iG20 = xb4Var.g(i) + 1;
                            xb4Var.o(1);
                            xb4Var.o((int) ((iG19 == 1 ? iG16 != 0 ? (long) Math.floor(Math.pow(iG17, 1.0d / ((double) iG16))) : 0L : ((long) iG17) * ((long) iG16)) * ((long) iG20)));
                        } else {
                            eq20Var = eq20Var;
                        }
                        i6++;
                        i5 = i7;
                        eq20Var = eq20Var;
                        i4 = 2;
                        i = 4;
                    }
                }
            }
            this.n = euwVar;
            if (euwVar == null) {
                return true;
            }
            eq20 eq20Var3 = (eq20) euwVar.c;
            ArrayList arrayList = new ArrayList();
            arrayList.add(eq20Var3.g);
            arrayList.add((byte[]) euwVar.e);
            f2l f2lVarA = fq20.a(sfg.v((String[]) ((gfz) euwVar.d).c));
            nud nudVar = new nud();
            nudVar.n = b4l.n("audio/ogg");
            nudVar.o = b4l.n("audio/vorbis");
            nudVar.i = eq20Var3.d;
            nudVar.j = eq20Var3.c;
            nudVar.I = eq20Var3.a;
            nudVar.K = eq20Var3.b;
            nudVar.r = arrayList;
            nudVar.l = f2lVarA;
            dgnVar.c = new a(nudVar);
            return true;
        }
        uhj.S(1, lopVar, false);
        lopVar.r();
        int iZ2 = lopVar.z();
        int iR = lopVar.r();
        int iO = lopVar.o();
        int i38 = iO <= 0 ? -1 : iO;
        int iO2 = lopVar.o();
        int i39 = iO2 <= 0 ? -1 : iO2;
        lopVar.o();
        int iZ3 = lopVar.z();
        int iPow = (int) Math.pow(2.0d, iZ3 & 15);
        int iPow2 = (int) Math.pow(2.0d, (iZ3 & 240) >> 4);
        lopVar.z();
        this.q = new eq20(iZ2, iR, i38, i39, iPow, iPow2, Arrays.copyOf(lopVar.a, lopVar.c));
        euwVar = null;
        this.n = euwVar;
        if (euwVar == null) {
            return true;
        }
        eq20 eq20Var4 = (eq20) euwVar.c;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(eq20Var4.g);
        arrayList2.add((byte[]) euwVar.e);
        f2l f2lVarA2 = fq20.a(sfg.v((String[]) ((gfz) euwVar.d).c));
        nud nudVar2 = new nud();
        nudVar2.n = b4l.n("audio/ogg");
        nudVar2.o = b4l.n("audio/vorbis");
        nudVar2.i = eq20Var4.d;
        nudVar2.j = eq20Var4.c;
        nudVar2.I = eq20Var4.a;
        nudVar2.K = eq20Var4.b;
        nudVar2.r = arrayList2;
        nudVar2.l = f2lVarA2;
        dgnVar.c = new a(nudVar2);
        return true;
    }

    @Override // defpackage.fcx
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.q = null;
            this.r = null;
        }
        this.o = 0;
        this.p = false;
    }
}
