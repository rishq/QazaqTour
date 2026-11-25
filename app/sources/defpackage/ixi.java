package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ixi extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ kxi j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ixi(kxi kxiVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = kxiVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        kxi kxiVar = this.j;
        switch (b) {
            case 0:
                ixi ixiVar = new ixi(kxiVar, continuation, (byte) 0);
                ixiVar.i = obj;
                return ixiVar;
            default:
                ixi ixiVar2 = new ixi(kxiVar, continuation, (byte) 1);
                ixiVar2.i = obj;
                return ixiVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((ixi) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((ixi) create((abz) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        kxi kxiVar = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                Pair pair = (Pair) obj2;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                jri jriVar = (jri) pair.b;
                eez eezVar = (eez) pair.c;
                Continuation continuation = null;
                tfj.b(kxiVar.k, "LiveShareUpdater", "Liveshare " + (jriVar != null ? jriVar.g() : null) + ", recordingState " + eezVar, null, 12);
                if (jriVar == null || !eezVar.isRecording()) {
                    kxiVar.h.a();
                    fxi fxiVar = kxiVar.m;
                    fxiVar.d = 0;
                    fxiVar.a = 0L;
                    fxiVar.b = 0;
                } else {
                    ln1.f0(kxiVar.i, kxiVar.j, null, new tqg(kxiVar, jriVar, continuation, (byte) 5), 2);
                }
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                kxiVar.c((abz) obj2, false);
                break;
        }
        return Unit.a;
    }
}
