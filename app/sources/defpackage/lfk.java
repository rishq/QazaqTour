package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lfk extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ sfk j;
    public final /* synthetic */ b40 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lfk(sfk sfkVar, b40 b40Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = sfkVar;
        this.k = b40Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        b40 b40Var = this.k;
        sfk sfkVar = this.j;
        switch (b) {
            case 0:
                return new lfk(sfkVar, b40Var, continuation, (byte) 0);
            case 1:
                return new lfk(sfkVar, b40Var, continuation, (byte) 1);
            case 2:
                return new lfk(sfkVar, b40Var, continuation, (byte) 2);
            case 3:
                return new lfk(sfkVar, b40Var, continuation, (byte) 3);
            default:
                return new lfk(sfkVar, b40Var, continuation, (byte) 4);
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
        }
        return ((lfk) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        b40 b40Var = this.k;
        sfk sfkVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    lc10 lc10Var = sfkVar.J;
                    long localId = b40Var.getLocalId();
                    this.i = true;
                    if (lc10Var.a(localId, this) == vo6Var) {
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
                if (z2) {
                    if (z2) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                pui puiVar = sfkVar.B;
                String dataUid = b40Var.getDataUid();
                this.i = true;
                Object objC = puiVar.c(dataUid, this);
                return objC == vo6Var2 ? vo6Var2 : objC;
            case 2:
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
                p2h p2hVar = sfkVar.K;
                this.i = true;
                Object objA = p2hVar.a(b40Var, this);
                return objA == vo6Var3 ? vo6Var3 : objA;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    pui puiVar2 = sfkVar.B;
                    String dataUid2 = b40Var.getDataUid();
                    this.i = true;
                    if (puiVar2.a(dataUid2, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (z5) {
                    if (z5) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                pui puiVar3 = sfkVar.B;
                String dataUid3 = b40Var.getDataUid();
                this.i = true;
                Object objC2 = puiVar3.c(dataUid3, this);
                return objC2 == vo6Var5 ? vo6Var5 : objC2;
        }
    }
}
