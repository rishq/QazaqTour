package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kxx extends lwx implements y3e {
    public /* synthetic */ to6 h;
    public /* synthetic */ float i;
    public final /* synthetic */ sxx j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kxx(sxx sxxVar, Continuation continuation) {
        super(3, continuation);
        this.j = sxxVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj2).floatValue();
        kxx kxxVar = new kxx(this.j, (Continuation) obj3);
        kxxVar.h = (to6) obj;
        kxxVar.i = fFloatValue;
        return kxxVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        ln1.f0(this.h, null, null, new y01(this.j, this.i, null, (byte) 3), 3);
        return Unit.a;
    }
}
