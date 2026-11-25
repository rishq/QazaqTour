package defpackage;

import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import java.util.Date;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g3h extends lwx implements y3e {
    public /* synthetic */ long h;
    public /* synthetic */ long i;
    public final /* synthetic */ UpsellTrigger.Behavioral j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3h(UpsellTrigger.Behavioral behavioral, Continuation continuation) {
        super(3, continuation);
        this.j = behavioral;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long jLongValue = ((Number) obj).longValue();
        long jLongValue2 = ((Number) obj2).longValue();
        g3h g3hVar = new g3h(this.j, (Continuation) obj3);
        g3hVar.h = jLongValue;
        g3hVar.i = jLongValue2;
        return g3hVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        long j = this.h;
        long j2 = this.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        return new e3h(this.j, Math.max(j, j2) > System.currentTimeMillis(), j > 0 ? new Date(j).toString() : null, j2 > 0 ? new Date(j2).toString() : null);
    }
}
