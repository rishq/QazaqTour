package defpackage;

import com.qazaqtour.qazaqtour.ui.homepage.c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class myf extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ c j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public myf(c cVar, boolean z, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 3;
        this.j = cVar;
        this.i = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        c cVar = this.j;
        switch (b) {
            case 0:
                return new myf(cVar, continuation, (byte) 0);
            case 1:
                return new myf(cVar, continuation, (byte) 1);
            case 2:
                return new myf(cVar, continuation, (byte) 2);
            default:
                return new myf(cVar, this.i, continuation);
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
        return ((myf) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Continuation continuation = null;
        byte b2 = 1;
        c cVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    ycd ycdVar = cVar.z;
                    ddb ddbVar = new ddb(cVar, continuation, b2);
                    this.i = true;
                    if (uq50.r(ycdVar, ddbVar, this) == vo6Var) {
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
                    iib iibVar = cVar.s;
                    this.i = true;
                    Object objI = iibVar.b.i(gib.h, this);
                    if (objI != vo6Var2) {
                        objI = Unit.a;
                    }
                    if (objI == vo6Var2) {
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
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    grf grfVar = cVar.t;
                    this.i = true;
                    Object objC = grfVar.b.c(ggc.SearchCategoryFilters, this);
                    if (objC != vo6Var3) {
                        objC = Unit.a;
                    }
                    if (objC == vo6Var3) {
                        return vo6Var3;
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
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                le2 le2Var = new le2(cVar, this.i, (byte) 4);
                cVar.getClass();
                cVar.d.I4(le2Var);
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ myf(c cVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = cVar;
    }
}
