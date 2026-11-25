package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hm extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ j4y i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hm(j4y j4yVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = j4yVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new hm(this.i, continuation, (byte) 0);
            default:
                return new hm(this.i, continuation, (byte) 1);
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
        return ((hm) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        j4y j4yVar = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((nqw) j4yVar.b).setValue(Boolean.TRUE);
                ((nqw) j4yVar.c).setValue(Boolean.FALSE);
                j4yVar.a.b.h(0.0f);
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((nqw) j4yVar.b).setValue(Boolean.TRUE);
                ((nqw) j4yVar.c).setValue(Boolean.FALSE);
                j4yVar.a.b.h(0.0f);
                break;
        }
        return Unit.a;
    }
}
