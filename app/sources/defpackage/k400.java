package defpackage;

import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k400 extends lwx implements Function2 {
    public lmz h;
    public byte i;
    public final /* synthetic */ n500 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k400(n500 n500Var, Continuation continuation) {
        super(2, continuation);
        this.j = n500Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new k400(this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((k400) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        lmz lmzVar;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.i;
        Continuation continuation = null;
        n500 n500Var = this.j;
        if (b == 0) {
            hzg.W(obj);
            yif yifVar = n500Var.p;
            lfe lfeVar = lfe.b;
            this.i = (byte) 1;
            obj = ((zif) yifVar).b(lfeVar, this);
            if (obj != vo6Var) {
            }
            return vo6Var;
        }
        if (b == 1) {
            hzg.W(obj);
        } else {
            if (b != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lmzVar = this.h;
            hzg.W(obj);
        }
        lmzVar.a.b(new r200(((t60) obj).f.b));
        return Unit.a;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        dl20 dl20Var = n500Var.c;
        byte b2 = 29;
        if (zBooleanValue) {
            dl20Var.getClass();
            qxa qxaVar = dl20Var.c;
            j300 j300Var = j300.a;
            if (qxaVar != null) {
                ((p8b) qxaVar).b(j300Var);
            }
            ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, j300Var, continuation, b2), 3);
        } else {
            dl20Var.getClass();
            l300 l300Var = new l300(UpsellTrigger.Feature.Paywall.RouteDirectionsTrailDetailsPageCta);
            qxa qxaVar2 = dl20Var.c;
            if (qxaVar2 != null) {
                ((p8b) qxaVar2).b(l300Var);
            }
            ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, l300Var, continuation, b2), 3);
        }
        lmz lmzVar2 = n500Var.k;
        vpn vpnVar = n500Var.O;
        this.h = lmzVar2;
        this.i = (byte) 2;
        Object objM = cn3.M(vpnVar, this);
        if (objM != vo6Var) {
            obj = objM;
            lmzVar = lmzVar2;
            lmzVar.a.b(new r200(((t60) obj).f.b));
            return Unit.a;
        }
        return vo6Var;
    }
}
