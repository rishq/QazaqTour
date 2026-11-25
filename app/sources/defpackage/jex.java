package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jex extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ ov9 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jex(ov9 ov9Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = ov9Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ov9 ov9Var = this.j;
        switch (b) {
            case 0:
                jex jexVar = new jex(ov9Var, continuation, (byte) 0);
                jexVar.i = obj;
                return jexVar;
            default:
                jex jexVar2 = new jex(ov9Var, continuation, (byte) 1);
                jexVar2.i = obj;
                return jexVar2;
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
        return ((jex) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object fctVar;
        Object fctVar2;
        byte b = this.h;
        ov9 ov9Var = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                try {
                    ect ectVar = gct.c;
                    fctVar = ((hn3) ov9Var.g).a();
                    break;
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                return new gct(fctVar);
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                try {
                    ect ectVar3 = gct.c;
                    fctVar2 = ov9Var.m0();
                    break;
                } catch (Throwable th2) {
                    ect ectVar4 = gct.c;
                    fctVar2 = new fct(th2);
                }
                return new gct(fctVar2);
        }
    }
}
