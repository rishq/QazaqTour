package defpackage;

import ch.qos.logback.classic.Level;
import java.util.concurrent.CancellationException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class aen {
    public final ydn a;
    public final io6 b;
    public final q0b c;
    public final hm2 d;
    public final s0o e;
    public final ene f;
    public final e6x g;
    public y1x h;
    public final g1s i;

    public aen(ydn ydnVar, io6 io6Var, q0b q0bVar, hm2 hm2Var, s0o s0oVar, ene eneVar) {
        this.a = ydnVar;
        this.b = io6Var;
        this.c = q0bVar;
        this.d = hm2Var;
        this.e = s0oVar;
        this.f = eneVar;
        e6x e6xVarO = al6.O(kcn.Companion.getDEFAULT());
        this.g = e6xVarO;
        this.i = oo3.s(e6xVarO);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object a(yk6 yk6Var) {
        zdn zdnVar;
        ws10 ws10Var = this.d.k;
        if (yk6Var instanceof zdn) {
            zdnVar = (zdn) yk6Var;
            int i = zdnVar.j;
            if ((i & Level.ALL_INT) != 0) {
                zdnVar.j = i - Level.ALL_INT;
            } else {
                zdnVar = new zdn(this, yk6Var);
            }
        } else {
            zdnVar = new zdn(this, yk6Var);
        }
        Object objD = zdnVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = zdnVar.j;
        try {
            if (i2 == 0) {
                hzg.W(objD);
                if (ws10Var.t()) {
                    ydn ydnVar = this.a;
                    long jP = ws10Var.p();
                    zdnVar.j = 1;
                    objD = ydnVar.d(jP, zdnVar);
                    if (objD == vo6Var) {
                        return vo6Var;
                    }
                }
                return Unit.a;
            }
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objD);
            kcn kcnVar = (kcn) objD;
            this.g.l(kcnVar);
            y.a("NotificationsWorker", "Updated notification status with unseen " + kcnVar.getUnseen() + ", unread " + kcnVar.getUnread());
        } catch (Throwable th) {
            if (th instanceof CancellationException) {
                y.a("NotificationsWorker", "Notifications refresh job was cancelled");
            } else {
                y.b("NotificationsWorker", "There was a problem while checking for new notifications", th);
            }
        }
        return Unit.a;
    }
}
