package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pb6 extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public boolean i;
    public final /* synthetic */ long j;
    public Object k;
    public Object l;
    public Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb6(pfq pfqVar, String str, long j, tny tnyVar, lly llyVar, e2o e2oVar, Continuation continuation) {
        super(2, continuation);
        this.k = pfqVar;
        this.l = str;
        this.j = j;
        this.m = tnyVar;
        this.n = llyVar;
        this.o = e2oVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.o;
        Object obj3 = this.n;
        switch (b) {
            case 0:
                pb6 pb6Var = new pb6((ge10) this.l, (rb6) this.m, (rl3) obj3, this.j, (m7h) obj2, continuation);
                pb6Var.k = obj;
                return pb6Var;
            case 1:
                return new pb6((lvw) obj3, (m45) obj2, this.j, continuation);
            default:
                return new pb6((pfq) this.k, (String) this.l, this.j, (tny) this.m, (lly) obj3, (e2o) obj2, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((pb6) create((szu) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((pb6) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((pb6) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0043  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        lvw lvwVar;
        lvw lvwVar2;
        String str;
        byte b = this.h;
        Object obj2 = this.n;
        Object obj3 = this.o;
        Continuation continuation = null;
        switch (b) {
            case 0:
                rl3 rl3Var = (rl3) obj2;
                rb6 rb6Var = (rb6) this.m;
                ge10 ge10Var = (ge10) this.l;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    szu szuVar = (szu) this.k;
                    ge10Var.e = rb6Var.c1(rl3Var, this.j);
                    lr lrVar = new lr(rb6Var, ge10Var, (m7h) obj3, szuVar);
                    ga gaVar = new ga(rb6Var, ge10Var, rl3Var, (byte) 18);
                    this.i = true;
                    if (ge10Var.a(lrVar, gaVar, this) == vo6Var) {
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
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    lvw lvwVar3 = (lvw) obj2;
                    ofy ofyVar = lvwVar3.a;
                    m45 m45Var = (m45) obj3;
                    long j = this.j;
                    eaz eazVar = lvwVar3.b;
                    ruw ruwVar = new ruw("getCoreTrailFromDatabaseContentByCanonicalId", lvwVar3.c);
                    lvw lvwVar4 = new lvw(ofyVar, eazVar, ruwVar);
                    phd.r("getCoreTrailFromDatabaseContentByCanonicalId", ofyVar.o(), eazVar, ruwVar);
                    try {
                        f2w f2wVar = (f2w) m45Var.h;
                        yh00 yh00Var = new yh00(j, null, null, null, 30);
                        this.k = lvwVar3;
                        this.l = "getCoreTrailFromDatabaseContentByCanonicalId";
                        this.m = lvwVar4;
                        this.i = true;
                        Object objU = f2wVar.u(lvwVar4, yh00Var, this);
                        if (objU == vo6Var2) {
                            return vo6Var2;
                        }
                        obj = objU;
                        lvwVar = lvwVar3;
                        lvwVar2 = lvwVar4;
                        str = "getCoreTrailFromDatabaseContentByCanonicalId";
                    } catch (Throwable th2) {
                        th = th2;
                        lvwVar = lvwVar3;
                        lvwVar2 = lvwVar4;
                        str = "getCoreTrailFromDatabaseContentByCanonicalId";
                        phd.l(str, str, lvwVar.a.o(), lvwVar.b, lvwVar2.c);
                        throw th;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    lvwVar2 = (lvw) this.m;
                    str = (String) this.l;
                    lvwVar = (lvw) this.k;
                    try {
                        hzg.W(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        phd.l(str, str, lvwVar.a.o(), lvwVar.b, lvwVar2.c);
                        throw th;
                    }
                }
                t60 t60Var = (t60) obj;
                vfy vfyVarO = lvwVar.a.o();
                eaz eazVar2 = lvwVar.b;
                ruw ruwVar2 = lvwVar2.c;
                str.getClass();
                vfyVarO.y(eazVar2, ruwVar2, new hvw(str));
                return new g6j(t60Var);
            default:
                e2o e2oVar = (e2o) obj3;
                String str2 = (String) this.l;
                lly llyVar = (lly) obj2;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    pfq pfqVar = (pfq) this.k;
                    this.i = true;
                    pfqVar.getClass();
                    if (str2.length() == 0) {
                        obj = null;
                    } else {
                        long j2 = this.j;
                        if (tny.c(j2)) {
                            obj = null;
                        } else {
                            obj = ln1.K0(pfqVar.a, new yz0(pfqVar, new ofq(str2, j2, pfqVar, null), continuation, (byte) 19), this);
                        }
                    }
                    if (obj == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                tny tnyVar = (tny) obj;
                if (tnyVar == null) {
                    return Unit.a;
                }
                long j3 = tnyVar.a;
                long jA = uny.a(e2oVar.d((int) (j3 >> 32)), e2oVar.d((int) (j3 & 4294967295L)));
                if (!tny.a(jA, (tny) this.m) && Intrinsics.f(llyVar.l().a.c, str2) && e2oVar == llyVar.b) {
                    llyVar.c.invoke(lly.b(llyVar.l().a, jA));
                    llyVar.w = new tny(jA);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb6(lvw lvwVar, m45 m45Var, long j, Continuation continuation) {
        super(2, continuation);
        this.n = lvwVar;
        this.o = m45Var;
        this.j = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb6(ge10 ge10Var, rb6 rb6Var, rl3 rl3Var, long j, m7h m7hVar, Continuation continuation) {
        super(2, continuation);
        this.l = ge10Var;
        this.m = rb6Var;
        this.n = rl3Var;
        this.j = j;
        this.o = m7hVar;
    }
}
