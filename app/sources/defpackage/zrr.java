package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zrr {
    public final tps a;
    public final tf10 b;
    public final mgq c;
    public final gjr d;
    public final g3i e;
    public final to6 f;
    public final io6 g;
    public vrr h;
    public boolean i;
    public kps j;

    public zrr(tps tpsVar, tf10 tf10Var, mgq mgqVar, gjr gjrVar, g3i g3iVar, to6 to6Var, io6 io6Var) {
        tpsVar.getClass();
        tf10Var.getClass();
        mgqVar.getClass();
        gjrVar.getClass();
        to6Var.getClass();
        io6Var.getClass();
        this.a = tpsVar;
        this.b = tf10Var;
        this.c = mgqVar;
        this.d = gjrVar;
        this.e = g3iVar;
        this.f = to6Var;
        this.g = io6Var;
        mgqVar.h.add(new xrr(this));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(wq10 wq10Var, yqr yqrVar, yk6 yk6Var) {
        yrr yrrVar;
        Object objB;
        if (yk6Var instanceof yrr) {
            yrrVar = (yrr) yk6Var;
            int i = yrrVar.k;
            if ((i & Level.ALL_INT) != 0) {
                yrrVar.k = i - Level.ALL_INT;
            } else {
                yrrVar = new yrr(this, yk6Var);
            }
        } else {
            yrrVar = new yrr(this, yk6Var);
        }
        Object obj = yrrVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = yrrVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            yrrVar.h = yqrVar;
            yrrVar.k = 1;
            objB = this.b.b(wq10Var, yrrVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yqrVar = yrrVar.h;
            hzg.W(obj);
            objB = ((gct) obj).b;
        }
        ect ectVar = gct.c;
        boolean z = objB instanceof fct;
        vrr vrrVar = this.h;
        if (z) {
            if (vrrVar != null) {
                vrrVar.r(jqr.b);
            }
        } else if (vrrVar != null) {
            vrrVar.M(yqrVar);
        }
        ofy ofyVar = this.e.a;
        if (z) {
            tfj.k(ofyVar.a(), "PurchasesManagerImpl", "Purchase registered, but error upgrading user to Plus", gct.b(objB), null, null, 24);
            tfj.b(ofyVar.a(), "PurchasesManagerImpl", "purchase_error_update_user_after_upgrade", luv.b(pfj.a), 4);
        } else {
            tfj.b(ofyVar.a(), "PurchasesManagerImpl", "Purchase registered, and user to upgraded to Plus", null, 12);
        }
        b();
        return Unit.a;
    }

    public final void b() {
        ofy ofyVar = this.e.a;
        tfj.b(ofyVar.a(), "PurchasesManagerImpl", "terminatePurchaseFlow", null, 12);
        ofyVar.c(wqr.PurchaseFlow);
        ofyVar.c(wqr.RestorePurchaseFlow);
        this.i = false;
        this.j = null;
    }
}
