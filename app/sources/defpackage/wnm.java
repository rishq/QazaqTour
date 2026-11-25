package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wnm extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ dom j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wnm(dom domVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = domVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        dom domVar = this.j;
        switch (b) {
            case 0:
                return new wnm(domVar, continuation, (byte) 0);
            default:
                return new wnm(domVar, continuation, (byte) 1);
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
        return ((wnm) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        dom domVar = this.j;
        Continuation continuation = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    e6x e6xVar = domVar.h;
                    oh4 oh4Var = domVar.c.e;
                    e6x e6xVar2 = domVar.i;
                    oh4Var.getClass();
                    e6xVar2.getClass();
                    ycd ycdVarV = j740.v(ut3.f0(e6xVar, j740.v(new nfd(oh4Var, e6xVar2, new e6m(3, (Continuation) null, HttpConstants.CR))), domVar.j, domVar.d.a.a(ggc.CustomRouteMultiSegmentStart), new dq7(domVar, continuation, b2)));
                    vnm vnmVar = new vnm(domVar, (byte) 0);
                    this.i = true;
                    if (ycdVarV.collect(vnmVar, this) == vo6Var) {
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
                    ycd ycdVarV2 = j740.v(new s4j(domVar.g, domVar, (byte) 24));
                    vnm vnmVar2 = new vnm(domVar, b2);
                    this.i = true;
                    if (ycdVarV2.collect(vnmVar2, this) == vo6Var2) {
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
