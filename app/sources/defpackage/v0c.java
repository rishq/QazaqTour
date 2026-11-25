package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v0c extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ q3c i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v0c(q3c q3cVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = q3cVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        q3c q3cVar = this.i;
        switch (b) {
            case 0:
                return new v0c(q3cVar, continuation, (byte) 0);
            default:
                return new v0c(q3cVar, continuation, (byte) 1);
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
        return ((v0c) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        q3c q3cVar = this.i;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (((s5w) q3cVar.J.b.b.getValue()).f == f7w.Expanded) {
                    ln1.f0(a930.G(q3cVar), null, null, new o0c(q3cVar, continuation, (byte) 1), 3);
                }
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!q3cVar.Y1) {
                    ln1.f0(a930.G(q3cVar), null, null, new o0c(q3cVar, continuation, (byte) 25), 3);
                }
                ln1.f0(a930.G(q3cVar), null, null, new o0c(q3cVar, continuation, (byte) 26), 3);
                q3cVar.d.I4(new ohb(q3cVar, (byte) 4));
                break;
        }
        return Unit.a;
    }
}
