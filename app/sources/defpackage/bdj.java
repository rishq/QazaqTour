package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bdj {
    public final hm2 a;
    public final hz0 b;
    public final kx50 c;
    public final to6 d;
    public final g4y e;
    public final LinkedHashMap f;

    public bdj(hm2 hm2Var, hz0 hz0Var, ug5 ug5Var, kx50 kx50Var, to6 to6Var, g4y g4yVar, ho4 ho4Var) {
        hm2Var.getClass();
        hz0Var.getClass();
        to6Var.getClass();
        g4yVar.getClass();
        this.a = hm2Var;
        this.b = hz0Var;
        this.c = kx50Var;
        this.d = to6Var;
        this.e = g4yVar;
        this.f = new LinkedHashMap();
    }

    public static void c(bdj bdjVar, s0k s0kVar, olw olwVar, ol0 ol0Var, cx0 cx0Var, int i) {
        olw olwVar2 = (i & 2) != 0 ? null : olwVar;
        cx0 cx0Var2 = (i & 8) != 0 ? null : cx0Var;
        bdjVar.getClass();
        s0kVar.getClass();
        ln1.f0(bdjVar.d, null, null, new mc2(olwVar2, cx0Var2, bdjVar, s0kVar, ol0Var, null, (byte) 5), 3);
    }

    public final void a(long j) {
        adj adjVar = (adj) this.f.remove(Long.valueOf(j));
        if (adjVar == null) {
            return;
        }
        s0k s0kVarC = adjVar.c();
        String strValueOf = String.valueOf(s0kVarC.h());
        String strValueOf2 = String.valueOf(this.a.k.p());
        String strValueOf3 = String.valueOf(s0kVarC.j());
        String strValueOf4 = String.valueOf(s0kVarC.i());
        z0k z0kVar = new z0k(s0kVarC.c(), strValueOf, s0kVarC.g(), strValueOf3, strValueOf4, z7j.Z(s0kVarC.f()), hyg.a(), strValueOf2);
        hz0 hz0Var = this.b;
        hz0Var.b(z0kVar);
        ((duy) this.e).getClass();
        double dCurrentTimeMillis = (System.currentTimeMillis() - adjVar.e()) / 1000.0d;
        sre sreVarM = this.c.m();
        qn0 qn0VarA = sreVarM.a();
        String strB = sreVarM.b();
        String strB2 = s0kVarC.b();
        String strValueOf5 = String.valueOf(s0kVarC.h());
        String strG = s0kVarC.g();
        hz0Var.b(new h1k(Long.valueOf(adjVar.b()), dCurrentTimeMillis, Boolean.valueOf(adjVar.f()), t2j.S(s0kVarC.g()), strB2, strValueOf5, String.valueOf(s0kVarC.j()), strG, adjVar.d(), strB, qn0VarA, adjVar.a()));
    }

    public final void b(long j, Throwable th, float f) {
        adj adjVar = (adj) this.f.remove(Long.valueOf(j));
        if (adjVar == null) {
            return;
        }
        s0k s0kVarC = adjVar.c();
        ((duy) this.e).getClass();
        double dCurrentTimeMillis = (System.currentTimeMillis() - adjVar.e()) / 1000.0d;
        sre sreVarM = this.c.m();
        qn0 qn0VarA = sreVarM.a();
        String strB = sreVarM.b();
        go4 go4VarA = ho4.a(null, th);
        String strB2 = s0kVarC.b();
        String strValueOf = String.valueOf(s0kVarC.h());
        String strG = s0kVarC.g();
        String strValueOf2 = String.valueOf(s0kVarC.j());
        this.b.b(new a1k(Long.valueOf(adjVar.b()), Double.valueOf(f), Double.valueOf(dCurrentTimeMillis), go4VarA.b(), go4VarA.a(), ii0.UserVisible, Boolean.valueOf(adjVar.f()), t2j.S(s0kVarC.g()), strB2, strValueOf, strValueOf2, strG, adjVar.d(), strB, qn0VarA, adjVar.a(), 32768));
    }
}
