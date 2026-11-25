package defpackage;

import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vum extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ zum k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vum(zum zumVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = zumVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        zum zumVar = this.k;
        switch (b) {
            case 0:
                vum vumVar = new vum(zumVar, continuation, (byte) 0);
                vumVar.j = obj;
                return vumVar;
            default:
                vum vumVar2 = new vum(zumVar, continuation, (byte) 1);
                vumVar2.j = obj;
                return vumVar2;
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
        return ((vum) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object fctVar;
        Object fctVar2;
        byte b = this.h;
        zum zumVar = this.k;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                try {
                    if (!z) {
                        hzg.W(obj);
                        ect ectVar = gct.c;
                        this.j = null;
                        this.i = true;
                        obj = zumVar.B6(this);
                        if (obj == vo6Var) {
                            return vo6Var;
                        }
                    } else {
                        if (!z) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    fctVar = (Set) obj;
                    ect ectVar2 = gct.c;
                    break;
                } catch (Throwable th) {
                    ect ectVar3 = gct.c;
                    fctVar = new fct(th);
                }
                return gct.b(fctVar) == null ? fctVar : jaa.b;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                try {
                    if (!z2) {
                        hzg.W(obj);
                        ect ectVar4 = gct.c;
                        c3h c3hVar = zumVar.g;
                        this.j = null;
                        this.i = true;
                        obj = c3hVar.a(this);
                        if (obj == vo6Var2) {
                            return vo6Var2;
                        }
                    } else {
                        if (!z2) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    fctVar2 = (Set) obj;
                    ect ectVar5 = gct.c;
                    break;
                } catch (Throwable th2) {
                    ect ectVar6 = gct.c;
                    fctVar2 = new fct(th2);
                }
                return gct.b(fctVar2) == null ? fctVar2 : jaa.b;
        }
    }
}
