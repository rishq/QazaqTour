package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pzo extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ h0p j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pzo(h0p h0pVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = h0pVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new pzo(this.j, continuation, (byte) 0);
            case 1:
                return new pzo(this.j, continuation, (byte) 1);
            default:
                return new pzo(this.j, continuation, (byte) 2);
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
        return ((pzo) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objG;
        Object objG2;
        byte b = this.h;
        h0p h0pVar = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                Object obj2 = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    this.i = true;
                    j0p j0pVar = k0p.a;
                    if (h0pVar.d.c() - 1 < 0 || (objG = h0p.g(h0pVar, h0pVar.d.c() - 1, null, this, 6)) != obj2) {
                        objG = Unit.a;
                    }
                    if (objG == obj2) {
                        return obj2;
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
                Object obj3 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    this.i = true;
                    j0p j0pVar2 = k0p.a;
                    if (h0pVar.d.c() + 1 >= h0pVar.m() || (objG2 = h0p.g(h0pVar, h0pVar.d.c() + 1, null, this, 6)) != obj3) {
                        objG2 = Unit.a;
                    }
                    if (objG2 == obj3) {
                        return obj3;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                Object obj4 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    this.i = true;
                    fil filVar = fil.Default;
                    x91 x91Var = new x91(2, continuation, (byte) 5);
                    h0pVar.getClass();
                    Object objS = h0p.s(h0pVar, filVar, x91Var, this);
                    if (objS != obj4) {
                        objS = Unit.a;
                    }
                    if (objS == obj4) {
                        return obj4;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
