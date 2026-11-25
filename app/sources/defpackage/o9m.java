package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o9m extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ z9m j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o9m(z9m z9mVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = z9mVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                o9m o9mVar = new o9m(this.j, continuation, (byte) 0);
                o9mVar.i = obj;
                return o9mVar;
            case 1:
                o9m o9mVar2 = new o9m(this.j, continuation, (byte) 1);
                o9mVar2.i = obj;
                return o9mVar2;
            default:
                o9m o9mVar3 = new o9m(this.j, continuation, (byte) 2);
                o9mVar3.i = obj;
                return o9mVar3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((o9m) create((eam) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((o9m) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((o9m) create((ham) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        Object value2;
        Object value3;
        byte b = this.h;
        z9m z9mVar = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                eam eamVar = (eam) obj2;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar = z9mVar.f;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, iam.a((iam) value, null, eamVar, null, null, 13)));
                break;
            case 1:
                List list = (List) obj2;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar2 = z9mVar.f;
                do {
                    value2 = e6xVar2.getValue();
                } while (!e6xVar2.k(value2, iam.a((iam) value2, isg.c0(list), null, null, null, 14)));
                break;
            default:
                ham hamVar = (ham) obj2;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar3 = z9mVar.f;
                do {
                    value3 = e6xVar3.getValue();
                } while (!e6xVar3.k(value3, iam.a((iam) value3, null, null, null, hamVar, 7)));
                break;
        }
        return Unit.a;
    }
}
