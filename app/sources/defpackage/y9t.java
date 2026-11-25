package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y9t {
    public final dte a;
    public final wvh b;
    public final wvh c;
    public final j08 d;
    public final k08 e;
    public final l08 f;
    public final dwe g;
    public final m08 h;

    public y9t(dte dteVar, wvh wvhVar, wvh wvhVar2, j08 j08Var, k08 k08Var, l08 l08Var, dwe dweVar, m08 m08Var) {
        dteVar.getClass();
        wvhVar.getClass();
        wvhVar2.getClass();
        j08Var.getClass();
        k08Var.getClass();
        l08Var.getClass();
        m08Var.getClass();
        this.a = dteVar;
        this.b = wvhVar;
        this.c = wvhVar2;
        this.d = j08Var;
        this.e = k08Var;
        this.f = l08Var;
        this.g = dweVar;
        this.h = m08Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(UpsellTrigger upsellTrigger, cn10 cn10Var, yk6 yk6Var) {
        x9t x9tVar;
        f3r f3rVarC;
        io3 o4lVar;
        Object obj;
        io3 io3Var;
        if (yk6Var instanceof x9t) {
            x9tVar = (x9t) yk6Var;
            int i = x9tVar.m;
            if ((i & Level.ALL_INT) != 0) {
                x9tVar.m = i - Level.ALL_INT;
            } else {
                x9tVar = new x9t(this, yk6Var);
            }
        } else {
            x9tVar = new x9t(this, yk6Var);
        }
        Object obj2 = x9tVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = x9tVar.m;
        if (i2 == 0) {
            hzg.W(obj2);
            f3rVarC = this.a.c();
            upsellTrigger.getClass();
            if (upsellTrigger instanceof UpsellTrigger.GenericWithParams.SubscriptionManagement) {
                Object obj3 = this.b.get();
                obj3.getClass();
                o4lVar = (io3) obj3;
            } else if (upsellTrigger == UpsellTrigger.Feature.Paywall.PermitDetailsCta || (upsellTrigger instanceof UpsellTrigger.GenericWithParams.MembershipBenefitsCard)) {
                e08 e08Var = this.h.a;
                p28 p28Var = e08Var.b;
                p08 p08Var = (p08) e08Var.d;
                o4lVar = new o4l(upsellTrigger, p28Var.B(), (h1e) p08Var.J.get(), (d1e) p08Var.M.get());
            } else {
                if (!(upsellTrigger instanceof UpsellTrigger.Generic) && !(upsellTrigger instanceof UpsellTrigger.GenericWithParams) && !(upsellTrigger instanceof UpsellTrigger.Unknown) && !(upsellTrigger instanceof UpsellTrigger.Feature.Paywall) && !(upsellTrigger instanceof UpsellTrigger.Feature.PaywallWithParams) && !(upsellTrigger instanceof UpsellTrigger.Behavioral) && !(upsellTrigger instanceof UpsellTrigger.BehavioralWithParams)) {
                    k530.a();
                    return null;
                }
                e08 e08Var2 = this.e.a;
                o4lVar = new phc(upsellTrigger, e08Var2.b.B(), (h1e) ((p08) e08Var2.d).J.get());
            }
            x9tVar.h = cn10Var;
            x9tVar.i = f3rVarC;
            x9tVar.j = o4lVar;
            x9tVar.m = 1;
            Object objA = this.g.a(upsellTrigger, x9tVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
            obj = objA;
            io3Var = o4lVar;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            io3Var = x9tVar.j;
            f3r f3rVar = x9tVar.i;
            cn10 cn10Var2 = x9tVar.h;
            hzg.W(obj2);
            f3rVarC = f3rVar;
            cn10Var = cn10Var2;
            obj = obj2;
        }
        rnv rnvVar = (rnv) obj;
        if (cn10Var instanceof an10) {
            return new yrs((an10) cn10Var, (h1e) ((p08) this.f.a.d).J.get());
        }
        if (f3rVarC instanceof d3r) {
            Object obj4 = this.c.get();
            obj4.getClass();
            return (cj10) obj4;
        }
        if (rnvVar != null) {
            return new qie(io3Var, rnvVar);
        }
        if ((io3Var instanceof phc) || (io3Var instanceof o4l) || !(f3rVarC instanceof e3r)) {
            return io3Var;
        }
        e08 e08Var3 = this.d.a;
        return new hup(io3Var, e08Var3.b.B(), (j1e) ((p08) e08Var3.d).E.get());
    }
}
