package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ssc {
    public final ost a;
    public final jft b;

    public ssc(ost ostVar, jft jftVar) {
        ostVar.getClass();
        jftVar.getClass();
        this.a = ostVar;
        this.b = jftVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object a(long j, List list, List list2, List list3, String str, yk6 yk6Var) {
        rsc rscVar;
        if (yk6Var instanceof rsc) {
            rscVar = (rsc) yk6Var;
            int i = rscVar.j;
            if ((i & Level.ALL_INT) != 0) {
                rscVar.j = i - Level.ALL_INT;
            } else {
                rscVar = new rsc(this, yk6Var);
            }
        } else {
            rscVar = new rsc(this, yk6Var);
        }
        rsc rscVar2 = rscVar;
        Object objC = rscVar2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = rscVar2.j;
        try {
            if (i2 == 0) {
                hzg.W(objC);
                ost ostVar = this.a;
                rscVar2.j = 1;
                objC = ost.c(ostVar, j, null, true, list, list2, list3, str, null, rscVar2, 386);
                if (objC == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objC);
            }
            dst dstVar = (dst) objC;
            this.b.getClass();
            dstVar.getClass();
            return new oyi(new mtt(dstVar.getTotalReviewsCount(), kft.a(dstVar)));
        } catch (Exception e) {
            return new lyi(e);
        }
    }
}
