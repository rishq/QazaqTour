package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vw7 extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ CoroutineContext i;
    public final /* synthetic */ bvt j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ Function1 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vw7(CoroutineContext coroutineContext, bvt bvtVar, boolean z, boolean z2, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.i = coroutineContext;
        this.j = bvtVar;
        this.k = z;
        this.l = z2;
        this.m = function1;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new vw7(this.i, this.j, this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((vw7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (z) {
            if (z) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        uw7 uw7Var = new uw7(this.j, this.k, this.l, this.m, (Continuation) null);
        this.h = true;
        Object objK0 = ln1.K0(this.i, uw7Var, this);
        return objK0 == vo6Var ? vo6Var : objK0;
    }
}
