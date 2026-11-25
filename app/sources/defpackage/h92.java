package defpackage;

import ch.qos.logback.classic.Level;
import java.time.Instant;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h92 {
    public final tpv a;
    public final yza b;

    public h92(tpv tpvVar, yza yzaVar) {
        tpvVar.getClass();
        yzaVar.getClass();
        this.a = tpvVar;
        this.b = yzaVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object a(long j, long j2, vie vieVar, Instant instant, yk6 yk6Var) {
        f92 f92Var;
        if (yk6Var instanceof f92) {
            f92Var = (f92) yk6Var;
            int i = f92Var.j;
            if ((i & Level.ALL_INT) != 0) {
                f92Var.j = i - Level.ALL_INT;
            } else {
                f92Var = new f92(this, yk6Var);
            }
        } else {
            f92Var = new f92(this, yk6Var);
        }
        f92 f92Var2 = f92Var;
        Object obj = f92Var2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = f92Var2.j;
        byte b = 1;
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
        g92 g92Var = new g92(this, j, j2, vieVar, instant, null);
        tr1 tr1Var = new tr1(2, continuation, b);
        f92Var2.j = 1;
        Object objA = this.b.a(g92Var, tr1Var, f92Var2);
        return objA == vo6Var ? vo6Var : objA;
    }
}
