package defpackage;

import java.time.Instant;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g92 extends lwx implements Function1 {
    public boolean h;
    public final /* synthetic */ h92 i;
    public final /* synthetic */ long j;
    public final /* synthetic */ long k;
    public final /* synthetic */ vie l;
    public final /* synthetic */ Instant m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g92(h92 h92Var, long j, long j2, vie vieVar, Instant instant, Continuation continuation) {
        super(1, continuation);
        this.i = h92Var;
        this.j = j;
        this.k = j2;
        this.l = vieVar;
        this.m = instant;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new g92(this.i, this.j, this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((g92) create((Continuation) obj)).invokeSuspend(Unit.a);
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
        tpv tpvVar = this.i.a;
        vie vieVar = this.l;
        Double d = vieVar != null ? new Double(vieVar.b) : null;
        Double d2 = vieVar != null ? new Double(vieVar.c) : null;
        Instant instant = this.m;
        pba pbaVar = new pba(this.k, d, d2, instant != null ? instant.toString() : null);
        this.h = true;
        Object objC = tpvVar.c(this.j, pbaVar, this);
        return objC == vo6Var ? vo6Var : objC;
    }
}
