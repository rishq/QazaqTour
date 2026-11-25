package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sx6 extends lwx implements Function1 {
    public boolean h;
    public final /* synthetic */ ux6 i;
    public final /* synthetic */ long j;
    public final /* synthetic */ int k;
    public final /* synthetic */ int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sx6(ux6 ux6Var, long j, int i, int i2, Continuation continuation) {
        super(1, continuation);
        this.i = ux6Var;
        this.j = j;
        this.k = i;
        this.l = i2;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new sx6(this.i, this.j, this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((sx6) create((Continuation) obj)).invokeSuspend(Unit.a);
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
        tca tcaVar = this.i.c;
        fx6 fx6Var = new fx6(new Integer(this.k), new Integer(this.l));
        this.h = true;
        Object objA = tcaVar.a(this.j, fx6Var, this);
        return objA == vo6Var ? vo6Var : objA;
    }
}
