package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c0j {
    public final ly10 a;
    public final u020 b;
    public final jpi c;
    public final io6 d;

    public c0j(ly10 ly10Var, u020 u020Var, jpi jpiVar, io6 io6Var) {
        ly10Var.getClass();
        jpiVar.getClass();
        io6Var.getClass();
        this.a = ly10Var;
        this.b = u020Var;
        this.c = jpiVar;
        this.d = io6Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object a(long j, long j2, yk6 yk6Var) {
        a0j a0jVar;
        if (yk6Var instanceof a0j) {
            a0jVar = (a0j) yk6Var;
            int i = a0jVar.j;
            if ((i & Level.ALL_INT) != 0) {
                a0jVar.j = i - Level.ALL_INT;
            } else {
                a0jVar = new a0j(this, yk6Var);
            }
        } else {
            a0jVar = new a0j(this, yk6Var);
        }
        a0j a0jVar2 = a0jVar;
        Object objK0 = a0jVar2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = a0jVar2.j;
        try {
            if (i2 == 0) {
                hzg.W(objK0);
                ect ectVar = gct.c;
                io6 io6Var = this.d;
                b0j b0jVar = new b0j(this, j2, j, null);
                a0jVar2.j = 1;
                objK0 = ln1.K0(io6Var, b0jVar, a0jVar2);
                if (objK0 == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objK0);
            }
            h220 h220Var = (h220) objK0;
            ect ectVar2 = gct.c;
            return h220Var;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            return new fct(th);
        }
    }
}
