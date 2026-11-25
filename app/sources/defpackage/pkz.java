package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pkz extends lwx implements y3e {
    public boolean h;
    public /* synthetic */ add i;
    public /* synthetic */ Object j;
    public final /* synthetic */ qkz k;
    public final /* synthetic */ int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pkz(int i, qkz qkzVar, Continuation continuation) {
        super(3, continuation);
        this.k = qkzVar;
        this.l = i;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        qkz qkzVar = this.k;
        pkz pkzVar = new pkz(this.l, qkzVar, (Continuation) obj3);
        pkzVar.i = (add) obj;
        pkzVar.j = obj2;
        return pkzVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        add addVar = this.i;
        Object obj2 = this.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            ((Number) obj2).intValue();
            cgu cguVar = new cgu(new dyi(this.l, this.k, null));
            this.i = null;
            this.j = null;
            this.h = true;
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
    }
}
