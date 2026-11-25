package defpackage;

import androidx.media3.common.ParserException;
import androidx.media3.common.a;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j2o implements c7c {
    public e7c a;
    public fcx b;
    public boolean c;

    /* JADX WARN: Code duplicated, block: B:70:0x018e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x018f  */
    @Override // defpackage.c7c
    public final int a(d7c d7cVar, s5d s5dVar) throws ParserException {
        byte[] bArr;
        this.a.getClass();
        if (this.b == null) {
            if (!g(d7cVar)) {
                throw ParserException.a("Failed to determine bitstream type", null);
            }
            d7cVar.l();
        }
        if (!this.c) {
            jbz jbzVarI = this.a.I(0, 1);
            this.a.E();
            fcx fcxVar = this.b;
            fcxVar.k = this.a;
            fcxVar.j = jbzVarI;
            fcxVar.d(true);
            this.c = true;
        }
        fcx fcxVar2 = this.b;
        l2o l2oVar = (l2o) fcxVar2.i;
        lop lopVar = (lop) l2oVar.e;
        ((jbz) fcxVar2.j).getClass();
        String str = va20.a;
        byte b = fcxVar2.d;
        byte b2 = 3;
        if (b == 0) {
            while (l2oVar.b(d7cVar)) {
                long position = d7cVar.getPosition();
                long j = fcxVar2.b;
                fcxVar2.f = position - j;
                if (!fcxVar2.c(lopVar, j, (dgn) fcxVar2.m)) {
                    a aVar = (a) ((dgn) fcxVar2.m).c;
                    fcxVar2.e = aVar.L;
                    if (!fcxVar2.h) {
                        ((jbz) fcxVar2.j).d(aVar);
                        fcxVar2.h = true;
                    }
                    kl8 kl8Var = (kl8) ((dgn) fcxVar2.m).d;
                    if (kl8Var == null) {
                        if (d7cVar.getLength() == -1) {
                            fcxVar2.l = new w5u(b2);
                        } else {
                            m2o m2oVar = (m2o) l2oVar.d;
                            fcxVar2.l = new tp8(fcxVar2, fcxVar2.b, d7cVar.getLength(), m2oVar.d + m2oVar.e, m2oVar.b, (m2oVar.a & 4) != 0);
                        }
                        fcxVar2.d = 2;
                        bArr = lopVar.a;
                        if (bArr.length == 65025) {
                            return 0;
                        }
                        lopVar.K(lopVar.c, Arrays.copyOf(bArr, Math.max(65025, lopVar.c)));
                        return 0;
                    }
                    fcxVar2.l = kl8Var;
                    fcxVar2.d = 2;
                    bArr = lopVar.a;
                    if (bArr.length == 65025) {
                        return 0;
                    }
                    lopVar.K(lopVar.c, Arrays.copyOf(bArr, Math.max(65025, lopVar.c)));
                    return 0;
                }
                fcxVar2.b = d7cVar.getPosition();
            }
            fcxVar2.d = (byte) 3;
            return -1;
        }
        if (b == 1) {
            d7cVar.H((int) fcxVar2.b);
            fcxVar2.d = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b == 3) {
                return -1;
            }
            ea20.q();
            return 0;
        }
        long jD = ((n2o) fcxVar2.l).d(d7cVar);
        if (jD >= 0) {
            s5dVar.b = jD;
            return 1;
        }
        if (jD < -1) {
            fcxVar2.a(-(jD + 2));
        }
        if (!fcxVar2.g) {
            vav vavVarH = ((n2o) fcxVar2.l).h();
            vavVarH.getClass();
            ((e7c) fcxVar2.k).m(vavVarH);
            ((jbz) fcxVar2.j).f(vavVarH.g());
            fcxVar2.g = true;
        }
        if (fcxVar2.f <= 0 && !l2oVar.b(d7cVar)) {
            fcxVar2.d = (byte) 3;
            return -1;
        }
        fcxVar2.f = 0L;
        long jB = fcxVar2.b(lopVar);
        if (jB >= 0) {
            long j2 = fcxVar2.c;
            if (j2 + jB >= fcxVar2.a) {
                long j3 = (j2 * 1000000) / ((long) fcxVar2.e);
                ((jbz) fcxVar2.j).g(lopVar.c, lopVar);
                ((jbz) fcxVar2.j).a(j3, 1, lopVar.c, 0, null);
                fcxVar2.a = -1L;
            }
        }
        fcxVar2.c += jB;
        return 0;
    }

    @Override // defpackage.c7c
    public final boolean b(d7c d7cVar) {
        try {
            return g(d7cVar);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // defpackage.c7c
    public final void c(long j, long j2) {
        fcx fcxVar = this.b;
        if (fcxVar != null) {
            l2o l2oVar = (l2o) fcxVar.i;
            m2o m2oVar = (m2o) l2oVar.d;
            m2oVar.a = (short) 0;
            m2oVar.b = 0L;
            m2oVar.c = (short) 0;
            m2oVar.d = 0;
            m2oVar.e = 0;
            ((lop) l2oVar.e).J(0);
            l2oVar.a = -1;
            l2oVar.c = false;
            if (j == 0) {
                fcxVar.d(!fcxVar.g);
                return;
            }
            if (fcxVar.d != 0) {
                long j3 = (((long) fcxVar.e) * j2) / 1000000;
                fcxVar.a = j3;
                n2o n2oVar = (n2o) fcxVar.l;
                String str = va20.a;
                n2oVar.k(j3);
                fcxVar.d = (byte) 2;
            }
        }
    }

    @Override // defpackage.c7c
    public final void f(e7c e7cVar) {
        this.a = e7cVar;
    }

    public final boolean g(d7c d7cVar) {
        boolean zS;
        m2o m2oVar = new m2o((byte) 0);
        if (m2oVar.a(d7cVar, true) && (m2oVar.a & 2) == 2) {
            int iMin = Math.min(m2oVar.e, 8);
            lop lopVar = new lop(iMin);
            d7cVar.J(lopVar.a, 0, iMin);
            lopVar.M(0);
            if (lopVar.a() >= 5 && lopVar.z() == 127 && lopVar.B() == 1179402563) {
                this.b = new t5d((byte) 0);
                return true;
            }
            lopVar.M(0);
            try {
                zS = uhj.S(1, lopVar, true);
            } catch (ParserException unused) {
                zS = false;
            }
            if (zS) {
                this.b = new dq20((byte) 0);
            } else {
                lopVar.M(0);
                if (fbo.i(lopVar, fbo.o)) {
                    this.b = new fbo((byte) 0);
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.c7c
    public final void release() {
    }
}
