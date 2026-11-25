package defpackage;

import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nj10 extends lwx implements Function2 {
    public /* synthetic */ Object h;
    public final /* synthetic */ UpsellTrigger.Behavioral i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nj10(UpsellTrigger.Behavioral behavioral, Continuation continuation) {
        super(2, continuation);
        this.i = behavioral;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        nj10 nj10Var = new nj10(this.i, continuation);
        nj10Var.h = obj;
        return nj10Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((nj10) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        ghl ghlVar = (ghl) this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        UpsellTrigger.Behavioral behavioral = this.i;
        fj10 cooloff = behavioral.getCooloff();
        cooloff.getClass();
        d0r d0rVar = new d0r(d6e.m(cooloff.name(), "_upsell_cooloff_timestamp_key"));
        Long l = new Long(0L);
        ghlVar.getClass();
        ghlVar.f(d0rVar, l);
        fj10 cooloff2 = behavioral.getCooloff();
        cooloff2.getClass();
        ghlVar.f(new d0r(d6e.m(cooloff2.name(), "_snooze_timestamp_key")), new Long(0L));
        return Unit.a;
    }
}
