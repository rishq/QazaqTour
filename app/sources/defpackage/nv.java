package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nv extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public uv i;
    public z57 j;
    public boolean k;
    public final /* synthetic */ uv l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nv(uv uvVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.l = uvVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        uv uvVar = this.l;
        switch (b) {
            case 0:
                return new nv(uvVar, continuation, (byte) 0);
            default:
                return new nv(uvVar, continuation, (byte) 1);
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
        return ((nv) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        z57 z57Var;
        z57 z57Var2;
        byte b = this.h;
        uv uvVar = this.l;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.k;
                if (!z) {
                    hzg.W(obj);
                    z57 z57Var3 = new z57(false);
                    m4w m4wVar = uvVar.f;
                    this.i = uvVar;
                    this.j = z57Var3;
                    this.k = true;
                    if (m4wVar.emit(z57Var3, this) == vo6Var) {
                        return vo6Var;
                    }
                    z57Var = z57Var3;
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z57Var = this.j;
                    uvVar = this.i;
                    hzg.W(obj);
                }
                tfj.b(uvVar.a.a(), "AdvancedRoutingMenuActionsDelegate.Impl", "dispatched event " + z57Var, null, 12);
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.k;
                if (!z2) {
                    hzg.W(obj);
                    z57 z57Var4 = new z57(false);
                    m4w m4wVar2 = uvVar.f;
                    this.i = uvVar;
                    this.j = z57Var4;
                    this.k = true;
                    if (m4wVar2.emit(z57Var4, this) == vo6Var2) {
                        return vo6Var2;
                    }
                    z57Var2 = z57Var4;
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z57Var2 = this.j;
                    uvVar = this.i;
                    hzg.W(obj);
                }
                tfj.b(uvVar.a.a(), "AdvancedRoutingMenuActionsDelegate.Impl", "dispatched event " + z57Var2, null, 12);
                return Unit.a;
        }
    }
}
