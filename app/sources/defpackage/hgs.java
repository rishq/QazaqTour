package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hgs extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ mgs i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hgs(byte b, mgs mgsVar, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.i = mgsVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        mgs mgsVar = this.i;
        switch (b) {
            case 0:
                return new hgs((byte) 0, mgsVar, continuation);
            default:
                return new hgs((byte) 1, mgsVar, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        add addVar = (add) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((hgs) create(addVar, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        byte b = this.h;
        mgs mgsVar = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar = mgsVar.l;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, ngs.a((ngs) value, null, null, null, null, true, null, false, 239)));
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar2 = mgsVar.l;
                e6xVar2.getClass();
                e6xVar2.m(null, ngs.a((ngs) e6xVar2.getValue(), null, null, null, null, true, null, false, 239));
                break;
        }
        return Unit.a;
    }
}
