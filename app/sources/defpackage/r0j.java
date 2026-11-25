package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r0j extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ add j;
    public /* synthetic */ Throwable k;
    public final /* synthetic */ m45 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r0j(m45 m45Var, Continuation continuation, byte b) {
        super(3, continuation);
        this.h = b;
        this.l = m45Var;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        m45 m45Var = this.l;
        add addVar = (add) obj;
        Throwable th = (Throwable) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (b) {
            case 0:
                r0j r0jVar = new r0j(m45Var, continuation, (byte) 0);
                r0jVar.j = addVar;
                r0jVar.k = th;
                return r0jVar.invokeSuspend(Unit.a);
            case 1:
                r0j r0jVar2 = new r0j(m45Var, continuation, (byte) 1);
                r0jVar2.j = addVar;
                r0jVar2.k = th;
                return r0jVar2.invokeSuspend(Unit.a);
            default:
                r0j r0jVar3 = new r0j(m45Var, continuation, (byte) 2);
                r0jVar3.j = addVar;
                r0jVar3.k = th;
                return r0jVar3.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        m45 m45Var = this.l;
        switch (b) {
            case 0:
                add addVar = this.j;
                Throwable th = this.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    tfj.h(((ofy) m45Var.h).a(), "LoadListFlowUseCase", "Error loading list", th, null, null, 24);
                    ect ectVar = gct.c;
                    gct gctVar = new gct(hzg.p(th));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar.emit(gctVar, this) == vo6Var) {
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
                add addVar2 = this.j;
                Throwable th2 = this.k;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    tfj.h(((ofy) m45Var.h).a(), "LoadListFlowUseCase", "Error loading list", th2, null, null, 24);
                    ect ectVar2 = gct.c;
                    gct gctVar2 = new gct(hzg.p(th2));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar2.emit(gctVar2, this) == vo6Var2) {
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
            default:
                add addVar3 = this.j;
                Throwable th3 = this.k;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    tfj.h(((ofy) m45Var.h).a(), "LoadListFlowUseCase", "Error loading list", th3, null, null, 24);
                    e220 e220Var = new e220(th3);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar3.emit(e220Var, this) == vo6Var3) {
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
        }
    }
}
