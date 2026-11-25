package defpackage;

import ch.qos.logback.classic.Level;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m8y {
    public static final d0r d = new d0r("TagalongTooltipDatastoreRepository_tagalong_tooltip_seen");
    public final io6 a;
    public final k98 b;
    public final ofy c;

    public m8y(io6 io6Var, k98 k98Var, ofy ofyVar) {
        io6Var.getClass();
        k98Var.getClass();
        ofyVar.getClass();
        this.a = io6Var;
        this.b = k98Var;
        this.c = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable a(yk6 yk6Var) {
        k8y k8yVar;
        Serializable fctVar;
        if (yk6Var instanceof k8y) {
            k8yVar = (k8y) yk6Var;
            int i = k8yVar.j;
            if ((i & Level.ALL_INT) != 0) {
                k8yVar.j = i - Level.ALL_INT;
            } else {
                k8yVar = new k8y(this, yk6Var);
            }
        } else {
            k8yVar = new k8y(this, yk6Var);
        }
        Object objK0 = k8yVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = k8yVar.j;
        Continuation continuation = null;
        try {
            if (i2 == 0) {
                hzg.W(objK0);
                ect ectVar = gct.c;
                io6 io6Var = this.a;
                egt egtVar = new egt(this, continuation, (byte) 25);
                k8yVar.j = 1;
                objK0 = ln1.K0(io6Var, egtVar, k8yVar);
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
            fctVar = (Boolean) objK0;
            fctVar.getClass();
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        if (gct.b(fctVar) != null) {
            tfj.k(this.c.a(), "TagalongTooltipDatastoreRepository", "Unable to retrieve preferences to determine if user has seen tagalong tooltip", null, null, null, 28);
        }
        return gct.b(fctVar) == null ? fctVar : Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(boolean z, yk6 yk6Var) {
        l8y l8yVar;
        Object fctVar;
        if (yk6Var instanceof l8y) {
            l8yVar = (l8y) yk6Var;
            int i = l8yVar.k;
            if ((i & Level.ALL_INT) != 0) {
                l8yVar.k = i - Level.ALL_INT;
            } else {
                l8yVar = new l8y(this, yk6Var);
            }
        } else {
            l8yVar = new l8y(this, yk6Var);
        }
        Object objK0 = l8yVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = l8yVar.k;
        Continuation continuation = null;
        try {
            if (i2 == 0) {
                hzg.W(objK0);
                ect ectVar = gct.c;
                io6 io6Var = this.a;
                a10 a10Var = new a10((Object) this, z, continuation, (byte) 18);
                l8yVar.h = z;
                l8yVar.k = 1;
                objK0 = ln1.K0(io6Var, a10Var, l8yVar);
                if (objK0 == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z = l8yVar.h;
                hzg.W(objK0);
            }
            fctVar = (ghl) objK0;
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        if (gct.b(fctVar) != null) {
            tfj.k(this.c.a(), "TagalongTooltipDatastoreRepository", d6e.p("Unable to set the tagalong tooltip as hasSeen: ", z), null, null, null, 28);
        }
        return Unit.a;
    }
}
