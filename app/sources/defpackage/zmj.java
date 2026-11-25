package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zmj extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ anj j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zmj(anj anjVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = anjVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        anj anjVar = this.j;
        switch (b) {
            case 0:
                return new zmj(anjVar, continuation, (byte) 0);
            default:
                return new zmj(anjVar, continuation, (byte) 1);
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
        return ((zmj) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        byte b = this.h;
        anj anjVar = this.j;
        Continuation continuation = null;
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
                kpe kpeVar = anjVar.g;
                afe afeVar = afe.b;
                this.i = true;
                Enum enumA = kpeVar.a(afeVar, this);
                return enumA == vo6Var ? vo6Var : enumA;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    io6 io6Var = anjVar.k;
                    zmj zmjVar = new zmj(anjVar, continuation, (byte) 0);
                    this.i = true;
                    obj = ln1.K0(io6Var, zmjVar, this);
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
                i1r i1rVar = (i1r) obj;
                b6x b6xVar = anjVar.d;
                b6xVar.getClass();
                e6x e6xVar = b6xVar.c;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, dnj.c((dnj) b6xVar.U4(), false, false, false, new cnj(i1rVar, 0.0f), null, 23)));
                return Unit.a;
        }
    }
}
