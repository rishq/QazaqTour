package defpackage;

import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bvs extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ fvs j;
    public final /* synthetic */ oss k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bvs(fvs fvsVar, oss ossVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = fvsVar;
        this.k = ossVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        oss ossVar = this.k;
        fvs fvsVar = this.j;
        switch (b) {
            case 0:
                return new bvs(fvsVar, ossVar, continuation, (byte) 0);
            default:
                return new bvs(fvsVar, ossVar, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((bvs) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b2  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objSend;
        byte b = this.h;
        oss ossVar = this.k;
        fvs fvsVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    sm3 sm3Var = fvsVar.l;
                    sus susVar = new sus(((fss) ossVar).a);
                    this.i = true;
                    if (sm3Var.send(susVar, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    List list = ((gss) ossVar).a;
                    this.i = true;
                    sm3 sm3Var2 = fvsVar.l;
                    sy0 sy0Var = kqs.b.a;
                    if (sy0Var != null) {
                        fvsVar.g.b(sy0Var);
                    }
                    wrs wrsVar = (wrs) CollectionsKt.firstOrNull(list);
                    if (wrsVar == null) {
                        objSend = Unit.a;
                    } else if (wrsVar instanceof ors) {
                        List list2 = list;
                        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((wrs) it.next()).b());
                        }
                        UpsellTrigger.GenericWithParams.ReiDiscountClaim reiDiscountClaim = new UpsellTrigger.GenericWithParams.ReiDiscountClaim(arrayList);
                        tfj.i(fvsVar.e.a(), "ReiMembershipStatusViewModel", "Triggering Upsell for Rei Discount Claim " + reiDiscountClaim, null, 12);
                        objSend = sm3Var2.send(new qus(reiDiscountClaim), this);
                        if (objSend != vo6.COROUTINE_SUSPENDED) {
                            objSend = Unit.a;
                        }
                    } else if (wrsVar instanceof srs) {
                        objSend = sm3Var2.send(vus.a, this);
                        if (objSend != vo6Var2) {
                            objSend = Unit.a;
                        }
                    } else {
                        if (!(wrsVar instanceof vrs)) {
                            k530.a();
                            return null;
                        }
                        objSend = sm3Var2.send(rus.a, this);
                        if (objSend != vo6Var2) {
                            objSend = Unit.a;
                        }
                    }
                    if (objSend == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
