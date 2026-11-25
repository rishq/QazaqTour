package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lrc extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ mrc j;
    public final /* synthetic */ long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lrc(Continuation continuation, mrc mrcVar, long j, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = mrcVar;
        this.k = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new lrc(continuation, this.j, this.k, (byte) 0);
            case 1:
                return new lrc(continuation, this.j, this.k, (byte) 1);
            case 2:
                return new lrc(continuation, this.j, this.k, (byte) 2);
            case 3:
                return new lrc(continuation, this.j, this.k, (byte) 3);
            case 4:
                return new lrc(continuation, this.j, this.k, (byte) 4);
            case 5:
                return new lrc(continuation, this.j, this.k, (byte) 5);
            default:
                return new lrc(continuation, this.j, this.k, (byte) 6);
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
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
        }
        return ((lrc) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objC;
        Object objA;
        Object objE;
        Object objE2;
        Object objE3;
        Object objB;
        Object objD;
        byte b = this.h;
        long j = this.k;
        mrc mrcVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    this.i = true;
                    objC = mrcVar.c(j, this);
                    if (objC == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objC = ((gct) obj).b;
                }
                return new gct(objC);
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    this.i = true;
                    objA = mrcVar.a(j, this);
                    if (objA == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objA = ((gct) obj).b;
                }
                return new gct(objA);
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    rfa rfaVar = rfa.Accessibility;
                    this.i = true;
                    objE = mrcVar.e(j, rfaVar, this);
                    if (objE == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objE = ((gct) obj).b;
                }
                return new gct(objE);
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    rfa rfaVar2 = rfa.HoursContact;
                    this.i = true;
                    objE2 = mrcVar.e(j, rfaVar2, this);
                    if (objE2 == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objE2 = ((gct) obj).b;
                }
                return new gct(objE2);
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    rfa rfaVar3 = rfa.PassesFees;
                    this.i = true;
                    objE3 = mrcVar.e(j, rfaVar3, this);
                    if (objE3 == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objE3 = ((gct) obj).b;
                }
                return new gct(objE3);
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    this.i = true;
                    objB = mrcVar.b(j, this);
                    if (objB == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objB = ((gct) obj).b;
                }
                return new gct(objB);
            default:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    this.i = true;
                    objD = mrcVar.d(j, this);
                    if (objD == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objD = ((gct) obj).b;
                }
                return new gct(objD);
        }
    }
}
