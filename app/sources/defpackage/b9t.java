package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b9t {
    public final ca3 a;
    public final q9t b;

    public b9t(ca3 ca3Var, q9t q9tVar) {
        q9tVar.getClass();
        this.a = ca3Var;
        this.b = q9tVar;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ffc ffcVar, yk6 yk6Var) {
        a9t a9tVar;
        g7b g7bVar;
        if (yk6Var instanceof a9t) {
            a9tVar = (a9t) yk6Var;
            int i = a9tVar.j;
            if ((i & Level.ALL_INT) != 0) {
                a9tVar.j = i - Level.ALL_INT;
            } else {
                a9tVar = new a9t(this, yk6Var);
            }
        } else {
            a9tVar = new a9t(this, yk6Var);
        }
        Object objB = a9tVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = a9tVar.j;
        ca3 ca3Var = this.a;
        if (i2 == 0) {
            hzg.W(objB);
            if (ffcVar != null) {
                if (ffcVar instanceof kec) {
                    k7b k7bVar = ((kec) ffcVar).a;
                    if (k7bVar != null) {
                        if (k7bVar instanceof g7b) {
                            g7bVar = (g7b) k7bVar;
                        } else if (k7bVar instanceof j7b) {
                            j2t j2tVar = ((j7b) k7bVar).a;
                            a9tVar.j = 1;
                            objB = this.b.b(j2tVar, a9tVar);
                            if (objB == vo6Var) {
                                return vo6Var;
                            }
                        }
                        if (g7bVar != null) {
                            return new aec(ca3Var.b(g7bVar));
                        }
                    }
                    k530.a();
                    return null;
                }
                if ((ffcVar instanceof efc) || (ffcVar instanceof gec) || (ffcVar instanceof afc) || (ffcVar instanceof wec) || (ffcVar instanceof sec) || (ffcVar instanceof oec)) {
                    bec becVarA = ca3Var.a(ffcVar);
                    if (becVarA instanceof aec) {
                        return (aec) becVarA;
                    }
                }
                return null;
            }
            k530.a();
            return null;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objB);
        g7bVar = (g7b) objB;
        if (g7bVar != null) {
            return new aec(ca3Var.b(g7bVar));
        }
        return null;
    }
}
