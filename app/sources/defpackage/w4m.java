package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w4m extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ a5m j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w4m(a5m a5mVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = a5mVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        a5m a5mVar = this.j;
        switch (b) {
            case 0:
                return new w4m(a5mVar, continuation, (byte) 0);
            default:
                return new w4m(a5mVar, continuation, (byte) 1);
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
        return ((w4m) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        a5m a5mVar = this.j;
        switch (b) {
            case 0:
                Object obj2 = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    this.i = true;
                    Object objQ = uq50.q(ut3.f0(a5mVar.d.a.a(ggc.TrexNavigatorAutoPause), a5mVar.c.a.b(t4m.d, Boolean.FALSE), a5mVar.b.j, j740.v(new ubk(a5mVar.e.u(), (byte) 6)), new z4m(a5mVar, null)), this);
                    if (objQ != obj2) {
                        objQ = Unit.a;
                    }
                    if (objQ == obj2) {
                        return obj2;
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
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    this.i = true;
                    Object objCollect = j740.v(new nfd(a5mVar.d.a.a(ggc.TrexNavigatorAutoPause), a5mVar.c.a.b(s4m.d, 0), new u4m(3, null, (byte) 1))).collect(new ofb(a5mVar, (byte) 28), this);
                    if (objCollect != vo6Var) {
                        objCollect = Unit.a;
                    }
                    if (objCollect == vo6Var) {
                        return vo6Var;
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
