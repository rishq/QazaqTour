package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zqe {
    public final tpv a;
    public final yza b;

    public zqe(tpv tpvVar, yza yzaVar) {
        tpvVar.getClass();
        yzaVar.getClass();
        this.a = tpvVar;
        this.b = yzaVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, yk6 yk6Var) {
        yqe yqeVar;
        if (yk6Var instanceof yqe) {
            yqeVar = (yqe) yk6Var;
            int i = yqeVar.j;
            if ((i & Level.ALL_INT) != 0) {
                yqeVar.j = i - Level.ALL_INT;
            } else {
                yqeVar = new yqe(this, yk6Var);
            }
        } else {
            yqeVar = new yqe(this, yk6Var);
        }
        Object obj = yqeVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = yqeVar.j;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        Continuation continuation = null;
        ii1 ii1Var = new ii1(this, j, continuation, (byte) 10);
        nm9 nm9Var = new nm9(2, continuation, (byte) 4);
        yqeVar.j = 1;
        Object objA = this.b.a(ii1Var, nm9Var, yqeVar);
        return objA == vo6Var ? vo6Var : objA;
    }
}
