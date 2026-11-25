package defpackage;

import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e4k extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ g4k j;
    public final /* synthetic */ bba k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e4k(boolean z, g4k g4kVar, bba bbaVar, Continuation continuation) {
        super(2, continuation);
        this.i = z;
        this.j = g4kVar;
        this.k = bbaVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new e4k(this.i, this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((e4k) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        bba bbaVar = this.k;
        g4k g4kVar = this.j;
        if (!z) {
            hzg.W(obj);
            if (this.i) {
                Set set = g4k.K;
                g4kVar.N6(bbaVar);
            } else {
                yif yifVar = g4kVar.m.a;
                wee weeVar = wee.b;
                this.h = true;
                obj = ((zif) yifVar).b(weeVar, this);
                if (obj == vo6Var) {
                    return vo6Var;
                }
            }
            return Unit.a;
        }
        if (!z) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        if (((Boolean) obj).booleanValue()) {
            Set set2 = g4k.K;
            g4kVar.N6(bbaVar);
        } else {
            g4k.H6(g4kVar, bbaVar.a, 4);
            g4kVar.I = bbaVar;
            g4kVar.U6(UpsellTrigger.Feature.Paywall.GroundReportsOverlaySelected);
        }
        return Unit.a;
    }
}
