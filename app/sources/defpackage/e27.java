package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class e27 extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public /* synthetic */ vie i;
    public /* synthetic */ vie j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e27(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = 3;
        vie vieVar = (vie) obj;
        vie vieVar2 = (vie) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (this.h) {
            case 0:
                e27 e27Var = new e27(i, continuation, (byte) 0);
                e27Var.i = vieVar;
                e27Var.j = vieVar2;
                return e27Var.invokeSuspend(Unit.a);
            default:
                e27 e27Var2 = new e27(i, continuation, (byte) 1);
                e27Var2.i = vieVar;
                e27Var2.j = vieVar2;
                return e27Var2.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                vie vieVar = this.i;
                vie vieVar2 = this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return vieVar.b(vieVar2) >= 0.001d ? vieVar2 : vieVar;
            default:
                vie vieVar3 = this.i;
                vie vieVar4 = this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return vieVar3.b(vieVar4) >= 0.002d ? vieVar4 : vieVar3;
        }
    }
}
