package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uwi {
    public final gvi a;

    public uwi(gvi gviVar) {
        gviVar.getClass();
        this.a = gviVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        twi twiVar;
        if (yk6Var instanceof twi) {
            twiVar = (twi) yk6Var;
            int i = twiVar.j;
            if ((i & Level.ALL_INT) != 0) {
                twiVar.j = i - Level.ALL_INT;
            } else {
                twiVar = new twi(this, yk6Var);
            }
        } else {
            twiVar = new twi(this, yk6Var);
        }
        Object objJ = twiVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = twiVar.j;
        if (i2 == 0) {
            hzg.W(objJ);
            twiVar.j = 1;
            objJ = this.a.j(twiVar);
            if (objJ == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objJ);
        }
        jri jriVar = (jri) objJ;
        if (jriVar != null) {
            return jriVar.f();
        }
        return null;
    }
}
