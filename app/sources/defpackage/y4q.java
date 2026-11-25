package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y4q extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ zdk j;
    public final /* synthetic */ long k;
    public final /* synthetic */ long l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y4q(zdk zdkVar, long j, long j2, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.j = zdkVar;
        this.k = j;
        this.l = j2;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        switch (this.h) {
            case 0:
                return new y4q(this.j, this.k, this.l, continuation, (byte) 0);
            default:
                return new y4q(this.j, this.k, this.l, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
        }
        return ((y4q) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        zdk zdkVar = this.j;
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
                uma umaVar = (uma) zdkVar.d;
                n6y n6yVar = new n6y(this.l);
                this.i = true;
                Object objA = umaVar.a(this.k, n6yVar, this);
                return objA == vo6Var ? vo6Var : objA;
            default:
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
                cna cnaVar = (cna) zdkVar.e;
                this.i = true;
                Object objA2 = cnaVar.a(this.k, this.l, this);
                return objA2 == vo6Var2 ? vo6Var2 : objA2;
        }
    }
}
