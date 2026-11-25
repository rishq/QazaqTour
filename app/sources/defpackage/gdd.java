package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gdd extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ ycd k;
    public final /* synthetic */ y3e l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gdd(ycd ycdVar, y3e y3eVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = ycdVar;
        this.l = y3eVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        y3e y3eVar = this.l;
        ycd ycdVar = this.k;
        switch (b) {
            case 0:
                gdd gddVar = new gdd(ycdVar, y3eVar, continuation, (byte) 0);
                gddVar.j = obj;
                return gddVar;
            default:
                gdd gddVar2 = new gdd(ycdVar, y3eVar, continuation, (byte) 1);
                gddVar2.j = obj;
                return gddVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((gdd) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((gdd) create((qcw) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        y3e y3eVar = this.l;
        ycd ycdVar = this.k;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    add addVar = (add) this.j;
                    els elsVar = new els();
                    elsVar.b = u8o.s;
                    fdd fddVar = new fdd(elsVar, y3eVar, addVar, (byte) 0);
                    this.i = true;
                    if (ycdVar.collect(fddVar, this) == vo6Var) {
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
                    z1c z1cVar = new z1c(y3eVar, new w8((qcw) this.j), continuation, (byte) 7);
                    this.i = true;
                    if (uq50.r(ycdVar, z1cVar, this) == vo6Var2) {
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
