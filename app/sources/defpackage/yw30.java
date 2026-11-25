package defpackage;

import ch.qos.logback.classic.Level;
import com.google.android.gms.internal.ads.zzaz;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yw30 implements cs30 {
    public final /* synthetic */ byte a;
    public boolean b;
    public Object c;
    public Object d;

    public yw30(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.c = new wy30((byte) 0, 0, null, "audio/ac3");
                this.d = new rd50(2786);
                break;
            case 2:
                this.c = new wy30((byte) 1, 0, null, "audio/ac4");
                this.d = new rd50(16384);
                break;
        }
    }

    public boolean a(ds30 ds30Var) {
        m2o m2oVar = new m2o((byte) 1);
        if (m2oVar.c(ds30Var, true) && (m2oVar.a & 2) == 2) {
            int iMin = Math.min(m2oVar.e, 8);
            rd50 rd50Var = new rd50(iMin);
            ds30Var.F(rd50Var.a, 0, iMin);
            rd50Var.j(0);
            if (rd50Var.n() >= 5 && rd50Var.t() == 127 && rd50Var.B() == 1179402563) {
                this.d = new xw30((byte) 1);
                return true;
            }
            rd50Var.j(0);
            try {
                if (b3j.W(1, rd50Var, true)) {
                    this.d = new bx30((byte) 1);
                    return true;
                }
            } catch (zzaz unused) {
            }
            rd50Var.j(0);
            if (ax30.i(rd50Var, ax30.o)) {
                this.d = new ax30((byte) 1);
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.cs30
    public final List k() {
        switch (this.a) {
            case 0:
                m160 m160Var = o160.c;
                break;
            case 1:
                m160 m160Var2 = o160.c;
                break;
            default:
                m160 m160Var3 = o160.c;
                break;
        }
        return g260.f;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x01f6  */
    @Override // defpackage.cs30
    public final int l(ds30 ds30Var, s5d s5dVar) throws zzaz, EOFException, InterruptedIOException {
        byte[] bArr;
        switch (this.a) {
            case 0:
                i150.c((es30) this.c);
                if (((fcx) this.d) == null) {
                    if (!a(ds30Var)) {
                        throw zzaz.a(null, "Failed to determine bitstream type");
                    }
                    ((tr30) ds30Var).g = 0;
                }
                if (!this.b) {
                    xs30 xs30VarV = ((es30) this.c).v(0, 1);
                    ((es30) this.c).u();
                    fcx fcxVar = (fcx) this.d;
                    fcxVar.k = (es30) this.c;
                    fcxVar.j = xs30VarV;
                    fcxVar.f(true);
                    this.b = true;
                }
                fcx fcxVar2 = (fcx) this.d;
                l2o l2oVar = (l2o) fcxVar2.i;
                rd50 rd50Var = (rd50) l2oVar.e;
                i150.c((xs30) fcxVar2.j);
                int i = vi50.a;
                byte b = fcxVar2.d;
                if (b != 0) {
                    if (b != 1) {
                        if (b == 2) {
                            long jE = ((zw30) fcxVar2.l).e(ds30Var);
                            if (jE >= 0) {
                                s5dVar.b = jE;
                                return 1;
                            }
                            if (jE < -1) {
                                fcxVar2.h(-(jE + 2));
                            }
                            if (!fcxVar2.g) {
                                rs30 rs30VarC = ((zw30) fcxVar2.l).c();
                                i150.c(rs30VarC);
                                ((es30) fcxVar2.k).w(rs30VarC);
                                xs30 xs30Var = (xs30) fcxVar2.j;
                                rs30VarC.b();
                                xs30Var.getClass();
                                fcxVar2.g = true;
                            }
                            if (fcxVar2.f > 0 || l2oVar.c(ds30Var)) {
                                fcxVar2.f = 0L;
                                long jE2 = fcxVar2.e(rd50Var);
                                if (jE2 >= 0) {
                                    long j = fcxVar2.c;
                                    if (j + jE2 >= fcxVar2.a) {
                                        long j2 = (j * 1000000) / ((long) fcxVar2.e);
                                        ((xs30) fcxVar2.j).b(rd50Var.c, rd50Var);
                                        ((xs30) fcxVar2.j).c(j2, 1, rd50Var.c, 0, null);
                                        fcxVar2.a = -1L;
                                    }
                                }
                                fcxVar2.c += jE2;
                            } else {
                                fcxVar2.d = (byte) 3;
                            }
                        }
                        return -1;
                    }
                    ((tr30) ds30Var).e((int) fcxVar2.b);
                    fcxVar2.d = (byte) 2;
                    return 0;
                }
                while (l2oVar.c(ds30Var)) {
                    long j3 = ((tr30) ds30Var).e;
                    long j4 = fcxVar2.b;
                    fcxVar2.f = j3 - j4;
                    if (!fcxVar2.g(rd50Var, j4, (m330) fcxVar2.m)) {
                        r670 r670Var = (r670) ((m330) fcxVar2.m).c;
                        fcxVar2.e = r670Var.D;
                        if (!fcxVar2.h) {
                            ((xs30) fcxVar2.j).f(r670Var);
                            fcxVar2.h = true;
                        }
                        kl8 kl8Var = (kl8) ((m330) fcxVar2.m).d;
                        if (kl8Var == null) {
                            long j5 = ((tr30) ds30Var).d;
                            if (j5 == -1) {
                                fcxVar2.l = new sju((byte) 12);
                            } else {
                                m2o m2oVar = (m2o) l2oVar.d;
                                fcxVar2.l = new tp8(fcxVar2, fcxVar2.b, j5, m2oVar.d + m2oVar.e, m2oVar.b, (m2oVar.a & 4) != 0, false);
                            }
                            fcxVar2.d = 2;
                            bArr = rd50Var.a;
                            if (bArr.length != 65025) {
                                rd50Var.h(rd50Var.c, Arrays.copyOf(bArr, Math.max(65025, rd50Var.c)));
                            }
                            return 0;
                        }
                        fcxVar2.l = kl8Var;
                        fcxVar2.d = 2;
                        bArr = rd50Var.a;
                        if (bArr.length != 65025) {
                            rd50Var.h(rd50Var.c, Arrays.copyOf(bArr, Math.max(65025, rd50Var.c)));
                        }
                        return 0;
                    }
                    fcxVar2.b = ((tr30) ds30Var).e;
                }
                fcxVar2.d = (byte) 3;
                return -1;
            case 1:
                wy30 wy30Var = (wy30) this.c;
                rd50 rd50Var2 = (rd50) this.d;
                int iS = ((tr30) ds30Var).s(rd50Var2.a, 0, 2786);
                if (iS == -1) {
                    return -1;
                }
                rd50Var2.j(0);
                rd50Var2.i(iS);
                if (!this.b) {
                    wy30Var.o = 0L;
                    this.b = true;
                }
                wy30Var.d(rd50Var2);
                return 0;
            default:
                wy30 wy30Var2 = (wy30) this.c;
                rd50 rd50Var3 = (rd50) this.d;
                int iS2 = ((tr30) ds30Var).s(rd50Var3.a, 0, 16384);
                if (iS2 == -1) {
                    return -1;
                }
                rd50Var3.j(0);
                rd50Var3.i(iS2);
                if (!this.b) {
                    wy30Var2.o = 0L;
                    this.b = true;
                }
                wy30Var2.d(rd50Var3);
                return 0;
        }
    }

    @Override // defpackage.cs30
    public final void m(long j, long j2) {
        switch (this.a) {
            case 0:
                fcx fcxVar = (fcx) this.d;
                if (fcxVar != null) {
                    l2o l2oVar = (l2o) fcxVar.i;
                    m2o m2oVar = (m2o) l2oVar.d;
                    m2oVar.a = (short) 0;
                    m2oVar.b = 0L;
                    m2oVar.c = (short) 0;
                    m2oVar.d = 0;
                    m2oVar.e = 0;
                    ((rd50) l2oVar.e).g(0);
                    l2oVar.a = -1;
                    l2oVar.c = false;
                    if (j == 0) {
                        fcxVar.f(!fcxVar.g);
                    } else if (fcxVar.d != 0) {
                        long j3 = (((long) fcxVar.e) * j2) / 1000000;
                        fcxVar.a = j3;
                        zw30 zw30Var = (zw30) fcxVar.l;
                        int i = vi50.a;
                        zw30Var.j(j3);
                        fcxVar.d = (byte) 2;
                    }
                }
                break;
            case 1:
                this.b = false;
                ((wy30) this.c).c();
                break;
            default:
                this.b = false;
                ((wy30) this.c).c();
                break;
        }
    }

    @Override // defpackage.cs30
    public final boolean n(ds30 ds30Var) throws EOFException, InterruptedIOException {
        int iX;
        int i;
        int i2;
        int i3;
        int i4 = 7;
        switch (this.a) {
            case 0:
                try {
                    return a(ds30Var);
                } catch (zzaz unused) {
                    return false;
                }
            case 1:
                rd50 rd50Var = new rd50(10);
                int i5 = 0;
                while (true) {
                    tr30 tr30Var = (tr30) ds30Var;
                    tr30Var.B(rd50Var.a, 0, 10, false);
                    rd50Var.j(0);
                    if (rd50Var.v() != 4801587) {
                        tr30Var.g = 0;
                        tr30Var.a(i5, false);
                        int i6 = i5;
                        while (true) {
                            int i7 = 0;
                            while (true) {
                                tr30Var.B(rd50Var.a, 0, 6, false);
                                rd50Var.j(0);
                                if (rd50Var.x() == 2935) {
                                    i7++;
                                    if (i7 >= 4) {
                                        return true;
                                    }
                                    byte[] bArr = rd50Var.a;
                                    if (bArr.length < 6) {
                                        iX = -1;
                                    } else if (((bArr[5] & 248) >> 3) > 10) {
                                        int i8 = ((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1;
                                        iX = i8 + i8;
                                    } else {
                                        byte b = bArr[4];
                                        iX = kf60.X((b & 192) >> 6, b & 63);
                                    }
                                    if (iX != -1) {
                                        tr30Var.a(iX - 6, false);
                                    }
                                }
                            }
                            tr30Var.g = 0;
                            i6++;
                            if (i6 - i5 < 8192) {
                                tr30Var.a(i6, false);
                            }
                        }
                        return false;
                    }
                    rd50Var.k(3);
                    int iS = rd50Var.s();
                    i5 += iS + 10;
                    tr30Var.a(iS, false);
                }
                break;
            default:
                rd50 rd50Var2 = new rd50(10);
                int i9 = 0;
                while (true) {
                    tr30 tr30Var2 = (tr30) ds30Var;
                    tr30Var2.B(rd50Var2.a, 0, 10, false);
                    rd50Var2.j(0);
                    if (rd50Var2.v() != 4801587) {
                        tr30Var2.g = 0;
                        tr30Var2.a(i9, false);
                        int i10 = i9;
                        while (true) {
                            int i11 = 0;
                            while (true) {
                                tr30Var2.B(rd50Var2.a, 0, i4, false);
                                rd50Var2.j(0);
                                int iX2 = rd50Var2.x();
                                if (iX2 == 44096 || iX2 == 44097) {
                                    i11++;
                                    if (i11 >= 4) {
                                        return true;
                                    }
                                    byte[] bArr2 = rd50Var2.a;
                                    if (bArr2.length < i4) {
                                        i = i4;
                                        i3 = -1;
                                    } else {
                                        i = i4;
                                        int i12 = (bArr2[3] & 255) | ((bArr2[2] & 255) << 8);
                                        if (i12 == 65535) {
                                            i12 = ((bArr2[4] & 255) << 16) | ((bArr2[5] & 255) << 8) | (bArr2[6] & 255);
                                            i2 = i;
                                        } else {
                                            i2 = 4;
                                        }
                                        if (iX2 == 44097) {
                                            i2 += 2;
                                        }
                                        i3 = i12 + i2;
                                    }
                                    if (i3 != -1) {
                                        tr30Var2.a(i3 - 7, false);
                                        i4 = i;
                                    }
                                }
                            }
                            tr30Var2.g = 0;
                            i10++;
                            if (i10 - i9 < 8192) {
                                tr30Var2.a(i10, false);
                            }
                        }
                        return false;
                    }
                    rd50Var2.k(3);
                    int iS2 = rd50Var2.s();
                    i9 += iS2 + 10;
                    tr30Var2.a(iS2, false);
                    i4 = i4;
                }
                break;
        }
    }

    @Override // defpackage.cs30
    public final void o(es30 es30Var) {
        switch (this.a) {
            case 0:
                this.c = es30Var;
                break;
            case 1:
                ((wy30) this.c).i(es30Var, new a010(Level.ALL_INT, 0, (byte) 1, 1));
                es30Var.u();
                es30Var.w(new gs30(-9223372036854775807L, 0L));
                break;
            default:
                ((wy30) this.c).i(es30Var, new a010(Level.ALL_INT, 0, (byte) 1, 1));
                es30Var.u();
                es30Var.w(new gs30(-9223372036854775807L, 0L));
                break;
        }
    }
}
