package defpackage;

import androidx.compose.runtime.b;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qc1 implements gp00 {
    public final pp00 a;
    public zy b;
    public huh c;
    public final uhl d = b.d(new uug(0), vlf.t);
    public final nhl e;
    public bp00 f;

    public qc1(pp00 pp00Var, zy zyVar, huh huhVar) {
        this.a = pp00Var;
        this.b = zyVar;
        this.c = huhVar;
        long[] jArr = juu.a;
        this.e = new nhl();
    }

    public static ipa f(qc1 qc1Var, int i, j210 j210Var) {
        qc1Var.getClass();
        byte b = 0;
        if (i == 0 || ((i == 4 && qc1Var.c == huh.Ltr) || (i == 5 && qc1Var.c == huh.Rtl))) {
            return bpa.m(j210Var, new oc1(qc1Var, b));
        }
        byte b2 = 1;
        if (i == 1 || ((i == 4 && qc1Var.c == huh.Rtl) || (i == 5 && qc1Var.c == huh.Ltr))) {
            return bpa.m(j210Var, new pc1(qc1Var, b));
        }
        byte b3 = 2;
        if (i == 2) {
            return bpa.o(j210Var, new pc1(qc1Var, b2));
        }
        return i == 3 ? bpa.o(j210Var, new pc1(qc1Var, b3)) : ipa.b;
    }

    public static w1b g(qc1 qc1Var, int i, j210 j210Var) {
        qc1Var.getClass();
        byte b = 1;
        if (i != 0) {
            byte b2 = 4;
            if (i != 4 || qc1Var.c != huh.Ltr) {
                byte b3 = 5;
                if (i != 5 || qc1Var.c != huh.Rtl) {
                    byte b4 = 3;
                    if (i == 1 || ((i == 4 && qc1Var.c == huh.Rtl) || (i == 5 && qc1Var.c == huh.Ltr))) {
                        return bpa.q(j210Var, new pc1(qc1Var, b4));
                    }
                    if (i == 2) {
                        return bpa.s(j210Var, new pc1(qc1Var, b2));
                    }
                    return i == 3 ? bpa.s(j210Var, new pc1(qc1Var, b3)) : w1b.b;
                }
            }
        }
        return bpa.q(j210Var, new oc1(qc1Var, b));
    }

    @Override // defpackage.gp00
    public final Object a() {
        return this.a.f().a();
    }

    @Override // defpackage.gp00
    public final Object b() {
        return this.a.f().b();
    }

    public final long d(long j, long j2) {
        return this.b.a(j, j2, huh.Ltr);
    }

    public final long e() {
        bp00 bp00Var = this.f;
        return bp00Var != null ? ((uug) bp00Var.getValue()).a : ((uug) ((nqw) this.d).getValue()).a;
    }
}
