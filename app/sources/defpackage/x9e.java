package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class x9e extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public boolean i;
    public final /* synthetic */ ywh j;
    public final /* synthetic */ e1i k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x9e(ywh ywhVar, e1i e1iVar, Continuation continuation) {
        super(2, continuation);
        this.j = ywhVar;
        this.k = e1iVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        e1i e1iVar = this.k;
        ywh ywhVar = this.j;
        switch (b) {
            case 0:
                return new x9e(e1iVar, ywhVar, continuation);
            default:
                return new x9e(ywhVar, e1iVar, continuation);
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
        return ((x9e) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        e1i e1iVar = this.k;
        ywh ywhVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    int iD = e1iVar.e.d();
                    this.i = true;
                    if (ywh.i(ywhVar, iD, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    int iK = ywhVar.d.k();
                    this.i = true;
                    if (e1i.i(e1iVar, iK, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x9e(e1i e1iVar, ywh ywhVar, Continuation continuation) {
        super(2, continuation);
        this.k = e1iVar;
        this.j = ywhVar;
    }
}
