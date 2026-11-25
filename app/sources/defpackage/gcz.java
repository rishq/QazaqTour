package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gcz extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ pcz i;
    public final /* synthetic */ long j;
    public final /* synthetic */ long k;
    public final /* synthetic */ long l;
    public final /* synthetic */ long m;
    public final /* synthetic */ long n;
    public final /* synthetic */ rdz o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gcz(pcz pczVar, long j, long j2, long j3, long j4, long j5, rdz rdzVar, Continuation continuation) {
        super(2, continuation);
        this.i = pczVar;
        this.j = j;
        this.k = j2;
        this.l = j3;
        this.m = j4;
        this.n = j5;
        this.o = rdzVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new gcz(this.i, this.j, this.k, this.l, this.m, this.n, this.o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((gcz) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objX;
        bf20 bf20Var;
        b40 map;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        pcz pczVar = this.i;
        if (!z) {
            hzg.W(obj);
            zhd zhdVarJ = ((r7s) pczVar.i.get()).j();
            this.h = true;
            objX = ta20.x(zhdVarJ, this);
            if (objX == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objX = obj;
        }
        d7s d7sVar = (d7s) objX;
        vu9 vu9Var = wu9.c;
        cv9 cv9Var = cv9.MILLISECONDS;
        long jH0 = bb20.H0(this.j, cv9Var);
        long jM30constructorimpl = b40.c.m30constructorimpl(this.k);
        b40.a aVarM22boximpl = (d7sVar == null || (bf20Var = d7sVar.f) == null || (map = bf20Var.getMap()) == null) ? null : b40.a.m22boximpl(b40.a.m23constructorimpl(map.getRemoteId()));
        v30 v30Var = d7sVar != null ? new v30(d7sVar.b) : null;
        cv9 cv9Var2 = cv9.SECONDS;
        long jH1 = bb20.H0(this.l, cv9Var2);
        long jH2 = bb20.H0(this.m, cv9Var2);
        long jH3 = bb20.H0(this.n, cv9Var);
        ggz ggzVar = pczVar.O;
        return new sbz(jH0, jM30constructorimpl, aVarM22boximpl, v30Var, jH1, jH2, jH3, ggzVar != null ? ggzVar.getUid() : null, this.o);
    }
}
