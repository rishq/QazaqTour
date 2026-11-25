package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pdf {
    public final pgf a;

    public pdf(pgf pgfVar) {
        pgfVar.getClass();
        this.a = pgfVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, yk6 yk6Var) {
        odf odfVar;
        Long id;
        if (yk6Var instanceof odf) {
            odfVar = (odf) yk6Var;
            int i = odfVar.j;
            if ((i & Level.ALL_INT) != 0) {
                odfVar.j = i - Level.ALL_INT;
            } else {
                odfVar = new odf(this, yk6Var);
            }
        } else {
            odfVar = new odf(this, yk6Var);
        }
        Object objA = odfVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = odfVar.j;
        if (i2 == 0) {
            hzg.W(objA);
            odfVar.j = 1;
            objA = this.a.a(str, odfVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA);
        }
        a9f a9fVar = (a9f) ((lbt) objA).b;
        if (a9fVar == null || (id = a9fVar.getId()) == null) {
            return null;
        }
        return new u9f(id.longValue());
    }
}
