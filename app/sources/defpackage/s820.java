package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s820 extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ add j;
    public /* synthetic */ Object k;
    public final /* synthetic */ v820 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s820(byte b, v820 v820Var, Continuation continuation) {
        super(3, continuation);
        this.h = b;
        this.l = v820Var;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        v820 v820Var = this.l;
        add addVar = (add) obj;
        Continuation continuation = (Continuation) obj3;
        switch (b) {
            case 0:
                s820 s820Var = new s820((byte) 0, v820Var, continuation);
                s820Var.j = addVar;
                s820Var.k = obj2;
                return s820Var.invokeSuspend(Unit.a);
            default:
                s820 s820Var2 = new s820((byte) 1, v820Var, continuation);
                s820Var2.j = addVar;
                s820Var2.k = obj2;
                return s820Var2.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        v820 v820Var = this.l;
        byte b2 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                add addVar = this.j;
                Object obj2 = this.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    ((Number) obj2).intValue();
                    cgu cguVar = new cgu(new m820(b2, v820Var, continuation));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar, cguVar, this) == vo6Var) {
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
                add addVar2 = this.j;
                Object obj3 = this.k;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    ((Number) obj3).intValue();
                    cgu cguVar2 = new cgu(new m820((byte) 0, v820Var, continuation));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar2, cguVar2, this) == vo6Var2) {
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
