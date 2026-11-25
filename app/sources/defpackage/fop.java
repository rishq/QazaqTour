package defpackage;

import com.alltrails.alltrails.util.network.NetworkDisconnectedException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fop extends lwx implements Function1 {
    public rmp h;
    public fb20 i;
    public boolean j;
    public final /* synthetic */ iop k;
    public final /* synthetic */ tmp l;
    public final /* synthetic */ long m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fop(iop iopVar, tmp tmpVar, long j, Continuation continuation) {
        super(1, continuation);
        this.k = iopVar;
        this.l = tmpVar;
        this.m = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new fop(this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((fop) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object fctVar;
        bra braVar;
        Object objH;
        fb20 fb20Var;
        rmp rmpVar;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.j;
        try {
            if (!z) {
                hzg.W(obj);
                iop iopVar = this.k;
                tmp tmpVar = this.l;
                long j = this.m;
                ect ectVar = gct.c;
                int i = eop.a[tmpVar.ordinal()];
                if (i == 1) {
                    braVar = bra.Accessibility;
                } else if (i == 2) {
                    braVar = bra.HoursContact;
                } else {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    braVar = bra.PassesFees;
                }
                fb20 fb20Var2 = fb20.m;
                rmp rmpVar2 = rmp.a;
                tuc tucVar = iopVar.b;
                this.h = rmpVar2;
                this.i = fb20Var2;
                this.j = true;
                objH = tucVar.H(j, braVar, this);
                if (objH == vo6Var) {
                    return vo6Var;
                }
                fb20Var = fb20Var2;
                rmpVar = rmpVar2;
            } else {
                if (!z) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fb20Var = this.i;
                rmpVar = this.h;
                hzg.W(obj);
                objH = ((gct) obj).b;
            }
            hzg.W(objH);
            rmpVar.getClass();
            Object objF = rmp.f((pmp) objH);
            fb20Var.getClass();
            Throwable thB = gct.b(objF);
            if (thB == null) {
                fctVar = new ymp((smp) objF);
            } else {
                fctVar = thB instanceof NetworkDisconnectedException ? wmp.a : vmp.a;
            }
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        return new gct(fctVar);
    }
}
