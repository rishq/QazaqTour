package defpackage;

import androidx.media3.common.ParserException;
import androidx.media3.common.a;
import com.google.android.gms.internal.ads.zzaz;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vqh implements f0a, zy30 {
    public final String a;
    public final int b;
    public String c;
    public byte d;
    public int e;
    public int f;
    public short g;
    public long h;
    public boolean i;
    public int j;
    public int k;
    public int l;
    public boolean m;
    public long n;
    public int o;
    public long p;
    public int q;
    public String r;
    public final Object s;
    public final Object t;
    public Object u;
    public Object v;

    public vqh(String str, int i, byte b) {
        switch (b) {
            case 1:
                this.a = str;
                this.b = i;
                rd50 rd50Var = new rd50(1024);
                this.s = rd50Var;
                byte[] bArr = rd50Var.a;
                this.t = new xb4(bArr, bArr.length, (byte) 4);
                this.h = -9223372036854775807L;
                break;
            default:
                this.a = str;
                this.b = i;
                lop lopVar = new lop(1024);
                this.s = lopVar;
                byte[] bArr2 = lopVar.a;
                this.t = new xb4(bArr2, bArr2.length, (byte) 1);
                this.h = -9223372036854775807L;
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r3v32, types: [int, short] */
    @Override // defpackage.f0a
    public void a(lop lopVar) throws ParserException {
        int iG;
        boolean zF;
        lop lopVar2 = (lop) this.s;
        xb4 xb4Var = (xb4) this.t;
        ((jbz) this.u).getClass();
        while (lopVar.a() > 0) {
            byte b = this.d;
            if (b != 0) {
                if (b == 1) {
                    ?? Z = lopVar.z();
                    if ((Z & 224) == 224) {
                        this.g = Z;
                        this.d = (byte) 2;
                    } else if (Z != 86) {
                        this.d = (byte) 0;
                    }
                } else if (b == 2) {
                    int iZ = ((this.g & (-225)) << 8) | lopVar.z();
                    this.f = iZ;
                    if (iZ > lopVar2.a.length) {
                        lopVar2.J(iZ);
                        byte[] bArr = lopVar2.a;
                        xb4Var.k(bArr.length, bArr);
                    }
                    this.e = 0;
                    this.d = (byte) 3;
                } else {
                    if (b != 3) {
                        ea20.q();
                        return;
                    }
                    int iMin = Math.min(lopVar.a(), this.f - this.e);
                    lopVar.k(xb4Var.b, this.e, iMin);
                    int i = this.e + iMin;
                    this.e = i;
                    if (i == this.f) {
                        xb4Var.m(0);
                        if (xb4Var.f()) {
                            if (this.i) {
                            }
                            this.d = (byte) 0;
                        } else {
                            this.i = true;
                            int iG2 = xb4Var.g(1);
                            int iG3 = iG2 == 1 ? xb4Var.g(1) : 0;
                            this.j = iG3;
                            if (iG3 != 0) {
                                throw ParserException.a(null, null);
                            }
                            if (iG2 == 1) {
                                xb4Var.g((xb4Var.g(2) + 1) * 8);
                            }
                            if (!xb4Var.f()) {
                                throw ParserException.a(null, null);
                            }
                            this.k = xb4Var.g(6);
                            int iG4 = xb4Var.g(4);
                            int iG5 = xb4Var.g(3);
                            if (iG4 != 0 || iG5 != 0) {
                                throw ParserException.a(null, null);
                            }
                            if (iG2 == 0) {
                                int iE = xb4Var.e();
                                int iB = xb4Var.b();
                                o0 o0VarE = wv7.E(xb4Var, true);
                                this.r = o0VarE.c;
                                this.o = o0VarE.a;
                                this.q = o0VarE.b;
                                int iB2 = iB - xb4Var.b();
                                xb4Var.m(iE);
                                byte[] bArr2 = new byte[(iB2 + 7) / 8];
                                xb4Var.h(iB2, bArr2);
                                nud nudVar = new nud();
                                nudVar.a = this.c;
                                nudVar.n = b4l.n("video/mp2t");
                                nudVar.o = b4l.n("audio/mp4a-latm");
                                nudVar.k = this.r;
                                nudVar.I = this.q;
                                nudVar.K = this.o;
                                nudVar.r = Collections.singletonList(bArr2);
                                nudVar.d = this.a;
                                nudVar.f = this.b;
                                a aVar = new a(nudVar);
                                if (!aVar.equals((a) this.v)) {
                                    this.v = aVar;
                                    this.p = 1024000000 / ((long) aVar.L);
                                    ((jbz) this.u).d(aVar);
                                }
                            } else {
                                int iG6 = xb4Var.g((xb4Var.g(2) + 1) * 8);
                                int iB3 = xb4Var.b();
                                o0 o0VarE2 = wv7.E(xb4Var, true);
                                this.r = o0VarE2.c;
                                this.o = o0VarE2.a;
                                this.q = o0VarE2.b;
                                xb4Var.o(iG6 - (iB3 - xb4Var.b()));
                            }
                            int iG7 = xb4Var.g(3);
                            this.l = iG7;
                            if (iG7 == 0) {
                                xb4Var.o(8);
                            } else if (iG7 == 1) {
                                xb4Var.o(9);
                            } else if (iG7 == 3 || iG7 == 4 || iG7 == 5) {
                                xb4Var.o(6);
                            } else {
                                if (iG7 != 6 && iG7 != 7) {
                                    ea20.q();
                                    return;
                                }
                                xb4Var.o(1);
                            }
                            boolean zF2 = xb4Var.f();
                            this.m = zF2;
                            this.n = 0L;
                            if (zF2) {
                                if (iG2 == 1) {
                                    this.n = xb4Var.g((xb4Var.g(2) + 1) * 8);
                                } else {
                                    do {
                                        zF = xb4Var.f();
                                        this.n = (this.n << 8) + ((long) xb4Var.g(8));
                                    } while (zF);
                                }
                            }
                            if (xb4Var.f()) {
                                xb4Var.o(8);
                            }
                        }
                        if (this.j != 0) {
                            throw ParserException.a(null, null);
                        }
                        if (this.k != 0) {
                            throw ParserException.a(null, null);
                        }
                        if (this.l != 0) {
                            throw ParserException.a(null, null);
                        }
                        int i2 = 0;
                        do {
                            iG = xb4Var.g(8);
                            i2 += iG;
                        } while (iG == 255);
                        int iE2 = xb4Var.e();
                        if ((iE2 & 7) == 0) {
                            lopVar2.M(iE2 >> 3);
                        } else {
                            xb4Var.h(i2 * 8, lopVar2.a);
                            lopVar2.M(0);
                        }
                        ((jbz) this.u).g(i2, lopVar2);
                        ln1.F(this.h != -9223372036854775807L);
                        ((jbz) this.u).a(this.h, 1, i2, 0, null);
                        this.h += this.p;
                        if (this.m) {
                            xb4Var.o((int) this.n);
                        }
                        this.d = (byte) 0;
                    } else {
                        continue;
                    }
                }
            } else if (lopVar.z() == 86) {
                this.d = (byte) 1;
            }
        }
    }

    @Override // defpackage.zy30
    public void c() {
        this.d = (byte) 0;
        this.h = -9223372036854775807L;
        this.i = false;
    }

    /* JADX WARN: Type inference failed for: r3v47, types: [int, short] */
    @Override // defpackage.zy30
    public void d(rd50 rd50Var) throws zzaz {
        int iV;
        int i;
        int iV2;
        boolean zM;
        int i2;
        xb4 xb4Var = (xb4) this.t;
        rd50 rd50Var2 = (rd50) this.s;
        i150.c((xs30) this.u);
        while (rd50Var.n() > 0) {
            byte b = this.d;
            if (b != 0) {
                if (b == 1) {
                    ?? T = rd50Var.t();
                    if ((T & 224) == 224) {
                        this.g = T;
                        this.d = (byte) 2;
                    } else if (T != 86) {
                        this.d = (byte) 0;
                    }
                } else if (b != 2) {
                    int iMin = Math.min(rd50Var.n(), this.f - this.e);
                    rd50Var.f(xb4Var.b, this.e, iMin);
                    int i3 = this.e + iMin;
                    this.e = i3;
                    if (i3 == this.f) {
                        xb4Var.I(0);
                        if (xb4Var.M()) {
                            if (this.i) {
                            }
                            this.d = (byte) 0;
                        } else {
                            this.i = true;
                            int iV3 = xb4Var.v(1);
                            if (iV3 == 1) {
                                iV2 = xb4Var.v(1);
                                i = 1;
                            } else {
                                i = iV3;
                                iV2 = 0;
                            }
                            this.j = iV2;
                            if (iV2 != 0) {
                                throw zzaz.a(null, null);
                            }
                            if (i == 1) {
                                xb4Var.v((xb4Var.v(2) + 1) * 8);
                                i = 1;
                            }
                            if (!xb4Var.M()) {
                                throw zzaz.a(null, null);
                            }
                            this.k = xb4Var.v(6);
                            int iV4 = xb4Var.v(4);
                            int iV5 = xb4Var.v(3);
                            if (iV4 != 0 || iV5 != 0) {
                                throw zzaz.a(null, null);
                            }
                            if (i == 0) {
                                int i4 = (xb4Var.c * 8) + xb4Var.d;
                                int iQ = xb4Var.q();
                                o0 o0VarN = cb60.N(xb4Var, true);
                                this.r = o0VarN.c;
                                this.o = o0VarN.a;
                                this.q = o0VarN.b;
                                int iQ2 = iQ - xb4Var.q();
                                xb4Var.I(i4);
                                byte[] bArr = new byte[(iQ2 + 7) / 8];
                                xb4Var.C(iQ2, bArr);
                                r570 r570Var = new r570();
                                r570Var.a = this.c;
                                r570Var.a("video/mp2t");
                                r570Var.c("audio/mp4a-latm");
                                r570Var.i = this.r;
                                r570Var.B = this.q;
                                r570Var.C = this.o;
                                r570Var.o = Collections.singletonList(bArr);
                                r570Var.d = this.a;
                                r570Var.f = this.b;
                                r670 r670Var = new r670(r570Var);
                                if (!r670Var.equals((r670) this.v)) {
                                    this.v = r670Var;
                                    this.p = 1024000000 / ((long) r670Var.D);
                                    ((xs30) this.u).f(r670Var);
                                }
                            } else {
                                int iV6 = xb4Var.v((xb4Var.v(2) + 1) * 8);
                                int iQ3 = xb4Var.q();
                                o0 o0VarN2 = cb60.N(xb4Var, true);
                                this.r = o0VarN2.c;
                                this.o = o0VarN2.a;
                                this.q = o0VarN2.b;
                                xb4Var.K(iV6 - (iQ3 - xb4Var.q()));
                            }
                            int iV7 = xb4Var.v(3);
                            this.l = iV7;
                            if (iV7 == 0) {
                                xb4Var.K(8);
                            } else if (iV7 == 1) {
                                xb4Var.K(9);
                            } else if (iV7 == 3 || iV7 == 4 || iV7 == 5) {
                                xb4Var.K(6);
                            } else {
                                if (iV7 != 6 && iV7 != 7) {
                                    ea20.q();
                                    return;
                                }
                                xb4Var.K(1);
                            }
                            boolean zM2 = xb4Var.M();
                            this.m = zM2;
                            this.n = 0L;
                            if (zM2) {
                                if (i != 1) {
                                    do {
                                        zM = xb4Var.M();
                                        this.n = (this.n << 8) + ((long) xb4Var.v(8));
                                    } while (zM);
                                } else {
                                    this.n = xb4Var.v((xb4Var.v(2) + 1) * 8);
                                }
                            }
                            if (xb4Var.M()) {
                                xb4Var.K(8);
                            }
                        }
                        if (this.j != 0) {
                            throw zzaz.a(null, null);
                        }
                        if (this.k != 0) {
                            throw zzaz.a(null, null);
                        }
                        if (this.l != 0) {
                            throw zzaz.a(null, null);
                        }
                        int i5 = 0;
                        do {
                            iV = xb4Var.v(8);
                            i5 += iV;
                        } while (iV == 255);
                        int i6 = (xb4Var.c * 8) + xb4Var.d;
                        if ((i6 & 7) == 0) {
                            rd50Var2.j(i6 >> 3);
                        } else {
                            xb4Var.C(i5 * 8, rd50Var2.a);
                            rd50Var2.j(0);
                        }
                        ((xs30) this.u).b(i5, rd50Var2);
                        i150.f(this.h != -9223372036854775807L);
                        ((xs30) this.u).c(this.h, 1, i5, 0, null);
                        this.h += this.p;
                        if (this.m) {
                            xb4Var.K((int) this.n);
                        }
                        this.d = (byte) 0;
                    } else {
                        continue;
                    }
                } else {
                    int iT = ((this.g & (-225)) << 8) | rd50Var.t();
                    this.f = iT;
                    if (iT > rd50Var2.a.length) {
                        rd50Var2.g(iT);
                        byte[] bArr2 = rd50Var2.a;
                        int length = bArr2.length;
                        xb4Var.b = bArr2;
                        i2 = 0;
                        xb4Var.c = 0;
                        xb4Var.d = 0;
                        xb4Var.e = length;
                    } else {
                        i2 = 0;
                    }
                    this.e = i2;
                    this.d = (byte) 3;
                }
            } else if (rd50Var.t() == 86) {
                this.d = (byte) 1;
            }
        }
    }

    @Override // defpackage.f0a
    public void e() {
        this.d = (byte) 0;
        this.h = -9223372036854775807L;
        this.i = false;
    }

    @Override // defpackage.f0a
    public void g(e7c e7cVar, a010 a010Var) {
        a010Var.a();
        a010Var.b();
        this.u = e7cVar.I(a010Var.d, 1);
        a010Var.b();
        this.c = a010Var.e;
    }

    @Override // defpackage.zy30
    public void h(int i, long j) {
        this.h = j;
    }

    @Override // defpackage.zy30
    public void i(es30 es30Var, a010 a010Var) {
        a010Var.c();
        a010Var.d();
        this.u = es30Var.v(a010Var.d, 1);
        a010Var.d();
        this.c = a010Var.e;
    }

    @Override // defpackage.f0a
    public void k(int i, long j) {
        this.h = j;
    }

    @Override // defpackage.zy30
    public void b(boolean z) {
    }
}
