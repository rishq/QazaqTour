package defpackage;

import androidx.media3.common.ParserException;
import androidx.media3.common.a;
import java.math.RoundingMode;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ou9 implements f0a {
    public final lop a;
    public final String c;
    public final int d;
    public String e;
    public jbz f;
    public int h;
    public int i;
    public int j;
    public long k;
    public a l;
    public int m;
    public int n;
    public int o;
    public boolean r;
    public boolean u;
    public boolean v;
    public byte g = 0;
    public long s = -9223372036854775807L;
    public long t = -9223372036854775807L;
    public final AtomicInteger b = new AtomicInteger();
    public int p = -1;
    public int q = -1;

    public ou9(String str, int i, int i2) {
        this.a = new lop(new byte[i2]);
        this.c = str;
        this.d = i;
    }

    @Override // defpackage.f0a
    public final void a(lop lopVar) throws ParserException {
        int i;
        byte b;
        int i2;
        byte b2;
        long j;
        int iG;
        long jX;
        int i3;
        int i4;
        this.f.getClass();
        while (lopVar.a() > 0) {
            byte b3 = this.g;
            lop lopVar2 = this.a;
            switch (b3) {
                case 0:
                    while (lopVar.a() > 0) {
                        int i5 = this.j << 8;
                        this.j = i5;
                        int iZ = i5 | lopVar.z();
                        this.j = iZ;
                        int iN = v5g.N(iZ);
                        this.o = iN;
                        if (iN != 0) {
                            c(this.j);
                            this.j = 0;
                            if (!this.v || this.o != 2) {
                                int i6 = this.o;
                                if (i6 == 1) {
                                    this.v = false;
                                }
                                if (i6 != 3 && i6 != 4) {
                                    if (i6 == 1) {
                                        this.g = (byte) 1;
                                    } else {
                                        this.g = (byte) 2;
                                    }
                                }
                                this.g = (byte) 4;
                            }
                            this.h = 0;
                        }
                        break;
                    }
                    break;
                case 1:
                    if (b(lopVar, lopVar2.a, 18)) {
                        this.u = true;
                        byte[] bArr = lopVar2.a;
                        if (this.l == null) {
                            String str = this.e;
                            xb4 xb4VarO = v5g.O(bArr);
                            xb4VarO.o(60);
                            int i7 = v5g.h[xb4VarO.g(6)];
                            int i8 = v5g.i[xb4VarO.g(4)];
                            int iG2 = xb4VarO.g(5);
                            int i9 = iG2 >= 29 ? -1 : (v5g.j[iG2] * 1000) / 2;
                            xb4VarO.o(10);
                            int i10 = i7 + (xb4VarO.g(2) > 0 ? 1 : 0);
                            nud nudVar = new nud();
                            nudVar.a = str;
                            nudVar.n = b4l.n("video/mp2t");
                            nudVar.o = b4l.n("audio/vnd.dts");
                            nudVar.i = i9;
                            nudVar.I = i10;
                            nudVar.K = i8;
                            nudVar.s = null;
                            nudVar.d = this.c;
                            nudVar.f = this.d;
                            this.l = new a(nudVar);
                            this.r = true;
                        }
                        this.m = v5g.L(bArr);
                        byte b4 = bArr[0];
                        if (b4 != -2) {
                            if (b4 == -1) {
                                i = (bArr[4] & 7) << 4;
                                b2 = bArr[7];
                            } else if (b4 != 31) {
                                i = (bArr[4] & 1) << 6;
                                b = bArr[5];
                            } else {
                                i = (bArr[r3] & 7) << 4;
                                b2 = bArr[6];
                            }
                            i2 = b2 & 60;
                            this.k = j62.E(va20.V(this.l.L, (((i2 >> 2) | i) + 1) * 32));
                            lopVar2.M(0);
                            this.f.g(18, lopVar2);
                            this.g = (byte) 6;
                        } else {
                            i = (bArr[r3] & 1) << 6;
                            b = bArr[4];
                        }
                        i2 = b & 252;
                        this.k = j62.E(va20.V(this.l.L, (((i2 >> 2) | i) + 1) * 32));
                        lopVar2.M(0);
                        this.f.g(18, lopVar2);
                        this.g = (byte) 6;
                        break;
                    }
                    break;
                case 2:
                    if (b(lopVar, lopVar2.a, 7)) {
                        xb4 xb4VarO2 = v5g.O(lopVar2.a);
                        xb4VarO2.o(42);
                        this.p = xb4VarO2.g(xb4VarO2.f() ? 12 : 8) + 1;
                        this.g = (byte) 3;
                    }
                    break;
                case 3:
                    if (b(lopVar, lopVar2.a, this.p)) {
                        pu9 pu9VarX = v5g.X(lopVar2.a);
                        d(pu9VarX);
                        this.m = pu9VarX.d;
                        long j2 = pu9VarX.e;
                        if (j2 != -9223372036854775807L) {
                            this.k = j2;
                        }
                        lopVar2.M(0);
                        this.f.g(this.p, lopVar2);
                        this.g = (byte) 6;
                    }
                    break;
                case 4:
                    if (b(lopVar, lopVar2.a, 6)) {
                        xb4 xb4VarO3 = v5g.O(lopVar2.a);
                        xb4VarO3.o(32);
                        int iY = v5g.Y(xb4VarO3, v5g.p) + 1;
                        this.q = iY;
                        int i11 = this.h;
                        if (i11 > iY) {
                            int i12 = i11 - iY;
                            this.h = i11 - i12;
                            lopVar.M(lopVar.b - i12);
                        }
                        this.g = (byte) 5;
                    }
                    break;
                case 5:
                    if (b(lopVar, lopVar2.a, this.q)) {
                        byte[] bArr2 = lopVar2.a;
                        xb4 xb4VarO4 = v5g.O(bArr2);
                        int i13 = xb4VarO4.g(32) == 1078008818 ? 1 : 0;
                        int iY2 = v5g.Y(xb4VarO4, v5g.l);
                        int i14 = iY2 + 1;
                        if (i13 == 0) {
                            j = -9223372036854775807L;
                            iG = -2147483647;
                            jX = -9223372036854775807L;
                        } else {
                            if (!xb4VarO4.f()) {
                                throw ParserException.d("Only supports full channel mask-based audio presentation");
                            }
                            j = -9223372036854775807L;
                            int i15 = iY2 - 1;
                            int i16 = (bArr2[iY2] & 255) | ((bArr2[i15] << 8) & 65535);
                            String str2 = va20.a;
                            int i17 = 65535;
                            for (int i18 = 0; i18 < i15; i18++) {
                                byte b5 = bArr2[i18];
                                int i19 = (((b5 & 255) >> 4) ^ ((i17 >> 12) & 255)) & 255;
                                int i20 = (i17 << 4) & 65535;
                                int[] iArr = va20.j;
                                int i21 = (iArr[i19] ^ i20) & 65535;
                                i17 = (((i21 << 4) & 65535) ^ iArr[((b5 & 15) ^ ((i21 >> 12) & 255)) & 255]) & 65535;
                            }
                            if (i16 != i17) {
                                throw ParserException.a("CRC check failed", null);
                            }
                            int iG3 = xb4VarO4.g(2);
                            if (iG3 == 0) {
                                i3 = 512;
                            } else if (iG3 == 1) {
                                i3 = 480;
                            } else {
                                if (iG3 != 2) {
                                    throw ParserException.a("Unsupported base duration index in DTS UHD header: " + iG3, null);
                                }
                                i3 = 384;
                            }
                            int iG4 = (xb4VarO4.g(3) + 1) * i3;
                            int iG5 = xb4VarO4.g(2);
                            if (iG5 == 0) {
                                i4 = 32000;
                            } else if (iG5 == 1) {
                                i4 = 44100;
                            } else {
                                if (iG5 != 2) {
                                    throw ParserException.a("Unsupported clock rate index in DTS UHD header: " + iG5, null);
                                }
                                i4 = 48000;
                            }
                            if (xb4VarO4.f()) {
                                xb4VarO4.o(36);
                            }
                            iG = (1 << xb4VarO4.g(2)) * i4;
                            jX = va20.X(iG4, 1000000L, i4, RoundingMode.DOWN);
                        }
                        int i22 = iG;
                        int iY3 = 0;
                        for (int i23 = 0; i23 < i13; i23++) {
                            iY3 += v5g.Y(xb4VarO4, v5g.m);
                        }
                        AtomicInteger atomicInteger = this.b;
                        if (i13 != 0) {
                            atomicInteger.set(v5g.Y(xb4VarO4, v5g.n));
                        }
                        int iY4 = iY3 + (atomicInteger.get() != 0 ? v5g.Y(xb4VarO4, v5g.o) : 0) + i14;
                        pu9 pu9Var = new pu9(jX, "audio/vnd.dts.uhd;profile=p2", 2, i22, iY4);
                        if (this.o == 3) {
                            d(pu9Var);
                        }
                        this.m = iY4;
                        if (jX == j) {
                            jX = 0;
                        }
                        this.k = jX;
                        lopVar2.M(0);
                        this.f.g(this.q, lopVar2);
                        this.g = (byte) 6;
                    } else {
                        continue;
                    }
                    break;
                case 6:
                    int iMin = Math.min(lopVar.a(), this.m - this.h);
                    this.f.g(iMin, lopVar);
                    int i24 = this.h + iMin;
                    this.h = i24;
                    int i25 = this.m;
                    if (i24 == i25) {
                        if (this.o == 1) {
                            this.n = i25;
                            this.h = 0;
                            this.i = 0;
                            this.g = (byte) 7;
                        } else {
                            ln1.F(this.s != -9223372036854775807L);
                            int i26 = this.m;
                            int i27 = this.o;
                            int i28 = i26 + (i27 == 2 ? this.n : 0);
                            long j3 = this.s;
                            this.f.a(j3, i27 == 4 ? 0 : 1, i28, 0, null);
                            this.s += this.k;
                            long j4 = this.t;
                            if (j4 != -9223372036854775807L) {
                                if (j4 != j3) {
                                    this.s = j4;
                                }
                                this.t = -9223372036854775807L;
                            }
                            this.n = 0;
                            this.g = (byte) 0;
                        }
                    }
                    break;
                case 7:
                    while (lopVar.a() > 0 && this.h < 4) {
                        int i29 = this.i << 8;
                        this.i = i29;
                        this.i = i29 | lopVar.z();
                        this.h++;
                    }
                    if (this.h == 4) {
                        if (v5g.N(this.i) == 2) {
                            c(this.i);
                            this.o = 2;
                            this.i = 0;
                            this.g = (byte) 2;
                        } else {
                            if (this.r) {
                                jbz jbzVar = this.f;
                                a aVar = this.l;
                                aVar.getClass();
                                jbzVar.d(aVar);
                                this.r = false;
                            }
                            ln1.F(this.s != -9223372036854775807L);
                            long j5 = this.s;
                            this.f.a(j5, 1, this.n, 0, null);
                            this.s += this.k;
                            long j6 = this.t;
                            if (j6 != -9223372036854775807L) {
                                if (j6 != j5) {
                                    this.s = j6;
                                }
                                this.t = -9223372036854775807L;
                            }
                            this.n = 0;
                            int i30 = this.i;
                            this.j = i30;
                            this.i = 0;
                            int iN2 = v5g.N(i30);
                            this.o = iN2;
                            if (iN2 == 3 || iN2 == 4) {
                                c(this.j);
                                this.j = 0;
                                this.g = (byte) 4;
                            } else if (iN2 == 1) {
                                c(this.j);
                                this.j = 0;
                                this.g = (byte) 1;
                            } else {
                                this.h = 0;
                                this.g = (byte) 0;
                            }
                        }
                    }
                    break;
                default:
                    ea20.q();
                    return;
            }
        }
    }

    public final boolean b(lop lopVar, byte[] bArr, int i) {
        int iMin = Math.min(lopVar.a(), i - this.h);
        lopVar.k(bArr, this.h, iMin);
        int i2 = this.h + iMin;
        this.h = i2;
        return i2 == i;
    }

    public final void c(int i) {
        byte[] bArr = this.a.a;
        bArr[0] = (byte) ((i >> 24) & 255);
        bArr[1] = (byte) ((i >> 16) & 255);
        bArr[2] = (byte) ((i >> 8) & 255);
        bArr[3] = (byte) (i & 255);
        this.h = 4;
    }

    public final void d(pu9 pu9Var) {
        int i = pu9Var.b;
        int i2 = pu9Var.c;
        if (i == -2147483647 || i2 == -1) {
            return;
        }
        String str = pu9Var.a;
        if (str == null) {
            a aVar = this.l;
            str = aVar != null ? aVar.p : null;
        }
        a aVar2 = this.l;
        if (aVar2 != null && !this.r && i2 == aVar2.J && i == aVar2.L && Objects.equals(str, aVar2.p)) {
            return;
        }
        a aVar3 = this.l;
        nud nudVar = aVar3 == null ? new nud() : aVar3.a();
        nudVar.a = this.e;
        nudVar.n = b4l.n("video/mp2t");
        nudVar.o = b4l.n(str);
        nudVar.I = i2;
        nudVar.K = i;
        nudVar.d = this.c;
        nudVar.f = this.d;
        a aVar4 = new a(nudVar);
        this.l = aVar4;
        this.f.d(aVar4);
        this.r = false;
    }

    @Override // defpackage.f0a
    public final void e() {
        this.g = (byte) 0;
        this.h = 0;
        this.j = 0;
        this.i = 0;
        this.n = 0;
        this.s = -9223372036854775807L;
        this.t = -9223372036854775807L;
        this.b.set(0);
        this.r = false;
        this.v = this.u;
    }

    @Override // defpackage.f0a
    public final void f() {
        if (this.g == 7) {
            this.f.getClass();
            if (this.r) {
                jbz jbzVar = this.f;
                a aVar = this.l;
                aVar.getClass();
                jbzVar.d(aVar);
                this.r = false;
            }
            long j = this.s;
            if (j != -9223372036854775807L) {
                this.f.a(j, 1, this.n, 0, null);
                this.s += this.k;
            }
            this.n = 0;
            this.h = 0;
            this.j = 0;
            this.i = 0;
            this.g = (byte) 0;
        }
    }

    @Override // defpackage.f0a
    public final void g(e7c e7cVar, a010 a010Var) {
        a010Var.a();
        a010Var.b();
        this.e = a010Var.e;
        a010Var.b();
        this.f = e7cVar.I(a010Var.d, 1);
    }

    @Override // defpackage.f0a
    public final void k(int i, long j) {
        if (j != -9223372036854775807L) {
            if (this.g != 0) {
                this.t = j;
            } else {
                this.s = j;
                this.t = -9223372036854775807L;
            }
        }
    }
}
