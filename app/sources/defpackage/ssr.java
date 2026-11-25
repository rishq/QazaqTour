package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ssr {
    public final jeu a;
    public final z8t b;
    public final zrr c;

    public ssr(jeu jeuVar, z8t z8tVar, zrr zrrVar) {
        jeuVar.getClass();
        z8tVar.getClass();
        zrrVar.getClass();
        this.a = jeuVar;
        this.b = z8tVar;
        this.c = zrrVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(y20 y20Var, mx0 mx0Var, boolean z, boolean z2, yk6 yk6Var) {
        qsr qsrVar;
        ngr ngrVar;
        if (yk6Var instanceof qsr) {
            qsrVar = (qsr) yk6Var;
            int i = qsrVar.m;
            if ((i & Level.ALL_INT) != 0) {
                qsrVar.m = i - Level.ALL_INT;
            } else {
                qsrVar = new qsr(this, yk6Var);
            }
        } else {
            qsrVar = new qsr(this, yk6Var);
        }
        Object objK0 = qsrVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = qsrVar.m;
        byte b = 1;
        if (i2 == 0) {
            hzg.W(objK0);
            y20.Companion.getClass();
            nnx nnxVarA = b20.a(y20Var);
            qsrVar.h = y20Var;
            qsrVar.i = mx0Var;
            qsrVar.j = z2;
            qsrVar.m = 1;
            leu leuVar = (leu) this.a;
            objK0 = ln1.K0(leuVar.f, new keu(leuVar, z, nnxVarA, null), qsrVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z2 = qsrVar.j;
            mx0Var = qsrVar.i;
            y20Var = qsrVar.h;
            hzg.W(objK0);
        }
        ieu ieuVar = (ieu) objK0;
        boolean zF = Intrinsics.f(ieuVar, udu.a);
        zrr zrrVar = this.c;
        if (zF) {
            dgn dgnVar = new dgn(y20Var, mx0Var, y20Var instanceof e20 ? mps.MarketingDeeplink : mps.StandardUpsell);
            zrrVar.getClass();
            return new csr(new ngr(zrrVar, dgnVar, b));
        }
        byte b2 = 0;
        if (Intrinsics.f(ieuVar, wdu.a)) {
            dgn dgnVar2 = new dgn(y20Var, mx0Var, mps.PlusToPeakUpgrade);
            djx djxVar = djx.ImmediateUpgrade;
            zrrVar.getClass();
            djxVar.getClass();
            return new csr(new wrr(zrrVar, dgnVar2, djxVar, b2));
        }
        if (Intrinsics.f(ieuVar, tdu.a)) {
            dgn dgnVar3 = new dgn(y20Var, mx0Var, mps.PeakToPlusDowngrade);
            djx djxVar2 = djx.DeferredDowngrade;
            zrrVar.getClass();
            djxVar2.getClass();
            return new csr(new wrr(zrrVar, dgnVar3, djxVar2, b2));
        }
        if (Intrinsics.f(ieuVar, vdu.a)) {
            if (z2) {
                dgn dgnVar4 = new dgn(y20Var, mx0Var, mps.CancelDowngrade);
                zrrVar.getClass();
                ngrVar = new ngr(zrrVar, dgnVar4, b);
            } else {
                dgn dgnVar5 = new dgn(y20Var, mx0Var, mps.Resubscribe);
                zrrVar.getClass();
                ngrVar = new ngr(zrrVar, dgnVar5, b);
            }
            return new csr(ngrVar);
        }
        if (Intrinsics.f(ieuVar, ceu.a)) {
            return fsr.a;
        }
        if (ieuVar instanceof beu) {
            return new esr(((beu) ieuVar).a);
        }
        if (Intrinsics.f(ieuVar, feu.a)) {
            y20.Companion.getClass();
            return new gsr(new iqr(b20.a(y20Var)));
        }
        boolean zF2 = Intrinsics.f(ieuVar, zdu.a);
        gqr gqrVar = gqr.b;
        if (zF2) {
            return new gsr(gqrVar);
        }
        if (Intrinsics.f(ieuVar, aeu.a)) {
            return dsr.a;
        }
        if (Intrinsics.f(ieuVar, xdu.a)) {
            return new gsr(eqr.b);
        }
        if (Intrinsics.f(ieuVar, heu.a)) {
            return new gsr(kqr.b);
        }
        if (ieuVar instanceof ydu) {
            smx smxVar = ((ydu) ieuVar).a;
            y20.Companion.getClass();
            return new gsr(new fqr(smxVar, b20.a(y20Var)));
        }
        if (Intrinsics.f(ieuVar, deu.a)) {
            return new gsr(gqrVar);
        }
        if (Intrinsics.f(ieuVar, eeu.a)) {
            return new gsr(hqr.b);
        }
        if (Intrinsics.f(ieuVar, geu.a)) {
            y20.Companion.getClass();
            return new gsr(new iqr(b20.a(y20Var)));
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(y20 y20Var, j2t j2tVar, mx0 mx0Var, yk6 yk6Var) {
        rsr rsrVar;
        if (yk6Var instanceof rsr) {
            rsrVar = (rsr) yk6Var;
            int i = rsrVar.l;
            if ((i & Level.ALL_INT) != 0) {
                rsrVar.l = i - Level.ALL_INT;
            } else {
                rsrVar = new rsr(this, yk6Var);
            }
        } else {
            rsrVar = new rsr(this, yk6Var);
        }
        Object objA = rsrVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = rsrVar.l;
        if (i2 == 0) {
            hzg.W(objA);
            rsrVar.h = y20Var;
            rsrVar.i = mx0Var;
            rsrVar.l = 1;
            objA = this.b.a(j2tVar, rsrVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mx0Var = rsrVar.i;
            y20Var = rsrVar.h;
            hzg.W(objA);
        }
        x8t x8tVar = (x8t) objA;
        if (!Intrinsics.f(x8tVar, v8t.a)) {
            if (Intrinsics.f(x8tVar, w8t.a)) {
                return new gsr(gqr.b);
            }
            k530.a();
            return null;
        }
        dgn dgnVar = new dgn(y20Var, mx0Var, mps.DeferredRenewalOffer);
        djx djxVar = djx.DeferredChangeForCurrentTier;
        zrr zrrVar = this.c;
        zrrVar.getClass();
        djxVar.getClass();
        return new csr(new wrr(zrrVar, dgnVar, djxVar, (byte) 0));
    }

    public final void c(Function0 function0, Function1 function1) {
        unm unmVar = new unm((Object) function1, (Object) function0, (byte) 7);
        zrr zrrVar = this.c;
        zrrVar.getClass();
        zrrVar.h = unmVar;
    }
}
