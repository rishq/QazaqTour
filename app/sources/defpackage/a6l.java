package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a6l extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ d6l j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a6l(d6l d6lVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = d6lVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        d6l d6lVar = this.j;
        switch (b) {
            case 0:
                return new a6l(d6lVar, continuation, (byte) 0);
            case 1:
                return new a6l(d6lVar, continuation, (byte) 1);
            case 2:
                return new a6l(d6lVar, continuation, (byte) 2);
            default:
                return new a6l(d6lVar, continuation, (byte) 3);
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
            case 2:
                break;
        }
        return ((a6l) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objA;
        Object objA2;
        byte b = this.h;
        d6l d6lVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    this.i = true;
                    if (d6lVar.b(this) == vo6Var) {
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
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    this.i = true;
                    if (d6lVar.b(this) == vo6Var2) {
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
            case 2:
                Object obj2 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    this.i = true;
                    dzj dzjVarD = d6lVar.b.d();
                    e6l e6lVar = e6l.Expanded;
                    if (!dzjVarD.a.containsKey(e6lVar) || (objA = d6l.a(d6lVar, e6lVar, this)) != obj2) {
                        objA = Unit.a;
                    }
                    if (objA == obj2) {
                        return obj2;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                Object obj3 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    this.i = true;
                    dzj dzjVarD2 = d6lVar.b.d();
                    e6l e6lVar2 = e6l.HalfExpanded;
                    if (!dzjVarD2.a.containsKey(e6lVar2) || (objA2 = d6l.a(d6lVar, e6lVar2, this)) != obj3) {
                        objA2 = Unit.a;
                    }
                    if (objA2 == obj3) {
                        return obj3;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
