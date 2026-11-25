package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rta extends lwx implements y3e {
    public /* synthetic */ Throwable h;
    public final /* synthetic */ String i;
    public final /* synthetic */ String j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rta(String str, String str2, Continuation continuation) {
        super(3, continuation);
        this.i = str;
        this.j = str2;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        rta rtaVar = new rta(this.i, this.j, (Continuation) obj3);
        rtaVar.h = (Throwable) obj2;
        return rtaVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Throwable th = this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        String message = this.j;
        if (message == null) {
            message = th.getMessage();
        }
        y.b(this.i, message, th);
        return Unit.a;
    }
}
