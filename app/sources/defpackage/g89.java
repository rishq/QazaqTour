package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class g89 {
    public final tpv a;
    public final yza b;

    public g89(tpv tpvVar, yza yzaVar) {
        tpvVar.getClass();
        yzaVar.getClass();
        this.a = tpvVar;
        this.b = yzaVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object a(long j, long j2, yk6 yk6Var) {
        f89 f89Var;
        if (yk6Var instanceof f89) {
            f89Var = (f89) yk6Var;
            int i = f89Var.j;
            if ((i & Level.ALL_INT) != 0) {
                f89Var.j = i - Level.ALL_INT;
            } else {
                f89Var = new f89(this, yk6Var);
            }
        } else {
            f89Var = new f89(this, yk6Var);
        }
        f89 f89Var2 = f89Var;
        Object obj = f89Var2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = f89Var2.j;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        ly4 ly4Var = new ly4(this, j, j2, null, (byte) 1);
        f89Var2.j = 1;
        Object objC = this.b.c(ly4Var, f89Var2);
        return objC == vo6Var ? vo6Var : objC;
    }
}
