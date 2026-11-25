package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sh3 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ th3 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sh3(th3 th3Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = th3Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        th3 th3Var = this.j;
        switch (b) {
            case 0:
                return new sh3(th3Var, continuation, (byte) 0);
            default:
                return new sh3(th3Var, continuation, (byte) 1);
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
        return ((sh3) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        th3 th3Var = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    d6l d6lVar = th3Var.a;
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
            default:
                Object obj2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    d6l d6lVar2 = th3Var.a;
                    d21 d21Var = d6lVar2.b;
                    this.i = true;
                    dzj dzjVarD = d21Var.d();
                    e6l e6lVar = e6l.Expanded;
                    boolean zContainsKey = dzjVarD.a.containsKey(e6lVar);
                    if (c6l.a[((e6l) ((nqw) d21Var.g).getValue()).ordinal()] == 1) {
                        dzj dzjVarD2 = d21Var.d();
                        e6l e6lVar2 = e6l.HalfExpanded;
                        if (dzjVarD2.a.containsKey(e6lVar2)) {
                            e6lVar = e6lVar2;
                        }
                    } else if (!zContainsKey) {
                        e6lVar = e6l.Hidden;
                    }
                    Object objA = d6l.a(d6lVar2, e6lVar, this);
                    if (objA != obj2) {
                        objA = Unit.a;
                    }
                    if (objA == obj2) {
                        return obj2;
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
}
