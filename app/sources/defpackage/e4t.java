package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class e4t extends lwx implements Function1 {
    public boolean h;
    public final /* synthetic */ k4t i;
    public final /* synthetic */ els j;
    public final /* synthetic */ double k;
    public final /* synthetic */ double l;
    public final /* synthetic */ double m;
    public final /* synthetic */ double n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e4t(k4t k4tVar, els elsVar, double d, double d2, double d3, double d4, Continuation continuation) {
        super(1, continuation);
        this.i = k4tVar;
        this.j = elsVar;
        this.k = d;
        this.l = d2;
        this.m = d3;
        this.n = d4;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new e4t(this.i, this.j, this.k, this.l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((e4t) create((Continuation) obj)).invokeSuspend(Unit.a);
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
        sga sgaVar = this.i.j;
        String str = (String) this.j.b;
        Integer num = new Integer(100);
        this.h = true;
        Object objA = sgaVar.a(this.k, this.l, this.m, this.n, num, str, this);
        return objA == vo6Var ? vo6Var : objA;
    }
}
