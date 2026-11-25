package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bs1 {
    public final g830 a;

    public bs1(g830 g830Var) {
        g830Var.getClass();
        this.a = g830Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        as1 as1Var;
        if (yk6Var instanceof as1) {
            as1Var = (as1) yk6Var;
            int i = as1Var.j;
            if ((i & Level.ALL_INT) != 0) {
                as1Var.j = i - Level.ALL_INT;
            } else {
                as1Var = new as1(this, yk6Var);
            }
        } else {
            as1Var = new as1(this, yk6Var);
        }
        Object objD = as1Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = as1Var.j;
        if (i2 == 0) {
            hzg.W(objD);
            xee xeeVar = xee.b;
            as1Var.j = 1;
            objD = this.a.d(xeeVar, as1Var);
            if (objD == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objD);
        }
        x1r x1rVar = (x1r) objD;
        if (Intrinsics.f(x1rVar, s1r.a)) {
            return vr1.a;
        }
        if (Intrinsics.f(x1rVar, v1r.a)) {
            return wr1.a;
        }
        k530.a();
        return null;
    }
}
