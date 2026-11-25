package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wq extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ ks j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wq(boolean z, ks ksVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = z;
        this.j = ksVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ks ksVar = this.j;
        switch (b) {
            case 0:
                return new wq(this.i, ksVar, continuation, (byte) 0);
            case 1:
                return new wq(ksVar, continuation, (byte) 1);
            case 2:
                return new wq(ksVar, continuation, (byte) 2);
            case 3:
                return new wq(ksVar, continuation, (byte) 3);
            case 4:
                return new wq(ksVar, continuation, (byte) 4);
            case 5:
                return new wq(ksVar, continuation, (byte) 5);
            case 6:
                return new wq(ksVar, continuation, (byte) 6);
            default:
                return new wq(this.i, ksVar, continuation, (byte) 7);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((wq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((wq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((wq) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((wq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((wq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((wq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((wq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((wq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        byte b2 = 2;
        byte b3 = 0;
        byte b4 = 1;
        ks ksVar = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (this.i && ksVar.k() == f7w.Hidden) {
                    f7w f7wVar = ksVar.c;
                    f7wVar.getClass();
                    ((nqw) ksVar.q).setValue(new es(f7wVar, false));
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    this.i = true;
                    e21 e21Var = ksVar.a;
                    Object objA = e21Var.a(f7w.Hidden, fil.Default, new b11(e21Var, uq50.o0(300, 0, wx9.d, 2), (Continuation) null), this);
                    if (objA != vo6Var2) {
                        objA = Unit.a;
                    }
                    if (objA != vo6Var2) {
                        objA = Unit.a;
                    }
                    if (objA == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    this.i = true;
                    if (ksVar.d(this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    cgu cguVarN0 = ut3.N0(new gr(ksVar, (byte) 3));
                    wq wqVar = new wq(ksVar, continuation, b2);
                    this.i = true;
                    if (uq50.r(cguVarN0, wqVar, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    tr trVar = new tr(ut3.N0(new gr(ksVar, (byte) 5)), b3);
                    ea eaVar = new ea(ksVar, continuation, b4);
                    this.i = true;
                    if (uq50.r(trVar, eaVar, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    cgu cguVarN1 = ut3.N0(new gr(ksVar, (byte) 6));
                    e0 e0Var = new e0(ksVar, continuation, HttpConstants.CR);
                    this.i = true;
                    if (uq50.r(cguVarN1, e0Var, this) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (z6) {
                    if (z6) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                cgu cguVarN2 = ut3.N0(new gr(ksVar, (byte) 7));
                gs gsVar = new gs(b2, continuation, b3);
                this.i = true;
                Object objN = cn3.N(cguVarN2, gsVar, this);
                return objN == vo6Var7 ? vo6Var7 : objN;
            default:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (this.i) {
                    ksVar.b(f7w.Expanded);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wq(ks ksVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = ksVar;
    }
}
