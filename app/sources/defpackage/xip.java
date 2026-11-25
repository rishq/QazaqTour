package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xip extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ ajp j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xip(ajp ajpVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = ajpVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ajp ajpVar = this.j;
        switch (b) {
            case 0:
                xip xipVar = new xip(ajpVar, continuation, (byte) 0);
                xipVar.i = obj;
                return xipVar;
            default:
                xip xipVar2 = new xip(ajpVar, continuation, (byte) 1);
                xipVar2.i = obj;
                return xipVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        aaq aaqVar = (aaq) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((xip) create(aaqVar, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        aaq aaqVar = (aaq) this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Object objA = d9e.a(aaqVar, l1p.Park);
                hzg.W(objA);
                return objA;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Object objA2 = d9e.a(aaqVar, l1p.Park);
                hzg.W(objA2);
                return objA2;
        }
    }
}
