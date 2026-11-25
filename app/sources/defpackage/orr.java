package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class orr {
    public final ssr a;

    public orr(ssr ssrVar) {
        ssrVar.getClass();
        this.a = ssrVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(y20 y20Var, w5a w5aVar, yk6 yk6Var) {
        mrr mrrVar;
        if (yk6Var instanceof mrr) {
            mrrVar = (mrr) yk6Var;
            int i = mrrVar.j;
            if ((i & Level.ALL_INT) != 0) {
                mrrVar.j = i - Level.ALL_INT;
            } else {
                mrrVar = new mrr(this, yk6Var);
            }
        } else {
            mrrVar = new mrr(this, yk6Var);
        }
        mrr mrrVar2 = mrrVar;
        Object objA = mrrVar2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = mrrVar2.j;
        if (i2 == 0) {
            hzg.W(objA);
            mx0 upsellAnalyticsEnum = w5aVar.getUpsellAnalyticsEnum();
            mrrVar2.j = 1;
            objA = this.a.a(y20Var, upsellAnalyticsEnum, false, false, mrrVar2);
            if (objA != vo6Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                hzg.W(objA);
                return objA;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objA);
        hsr hsrVar = (hsr) objA;
        if (hsrVar instanceof csr) {
            mrrVar2.j = 2;
            d74 d74Var = new d74(1, ozg.b(mrrVar2));
            d74Var.q();
            this.a.c(new ryp((byte) 28), new nrr(d74Var, (byte) 0));
            ((csr) hsrVar).a.invoke();
            Object objO = d74Var.o();
            return objO == vo6Var ? vo6Var : objO;
        }
        if (hsrVar instanceof gsr) {
            return new nsr(((gsr) hsrVar).a);
        }
        if (Intrinsics.f(hsrVar, dsr.a)) {
            return isr.a;
        }
        if (Intrinsics.f(hsrVar, fsr.a)) {
            return ksr.a;
        }
        if (hsrVar instanceof esr) {
            return new jsr(((esr) hsrVar).a);
        }
        k530.a();
        return null;
    }
}
