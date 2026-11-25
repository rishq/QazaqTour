package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class icp {
    public static final long e;
    public static final long g;
    public final dc8 a;
    public final ya30 b;
    public static final long c = (long) 262144.0d;
    public static final long d = (long) 10240.0d;
    public static final long f = (long) 20480.0d;

    static {
        long j = (long) 51200.0d;
        e = j;
        g = (5 * j) + (6 * ((long) 768000.0d));
    }

    public icp(dc8 dc8Var, ya30 ya30Var) {
        dc8Var.getClass();
        ya30Var.getClass();
        this.a = dc8Var;
        this.b = ya30Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, yk6 yk6Var) {
        gcp gcpVar;
        if (yk6Var instanceof gcp) {
            gcpVar = (gcp) yk6Var;
            int i = gcpVar.j;
            if ((i & Level.ALL_INT) != 0) {
                gcpVar.j = i - Level.ALL_INT;
            } else {
                gcpVar = new gcp(this, yk6Var);
            }
        } else {
            gcpVar = new gcp(this, yk6Var);
        }
        Object objK0 = gcpVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = gcpVar.j;
        try {
            if (i2 == 0) {
                hzg.W(objK0);
                ect ectVar = gct.c;
                pi9 pi9Var = pi9.a;
                yn8 yn8Var = yn8.b;
                hcp hcpVar = new hcp(this, j, null);
                gcpVar.j = 1;
                objK0 = ln1.K0(yn8Var, hcpVar, gcpVar);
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
            fcp fcpVar = (fcp) objK0;
            ect ectVar2 = gct.c;
            return fcpVar;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            return new fct(th);
        }
    }
}
