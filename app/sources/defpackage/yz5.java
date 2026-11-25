package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yz5 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ zz5 i;
    public final /* synthetic */ b16 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yz5(zz5 zz5Var, b16 b16Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = zz5Var;
        this.j = b16Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        b16 b16Var = this.j;
        zz5 zz5Var = this.i;
        switch (b) {
            case 0:
                return new yz5(zz5Var, b16Var, continuation, (byte) 0);
            default:
                return new yz5(zz5Var, b16Var, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        b16 b16Var = this.j;
        zz5 zz5Var = this.i;
        ixa ixaVar = (ixa) obj;
        switch (b) {
            case 0:
                double d = ixaVar.a;
                return new yz5(zz5Var, b16Var, (Continuation) obj2, (byte) 0).invokeSuspend(Unit.a);
            default:
                double d2 = ixaVar.a;
                return new yz5(zz5Var, b16Var, (Continuation) obj2, (byte) 1).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        b16 b16Var = this.j;
        zz5 zz5Var = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                zz5Var.b.b(new x55(b16Var.a, b16Var.b));
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                zz5Var.b.b(new x55(b16Var.a, b16Var.b));
                break;
        }
        return Unit.a;
    }
}
