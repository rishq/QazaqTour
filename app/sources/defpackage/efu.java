package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class efu extends w1p {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w1p
    public final Object c(r1p r1pVar, yk6 yk6Var) {
        dfu dfuVar;
        if (yk6Var instanceof dfu) {
            dfuVar = (dfu) yk6Var;
            int i = dfuVar.j;
            if ((i & Level.ALL_INT) != 0) {
                dfuVar.j = i - Level.ALL_INT;
            } else {
                dfuVar = new dfu(this, yk6Var);
            }
        } else {
            dfuVar = new dfu(this, yk6Var);
        }
        Object objN = dfuVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = dfuVar.j;
        if (i2 == 0) {
            hzg.W(objN);
            ddw ddwVarE = e(r1pVar);
            dfuVar.j = 1;
            objN = p45.n(ddwVarE, dfuVar);
            if (objN == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objN);
        }
        objN.getClass();
        return objN;
    }

    public abstract ddw e(r1p r1pVar);
}
