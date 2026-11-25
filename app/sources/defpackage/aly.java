package defpackage;

import java.util.List;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class aly {
    public final vf1 a;
    public final long b;
    public final eny c;
    public final e2o d;
    public final sny e;
    public long f;
    public final vf1 g;
    public final vly h;
    public final fny i;

    public aly(vly vlyVar, e2o e2oVar, fny fnyVar, sny snyVar) {
        vf1 vf1Var = vlyVar.a;
        long j = vlyVar.b;
        eny enyVar = fnyVar != null ? fnyVar.a : null;
        this.a = vf1Var;
        this.b = j;
        this.c = enyVar;
        this.d = e2oVar;
        this.e = snyVar;
        this.f = j;
        this.g = vf1Var;
        this.h = vlyVar;
        this.i = fnyVar;
    }

    public final void A() {
        eny enyVar;
        if (this.g.c.length() <= 0 || (enyVar = this.c) == null) {
            return;
        }
        int iJ = j(enyVar, -1);
        D(iJ, iJ);
    }

    public final void B() {
        fny fnyVar;
        if (this.g.c.length() <= 0 || (fnyVar = this.i) == null) {
            return;
        }
        int iK = k(fnyVar, -1);
        D(iK, iK);
    }

    public final void C() {
        if (this.g.c.length() > 0) {
            int i = tny.c;
            this.f = uny.a((int) (this.b >> 32), (int) (this.f & 4294967295L));
        }
    }

    public final void D(int i, int i2) {
        this.f = uny.a(i, i2);
    }

    public final int E() {
        long j = this.f;
        int i = tny.c;
        return this.d.e((int) (j & 4294967295L));
    }

    public final List a(Function1 function1) {
        if (!tny.c(this.f)) {
            return iz4.j(new g45("", 0), new duv(tny.f(this.f), tny.f(this.f)));
        }
        ky9 ky9Var = (ky9) function1.invoke(this);
        if (ky9Var != null) {
            return a.c(ky9Var);
        }
        return null;
    }

    public final Integer b() {
        eny enyVar = this.c;
        if (enyVar == null) {
            return null;
        }
        tel telVar = enyVar.b;
        int iE = tny.e(this.f);
        e2o e2oVar = this.d;
        return Integer.valueOf(e2oVar.d(telVar.c(telVar.d(e2oVar.e(iE)), true)));
    }

    public final Integer c() {
        eny enyVar = this.c;
        if (enyVar == null) {
            return null;
        }
        int iF = tny.f(this.f);
        e2o e2oVar = this.d;
        return Integer.valueOf(e2oVar.d(enyVar.h(enyVar.b.d(e2oVar.e(iF)))));
    }

    public final int d() {
        String str = this.g.c;
        long j = this.f;
        int i = tny.c;
        return iaj.W((int) (j & 4294967295L), str);
    }

    public final Integer e() {
        int length;
        eny enyVar = this.c;
        if (enyVar == null) {
            return null;
        }
        int iE = E();
        while (true) {
            vf1 vf1Var = this.a;
            if (iE < vf1Var.c.length()) {
                int length2 = this.g.c.length() - 1;
                if (iE <= length2) {
                    length2 = iE;
                }
                long jK = enyVar.k(length2);
                int i = tny.c;
                int i2 = (int) (jK & 4294967295L);
                if (i2 > iE) {
                    length = this.d.d(i2);
                    break;
                }
                iE++;
            } else {
                length = vf1Var.c.length();
                break;
            }
        }
        return Integer.valueOf(length);
    }

    public final Integer f() {
        int iD;
        eny enyVar = this.c;
        if (enyVar == null) {
            return null;
        }
        for (int iE = E(); iE > 0; iE--) {
            int length = this.g.c.length() - 1;
            if (iE <= length) {
                length = iE;
            }
            long jK = enyVar.k(length);
            int i = tny.c;
            int i2 = (int) (jK >> 32);
            if (i2 < iE) {
                iD = this.d.d(i2);
                return Integer.valueOf(iD);
            }
        }
        iD = 0;
        return Integer.valueOf(iD);
    }

    public final long g() {
        return this.f;
    }

    public final vly h() {
        return vly.a(this.h, this.g, this.f, 4);
    }

    public final boolean i() {
        eny enyVar = this.c;
        return (enyVar != null ? enyVar.i(E()) : null) != fat.Rtl;
    }

    public final int j(eny enyVar, int i) {
        int iE = E();
        sny snyVar = this.e;
        if (snyVar.a == null) {
            snyVar.a = Float.valueOf(enyVar.c(iE).a);
        }
        tel telVar = enyVar.b;
        int iD = telVar.d(iE) + i;
        if (iD < 0) {
            return 0;
        }
        if (iD >= telVar.f) {
            return this.g.c.length();
        }
        float fB = telVar.b(iD) - 1.0f;
        Float f = snyVar.a;
        f.getClass();
        float fFloatValue = f.floatValue();
        if ((i() && fFloatValue >= enyVar.g(iD)) || (!i() && fFloatValue <= enyVar.f(iD))) {
            return telVar.c(iD, true);
        }
        return this.d.d(telVar.g((((long) Float.floatToRawIntBits(fB)) & 4294967295L) | (Float.floatToRawIntBits(f.floatValue()) << 32)));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    public final int k(fny fnyVar, int i) {
        zis zisVarA;
        guh guhVar = fnyVar.b;
        eny enyVar = fnyVar.a;
        if (guhVar == null) {
            zisVarA = zis.e;
        } else {
            guh guhVar2 = fnyVar.c;
            zisVarA = guhVar2 != null ? guhVar2.A(guhVar, true) : null;
            if (zisVarA == null) {
                zisVarA = zis.e;
            }
        }
        long j = this.h.b;
        int i2 = tny.c;
        e2o e2oVar = this.d;
        zis zisVarC = enyVar.c(e2oVar.e((int) (j & 4294967295L)));
        float f = zisVarC.a;
        return e2oVar.d(enyVar.b.g((((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (zisVarA.d() & 4294967295L)) * i) + zisVarC.b)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32)));
    }

    public final void l() {
        eny enyVar;
        if (this.g.c.length() <= 0 || (enyVar = this.c) == null) {
            return;
        }
        int iJ = j(enyVar, 1);
        D(iJ, iJ);
    }

    public final void m() {
        fny fnyVar;
        if (this.g.c.length() <= 0 || (fnyVar = this.i) == null) {
            return;
        }
        int iK = k(fnyVar, 1);
        D(iK, iK);
    }

    public final void n() {
        int iD;
        sny snyVar = this.e;
        snyVar.a = null;
        vf1 vf1Var = this.g;
        if (vf1Var.c.length() > 0) {
            if (i()) {
                q();
                return;
            }
            snyVar.a = null;
            if (vf1Var.c.length() <= 0 || (iD = d()) == -1) {
                return;
            }
            D(iD, iD);
        }
    }

    public final void o() {
        Integer numE;
        Integer numF;
        sny snyVar = this.e;
        snyVar.a = null;
        vf1 vf1Var = this.g;
        if (vf1Var.c.length() > 0) {
            if (i()) {
                snyVar.a = null;
                if (vf1Var.c.length() <= 0 || (numF = f()) == null) {
                    return;
                }
                int iIntValue = numF.intValue();
                D(iIntValue, iIntValue);
                return;
            }
            snyVar.a = null;
            if (vf1Var.c.length() <= 0 || (numE = e()) == null) {
                return;
            }
            int iIntValue2 = numE.intValue();
            D(iIntValue2, iIntValue2);
        }
    }

    public final void p() {
        this.e.a = null;
        vf1 vf1Var = this.g;
        String str = vf1Var.c;
        String str2 = vf1Var.c;
        if (str.length() > 0) {
            int iP = baj.P(tny.e(this.f), str2);
            if (iP == tny.e(this.f) && iP != str2.length()) {
                iP = baj.P(iP + 1, str2);
            }
            D(iP, iP);
        }
    }

    public final void q() {
        this.e.a = null;
        vf1 vf1Var = this.g;
        if (vf1Var.c.length() > 0) {
            String str = vf1Var.c;
            long j = this.f;
            int i = tny.c;
            int iX = iaj.X((int) (j & 4294967295L), str);
            if (iX != -1) {
                D(iX, iX);
            }
        }
    }

    public final void r() {
        this.e.a = null;
        vf1 vf1Var = this.g;
        String str = vf1Var.c;
        String str2 = vf1Var.c;
        if (str.length() > 0) {
            int iQ = baj.Q(tny.f(this.f), str2);
            if (iQ == tny.f(this.f) && iQ != 0) {
                iQ = baj.Q(iQ - 1, str2);
            }
            D(iQ, iQ);
        }
    }

    public final void s() {
        int iD;
        sny snyVar = this.e;
        snyVar.a = null;
        vf1 vf1Var = this.g;
        if (vf1Var.c.length() > 0) {
            if (!i()) {
                q();
                return;
            }
            snyVar.a = null;
            if (vf1Var.c.length() <= 0 || (iD = d()) == -1) {
                return;
            }
            D(iD, iD);
        }
    }

    public final void t() {
        Integer numF;
        Integer numE;
        sny snyVar = this.e;
        snyVar.a = null;
        vf1 vf1Var = this.g;
        if (vf1Var.c.length() > 0) {
            if (i()) {
                snyVar.a = null;
                if (vf1Var.c.length() <= 0 || (numE = e()) == null) {
                    return;
                }
                int iIntValue = numE.intValue();
                D(iIntValue, iIntValue);
                return;
            }
            snyVar.a = null;
            if (vf1Var.c.length() <= 0 || (numF = f()) == null) {
                return;
            }
            int iIntValue2 = numF.intValue();
            D(iIntValue2, iIntValue2);
        }
    }

    public final void u() {
        this.e.a = null;
        vf1 vf1Var = this.g;
        if (vf1Var.c.length() > 0) {
            int length = vf1Var.c.length();
            D(length, length);
        }
    }

    public final void v() {
        this.e.a = null;
        if (this.g.c.length() > 0) {
            D(0, 0);
        }
    }

    public final void w() {
        Integer numB;
        this.e.a = null;
        if (this.g.c.length() <= 0 || (numB = b()) == null) {
            return;
        }
        int iIntValue = numB.intValue();
        D(iIntValue, iIntValue);
    }

    public final void x() {
        this.e.a = null;
        if (this.g.c.length() > 0) {
            if (i()) {
                z();
            } else {
                w();
            }
        }
    }

    public final void y() {
        this.e.a = null;
        if (this.g.c.length() > 0) {
            if (i()) {
                w();
            } else {
                z();
            }
        }
    }

    public final void z() {
        Integer numC;
        this.e.a = null;
        if (this.g.c.length() <= 0 || (numC = c()) == null) {
            return;
        }
        int iIntValue = numC.intValue();
        D(iIntValue, iIntValue);
    }
}
