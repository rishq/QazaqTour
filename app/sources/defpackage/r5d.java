package defpackage;

import androidx.media3.common.ParserException;
import androidx.media3.common.a;
import io.netty.handler.codec.http.HttpConstants;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r5d implements c7c {
    public e7c f;
    public jbz g;
    public f2l i;
    public u5d j;
    public int k;
    public int l;
    public q5d m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final lop b = new lop(new byte[32768], 0);
    public final boolean c = false;
    public final boolean d = false;
    public final s5d e = new s5d();
    public byte h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.c7c
    public final int a(d7c d7cVar, s5d s5dVar) throws ParserException {
        byte b;
        u5d u5dVar;
        vav yw2Var;
        long j;
        long j2;
        boolean zQ;
        byte b2 = this.h;
        boolean z = this.d;
        byte b3 = 1;
        boolean z2 = false;
        int i = 0;
        if (b2 == 0) {
            boolean z3 = !this.c;
            d7cVar.l();
            long jQ = d7cVar.q();
            f2l f2lVarG = uwm.G(d7cVar, z3, z);
            d7cVar.H((int) (d7cVar.q() - jQ));
            this.i = f2lVarG;
            this.h = (byte) 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (b2 == 1) {
            d7cVar.J(bArr, 0, bArr.length);
            d7cVar.l();
            this.h = (byte) 2;
            return 0;
        }
        int i2 = 4;
        int i3 = 3;
        if (b2 == 2) {
            lop lopVar = new lop(4);
            d7cVar.readFully(lopVar.a, 0, 4);
            if (lopVar.B() != 1716281667) {
                throw ParserException.a("Failed to read FLAC stream marker.", null);
            }
            this.h = (byte) 3;
            return 0;
        }
        int i4 = 7;
        int i5 = 6;
        if (b2 == 3) {
            byte b4 = 0;
            u5d u5dVar2 = this.j;
            while (!z2) {
                d7cVar.l();
                byte[] bArr2 = new byte[i2];
                xb4 xb4Var = new xb4(bArr2, i2, b3);
                d7cVar.J(bArr2, b4, i2);
                boolean zF = xb4Var.f();
                int iG = xb4Var.g(i4);
                int iG2 = xb4Var.g(24) + i2;
                if (iG == 0) {
                    byte[] bArr3 = new byte[38];
                    d7cVar.readFully(bArr3, b4, 38);
                    u5dVar2 = new u5d(bArr3, i2, b4);
                    b = b3;
                } else {
                    if (u5dVar2 == null) {
                        qfu.e();
                        return 0;
                    }
                    f2l f2lVar = (f2l) u5dVar2.l;
                    if (iG == i3) {
                        lop lopVar2 = new lop(iG2);
                        d7cVar.readFully(lopVar2.a, b4, iG2);
                        b = b3;
                        u5dVar = new u5d(u5dVar2.a, u5dVar2.b, u5dVar2.c, u5dVar2.d, u5dVar2.e, u5dVar2.g, u5dVar2.h, u5dVar2.j, uwm.H(lopVar2), (f2l) u5dVar2.l);
                    } else {
                        b = b3;
                        if (iG == i2) {
                            lop lopVar3 = new lop(iG2);
                            d7cVar.readFully(lopVar3.a, 0, iG2);
                            lopVar3.N(i2);
                            f2l f2lVarA = fq20.a(Arrays.asList((String[]) uhj.G(lopVar3, false, false).c));
                            if (f2lVar != null) {
                                f2lVarA = f2lVar.b(f2lVarA);
                            }
                            u5dVar = new u5d(u5dVar2.a, u5dVar2.b, u5dVar2.c, u5dVar2.d, u5dVar2.e, u5dVar2.g, u5dVar2.h, u5dVar2.j, (p9b) u5dVar2.k, f2lVarA);
                        } else if (iG != i5) {
                            d7cVar.H(iG2);
                        } else if (z) {
                            d7cVar.H(iG2);
                        } else {
                            lop lopVar4 = new lop(iG2);
                            d7cVar.readFully(lopVar4.a, 0, iG2);
                            lopVar4.N(4);
                            f2l f2lVar2 = new f2l(sfg.z(qcq.d(lopVar4)));
                            if (f2lVar != null) {
                                f2lVar2 = f2lVar.b(f2lVar2);
                            }
                            u5dVar = new u5d(u5dVar2.a, u5dVar2.b, u5dVar2.c, u5dVar2.d, u5dVar2.e, u5dVar2.g, u5dVar2.h, u5dVar2.j, (p9b) u5dVar2.k, f2lVar2);
                        }
                    }
                    u5dVar2 = u5dVar;
                }
                String str = va20.a;
                this.j = u5dVar2;
                z2 = zF;
                b3 = b;
                i2 = 4;
                i3 = 3;
                i4 = 7;
                i5 = 6;
                b4 = 0;
            }
            this.j.getClass();
            this.k = Math.max(this.j.c, 6);
            a aVarC = this.j.c(bArr, this.i);
            jbz jbzVar = this.g;
            String str2 = va20.a;
            nud nudVarA = aVarC.a();
            nudVarA.n = b4l.n("audio/flac");
            yjx.s(nudVarA, jbzVar);
            this.g.f(this.j.b());
            this.h = (byte) 4;
            return 0;
        }
        long j3 = 0;
        if (b2 == 4) {
            d7cVar.l();
            lop lopVar5 = new lop(2);
            d7cVar.J(lopVar5.a, 0, 2);
            int iG3 = lopVar5.G();
            if ((iG3 >> 2) != 16382) {
                d7cVar.l();
                throw ParserException.a("First frame does not start with sync code.", null);
            }
            d7cVar.l();
            this.l = iG3;
            e7c e7cVar = this.f;
            String str3 = va20.a;
            long position = d7cVar.getPosition();
            long length = d7cVar.getLength();
            this.j.getClass();
            u5d u5dVar3 = this.j;
            p9b p9bVar = (p9b) u5dVar3.k;
            if (p9bVar != null && ((long[]) p9bVar.c).length > 0) {
                yw2Var = new yw2(u5dVar3, position, (byte) 1);
                i = 0;
            } else if (length == -1 || u5dVar3.j <= 0) {
                i = 0;
                yw2Var = new yw2(u5dVar3.b());
            } else {
                int i6 = this.l;
                int i7 = u5dVar3.c;
                k8c k8cVar = new k8c(u5dVar3, HttpConstants.CR);
                p5d p5dVar = new p5d(u5dVar3, i6);
                long jB = u5dVar3.b();
                long j4 = u5dVar3.j;
                int i8 = u5dVar3.d;
                if (i8 > 0) {
                    j = ((((long) i8) + ((long) i7)) / 2) + 1;
                } else {
                    int i9 = u5dVar3.a;
                    j = 64 + (((((i9 != u5dVar3.b || i9 <= 0) ? 4096L : i9) * ((long) u5dVar3.g)) * ((long) u5dVar3.h)) / 8);
                }
                q5d q5dVar = new q5d(k8cVar, p5dVar, jB, j4, position, length, j, Math.max(6, i7));
                this.m = q5dVar;
                yw2Var = (fb3) q5dVar.b;
            }
            e7cVar.m(yw2Var);
            this.h = (byte) 5;
            return i;
        }
        if (b2 != 5) {
            ea20.q();
            return 0;
        }
        this.g.getClass();
        this.j.getClass();
        q5d q5dVar2 = this.m;
        if (q5dVar2 != null && ((gb3) q5dVar2.d) != null) {
            return q5dVar2.a(d7cVar, s5dVar);
        }
        if (this.o == -1) {
            u5d u5dVar4 = this.j;
            d7cVar.l();
            d7cVar.r(1);
            byte[] bArr4 = new byte[1];
            d7cVar.J(bArr4, 0, 1);
            Object[] objArr = (bArr4[0] & 1) == 1;
            d7cVar.r(2);
            i4 = objArr == true ? 7 : 6;
            lop lopVar6 = new lop(i4);
            byte[] bArr5 = lopVar6.a;
            int i10 = 0;
            while (i10 < i4) {
                int iG4 = d7cVar.G(bArr5, i10, i4 - i10);
                if (iG4 == -1) {
                    break;
                }
                i10 += iG4;
            }
            lopVar6.L(i10);
            d7cVar.l();
            try {
                long jH = lopVar6.H();
                if (objArr == false) {
                    jH *= (long) u5dVar4.b;
                }
                long j5 = u5dVar4.j;
                if (j5 == 0 || jH <= j5) {
                    j3 = jH;
                } else {
                    b3 = 0;
                }
            } catch (NumberFormatException unused) {
            }
            if (b3 == 0) {
                throw ParserException.a(null, null);
            }
            this.o = j3;
        } else {
            lop lopVar7 = this.b;
            int i11 = lopVar7.c;
            if (i11 < 32768) {
                int i12 = d7cVar.read(lopVar7.a, i11, 32768 - i11);
                b3 = i12 != -1 ? (byte) 0 : (byte) 1;
                if (b3 == 0) {
                    lopVar7.L(i11 + i12);
                } else if (lopVar7.a() == 0) {
                    long j6 = this.o * 1000000;
                    u5d u5dVar5 = this.j;
                    String str4 = va20.a;
                    this.g.a(j6 / ((long) u5dVar5.e), 1, this.n, 0, null);
                    return -1;
                }
            } else {
                b3 = 0;
            }
            int i13 = lopVar7.b;
            int i14 = this.n;
            int i15 = this.k;
            if (i14 < i15) {
                lopVar7.N(Math.min(i15 - i14, lopVar7.a()));
            }
            this.j.getClass();
            int i16 = lopVar7.b;
            while (true) {
                int i17 = lopVar7.c - 16;
                s5d s5dVar2 = this.e;
                if (i16 > i17) {
                    if (b3 != 0) {
                        while (true) {
                            int i18 = lopVar7.c;
                            if (i16 <= i18 - this.k) {
                                lopVar7.M(i16);
                                try {
                                    zQ = yqk.q(lopVar7, this.j, this.l, s5dVar2);
                                } catch (IndexOutOfBoundsException unused2) {
                                    zQ = false;
                                }
                                if (lopVar7.b > lopVar7.c) {
                                    zQ = false;
                                }
                                if (zQ) {
                                    lopVar7.M(i16);
                                    j2 = s5dVar2.b;
                                    break;
                                }
                                i16++;
                            } else {
                                lopVar7.M(i18);
                            }
                        }
                    } else {
                        lopVar7.M(i16);
                    }
                    j2 = -1;
                    break;
                }
                lopVar7.M(i16);
                if (yqk.q(lopVar7, this.j, this.l, s5dVar2)) {
                    lopVar7.M(i16);
                    j2 = s5dVar2.b;
                    break;
                }
                i16++;
            }
            int i19 = lopVar7.b - i13;
            lopVar7.M(i13);
            this.g.g(i19, lopVar7);
            int i20 = this.n + i19;
            this.n = i20;
            if (j2 != -1) {
                long j7 = this.o * 1000000;
                u5d u5dVar6 = this.j;
                String str5 = va20.a;
                this.g.a(j7 / ((long) u5dVar6.e), 1, i20, 0, null);
                this.n = 0;
                this.o = j2;
            }
            int length2 = lopVar7.a.length - lopVar7.c;
            if (lopVar7.a() < 16 && length2 < 16) {
                int iA = lopVar7.a();
                byte[] bArr6 = lopVar7.a;
                System.arraycopy(bArr6, lopVar7.b, bArr6, 0, iA);
                lopVar7.M(0);
                lopVar7.L(iA);
            }
        }
        return 0;
    }

    @Override // defpackage.c7c
    public final boolean b(d7c d7cVar) {
        uwm.G(d7cVar, false, false);
        lop lopVar = new lop(4);
        ((ym8) d7cVar).g(lopVar.a, 0, 4, false);
        return lopVar.B() == 1716281667;
    }

    @Override // defpackage.c7c
    public final void c(long j, long j2) {
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            q5d q5dVar = this.m;
            if (q5dVar != null) {
                q5dVar.c(j2);
            }
        }
        this.o = j2 != 0 ? -1L : 0L;
        this.n = 0;
        this.b.J(0);
    }

    @Override // defpackage.c7c
    public final void f(e7c e7cVar) {
        this.f = e7cVar;
        this.g = e7cVar.I(0, 1);
        e7cVar.E();
    }

    @Override // defpackage.c7c
    public final void release() {
    }
}
