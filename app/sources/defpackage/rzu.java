package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rzu extends lwx implements Function2 {
    public uzu h;
    public dls i;
    public long j;
    public boolean k;
    public /* synthetic */ Object l;
    public final /* synthetic */ uzu m;
    public final /* synthetic */ dls n;
    public final /* synthetic */ long o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rzu(uzu uzuVar, dls dlsVar, long j, Continuation continuation) {
        super(2, continuation);
        this.m = uzuVar;
        this.n = dlsVar;
        this.o = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        rzu rzuVar = new rzu(this.m, this.n, this.o, continuation);
        rzuVar.l = obj;
        return rzuVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((rzu) create((szu) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        uzu uzuVar;
        dls dlsVar;
        uzu uzuVar2;
        long j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.k;
        byte b = 1;
        if (!z) {
            hzg.W(obj);
            szu szuVar = (szu) this.l;
            uzuVar = this.m;
            o11 o11Var = new o11(uzuVar, szuVar, b);
            nbd nbdVar = uzuVar.c;
            dlsVar = this.n;
            long j2 = dlsVar.b;
            lbo lboVar = uzuVar.d;
            lbo lboVar2 = lbo.Horizontal;
            long j3 = this.o;
            float fD = uzuVar.d(lboVar == lboVar2 ? ge20.d(j3) : ge20.e(j3));
            this.l = uzuVar;
            this.h = uzuVar;
            this.i = dlsVar;
            this.j = j2;
            this.k = true;
            obj = nbdVar.b(o11Var, fD, this);
            if (obj == vo6Var) {
                return vo6Var;
            }
            uzuVar2 = uzuVar;
            j = j2;
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = this.j;
            dlsVar = this.i;
            uzuVar = this.h;
            uzuVar2 = (uzu) this.l;
            hzg.W(obj);
        }
        float fD2 = uzuVar2.d(((Number) obj).floatValue());
        dlsVar.b = uzuVar.d == lbo.Horizontal ? ge20.b(j, 2, fD2, 0.0f) : ge20.b(j, 1, 0.0f, fD2);
        return Unit.a;
    }
}
