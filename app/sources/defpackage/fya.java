package defpackage;

import java.io.FileNotFoundException;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fya extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ iya k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fya(iya iyaVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = iyaVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        iya iyaVar = this.k;
        switch (b) {
            case 0:
                fya fyaVar = new fya(iyaVar, continuation, (byte) 0);
                fyaVar.j = obj;
                return fyaVar;
            default:
                fya fyaVar2 = new fya(iyaVar, continuation, (byte) 1);
                fyaVar2.j = obj;
                return fyaVar2;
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
        return ((fya) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object fctVar;
        byte b = this.h;
        iya iyaVar = this.k;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    if (al6.t0((to6) this.j) && iyaVar.i && !iyaVar.j) {
                        iyaVar.j = true;
                        vu9 vu9Var = wu9.c;
                        long jG0 = bb20.G0(iyaVar.a.a.d, cv9.MILLISECONDS);
                        this.i = true;
                        if (cn1.J(jG0, this) == vo6Var) {
                            return vo6Var;
                        }
                    }
                    return Unit.a;
                }
                if (!z) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                iyaVar.g.mo44trySendJP2dKIU(new ab30(bb30.FLUSH, null));
                iyaVar.j = false;
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                try {
                    if (!z2) {
                        hzg.W(obj);
                        ect ectVar = gct.c;
                        dax daxVar = iyaVar.e;
                        this.i = true;
                        if (((l91) daxVar).g(this) == vo6Var2) {
                            return vo6Var2;
                        }
                    } else {
                        if (!z2) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    fctVar = Unit.a;
                    ect ectVar2 = gct.c;
                    break;
                } catch (CancellationException e) {
                    throw e;
                } catch (Throwable th) {
                    ect ectVar3 = gct.c;
                    fctVar = new fct(th);
                }
                Throwable thB = gct.b(fctVar);
                if (thB != null) {
                    if (!(thB instanceof FileNotFoundException)) {
                        throw thB;
                    }
                    String message = thB.getMessage();
                    if (message != null) {
                        iyaVar.a.f().warn("Event storage file not found: ".concat(message));
                    }
                }
                return new gct(fctVar);
        }
    }
}
