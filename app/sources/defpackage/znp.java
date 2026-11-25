package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class znp extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ iop j;
    public final /* synthetic */ long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ znp(iop iopVar, long j, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.j = iopVar;
        this.k = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        switch (this.h) {
            case 0:
                return new znp(this.j, this.k, continuation, (byte) 0);
            case 1:
                return new znp(this.j, this.k, continuation, (byte) 1);
            case 2:
                return new znp(this.j, this.k, continuation, (byte) 2);
            default:
                return new znp(this.j, this.k, continuation, (byte) 3);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((znp) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        long j = this.k;
        iop iopVar = this.j;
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
                src srcVar = iopVar.f;
                this.i = true;
                Object objA = srcVar.a(j, this);
                return objA == vo6Var ? vo6Var : objA;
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
                p9b p9bVar = iopVar.h;
                this.i = true;
                Object objF = p9bVar.f(j, this);
                return objF == vo6Var2 ? vo6Var2 : objF;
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
                ko40 ko40Var = iopVar.d;
                this.i = true;
                Object objN = ko40Var.n(j, this);
                return objN == vo6Var3 ? vo6Var3 : objN;
            default:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (z4) {
                    if (z4) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                tab tabVar = iopVar.g;
                this.i = true;
                Object objV = tabVar.v(j, this);
                return objV == vo6Var4 ? vo6Var4 : objV;
        }
    }
}
