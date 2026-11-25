package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w9e extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ e1i i;
    public final /* synthetic */ uhl j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w9e(e1i e1iVar, uhl uhlVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = e1iVar;
        this.j = uhlVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        uhl uhlVar = this.j;
        e1i e1iVar = this.i;
        switch (b) {
            case 0:
                return new w9e(e1iVar, uhlVar, continuation, (byte) 0);
            case 1:
                return new w9e(e1iVar, uhlVar, continuation, (byte) 1);
            default:
                return new w9e(e1iVar, uhlVar, continuation, (byte) 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((w9e) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        e1i e1iVar = this.i;
        uhl uhlVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!((Boolean) uhlVar.getValue()).booleanValue()) {
                    uhlVar.setValue(Boolean.valueOf(e1iVar.j.b()));
                }
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!((Boolean) uhlVar.getValue()).booleanValue()) {
                    uhlVar.setValue(Boolean.valueOf(e1iVar.j.b()));
                }
                break;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!((Boolean) uhlVar.getValue()).booleanValue()) {
                    uhlVar.setValue(Boolean.valueOf(e1iVar.j.b()));
                }
                break;
        }
        return Unit.a;
    }
}
