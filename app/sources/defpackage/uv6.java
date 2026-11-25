package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class uv6 {
    public final tpv a;
    public final yza b;

    public uv6(tpv tpvVar, yza yzaVar) {
        tpvVar.getClass();
        yzaVar.getClass();
        this.a = tpvVar;
        this.b = yzaVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ji20 ji20Var, yk6 yk6Var) {
        tv6 tv6Var;
        if (yk6Var instanceof tv6) {
            tv6Var = (tv6) yk6Var;
            int i = tv6Var.j;
            if ((i & Level.ALL_INT) != 0) {
                tv6Var.j = i - Level.ALL_INT;
            } else {
                tv6Var = new tv6(this, yk6Var);
            }
        } else {
            tv6Var = new tv6(this, yk6Var);
        }
        Object obj = tv6Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = tv6Var.j;
        Continuation continuation = null;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        g60 g60Var = new g60(this, ji20Var, continuation, (byte) 11);
        tr1 tr1Var = new tr1(2, continuation, (byte) 18);
        tv6Var.j = 1;
        Object objA = this.b.a(g60Var, tr1Var, tv6Var);
        return objA == vo6Var ? vo6Var : objA;
    }
}
