package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s8y extends lwx implements Function1 {
    public boolean h;
    public final /* synthetic */ u8y i;
    public final /* synthetic */ long j;
    public final /* synthetic */ long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s8y(u8y u8yVar, long j, long j2, Continuation continuation) {
        super(1, continuation);
        this.i = u8yVar;
        this.j = j;
        this.k = j2;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new s8y(this.i, this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((s8y) create((Continuation) obj)).invokeSuspend(Unit.a);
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
        qpv qpvVar = this.i.b;
        this.h = true;
        Object objD = qpvVar.d(this.j, this.k, this);
        return objD == vo6Var ? vo6Var : objD;
    }
}
