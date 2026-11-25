package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nui extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ String j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nui(String str, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = str;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                nui nuiVar = new nui(this.j, continuation, (byte) 0);
                nuiVar.i = obj;
                return nuiVar;
            default:
                nui nuiVar2 = new nui(this.j, continuation, (byte) 1);
                nuiVar2.i = obj;
                return nuiVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ghl ghlVar = (ghl) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((nui) create(ghlVar, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        String str = this.j;
        switch (b) {
            case 0:
                ghl ghlVar = (ghl) this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                d0r d0rVar = pui.c;
                ghlVar.e(pui.e, str);
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ghl ghlVar2 = (ghl) this.i;
                d0r d0rVar2 = lrv.a;
                ghlVar2.e(lrv.a, str);
                break;
        }
        return Unit.a;
    }
}
