package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ty6 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ uy6 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ty6(uy6 uy6Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = uy6Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        uy6 uy6Var = this.j;
        switch (b) {
            case 0:
                return new ty6(uy6Var, continuation, (byte) 0);
            case 1:
                return new ty6(uy6Var, continuation, (byte) 1);
            case 2:
                return new ty6(uy6Var, continuation, (byte) 2);
            default:
                return new ty6(uy6Var, continuation, (byte) 3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((ty6) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        Object value2;
        Object value3;
        byte b = this.h;
        oy6 oy6Var = oy6.a;
        uy6 uy6Var = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    e6x e6xVar = uy6Var.j;
                    do {
                        value = e6xVar.getValue();
                    } while (!e6xVar.k(value, vy6.a((vy6) value, null, null, null, null, null, null, null, null, false, false, false, null, false, 7679)));
                    sm3 sm3Var = uy6Var.l;
                    this.i = true;
                    if (sm3Var.send(oy6Var, this) == vo6Var) {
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
            case 1:
                e6x e6xVar2 = uy6Var.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    if (((vy6) e6xVar2.getValue()).g.equals(((vy6) e6xVar2.getValue()).h)) {
                        sm3 sm3Var2 = uy6Var.l;
                        this.i = true;
                        if (sm3Var2.send(oy6Var, this) == vo6Var2) {
                            return vo6Var2;
                        }
                    } else {
                        do {
                            value2 = e6xVar2.getValue();
                        } while (!e6xVar2.k(value2, vy6.a((vy6) value2, null, null, null, null, null, null, null, null, true, false, false, null, false, 7935)));
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    e6x e6xVar3 = uy6Var.j;
                    do {
                        value3 = e6xVar3.getValue();
                    } while (!e6xVar3.k(value3, vy6.a((vy6) value3, null, null, null, null, null, null, null, null, false, false, false, null, false, 7935)));
                    sm3 sm3Var3 = uy6Var.l;
                    this.i = true;
                    if (sm3Var3.send(oy6Var, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    sm3 sm3Var4 = uy6Var.l;
                    this.i = true;
                    if (sm3Var4.send(py6.a, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
