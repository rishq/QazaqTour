package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gtc extends lwx implements Function2 {
    public /* synthetic */ Object h;

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        gtc gtcVar = new gtc(2, continuation);
        gtcVar.h = obj;
        return gtcVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((gtc) create((bga.a) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object fctVar;
        bga.a aVar = (bga.a) this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        aVar.getClass();
        try {
            ect ectVar = gct.c;
            String str = aVar.getIo.netty.handler.codec.rtsp.RtspHeaders.Values.URL java.lang.String();
            str.getClass();
            String invitationToken = aVar.getInvitationToken();
            invitationToken.getClass();
            fctVar = new v7y(str, invitationToken);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        hzg.W(fctVar);
        return fctVar;
    }
}
