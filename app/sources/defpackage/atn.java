package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class atn extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ htn i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ atn(htn htnVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = htnVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new atn(this.i, continuation, (byte) 0);
            default:
                return new atn(this.i, continuation, (byte) 1);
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
        return ((atn) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        Object objA;
        Object value2;
        Object objA2;
        byte b = this.h;
        htn htnVar = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar = htnVar.w;
                do {
                    value = e6xVar.getValue();
                    objA = (ztn) value;
                    if (objA instanceof ytn) {
                        objA = ytn.a((ytn) objA, null, null, false, false, false, 991);
                    }
                } while (!e6xVar.k(value, objA));
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar2 = htnVar.w;
                do {
                    value2 = e6xVar2.getValue();
                    objA2 = (ztn) value2;
                    if (objA2 instanceof ytn) {
                        objA2 = ytn.a((ytn) objA2, null, null, false, false, false, 1007);
                    }
                } while (!e6xVar2.k(value2, objA2));
                break;
        }
        return Unit.a;
    }
}
