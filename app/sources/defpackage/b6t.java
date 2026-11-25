package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b6t extends lwx implements Function1 {
    public boolean h;
    public final /* synthetic */ c6t i;
    public final /* synthetic */ long j;
    public final /* synthetic */ fcp k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6t(c6t c6tVar, long j, fcp fcpVar, Continuation continuation) {
        super(1, continuation);
        this.i = c6tVar;
        this.j = j;
        this.k = fcpVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new b6t(this.i, this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((b6t) create((Continuation) obj)).invokeSuspend(Unit.a);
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
        wnv wnvVar = this.i.a;
        fcp fcpVar = this.k;
        sha.a aVar = new sha.a(fcpVar.d, fcpVar.c, fcpVar.b);
        this.h = true;
        Object objB = wnvVar.b(this.j, aVar, this);
        return objB == vo6Var ? vo6Var : objB;
    }
}
