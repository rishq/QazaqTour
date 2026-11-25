package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nqf extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ e1i j;
    public final /* synthetic */ sqw k;
    public final /* synthetic */ m1i l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nqf(e1i e1iVar, sqw sqwVar, Continuation continuation, m1i m1iVar, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = e1iVar;
        this.k = sqwVar;
        this.l = m1iVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new nqf(this.j, this.k, continuation, this.l, (byte) 0);
            default:
                return new nqf(this.j, this.k, continuation, this.l, (byte) 1);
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
        return ((nqf) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        m1i m1iVar = this.l;
        sqw sqwVar = this.k;
        e1i e1iVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    cgu cguVarN0 = ut3.N0(new lqf(e1iVar, (byte) 0));
                    mqf mqfVar = new mqf(sqwVar, m1iVar, (byte) 0);
                    this.i = true;
                    if (cguVarN0.collect(mqfVar, this) == vo6Var) {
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
                    cgu cguVarN1 = ut3.N0(new lqf(e1iVar, (byte) 1));
                    mqf mqfVar2 = new mqf(sqwVar, m1iVar, (byte) 1);
                    this.i = true;
                    if (cguVarN1.collect(mqfVar2, this) == vo6Var2) {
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
}
