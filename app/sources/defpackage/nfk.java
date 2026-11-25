package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nfk extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ sfk j;
    public final /* synthetic */ long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nfk(sfk sfkVar, long j, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = sfkVar;
        this.k = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new nfk(this.j, this.k, continuation, (byte) 0);
            case 1:
                return new nfk(this.j, this.k, continuation, (byte) 1);
            default:
                return new nfk(this.j, this.k, continuation, (byte) 2);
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
        return ((nfk) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        long j = this.k;
        sfk sfkVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (z) {
                    if (z) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                vf3 vf3VarF0 = sfkVar.f0(j);
                this.i = true;
                Object objO = p45.o(vf3VarF0, k6l.FIRST_OR_DEFAULT, this);
                return objO == vo6Var ? vo6Var : objO;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (z2) {
                    if (z2) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                vf3 vf3VarC0 = sfkVar.c0(j);
                this.i = true;
                Object objO2 = p45.o(vf3VarC0, k6l.FIRST_OR_DEFAULT, this);
                return objO2 == vo6Var2 ? vo6Var2 : objO2;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (z3) {
                    if (z3) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                vf3 vf3VarF1 = sfkVar.f0(j);
                this.i = true;
                Object objO3 = p45.o(vf3VarF1, k6l.FIRST_OR_DEFAULT, this);
                return objO3 == vo6Var3 ? vo6Var3 : objO3;
        }
    }
}
