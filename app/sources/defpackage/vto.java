package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vto extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ wto i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vto(wto wtoVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = wtoVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        wto wtoVar = this.i;
        switch (b) {
            case 0:
                return new vto(wtoVar, continuation, (byte) 0);
            default:
                return new vto(wtoVar, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        add addVar = (add) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((vto) create(addVar, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        wto wtoVar = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                wtoVar.k.mo44trySendJP2dKIU(new Integer(wtoVar.i));
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                wtoVar.j.mo44trySendJP2dKIU(new Integer(wtoVar.h));
                break;
        }
        return Unit.a;
    }
}
