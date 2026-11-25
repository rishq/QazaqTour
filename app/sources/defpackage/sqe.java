package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sqe {
    public final ya30 a;
    public final io6 b;
    public final g4y c;
    public final slw d;
    public final gw7 e;

    public sqe(ya30 ya30Var, io6 io6Var, g4y g4yVar, slw slwVar, gw7 gw7Var) {
        ya30Var.getClass();
        io6Var.getClass();
        g4yVar.getClass();
        slwVar.getClass();
        this.a = ya30Var;
        this.b = io6Var;
        this.c = g4yVar;
        this.d = slwVar;
        this.e = gw7Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum a(b2d b2dVar, long j, yk6 yk6Var) {
        rqe rqeVar;
        if (yk6Var instanceof rqe) {
            rqeVar = (rqe) yk6Var;
            int i = rqeVar.j;
            if ((i & Level.ALL_INT) != 0) {
                rqeVar.j = i - Level.ALL_INT;
            } else {
                rqeVar = new rqe(this, yk6Var);
            }
        } else {
            rqeVar = new rqe(this, yk6Var);
        }
        Object objC = rqeVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = rqeVar.j;
        if (i2 == 0) {
            hzg.W(objC);
            a2d a2dVar = b2dVar.a;
            z1d z1dVar = b2dVar.c;
            y1d y1dVar = b2dVar.b;
            if (a2dVar == null && y1dVar == null && z1dVar == null) {
                return null;
            }
            if (a2dVar != null) {
                return sl0.ParkDownload;
            }
            if (y1dVar != null) {
                return sl0.AreaDownload;
            }
            if (z1dVar == null) {
                return sl0.Unknown;
            }
            rqeVar.j = 1;
            objC = ((cmw) this.d).c(j, rqeVar);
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
        return ((Boolean) objC).booleanValue() ? sl0.SingleTrailSmartDownload : sl0.SingleTrailManual;
    }
}
