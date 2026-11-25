package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bxc extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ dxc i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bxc(dxc dxcVar, Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = dxcVar;
        this.j = obj;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new bxc(this.i, this.j, continuation, (byte) 0);
            case 1:
                return new bxc(this.i, this.j, continuation, (byte) 1);
            case 2:
                return new bxc(this.i, this.j, continuation, (byte) 2);
            default:
                return new bxc(this.i, this.j, continuation, (byte) 3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((bxc) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Object obj2 = this.j;
        dxc dxcVar = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((l91) dxcVar.a).e((String) obj2);
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                eza ezaVar = dxcVar.a;
                obj2.getClass();
                ((l91) ezaVar).e((String) obj2);
                break;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                eza ezaVar2 = dxcVar.a;
                obj2.getClass();
                ((l91) ezaVar2).e((String) obj2);
                break;
            default:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                eza ezaVar3 = dxcVar.a;
                obj2.getClass();
                ((l91) ezaVar3).e((String) obj2);
                break;
        }
        return Unit.a;
    }
}
