package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p9p implements m9p {
    public static final al0 d = t2j.d0(y50.QazaqTour);
    public final hz0 a;
    public final kx50 b;
    public final ybp c;

    public p9p(hz0 hz0Var, kx50 kx50Var, ybp ybpVar, ho4 ho4Var) {
        hz0Var.getClass();
        ybpVar.getClass();
        this.a = hz0Var;
        this.b = kx50Var;
        this.c = ybpVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object a(long j, double d2, Throwable th, yk6 yk6Var) {
        n9p n9pVar;
        double d3;
        Throwable th2;
        Float f;
        ntk ntkVar;
        long j2 = j;
        if (yk6Var instanceof n9p) {
            n9pVar = (n9p) yk6Var;
            int i = n9pVar.m;
            if ((i & Level.ALL_INT) != 0) {
                n9pVar.m = i - Level.ALL_INT;
            } else {
                n9pVar = new n9p(this, yk6Var);
            }
        } else {
            n9pVar = new n9p(this, yk6Var);
        }
        Object objM = n9pVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = n9pVar.m;
        if (i2 == 0) {
            hzg.W(objM);
            ycd ycdVarG = this.c.g(j2);
            n9pVar.j = th;
            n9pVar.h = j2;
            d3 = d2;
            n9pVar.i = d3;
            n9pVar.m = 1;
            objM = cn3.M(ycdVarG, n9pVar);
            if (objM == vo6Var) {
                return vo6Var;
            }
            th2 = th;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            double d4 = n9pVar.i;
            long j3 = n9pVar.h;
            th2 = n9pVar.j;
            hzg.W(objM);
            d3 = d4;
            j2 = j3;
        }
        i9p i9pVar = objM instanceof i9p ? (i9p) objM : null;
        nn9 nn9Var = i9pVar != null ? i9pVar.b : null;
        if (nn9Var == null) {
            f = null;
        } else if (nn9Var instanceof in9) {
            f = new Float(((in9) nn9Var).a);
        } else if (nn9Var instanceof fn9) {
            f = new Float(1.0f);
        } else {
            if (!(nn9Var instanceof gn9) && !(nn9Var instanceof ln9) && !(nn9Var instanceof mn9) && !(nn9Var instanceof kn9)) {
                k530.a();
                return null;
            }
            f = null;
        }
        sre sreVarM = this.b.m();
        qn0 qn0Var = sreVarM.a;
        String str = sreVarM.b;
        go4 go4VarA = ho4.a(null, th2);
        Double d5 = (i9pVar == null || (ntkVar = i9pVar.c) == null) ? null : new Double(ntkVar.a().a);
        Double d6 = f != null ? new Double(f.floatValue()) : null;
        Double d7 = new Double(d3);
        gl0 gl0Var = go4VarA.a;
        String str2 = go4VarA.b;
        ii0 ii0Var = ii0.UserVisible;
        Long l = new Long(i9pVar != null ? i9pVar.d : 0L);
        String string = x9j.W(j2).toString();
        string.getClass();
        this.a.b(new bbp(d5, d6, d7, gl0Var, str2, ii0Var, d, str, qn0Var, l, string, String.valueOf(j2)));
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object b(long j, double d2, yk6 yk6Var) {
        o9p o9pVar;
        double d3;
        long j2 = j;
        if (yk6Var instanceof o9p) {
            o9pVar = (o9p) yk6Var;
            int i = o9pVar.l;
            if ((i & Level.ALL_INT) != 0) {
                o9pVar.l = i - Level.ALL_INT;
            } else {
                o9pVar = new o9p(this, yk6Var);
            }
        } else {
            o9pVar = new o9p(this, yk6Var);
        }
        Object objD = o9pVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = o9pVar.l;
        if (i2 == 0) {
            hzg.W(objD);
            o9pVar.h = j2;
            o9pVar.i = d2;
            o9pVar.l = 1;
            objD = this.c.d(j2, o9pVar);
            if (objD == vo6Var) {
                return vo6Var;
            }
            d3 = d2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            double d4 = o9pVar.i;
            long j3 = o9pVar.h;
            hzg.W(objD);
            d3 = d4;
            j2 = j3;
        }
        e60 e60Var = (e60) objD;
        ntk ntkVar = e60Var != null ? e60Var.b.c : null;
        sre sreVarM = this.b.m();
        qn0 qn0Var = sreVarM.a;
        String str = sreVarM.b;
        Double d5 = ntkVar != null ? new Double(ntkVar.a().a) : null;
        String string = x9j.W(j2).toString();
        string.getClass();
        this.a.b(new dbp(d5, d3, d, str, qn0Var, string, String.valueOf(j2)));
        return Unit.a;
    }
}
