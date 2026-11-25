package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o110 extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ add j;
    public /* synthetic */ Object k;
    public final /* synthetic */ r110 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o110(byte b, r110 r110Var, Continuation continuation) {
        super(3, continuation);
        this.h = b;
        this.l = r110Var;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        r110 r110Var = this.l;
        add addVar = (add) obj;
        Continuation continuation = (Continuation) obj3;
        switch (b) {
            case 0:
                o110 o110Var = new o110((byte) 0, r110Var, continuation);
                o110Var.j = addVar;
                o110Var.k = obj2;
                return o110Var.invokeSuspend(Unit.a);
            default:
                o110 o110Var2 = new o110((byte) 1, r110Var, continuation);
                o110Var2.j = addVar;
                o110Var2.k = obj2;
                return o110Var2.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        r110 r110Var = this.l;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    add addVar = this.j;
                    ycd gv6Var = ((Boolean) this.k).booleanValue() ? r110Var.s : new gv6(null, (byte) 2);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar, gv6Var, this) == vo6Var) {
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
                    add addVar2 = this.j;
                    ((Boolean) this.k).getClass();
                    e6x e6xVar = r110Var.s;
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar2, e6xVar, this) == vo6Var2) {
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
