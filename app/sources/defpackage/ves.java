package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ves extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ long i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ long k;
    public final /* synthetic */ qr0 l;
    public final /* synthetic */ int m;
    public final /* synthetic */ dfs n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ves(long j, boolean z, long j2, qr0 qr0Var, int i, dfs dfsVar, Continuation continuation) {
        super(2, continuation);
        this.i = j;
        this.j = z;
        this.k = j2;
        this.l = qr0Var;
        this.m = i;
        this.n = dfsVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new ves(this.i, this.j, this.k, this.l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ves) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            y.g("RecordingDetailViewModel", "handleEditReview: emit event " + this.i + " isEdit=" + this.j);
            bds bdsVar = new bds(this.k, this.i, mjt.USER_ACTIVITY_REVIEW, this.l, this.m, mr0.Activities, this.j);
            m4w m4wVar = this.n.z;
            this.h = true;
            if (m4wVar.emit(bdsVar, this) == vo6Var) {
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
