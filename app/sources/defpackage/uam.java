package defpackage;

import android.app.Activity;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class uam extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ aum i;
    public final /* synthetic */ Activity j;
    public final /* synthetic */ foj k;
    public final /* synthetic */ t6m l;
    public final /* synthetic */ boolean m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uam(aum aumVar, Activity activity, foj fojVar, t6m t6mVar, boolean z, Continuation continuation) {
        super(2, continuation);
        this.i = aumVar;
        this.j = activity;
        this.k = fojVar;
        this.l = t6mVar;
        this.m = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new uam(this.i, this.j, this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((uam) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        aum aumVar = this.i;
        if (!z) {
            hzg.W(obj);
            this.h = true;
            obj = aumVar.l.a(this);
            if (obj == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        zwq zwqVar = (zwq) obj;
        boolean z2 = zwqVar instanceof ywq;
        foj fojVar = this.k;
        Activity activity = this.j;
        t6m t6mVar = this.l;
        if (z2) {
            aumVar.R(b110.b);
            if (shj.X(aumVar, activity, fojVar, new UpsellTrigger.Feature.PaywallWithParams.RouteDirectionsEndOfActivityCta(1, Boolean.valueOf(((ywq) zwqVar).a))) == null) {
                ((s6m) t6mVar).c();
            }
        } else if (zwqVar instanceof wwq) {
            if (shj.X(aumVar, activity, fojVar, new UpsellTrigger.BehavioralWithParams.PostNavCachedOfflineMap(((wwq) zwqVar).a)) == null) {
                ((s6m) t6mVar).c();
            }
        } else if (Intrinsics.f(zwqVar, vwq.a)) {
            aumVar.R(a110.b);
            ((s6m) t6mVar).c();
        } else if (Intrinsics.f(zwqVar, xwq.a)) {
            if (this.m) {
                e6x e6xVar = aumVar.l.v;
                do {
                    value = e6xVar.getValue();
                    ((Boolean) value).getClass();
                } while (!e6xVar.k(value, Boolean.TRUE));
            } else {
                ((s6m) t6mVar).c();
            }
        } else {
            if (!Intrinsics.f(zwqVar, uwq.a)) {
                k530.a();
                return null;
            }
            ((s6m) t6mVar).c();
        }
        return Unit.a;
    }
}
