package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class py5 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ nz5 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ py5(nz5 nz5Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = nz5Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        nz5 nz5Var = this.i;
        switch (b) {
            case 0:
                return new py5(nz5Var, continuation, (byte) 0);
            default:
                return new py5(nz5Var, continuation, (byte) 1);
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
        return ((py5) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        byte b = this.h;
        nz5 nz5Var = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                nz5Var.F6();
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar = nz5Var.t;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, oz5.a((oz5) value, null, null, r3r.SHEET, null, 11)));
                nz5Var.D6();
                break;
        }
        return Unit.a;
    }
}
