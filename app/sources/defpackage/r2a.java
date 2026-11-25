package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class r2a extends lwx implements y3e {
    public final /* synthetic */ byte h = 1;
    public /* synthetic */ float i;
    public final /* synthetic */ float j;
    public final /* synthetic */ to6 k;
    public final /* synthetic */ Function0 l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2a(hb1 hb1Var, float f, Function0 function0, to6 to6Var, Continuation continuation) {
        super(3, continuation);
        this.m = hb1Var;
        this.j = f;
        this.l = function0;
        this.k = to6Var;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        float fFloatValue = ((Number) obj2).floatValue();
        Continuation continuation = (Continuation) obj3;
        switch (b) {
            case 0:
                r2a r2aVar = new r2a((hb1) this.m, this.j, this.l, this.k, continuation);
                r2aVar.i = fFloatValue;
                return r2aVar.invokeSuspend(Unit.a);
            default:
                r2a r2aVar2 = new r2a((exx) this.m, this.j, this.k, this.l, continuation);
                r2aVar2.i = fFloatValue;
                return r2aVar2.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Function0 function0 = this.l;
        float f = this.j;
        Object obj2 = this.m;
        Continuation continuation = null;
        to6 to6Var = this.k;
        float f2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                hb1 hb1Var = (hb1) obj2;
                if (((Number) hb1Var.e()).floatValue() > f || f2 > 500.0f) {
                    function0.invoke();
                } else {
                    ln1.f0(to6Var, null, null, new mw9(hb1Var, null, (byte) 1), 3);
                }
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                exx exxVar = (exx) obj2;
                if ((-((Number) exxVar.a.e()).floatValue()) > f || (-f2) > 500.0f) {
                    ln1.f0(to6Var, null, null, new qs00((Object) exxVar, (Object) function0, continuation, (byte) 6), 3);
                } else {
                    ln1.f0(to6Var, null, null, new j5z(exxVar, continuation, (byte) 8), 3);
                }
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2a(exx exxVar, float f, to6 to6Var, Function0 function0, Continuation continuation) {
        super(3, continuation);
        this.m = exxVar;
        this.j = f;
        this.k = to6Var;
        this.l = function0;
    }
}
