package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b1i extends lwx implements Function2 {
    public boolean h;
    public /* synthetic */ Object i;
    public final /* synthetic */ e1i j;
    public final /* synthetic */ int k;
    public final /* synthetic */ int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1i(e1i e1iVar, int i, int i2, Continuation continuation) {
        super(2, continuation);
        this.j = e1iVar;
        this.k = i;
        this.l = i2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        b1i b1iVar = new b1i(this.j, this.k, this.l, continuation);
        b1iVar.i = obj;
        return b1iVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((b1i) create((xyu) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            e1i e1iVar = this.j;
            u0i u0iVar = new u0i((xyu) this.i, e1iVar, (byte) 0);
            j39 j39Var = ((s0i) ((nqw) e1iVar.f).getValue()).i;
            this.h = true;
            if (ta20.t(u0iVar, this.k, this.l, 100, j39Var, this) == vo6Var) {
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
