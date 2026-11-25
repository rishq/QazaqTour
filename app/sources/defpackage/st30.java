package defpackage;

import com.google.android.gms.internal.ads.zzaz;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class st30 implements cs30 {
    public es30 d;
    public xs30 e;
    public f440 g;
    public u5d h;
    public int i;
    public int j;
    public rt30 k;
    public int l;
    public long m;
    public final byte[] a = new byte[42];
    public final rd50 b = new rd50(new byte[32768], 0);
    public final s5d c = new s5d();
    public byte f = 0;

    @Override // defpackage.cs30
    public final List k() {
        m160 m160Var = o160.c;
        return g260.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v9 */
    @Override // defpackage.cs30
    public final int l(ds30 ds30Var, s5d s5dVar) throws zzaz, EOFException, InterruptedIOException {
        boolean z;
        u5d u5dVar;
        rs30 gs30Var;
        long j;
        long j2;
        boolean zI0;
        byte b = this.f;
        f440 f440Var = null;
        byte b2 = 1;
        int i = 0;
        if (b == 0) {
            ((tr30) ds30Var).g = 0;
            tr30 tr30Var = (tr30) ds30Var;
            long jC = tr30Var.c();
            f440 f440VarR = new qvy((byte) 9).r(ds30Var, null);
            if (f440VarR != null && f440VarR.a.length != 0) {
                f440Var = f440VarR;
            }
            tr30Var.e((int) (tr30Var.c() - jC));
            this.g = f440Var;
            this.f = (byte) 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (b == 1) {
            ((tr30) ds30Var).B(bArr, 0, 42, false);
            ((tr30) ds30Var).g = 0;
            this.f = (byte) 2;
            return 0;
        }
        if (b == 2) {
            rd50 rd50Var = new rd50(4);
            ((tr30) ds30Var).A(rd50Var.a, 0, 4, false);
            if (rd50Var.B() != 1716281667) {
                throw zzaz.a(null, "Failed to read FLAC stream marker.");
            }
            this.f = (byte) 3;
            return 0;
        }
        int i2 = 7;
        if (b != 3) {
            long j3 = 0;
            if (b == 4) {
                ((tr30) ds30Var).g = 0;
                rd50 rd50Var2 = new rd50(2);
                tr30 tr30Var2 = (tr30) ds30Var;
                tr30Var2.B(rd50Var2.a, 0, 2, false);
                int iX = rd50Var2.x();
                if ((iX >> 2) != 16382) {
                    tr30Var2.g = 0;
                    throw zzaz.a(null, "First frame does not start with sync code.");
                }
                tr30Var2.g = 0;
                this.j = iX;
                es30 es30Var = this.d;
                int i3 = vi50.a;
                long j4 = tr30Var2.e;
                long j5 = tr30Var2.d;
                u5d u5dVar2 = this.h;
                u5dVar2.getClass();
                if (((g620) u5dVar2.k) != null) {
                    gs30Var = new gs30(u5dVar2, j4, (byte) 0);
                    i = 0;
                } else if (j5 == -1 || u5dVar2.j <= 0) {
                    i = 0;
                    gs30Var = new gs30(u5dVar2.e(), 0L);
                } else {
                    int i4 = this.j;
                    int i5 = u5dVar2.c;
                    ug10 ug10Var = new ug10(u5dVar2, (byte) 3);
                    t040 t040Var = new t040(u5dVar2, i4);
                    long jE = u5dVar2.e();
                    long j6 = u5dVar2.j;
                    int i6 = u5dVar2.d;
                    if (i6 > 0) {
                        j = ((((long) i6) + ((long) i5)) / 2) + 1;
                    } else {
                        int i7 = u5dVar2.a;
                        long j7 = 4096;
                        if (i7 == u5dVar2.b && i7 > 0) {
                            j7 = i7;
                        }
                        j = (((j7 * ((long) u5dVar2.g)) * ((long) u5dVar2.h)) / 8) + 64;
                    }
                    rt30 rt30Var = new rt30(ug10Var, t040Var, jE, j6, j4, j5, j, Math.max(6, i5));
                    this.k = rt30Var;
                    gs30Var = (pr30) rt30Var.b;
                }
                es30Var.w(gs30Var);
                this.f = (byte) 5;
                return i;
            }
            this.e.getClass();
            u5d u5dVar3 = this.h;
            u5dVar3.getClass();
            rt30 rt30Var2 = this.k;
            if (rt30Var2 != null && ((gb3) rt30Var2.d) != null) {
                return rt30Var2.d(ds30Var, s5dVar);
            }
            if (this.m == -1) {
                ((tr30) ds30Var).g = 0;
                tr30 tr30Var3 = (tr30) ds30Var;
                tr30Var3.a(1, false);
                byte[] bArr2 = new byte[1];
                tr30Var3.B(bArr2, 0, 1, false);
                int i8 = bArr2[0] & 1;
                boolean z2 = 1 == i8;
                tr30Var3.a(2, false);
                i2 = 1 != i8 ? 6 : 7;
                rd50 rd50Var3 = new rd50(i2);
                byte[] bArr3 = rd50Var3.a;
                int i9 = 0;
                while (i9 < i2) {
                    int iC = tr30Var3.C(bArr3, i9, i2 - i9);
                    if (iC == -1) {
                        break;
                    }
                    i9 += iC;
                }
                rd50Var3.i(i9);
                tr30Var3.g = 0;
                try {
                    long jD = rd50Var3.D();
                    if (!z2) {
                        jD *= (long) u5dVar3.b;
                    }
                    j3 = jD;
                } catch (NumberFormatException unused) {
                    b2 = 0;
                }
                if (b2 == 0) {
                    throw zzaz.a(null, null);
                }
                this.m = j3;
            } else {
                rd50 rd50Var4 = this.b;
                int i10 = rd50Var4.c;
                if (i10 < 32768) {
                    int iS = ((tr30) ds30Var).s(rd50Var4.a, i10, 32768 - i10);
                    b2 = iS != -1 ? (byte) 0 : (byte) 1;
                    if (b2 == 0) {
                        rd50Var4.i(i10 + iS);
                    } else if (rd50Var4.n() == 0) {
                        long j8 = this.m * 1000000;
                        u5d u5dVar4 = this.h;
                        int i11 = vi50.a;
                        this.e.c(j8 / ((long) u5dVar4.e), 1, this.l, 0, null);
                        return -1;
                    }
                } else {
                    b2 = 0;
                }
                int i12 = rd50Var4.b;
                int i13 = this.l;
                int i14 = this.i;
                if (i13 < i14) {
                    rd50Var4.k(Math.min(i14 - i13, rd50Var4.n()));
                }
                this.h.getClass();
                int i15 = rd50Var4.b;
                while (true) {
                    int i16 = rd50Var4.c - 16;
                    s5d s5dVar2 = this.c;
                    if (i15 > i16) {
                        if (b2 != 0) {
                            while (true) {
                                int i17 = rd50Var4.c;
                                if (i15 <= i17 - this.i) {
                                    rd50Var4.j(i15);
                                    try {
                                        zI0 = t2j.i0(rd50Var4, this.h, this.j, s5dVar2);
                                    } catch (IndexOutOfBoundsException unused2) {
                                        zI0 = false;
                                    }
                                    if (rd50Var4.b <= rd50Var4.c && zI0) {
                                        rd50Var4.j(i15);
                                        j2 = s5dVar2.b;
                                        break;
                                    }
                                    i15++;
                                } else {
                                    rd50Var4.j(i17);
                                }
                            }
                        } else {
                            rd50Var4.j(i15);
                        }
                        j2 = -1;
                        break;
                    }
                    rd50Var4.j(i15);
                    if (t2j.i0(rd50Var4, this.h, this.j, s5dVar2)) {
                        rd50Var4.j(i15);
                        j2 = s5dVar2.b;
                        break;
                    }
                    i15++;
                }
                int i18 = rd50Var4.b - i12;
                rd50Var4.j(i12);
                this.e.b(i18, rd50Var4);
                int i19 = this.l + i18;
                this.l = i19;
                if (j2 != -1) {
                    long j9 = this.m * 1000000;
                    u5d u5dVar5 = this.h;
                    int i20 = vi50.a;
                    this.e.c(j9 / ((long) u5dVar5.e), 1, i19, 0, null);
                    this.l = 0;
                    this.m = j2;
                }
                if (rd50Var4.n() < 16) {
                    int iN = rd50Var4.n();
                    byte[] bArr4 = rd50Var4.a;
                    System.arraycopy(bArr4, rd50Var4.b, bArr4, 0, iN);
                    rd50Var4.j(0);
                    rd50Var4.i(iN);
                    return 0;
                }
            }
            return 0;
        }
        ?? r15 = 0;
        u5d u5dVar6 = this.h;
        while (true) {
            ((tr30) ds30Var).g = r15;
            byte[] bArr5 = new byte[4];
            xb4 xb4Var = new xb4(bArr5, 4, (byte) 4);
            tr30 tr30Var4 = (tr30) ds30Var;
            tr30Var4.B(bArr5, r15, 4, r15);
            boolean zM = xb4Var.M();
            int iV = xb4Var.v(i2);
            int iV2 = xb4Var.v(24) + 4;
            if (iV == 0) {
                byte[] bArr6 = new byte[38];
                tr30Var4.A(bArr6, r15, 38, r15);
                u5dVar6 = new u5d(bArr6, 4, b2);
                z = zM;
            } else {
                if (u5dVar6 == null) {
                    qfu.e();
                    return r15;
                }
                f440 f440Var2 = (f440) u5dVar6.l;
                if (iV == 3) {
                    rd50 rd50Var5 = new rd50(iV2);
                    tr30Var4.A(rd50Var5.a, r15, iV2, r15);
                    z = zM;
                    u5dVar = new u5d(u5dVar6.a, u5dVar6.b, u5dVar6.c, u5dVar6.d, u5dVar6.e, u5dVar6.g, u5dVar6.h, u5dVar6.j, u2j.U(rd50Var5), (f440) u5dVar6.l);
                } else {
                    z = zM;
                    if (iV == 4) {
                        rd50 rd50Var6 = new rd50(iV2);
                        tr30Var4.A(rd50Var6.a, 0, iV2, false);
                        rd50Var6.k(4);
                        f440 f440VarU = b3j.U(Arrays.asList((String[]) b3j.V(rd50Var6, false, false).c));
                        if (f440Var2 != null) {
                            f440VarU = f440Var2.b(f440VarU);
                        }
                        u5dVar = new u5d(u5dVar6.a, u5dVar6.b, u5dVar6.c, u5dVar6.d, u5dVar6.e, u5dVar6.g, u5dVar6.h, u5dVar6.j, (g620) u5dVar6.k, f440VarU);
                    } else if (iV == 6) {
                        rd50 rd50Var7 = new rd50(iV2);
                        tr30Var4.A(rd50Var7.a, 0, iV2, false);
                        rd50Var7.k(4);
                        f440 f440Var3 = new f440(o160.v(hu30.b(rd50Var7)));
                        if (f440Var2 != null) {
                            f440Var3 = f440Var2.b(f440Var3);
                        }
                        u5dVar = new u5d(u5dVar6.a, u5dVar6.b, u5dVar6.c, u5dVar6.d, u5dVar6.e, u5dVar6.g, u5dVar6.h, u5dVar6.j, (g620) u5dVar6.k, f440Var3);
                    } else {
                        tr30Var4.e(iV2);
                    }
                }
                u5dVar6 = u5dVar;
            }
            int i21 = vi50.a;
            this.h = u5dVar6;
            if (z) {
                this.i = Math.max(u5dVar6.c, 6);
                r670 r670VarF = this.h.f(bArr, this.g);
                xs30 xs30Var = this.e;
                r570 r570Var = new r570(r670VarF);
                r570Var.a("audio/flac");
                xs30Var.f(new r670(r570Var));
                xs30 xs30Var2 = this.e;
                this.h.e();
                xs30Var2.getClass();
                this.f = (byte) 4;
                return 0;
            }
            r15 = 0;
            b2 = 1;
            i2 = 7;
        }
    }

    @Override // defpackage.cs30
    public final void m(long j, long j2) {
        if (j == 0) {
            this.f = (byte) 0;
        } else {
            rt30 rt30Var = this.k;
            if (rt30Var != null) {
                rt30Var.e(j2);
            }
        }
        this.m = j2 != 0 ? -1L : 0L;
        this.l = 0;
        this.b.g(0);
    }

    @Override // defpackage.cs30
    public final boolean n(ds30 ds30Var) {
        f440 f440VarR = new qvy((byte) 9).r(ds30Var, ta20.w);
        if (f440VarR != null) {
            int length = f440VarR.a.length;
        }
        rd50 rd50Var = new rd50(4);
        ((tr30) ds30Var).B(rd50Var.a, 0, 4, false);
        return rd50Var.B() == 1716281667;
    }

    @Override // defpackage.cs30
    public final void o(es30 es30Var) {
        this.d = es30Var;
        this.e = es30Var.v(0, 1);
        es30Var.u();
    }
}
