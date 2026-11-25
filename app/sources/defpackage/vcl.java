package defpackage;

import androidx.media3.common.ParserException;
import androidx.media3.common.a;
import ch.qos.logback.classic.Level;
import com.google.android.gms.internal.ads.zzaz;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vcl implements f0a, zy30 {
    public byte a;
    public String b;
    public double c;
    public double d;
    public boolean e;
    public boolean f;
    public int g;
    public int h;
    public boolean i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public long o;
    public boolean p;
    public final Object q;
    public final Object r;
    public final Object s;
    public Object t;
    public final Object u;

    public vcl(byte b) {
        switch (b) {
            case 1:
                this.a = (byte) 0;
                this.q = new rd50(new byte[15], 2);
                this.r = new xb4((byte) 4);
                this.s = new rd50();
                this.u = new x82((byte) 2);
                this.l = -2147483647;
                this.m = -1;
                this.o = -1L;
                this.f = true;
                this.i = true;
                this.c = -9.223372036854776E18d;
                this.d = -9.223372036854776E18d;
                break;
            default:
                this.a = (byte) 0;
                this.q = new lop(new byte[15], 2);
                this.s = new xb4((byte) 1);
                this.r = new lop();
                this.u = new x82((byte) 1);
                this.l = -2147483647;
                this.m = -1;
                this.o = -1L;
                this.f = true;
                this.i = true;
                this.c = -9.223372036854776E18d;
                this.d = -9.223372036854776E18d;
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:157:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:159:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:161:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:164:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:193:0x03da  */
    /* JADX WARN: Instruction removed from duplicated block: B:157:0x02d9, please report this as an issue */
    @Override // defpackage.f0a
    public void a(lop lopVar) throws ParserException {
        int i;
        byte b;
        int iG;
        int iG2;
        int i2;
        char c;
        byte[] bArr;
        long j;
        long j2;
        cqs cqsVarA;
        char c2;
        int i3;
        int iG3;
        long j3;
        boolean z;
        int i4;
        lop lopVar2 = (lop) this.r;
        lop lopVar3 = (lop) this.q;
        x82 x82Var = (x82) this.u;
        ((jbz) this.t).getClass();
        while (lopVar.a() > 0) {
            byte b2 = this.a;
            if (b2 == 0) {
                int i5 = this.g;
                if ((i5 & 2) != 0) {
                    if ((i5 & 4) == 0) {
                        while (lopVar.a() > 0) {
                            int i6 = this.h << 8;
                            this.h = i6;
                            int iZ = i6 | lopVar.z();
                            this.h = iZ;
                            if ((iZ & 16777215) == 12583333) {
                                lopVar.M(lopVar.b - 3);
                                this.h = 0;
                            }
                        }
                    }
                    this.a = (byte) 1;
                    break;
                }
                lopVar.M(lopVar.c);
            } else if (b2 == 1) {
                int iMin = Math.min(lopVar.a(), lopVar3.a());
                lopVar.k(lopVar3.a, lopVar3.b, iMin);
                lopVar3.N(iMin);
                if (lopVar3.a() == 0) {
                    int i7 = lopVar3.c;
                    xb4 xb4Var = (xb4) this.s;
                    xb4Var.k(i7, lopVar3.a);
                    xb4Var.d();
                    int iZ2 = c8j.Z(xb4Var, 3, 8, 8);
                    x82Var.c = iZ2;
                    if (iZ2 != -1) {
                        ln1.w(Math.max(Math.max(2, 8), 32) <= 63);
                        tsi.C(tsi.C(3L, 255L), 4294967296L);
                        if (xb4Var.b() < 2) {
                            j3 = -1;
                        } else {
                            long jI = xb4Var.i(2);
                            if (jI == 3) {
                                if (xb4Var.b() >= 8) {
                                    long jI2 = xb4Var.i(8);
                                    jI += jI2;
                                    if (jI2 == 255) {
                                        if (xb4Var.b() >= 32) {
                                            jI = xb4Var.i(32) + jI;
                                        }
                                    }
                                }
                                j3 = -1;
                            }
                            j3 = jI;
                        }
                        x82Var.d = j3;
                        if (j3 == -1) {
                            z = false;
                        } else {
                            if (j3 > 16) {
                                throw ParserException.d("Contains sub-stream with an invalid packet label " + x82Var.d);
                            }
                            if (j3 == 0) {
                                int i8 = x82Var.c;
                                if (i8 == 1) {
                                    throw ParserException.a("Mpegh3daConfig packet with invalid packet label 0", null);
                                }
                                if (i8 == 2) {
                                    throw ParserException.a("Mpegh3daFrame packet with invalid packet label 0", null);
                                }
                                if (i8 == 17) {
                                    throw ParserException.a("AudioTruncation packet with invalid packet label 0", null);
                                }
                            }
                            int iZ3 = c8j.Z(xb4Var, 11, 24, 24);
                            x82Var.e = iZ3;
                            if (iZ3 != -1) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        i4 = 0;
                        this.j = 0;
                        this.k = x82Var.e + i7 + this.k;
                    } else {
                        i4 = 0;
                    }
                    if (z) {
                        lopVar3.M(i4);
                        ((jbz) this.t).g(lopVar3.c, lopVar3);
                        lopVar3.J(2);
                        lopVar2.J(x82Var.e);
                        this.i = true;
                        this.a = (byte) 2;
                    } else {
                        int i9 = lopVar3.c;
                        if (i9 < 15) {
                            lopVar3.L(i9 + 1);
                            this.i = false;
                        }
                    }
                } else {
                    this.i = false;
                }
            } else {
                if (b2 != 2) {
                    ea20.q();
                    return;
                }
                int i10 = x82Var.c;
                if (i10 == 1 || i10 == 17) {
                    int i11 = lopVar.b;
                    int iMin2 = Math.min(lopVar.a(), lopVar2.a());
                    lopVar.k(lopVar2.a, lopVar2.b, iMin2);
                    lopVar2.N(iMin2);
                    lopVar.M(i11);
                }
                int iMin3 = Math.min(lopVar.a(), x82Var.e - this.j);
                ((jbz) this.t).g(iMin3, lopVar);
                int i12 = this.j + iMin3;
                this.j = i12;
                if (i12 != x82Var.e) {
                    continue;
                } else {
                    int i13 = x82Var.c;
                    if (i13 == 1) {
                        byte[] bArr2 = lopVar2.a;
                        xb4 xb4Var2 = new xb4(bArr2, bArr2.length, (byte) 1);
                        int iG4 = xb4Var2.g(8);
                        int iG5 = xb4Var2.g(5);
                        if (iG5 != 31) {
                            switch (iG5) {
                                case 0:
                                    iG2 = 96000;
                                    break;
                                case 1:
                                    iG2 = 88200;
                                    break;
                                case 2:
                                    iG2 = 64000;
                                    break;
                                case 3:
                                    iG2 = 48000;
                                    break;
                                case 4:
                                    iG2 = 44100;
                                    break;
                                case 5:
                                    iG2 = 32000;
                                    break;
                                case 6:
                                    iG2 = 24000;
                                    break;
                                case 7:
                                    iG2 = 22050;
                                    break;
                                case 8:
                                    iG2 = 16000;
                                    break;
                                case 9:
                                    iG2 = 12000;
                                    break;
                                case 10:
                                    iG2 = 11025;
                                    break;
                                case 11:
                                    iG2 = 8000;
                                    break;
                                case 12:
                                    iG2 = 7350;
                                    break;
                                case 13:
                                case 14:
                                default:
                                    throw ParserException.d("Unsupported sampling rate index " + iG5);
                                case 15:
                                    iG2 = 57600;
                                    break;
                                case 16:
                                    iG2 = 51200;
                                    break;
                                case 17:
                                    iG2 = Level.ERROR_INT;
                                    break;
                                case 18:
                                    iG2 = 38400;
                                    break;
                                case 19:
                                    iG2 = 34150;
                                    break;
                                case 20:
                                    iG2 = 28800;
                                    break;
                                case 21:
                                    iG2 = 25600;
                                    break;
                                case 22:
                                    iG2 = Level.INFO_INT;
                                    break;
                                case 23:
                                    iG2 = 19200;
                                    break;
                                case 24:
                                    iG2 = 17075;
                                    break;
                                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                                    iG2 = 14400;
                                    break;
                                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                                    iG2 = 12800;
                                    break;
                                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                                    iG2 = 9600;
                                    break;
                            }
                        } else {
                            iG2 = xb4Var2.g(24);
                        }
                        int iG6 = xb4Var2.g(3);
                        if (iG6 == 0) {
                            i2 = 768;
                        } else if (iG6 == 1) {
                            i2 = 1024;
                        } else if (iG6 == 2 || iG6 == 3) {
                            i2 = 2048;
                        } else {
                            if (iG6 != 4) {
                                throw ParserException.d("Unsupported coreSbrFrameLengthIndex " + iG6);
                            }
                            i2 = 4096;
                        }
                        int i14 = i2;
                        if (iG6 == 0 || iG6 == 1) {
                            c = 0;
                        } else if (iG6 == 2) {
                            c = 2;
                        } else if (iG6 == 3) {
                            c = 3;
                        } else {
                            if (iG6 != 4) {
                                throw ParserException.d("Unsupported coreSbrFrameLengthIndex " + iG6);
                            }
                            c = 1;
                        }
                        xb4Var2.o(2);
                        c8j.j0(xb4Var2);
                        int iG7 = xb4Var2.g(5);
                        int i15 = 1;
                        int i16 = 0;
                        int iZ4 = 0;
                        while (true) {
                            int i17 = 16;
                            if (i16 < iG7 + 1) {
                                int iG8 = xb4Var2.g(3);
                                iZ4 = c8j.Z(xb4Var2, 5, 8, 16) + 1 + iZ4;
                                if ((iG8 == 0 || iG8 == 2) && xb4Var2.f()) {
                                    c8j.j0(xb4Var2);
                                }
                                i16++;
                            } else {
                                int i18 = 4;
                                int iZ5 = c8j.Z(xb4Var2, 4, 8, 16) + 1;
                                xb4Var2.n();
                                int i19 = 0;
                                while (true) {
                                    double d = 2.0d;
                                    if (i19 < iZ5) {
                                        int iG9 = xb4Var2.g(2);
                                        if (iG9 == 0) {
                                            c2 = 5;
                                            xb4Var2.o(3);
                                            if (xb4Var2.f()) {
                                                xb4Var2.o(13);
                                            }
                                            if (c > 0) {
                                                c8j.i0(xb4Var2);
                                            }
                                        } else if (iG9 != i15) {
                                            if (iG9 == 3) {
                                                c8j.Z(xb4Var2, i18, 8, i17);
                                                int iZ6 = c8j.Z(xb4Var2, i18, 8, i17);
                                                if (xb4Var2.f()) {
                                                    c8j.Z(xb4Var2, 8, i17, 0);
                                                }
                                                xb4Var2.n();
                                                if (iZ6 > 0) {
                                                    xb4Var2.o(iZ6 * 8);
                                                }
                                            }
                                            c2 = 5;
                                        } else {
                                            xb4Var2.o(3);
                                            boolean zF = xb4Var2.f();
                                            if (zF) {
                                                xb4Var2.o(13);
                                            }
                                            if (zF) {
                                                xb4Var2.n();
                                            }
                                            if (c > 0) {
                                                c8j.i0(xb4Var2);
                                                i3 = 2;
                                                iG3 = xb4Var2.g(2);
                                            } else {
                                                i3 = 2;
                                                iG3 = 0;
                                            }
                                            if (iG3 > 0) {
                                                xb4Var2.o(6);
                                                int iG10 = xb4Var2.g(i3);
                                                xb4Var2.o(4);
                                                if (xb4Var2.f()) {
                                                    c2 = 5;
                                                    xb4Var2.o(5);
                                                } else {
                                                    c2 = 5;
                                                }
                                                if (iG3 == i3 || iG3 == 3) {
                                                    xb4Var2.o(6);
                                                }
                                                if (iG10 == i3) {
                                                    xb4Var2.n();
                                                }
                                            } else {
                                                c2 = 5;
                                            }
                                            int iFloor = ((int) Math.floor(Math.log(iZ4 - 1) / Math.log(2.0d))) + 1;
                                            int iG11 = xb4Var2.g(2);
                                            if (iG11 > 0 && xb4Var2.f()) {
                                                xb4Var2.o(iFloor);
                                            }
                                            if (xb4Var2.f()) {
                                                xb4Var2.o(iFloor);
                                            }
                                            if (c == 0 && iG11 == 0) {
                                                xb4Var2.n();
                                            }
                                        }
                                        i19++;
                                        i18 = 4;
                                        i17 = 16;
                                        i15 = 1;
                                    } else {
                                        if (xb4Var2.f()) {
                                            int i20 = 8;
                                            int iZ7 = c8j.Z(xb4Var2, 2, 4, 8) + 1;
                                            int i21 = 0;
                                            bArr = null;
                                            while (i21 < iZ7) {
                                                int iZ8 = c8j.Z(xb4Var2, 4, i20, 16);
                                                int iZ9 = c8j.Z(xb4Var2, 4, i20, 16);
                                                if (iZ8 == 7) {
                                                    int iG12 = xb4Var2.g(4) + 1;
                                                    xb4Var2.o(4);
                                                    byte[] bArr3 = new byte[iG12];
                                                    for (int i22 = 0; i22 < iG12; i22++) {
                                                        bArr3[i22] = (byte) xb4Var2.g(i20);
                                                    }
                                                    bArr = bArr3;
                                                } else {
                                                    xb4Var2.o(iZ9 * i20);
                                                }
                                                i21++;
                                                i20 = 8;
                                            }
                                        } else {
                                            bArr = null;
                                        }
                                        switch (iG2) {
                                            case 14700:
                                            case 16000:
                                                d = 3.0d;
                                                this.l = (int) (((double) iG2) * d);
                                                this.m = (int) (((double) i14) * d);
                                                j = this.o;
                                                j2 = x82Var.d;
                                                if (j != j2) {
                                                    this.o = j2;
                                                    String strConcat = iG4 != -1 ? "mhm1".concat(String.format(".%02X", Integer.valueOf(iG4))) : "mhm1";
                                                    if (bArr != null || bArr.length <= 0) {
                                                        cqsVarA = null;
                                                    } else {
                                                        cqsVarA = sfg.A(va20.b, bArr);
                                                    }
                                                    nud nudVar = new nud();
                                                    nudVar.a = this.b;
                                                    nudVar.n = b4l.n("video/mp2t");
                                                    nudVar.o = b4l.n("audio/mhm1");
                                                    nudVar.K = this.l;
                                                    nudVar.k = strConcat;
                                                    nudVar.r = cqsVarA;
                                                    ((jbz) this.t).d(new a(nudVar));
                                                }
                                                b = 1;
                                                this.p = true;
                                                break;
                                            case 22050:
                                            case 24000:
                                                this.l = (int) (((double) iG2) * d);
                                                this.m = (int) (((double) i14) * d);
                                                j = this.o;
                                                j2 = x82Var.d;
                                                if (j != j2) {
                                                    this.o = j2;
                                                    if (iG4 != -1) {
                                                    }
                                                    if (bArr != null) {
                                                        cqsVarA = null;
                                                    } else {
                                                        cqsVarA = null;
                                                    }
                                                    nud nudVar2 = new nud();
                                                    nudVar2.a = this.b;
                                                    nudVar2.n = b4l.n("video/mp2t");
                                                    nudVar2.o = b4l.n("audio/mhm1");
                                                    nudVar2.K = this.l;
                                                    nudVar2.k = strConcat;
                                                    nudVar2.r = cqsVarA;
                                                    ((jbz) this.t).d(new a(nudVar2));
                                                }
                                                b = 1;
                                                this.p = true;
                                                break;
                                            case 29400:
                                            case 32000:
                                            case 58800:
                                            case 64000:
                                                d = 1.5d;
                                                this.l = (int) (((double) iG2) * d);
                                                this.m = (int) (((double) i14) * d);
                                                j = this.o;
                                                j2 = x82Var.d;
                                                if (j != j2) {
                                                    this.o = j2;
                                                    if (iG4 != -1) {
                                                    }
                                                    if (bArr != null) {
                                                        cqsVarA = null;
                                                    } else {
                                                        cqsVarA = null;
                                                    }
                                                    nud nudVar3 = new nud();
                                                    nudVar3.a = this.b;
                                                    nudVar3.n = b4l.n("video/mp2t");
                                                    nudVar3.o = b4l.n("audio/mhm1");
                                                    nudVar3.K = this.l;
                                                    nudVar3.k = strConcat;
                                                    nudVar3.r = cqsVarA;
                                                    ((jbz) this.t).d(new a(nudVar3));
                                                }
                                                b = 1;
                                                this.p = true;
                                                break;
                                            case 44100:
                                            case 48000:
                                            case 88200:
                                            case 96000:
                                                d = 1.0d;
                                                this.l = (int) (((double) iG2) * d);
                                                this.m = (int) (((double) i14) * d);
                                                j = this.o;
                                                j2 = x82Var.d;
                                                if (j != j2) {
                                                    this.o = j2;
                                                    if (iG4 != -1) {
                                                    }
                                                    if (bArr != null) {
                                                        cqsVarA = null;
                                                    } else {
                                                        cqsVarA = null;
                                                    }
                                                    nud nudVar4 = new nud();
                                                    nudVar4.a = this.b;
                                                    nudVar4.n = b4l.n("video/mp2t");
                                                    nudVar4.o = b4l.n("audio/mhm1");
                                                    nudVar4.K = this.l;
                                                    nudVar4.k = strConcat;
                                                    nudVar4.r = cqsVarA;
                                                    ((jbz) this.t).d(new a(nudVar4));
                                                }
                                                b = 1;
                                                this.p = true;
                                                break;
                                            default:
                                                throw ParserException.d("Unsupported sampling rate " + iG2);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        if (i13 == 17) {
                            byte[] bArr4 = lopVar2.a;
                            xb4 xb4Var3 = new xb4(bArr4, bArr4.length, (byte) 1);
                            if (xb4Var3.f()) {
                                xb4Var3.o(2);
                                iG = xb4Var3.g(13);
                            } else {
                                iG = 0;
                            }
                            this.n = iG;
                        } else if (i13 == 2) {
                            if (this.p) {
                                this.f = false;
                                i = 1;
                            } else {
                                i = 0;
                            }
                            double d2 = (((double) (this.m - this.n)) * 1000000.0d) / ((double) this.l);
                            long jRound = Math.round(this.c);
                            if (this.e) {
                                this.e = false;
                                this.c = this.d;
                            } else {
                                this.c += d2;
                            }
                            ((jbz) this.t).a(jRound, i, this.k, 0, null);
                            this.p = false;
                            this.n = 0;
                            this.k = 0;
                        }
                        b = 1;
                    }
                    this.a = b;
                }
            }
        }
    }

    @Override // defpackage.zy30
    public void c() {
        this.a = (byte) 0;
        this.h = 0;
        ((rd50) this.q).g(2);
        this.j = 0;
        this.k = 0;
        this.l = -2147483647;
        this.m = -1;
        this.n = 0;
        this.o = -1L;
        this.p = false;
        this.e = false;
        this.i = true;
        this.f = true;
        this.c = -9.223372036854776E18d;
        this.d = -9.223372036854776E18d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:159:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:161:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:163:0x0302  */
    /* JADX WARN: Code duplicated, block: B:166:0x030c  */
    /* JADX WARN: Instruction removed from duplicated block: B:159:0x02e7, please report this as an issue */
    @Override // defpackage.zy30
    public void d(rd50 rd50Var) throws zzaz {
        int i;
        byte b;
        int iV;
        int iV2;
        int i2;
        char c;
        byte[] bArr;
        long j;
        long j2;
        g260 g260VarX;
        int i3;
        int iV3;
        char c2;
        long j3;
        xb4 xb4Var = (xb4) this.r;
        rd50 rd50Var2 = (rd50) this.s;
        rd50 rd50Var3 = (rd50) this.q;
        x82 x82Var = (x82) this.u;
        i150.c((xs30) this.t);
        while (rd50Var.n() > 0) {
            byte b2 = this.a;
            if (b2 == 0) {
                int i4 = this.g;
                if ((i4 & 2) != 0) {
                    if ((i4 & 4) == 0) {
                        while (rd50Var.n() > 0) {
                            int i5 = this.h << 8;
                            this.h = i5;
                            int iT = i5 | rd50Var.t();
                            this.h = iT;
                            if ((iT & 16777215) == 12583333) {
                                rd50Var.j(rd50Var.b - 3);
                                this.h = 0;
                            }
                        }
                    }
                    this.a = (byte) 1;
                    break;
                }
                rd50Var.j(rd50Var.c);
            } else {
                int i6 = 3;
                if (b2 != 1) {
                    int i7 = x82Var.c;
                    if (i7 == 1 || i7 == 17) {
                        int i8 = rd50Var.b;
                        int iMin = Math.min(rd50Var.n(), rd50Var2.n());
                        rd50Var.f(rd50Var2.a, rd50Var2.b, iMin);
                        rd50Var2.k(iMin);
                        rd50Var.j(i8);
                    }
                    int iMin2 = Math.min(rd50Var.n(), x82Var.e - this.j);
                    ((xs30) this.t).b(iMin2, rd50Var);
                    int i9 = this.j + iMin2;
                    this.j = i9;
                    if (i9 != x82Var.e) {
                        continue;
                    } else {
                        int i10 = x82Var.c;
                        if (i10 == 1) {
                            byte[] bArr2 = rd50Var2.a;
                            xb4 xb4Var2 = new xb4(bArr2, bArr2.length, (byte) 4);
                            int iV4 = xb4Var2.v(8);
                            int iV5 = xb4Var2.v(5);
                            if (iV5 != 31) {
                                switch (iV5) {
                                    case 0:
                                        iV2 = 96000;
                                        break;
                                    case 1:
                                        iV2 = 88200;
                                        break;
                                    case 2:
                                        iV2 = 64000;
                                        break;
                                    case 3:
                                        iV2 = 48000;
                                        break;
                                    case 4:
                                        iV2 = 44100;
                                        break;
                                    case 5:
                                        iV2 = 32000;
                                        break;
                                    case 6:
                                        iV2 = 24000;
                                        break;
                                    case 7:
                                        iV2 = 22050;
                                        break;
                                    case 8:
                                        iV2 = 16000;
                                        break;
                                    case 9:
                                        iV2 = 12000;
                                        break;
                                    case 10:
                                        iV2 = 11025;
                                        break;
                                    case 11:
                                        iV2 = 8000;
                                        break;
                                    case 12:
                                        iV2 = 7350;
                                        break;
                                    case 13:
                                    case 14:
                                    default:
                                        throw zzaz.b("Unsupported sampling rate index " + iV5);
                                    case 15:
                                        iV2 = 57600;
                                        break;
                                    case 16:
                                        iV2 = 51200;
                                        break;
                                    case 17:
                                        iV2 = Level.ERROR_INT;
                                        break;
                                    case 18:
                                        iV2 = 38400;
                                        break;
                                    case 19:
                                        iV2 = 34150;
                                        break;
                                    case 20:
                                        iV2 = 28800;
                                        break;
                                    case 21:
                                        iV2 = 25600;
                                        break;
                                    case 22:
                                        iV2 = Level.INFO_INT;
                                        break;
                                    case 23:
                                        iV2 = 19200;
                                        break;
                                    case 24:
                                        iV2 = 17075;
                                        break;
                                    case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                                        iV2 = 14400;
                                        break;
                                    case ct10.CITYID_FIELD_NUMBER /* 26 */:
                                        iV2 = 12800;
                                        break;
                                    case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                                        iV2 = 9600;
                                        break;
                                }
                            } else {
                                iV2 = xb4Var2.v(24);
                            }
                            int iV6 = xb4Var2.v(3);
                            if (iV6 == 0) {
                                i2 = 768;
                            } else if (iV6 == 1) {
                                i2 = 1024;
                            } else if (iV6 == 2 || iV6 == 3) {
                                i2 = 2048;
                            } else {
                                if (iV6 != 4) {
                                    throw zzaz.b("Unsupported coreSbrFrameLengthIndex " + iV6);
                                }
                                i2 = 4096;
                            }
                            int i11 = i2;
                            if (iV6 == 0 || iV6 == 1) {
                                c = 0;
                            } else if (iV6 == 2) {
                                c = 2;
                            } else if (iV6 == 3) {
                                c = 3;
                            } else {
                                if (iV6 != 4) {
                                    throw zzaz.b("Unsupported coreSbrFrameLengthIndex " + iV6);
                                }
                                c = 1;
                            }
                            xb4Var2.K(2);
                            r9j.T(xb4Var2);
                            int iV7 = xb4Var2.v(5);
                            int i12 = 1;
                            int i13 = 0;
                            int iR = 0;
                            while (true) {
                                int i14 = 16;
                                if (i13 < iV7 + 1) {
                                    int iV8 = xb4Var2.v(i6);
                                    iR = r9j.R(xb4Var2, 5, 8, 16) + 1 + iR;
                                    if ((iV8 == 0 || iV8 == 2) && xb4Var2.M()) {
                                        r9j.T(xb4Var2);
                                    }
                                    i13++;
                                    i6 = 3;
                                } else {
                                    int i15 = 8;
                                    int iR2 = r9j.R(xb4Var2, 4, 8, 16) + 1;
                                    xb4Var2.J();
                                    int i16 = 0;
                                    while (true) {
                                        double d = 2.0d;
                                        if (i16 < iR2) {
                                            int iV9 = xb4Var2.v(2);
                                            if (iV9 == 0) {
                                                xb4Var2.K(3);
                                                if (xb4Var2.M()) {
                                                    xb4Var2.K(13);
                                                }
                                                if (c > 0) {
                                                    r9j.S(xb4Var2);
                                                }
                                            } else if (iV9 == i12) {
                                                xb4Var2.K(3);
                                                boolean zM = xb4Var2.M();
                                                if (zM) {
                                                    xb4Var2.K(13);
                                                }
                                                if (zM) {
                                                    xb4Var2.J();
                                                }
                                                if (c > 0) {
                                                    r9j.S(xb4Var2);
                                                    i3 = 2;
                                                    iV3 = xb4Var2.v(2);
                                                    c2 = c;
                                                } else {
                                                    i3 = 2;
                                                    iV3 = 0;
                                                    c2 = 0;
                                                }
                                                if (iV3 > 0) {
                                                    xb4Var2.K(6);
                                                    int iV10 = xb4Var2.v(i3);
                                                    xb4Var2.K(4);
                                                    if (xb4Var2.M()) {
                                                        xb4Var2.K(5);
                                                    }
                                                    if (iV3 == 2 || iV3 == 3) {
                                                        xb4Var2.K(6);
                                                    }
                                                    if (iV10 == 2) {
                                                        xb4Var2.J();
                                                    }
                                                }
                                                int iFloor = ((int) Math.floor(Math.log(iR - 1) / Math.log(2.0d))) + 1;
                                                int iV11 = xb4Var2.v(2);
                                                if (iV11 > 0 && xb4Var2.M()) {
                                                    xb4Var2.K(iFloor);
                                                }
                                                if (xb4Var2.M()) {
                                                    xb4Var2.K(iFloor);
                                                }
                                                if (c2 == 0 && iV11 == 0) {
                                                    xb4Var2.J();
                                                }
                                            } else if (iV9 == 3) {
                                                r9j.R(xb4Var2, 4, i15, i14);
                                                int iR3 = r9j.R(xb4Var2, 4, i15, i14);
                                                if (xb4Var2.M()) {
                                                    r9j.R(xb4Var2, i15, i14, 0);
                                                }
                                                xb4Var2.J();
                                                if (iR3 > 0) {
                                                    xb4Var2.K(iR3 * 8);
                                                }
                                            }
                                            i16++;
                                            i15 = 8;
                                            i14 = 16;
                                            i12 = 1;
                                        } else {
                                            if (xb4Var2.M()) {
                                                int i17 = 4;
                                                int i18 = 8;
                                                int iR4 = r9j.R(xb4Var2, 2, 4, 8) + 1;
                                                int i19 = 0;
                                                bArr = null;
                                                while (i19 < iR4) {
                                                    int iR5 = r9j.R(xb4Var2, i17, i18, 16);
                                                    int iR6 = r9j.R(xb4Var2, i17, i18, 16);
                                                    if (iR5 == 7) {
                                                        int iV12 = xb4Var2.v(i17) + 1;
                                                        xb4Var2.K(i17);
                                                        byte[] bArr3 = new byte[iV12];
                                                        for (int i20 = 0; i20 < iV12; i20++) {
                                                            bArr3[i20] = (byte) xb4Var2.v(i18);
                                                        }
                                                        bArr = bArr3;
                                                    } else {
                                                        xb4Var2.K(iR6 * 8);
                                                    }
                                                    i19++;
                                                    i17 = 4;
                                                    i18 = 8;
                                                }
                                            } else {
                                                bArr = null;
                                            }
                                            switch (iV2) {
                                                case 14700:
                                                case 16000:
                                                    d = 3.0d;
                                                    this.l = (int) (((double) iV2) * d);
                                                    this.m = (int) (((double) i11) * d);
                                                    j = this.o;
                                                    j2 = x82Var.d;
                                                    if (j != j2) {
                                                        this.o = j2;
                                                        String strConcat = iV4 != -1 ? "mhm1".concat(String.format(".%02X", Integer.valueOf(iV4))) : "mhm1";
                                                        if (bArr != null || bArr.length <= 0) {
                                                            g260VarX = null;
                                                        } else {
                                                            g260VarX = o160.x(vi50.f, bArr);
                                                        }
                                                        r570 r570Var = new r570();
                                                        r570Var.a = this.b;
                                                        r570Var.a("video/mp2t");
                                                        r570Var.c("audio/mhm1");
                                                        r570Var.C = this.l;
                                                        r570Var.i = strConcat;
                                                        r570Var.o = g260VarX;
                                                        ((xs30) this.t).f(new r670(r570Var));
                                                    }
                                                    b = 1;
                                                    this.p = true;
                                                    break;
                                                case 22050:
                                                case 24000:
                                                    this.l = (int) (((double) iV2) * d);
                                                    this.m = (int) (((double) i11) * d);
                                                    j = this.o;
                                                    j2 = x82Var.d;
                                                    if (j != j2) {
                                                        this.o = j2;
                                                        if (iV4 != -1) {
                                                        }
                                                        if (bArr != null) {
                                                            g260VarX = null;
                                                        } else {
                                                            g260VarX = null;
                                                        }
                                                        r570 r570Var2 = new r570();
                                                        r570Var2.a = this.b;
                                                        r570Var2.a("video/mp2t");
                                                        r570Var2.c("audio/mhm1");
                                                        r570Var2.C = this.l;
                                                        r570Var2.i = strConcat;
                                                        r570Var2.o = g260VarX;
                                                        ((xs30) this.t).f(new r670(r570Var2));
                                                    }
                                                    b = 1;
                                                    this.p = true;
                                                    break;
                                                case 29400:
                                                case 32000:
                                                case 58800:
                                                case 64000:
                                                    d = 1.5d;
                                                    this.l = (int) (((double) iV2) * d);
                                                    this.m = (int) (((double) i11) * d);
                                                    j = this.o;
                                                    j2 = x82Var.d;
                                                    if (j != j2) {
                                                        this.o = j2;
                                                        if (iV4 != -1) {
                                                        }
                                                        if (bArr != null) {
                                                            g260VarX = null;
                                                        } else {
                                                            g260VarX = null;
                                                        }
                                                        r570 r570Var3 = new r570();
                                                        r570Var3.a = this.b;
                                                        r570Var3.a("video/mp2t");
                                                        r570Var3.c("audio/mhm1");
                                                        r570Var3.C = this.l;
                                                        r570Var3.i = strConcat;
                                                        r570Var3.o = g260VarX;
                                                        ((xs30) this.t).f(new r670(r570Var3));
                                                    }
                                                    b = 1;
                                                    this.p = true;
                                                    break;
                                                case 44100:
                                                case 48000:
                                                case 88200:
                                                case 96000:
                                                    d = 1.0d;
                                                    this.l = (int) (((double) iV2) * d);
                                                    this.m = (int) (((double) i11) * d);
                                                    j = this.o;
                                                    j2 = x82Var.d;
                                                    if (j != j2) {
                                                        this.o = j2;
                                                        if (iV4 != -1) {
                                                        }
                                                        if (bArr != null) {
                                                            g260VarX = null;
                                                        } else {
                                                            g260VarX = null;
                                                        }
                                                        r570 r570Var4 = new r570();
                                                        r570Var4.a = this.b;
                                                        r570Var4.a("video/mp2t");
                                                        r570Var4.c("audio/mhm1");
                                                        r570Var4.C = this.l;
                                                        r570Var4.i = strConcat;
                                                        r570Var4.o = g260VarX;
                                                        ((xs30) this.t).f(new r670(r570Var4));
                                                    }
                                                    b = 1;
                                                    this.p = true;
                                                    break;
                                                default:
                                                    throw zzaz.b("Unsupported sampling rate " + iV2);
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            if (i10 == 17) {
                                byte[] bArr4 = rd50Var2.a;
                                xb4 xb4Var3 = new xb4(bArr4, bArr4.length, (byte) 4);
                                if (xb4Var3.M()) {
                                    xb4Var3.K(2);
                                    iV = xb4Var3.v(13);
                                } else {
                                    iV = 0;
                                }
                                this.n = iV;
                            } else if (i10 == 2) {
                                if (this.p) {
                                    this.f = false;
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                int i21 = this.m - this.n;
                                double d2 = this.l;
                                long jRound = Math.round(this.c);
                                if (this.e) {
                                    this.e = false;
                                    this.c = this.d;
                                } else {
                                    this.c += (((double) i21) * 1000000.0d) / d2;
                                }
                                ((xs30) this.t).c(jRound, i, this.k, 0, null);
                                this.p = false;
                                this.n = 0;
                                this.k = 0;
                            }
                            b = 1;
                        }
                        this.a = b;
                    }
                } else {
                    int iMin3 = Math.min(rd50Var.n(), rd50Var3.n());
                    rd50Var.f(rd50Var3.a, rd50Var3.b, iMin3);
                    rd50Var3.k(iMin3);
                    if (rd50Var3.n() == 0) {
                        int i22 = rd50Var3.c;
                        xb4Var.b = rd50Var3.a;
                        xb4Var.c = 0;
                        xb4Var.d = 0;
                        xb4Var.e = i22;
                        xb4Var.s();
                        int iR7 = r9j.R(xb4Var, 3, 8, 8);
                        x82Var.c = iR7;
                        if (iR7 != -1) {
                            i150.d(Math.max(Math.max(2, 8), 32) <= 63);
                            gw40.a(gw40.a(3L, 255L), 4294967296L);
                            if (xb4Var.q() < 2) {
                                j3 = -1;
                            } else {
                                long jX = xb4Var.x(2);
                                if (jX == 3) {
                                    if (xb4Var.q() >= 8) {
                                        long jX2 = xb4Var.x(8);
                                        jX = jX2 + 3;
                                        if (jX2 == 255) {
                                            if (xb4Var.q() >= 32) {
                                                jX = xb4Var.x(32) + jX;
                                            }
                                        }
                                    }
                                    j3 = -1;
                                }
                                j3 = jX;
                            }
                            x82Var.d = j3;
                            if (j3 != -1) {
                                if (j3 > 16) {
                                    throw zzaz.b("Contains sub-stream with an invalid packet label " + j3);
                                }
                                if (j3 == 0) {
                                    int i23 = x82Var.c;
                                    if (i23 == 1) {
                                        throw zzaz.a(null, "Mpegh3daConfig packet with invalid packet label 0");
                                    }
                                    if (i23 == 2) {
                                        throw zzaz.a(null, "Mpegh3daFrame packet with invalid packet label 0");
                                    }
                                    if (i23 == 17) {
                                        throw zzaz.a(null, "AudioTruncation packet with invalid packet label 0");
                                    }
                                }
                                int iR8 = r9j.R(xb4Var, 11, 24, 24);
                                x82Var.e = iR8;
                                if (iR8 != -1) {
                                    this.j = 0;
                                    this.k = iR8 + i22 + this.k;
                                    rd50Var3.j(0);
                                    ((xs30) this.t).b(rd50Var3.c, rd50Var3);
                                    rd50Var3.g(2);
                                    rd50Var2.g(x82Var.e);
                                    this.i = true;
                                    this.a = (byte) 2;
                                }
                            }
                        }
                        int i24 = rd50Var3.c;
                        if (i24 < 15) {
                            rd50Var3.i(i24 + 1);
                        }
                    }
                    this.i = false;
                }
            }
        }
    }

    @Override // defpackage.f0a
    public void e() {
        this.a = (byte) 0;
        this.h = 0;
        ((lop) this.q).J(2);
        this.j = 0;
        this.k = 0;
        this.l = -2147483647;
        this.m = -1;
        this.n = 0;
        this.o = -1L;
        this.p = false;
        this.e = false;
        this.i = true;
        this.f = true;
        this.c = -9.223372036854776E18d;
        this.d = -9.223372036854776E18d;
    }

    @Override // defpackage.f0a
    public void g(e7c e7cVar, a010 a010Var) {
        a010Var.a();
        a010Var.b();
        this.b = a010Var.e;
        a010Var.b();
        this.t = e7cVar.I(a010Var.d, 1);
    }

    @Override // defpackage.zy30
    public void h(int i, long j) {
        this.g = i;
        if (!this.f && (this.k != 0 || !this.i)) {
            this.e = true;
        }
        if (j != -9223372036854775807L) {
            double d = j;
            if (this.e) {
                this.d = d;
            } else {
                this.c = d;
            }
        }
    }

    @Override // defpackage.zy30
    public void i(es30 es30Var, a010 a010Var) {
        a010Var.c();
        a010Var.d();
        this.b = a010Var.e;
        a010Var.d();
        this.t = es30Var.v(a010Var.d, 1);
    }

    @Override // defpackage.f0a
    public void k(int i, long j) {
        this.g = i;
        if (!this.f && (this.k != 0 || !this.i)) {
            this.e = true;
        }
        if (j != -9223372036854775807L) {
            if (this.e) {
                this.d = j;
            } else {
                this.c = j;
            }
        }
    }

    @Override // defpackage.zy30
    public void b(boolean z) {
    }
}
