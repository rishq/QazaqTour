package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mhu extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ shu j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mhu(shu shuVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = shuVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        shu shuVar = this.j;
        switch (b) {
            case 0:
                mhu mhuVar = new mhu(shuVar, continuation, (byte) 0);
                mhuVar.i = obj;
                return mhuVar;
            default:
                mhu mhuVar2 = new mhu(shuVar, continuation, (byte) 1);
                mhuVar2.i = obj;
                return mhuVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((mhu) create(str, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        shu shuVar = this.j;
        String str = (String) this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                shuVar.c.b(new mmt(str));
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                shuVar.c.b(new nmt(str));
                break;
        }
        return Unit.a;
    }
}
