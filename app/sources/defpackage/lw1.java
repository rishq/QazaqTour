package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lw1 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Function1 i;
    public final /* synthetic */ mjl j;
    public final /* synthetic */ fhl k;
    public final /* synthetic */ uhl l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lw1(Function1 function1, mjl mjlVar, fhl fhlVar, uhl uhlVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = function1;
        this.j = mjlVar;
        this.k = fhlVar;
        this.l = uhlVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new lw1(this.i, this.j, this.k, this.l, continuation, (byte) 0);
            default:
                return new lw1(this.i, this.j, this.k, this.l, continuation, (byte) 1);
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
        return ((lw1) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        boolean z = false;
        gxp gxpVar = gxp.a;
        mjl mjlVar = this.j;
        Function1 function1 = this.i;
        uhl uhlVar = this.l;
        fhl fhlVar = this.k;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    ajl ajlVar = mjlVar.a;
                    boolean zV = vzd.v(fhlVar.b());
                    hxp hxpVarB = fhlVar.b();
                    hxpVarB.getClass();
                    if (!Intrinsics.f(hxpVarB, gxpVar)) {
                        if (!(hxpVarB instanceof fxp)) {
                            k530.a();
                            return null;
                        }
                        z = ((fxp) hxpVarB).a;
                    }
                    function1.invoke(new bjl(ajlVar, zV, z));
                    uhlVar.setValue(Boolean.FALSE);
                }
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    uhlVar.setValue(Boolean.FALSE);
                    ajl ajlVar2 = mjlVar.a;
                    boolean zV2 = vzd.v(fhlVar.b());
                    hxp hxpVarB2 = fhlVar.b();
                    hxpVarB2.getClass();
                    if (!Intrinsics.f(hxpVarB2, gxpVar)) {
                        if (!(hxpVarB2 instanceof fxp)) {
                            k530.a();
                            return null;
                        }
                        z = ((fxp) hxpVarB2).a;
                    }
                    function1.invoke(new bjl(ajlVar2, zV2, z));
                }
                return Unit.a;
        }
    }
}
