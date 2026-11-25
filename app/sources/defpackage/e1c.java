package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e1c extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ q3c i;
    public final /* synthetic */ szb j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e1c(byte b, szb szbVar, q3c q3cVar, Continuation continuation) {
        super(1, continuation);
        this.h = b;
        this.i = q3cVar;
        this.j = szbVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        szb szbVar = this.j;
        q3c q3cVar = this.i;
        switch (b) {
            case 0:
                return new e1c((byte) 0, szbVar, q3cVar, continuation);
            default:
                return new e1c((byte) 1, szbVar, q3cVar, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
        }
        return ((e1c) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Continuation continuation = null;
        szb szbVar = this.j;
        q3c q3cVar = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ln1.f0(a930.G(q3cVar), null, null, new d1c((byte) 0, szbVar, q3cVar, continuation), 3);
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ln1.f0(a930.G(q3cVar), null, null, new d1c((byte) 2, szbVar, q3cVar, continuation), 3);
                break;
        }
        return Unit.a;
    }
}
