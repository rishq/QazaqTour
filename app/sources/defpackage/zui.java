package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zui extends lwx implements y3e {
    public /* synthetic */ Throwable h;
    public final /* synthetic */ gvi i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zui(gvi gviVar, Continuation continuation) {
        super(3, continuation);
        this.i = gviVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        zui zuiVar = new zui(this.i, (Continuation) obj3);
        zuiVar.h = (Throwable) obj2;
        return zuiVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Throwable th = this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        tfj.k(this.i.f.a(), "LiveShareRepository", "Error getting live share", th, null, null, 24);
        return Unit.a;
    }
}
